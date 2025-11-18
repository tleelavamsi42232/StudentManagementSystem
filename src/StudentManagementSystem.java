import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

interface DatabaseOperations {
    boolean addStudent(Student student);
    boolean updateStudent(Student student);
    boolean deleteStudent(int id);
    List<Student> viewStudents();

    boolean addTeacher(Teacher teacher);
    boolean deleteTeacher(int id);
    List<Teacher> viewTeachers();
}

class Person {
    private int id;
    private String name;

    public Person(int id, String name){
        this.id = id;
        this.name = name;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public void showInfo() {
        System.out.println("ID: " + id + "  Name: " + name);
    }
}

class Student extends Person {
    private String course;
    private int[] marks;

    public Student(int id, String name, String course, int[] marks) {
        super(id, name);
        this.course = course;
        this.marks = marks.clone();
    }

    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }

    public int[] getMarks() { return marks.clone(); }
    public void setMarks(int[] marks) { this.marks = marks.clone(); }

    @Override
    public void showInfo() {
        System.out.println("---- Student ----");
        System.out.println("ID: " + getId());
        System.out.println("Name: " + getName());
        System.out.println("Course: " + course);
        System.out.print("Marks: ");
        for (int i = 0; i < marks.length; i++) {
            System.out.print(marks[i] + (i < marks.length - 1 ? ", " : ""));
        }
        System.out.println();
        System.out.println("Total: " + calculateTotal());
        System.out.printf("Percentage: %.2f%%\n", calculatePercentage());
        System.out.println("-----------------");
    }

    public int calculateTotal() {
        int sum = 0;
        for (int m : marks) sum += m;
        return sum;
    }

    public int calculateTotal(int[] otherMarks) {
        int sum = 0;
        for (int m : otherMarks) sum += m;
        return sum;
    }

    public double calculatePercentage() {
        return (calculateTotal() / (double)(marks.length * 100)) * 100;
    }
}

class Teacher extends Person {
    private String department;

    public Teacher(int id, String name, String department) {
        super(id, name);
        this.department = department;
    }

    @Override
    public void showInfo() {
        System.out.println("---- Teacher ----");
        System.out.println("ID: " + getId());
        System.out.println("Name: " + getName());
        System.out.println("Department: " + department);
        System.out.println("-----------------");
    }
}

class StudentDatabase implements DatabaseOperations {
    private final List<Student> students = new ArrayList<>();
    private final List<Teacher> teachers = new ArrayList<>();

    public boolean addStudent(Student s) {
        for (Student x : students) if (x.getId() == s.getId()) return false;
        students.add(s);
        return true;
    }

    public boolean updateStudent(Student s) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId() == s.getId()) {
                students.set(i, s);
                return true;
            }
        }
        return false;
    }

    public boolean deleteStudent(int id) {
        return students.removeIf(s -> s.getId() == id);
    }

    public List<Student> viewStudents() {
        return new ArrayList<>(students);
    }

    public boolean addTeacher(Teacher t) {
        for (Teacher x : teachers) if (x.getId() == t.getId()) return false;
        teachers.add(t);
        return true;
    }

    public boolean deleteTeacher(int id) {
        return teachers.removeIf(t -> t.getId() == id);
    }

    public List<Teacher> viewTeachers() {
        return new ArrayList<>(teachers);
    }
}

public class StudentManagementSystem {
    private static final Scanner sc = new Scanner(System.in);
    private static final StudentDatabase db = new StudentDatabase();

    public static void main(String[] args) {
        while (true) {
            printMenu();
            int ch = sc.nextInt();

            switch (ch) {
                case 1 -> addStudentFlow();
                case 2 -> updateStudentFlow();
                case 3 -> deleteStudentFlow();
                case 4 -> viewStudentsFlow();
                case 5 -> addTeacherFlow();
                case 6 -> deleteTeacherFlow();
                case 7 -> viewTeachersFlow();
                case 0 -> { return; }
                default -> System.out.println("Invalid");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n1 Add Student");
        System.out.println("2 Update Student");
        System.out.println("3 Delete Student");
        System.out.println("4 View Students");
        System.out.println("5 Add Teacher");
        System.out.println("6 Delete Teacher");
        System.out.println("7 View Teachers");
        System.out.println("0 Exit");
        System.out.print("Choice: ");
    }

    private static void addStudentFlow() {
        System.out.print("ID: ");
        int id = sc.nextInt();
        System.out.print("Name: ");
        String name = sc.next();
        System.out.print("Course: ");
        String course = sc.next();

        System.out.print("Subjects count: ");
        int n = sc.nextInt();
        int[] marks = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Mark " + (i + 1) + ": ");
            marks[i] = sc.nextInt();
        }

        db.addStudent(new Student(id, name, course, marks));
    }

    private static void updateStudentFlow() {
        System.out.print("ID to update: ");
        int id = sc.nextInt();

        Student old = null;
        for (Student s : db.viewStudents()) {
            if (s.getId() == id) old = s;
        }
        if (old == null) { System.out.println("Not found"); return; }

        System.out.print("New name: ");
        String name = sc.next();
        System.out.print("New course: ");
        String course = sc.next();

        System.out.print("Change marks? (1 yes / 0 no): ");
        int opt = sc.nextInt();

        int[] marks = old.getMarks();
        if (opt == 1) {
            System.out.print("New number of subjects: ");
            int n = sc.nextInt();
            marks = new int[n];
            for (int i = 0; i < n; i++) {
                System.out.print("Mark " + (i + 1) + ": ");
                marks[i] = sc.nextInt();
            }
        }

        db.updateStudent(new Student(id, name, course, marks));
    }

    private static void deleteStudentFlow() {
        System.out.print("ID to delete: ");
        int id = sc.nextInt();
        db.deleteStudent(id);
    }

    private static void viewStudentsFlow() {
        for (Student s : db.viewStudents()) s.showInfo();
    }

    private static void addTeacherFlow() {
        System.out.print("Teacher ID: ");
        int id = sc.nextInt();
        System.out.print("Name: ");
        String name = sc.next();
        System.out.print("Department: ");
        String dept = sc.next();
        db.addTeacher(new Teacher(id, name, dept));
    }

    private static void deleteTeacherFlow() {
        System.out.print("Teacher ID to delete: ");
        int id = sc.nextInt();
        db.deleteTeacher(id);
    }

    private static void viewTeachersFlow() {
        for (Teacher t : db.viewTeachers()) t.showInfo();
    }
}
