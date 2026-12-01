import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

class Person {
    private String name;
    private int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    String getName() { return name; }

    int getAge() { return age; }

    void Show() {
        System.out.println("Персона: " + name + ", вік: " + age);
    }
}

class Employee extends Person {
    private String position;
    private double salary;

    Employee(String name, int age, String position, double salary) {
        super(name, age);
        this.position = position;
        this.salary = salary;
    }

    @Override
    void Show() {
        System.out.println("Службовець: " + getName() + ", вік: " + getAge() + ", посада: " + position + ", зарплата: " + salary);
    }
}

class Worker extends Person {
    private String profession;
    private int rank;

    Worker(String name, int age, String profession, int rank) {
        super(name, age);
        this.profession = profession;
        this.rank = rank;
    }

    @Override
    void Show() {
        System.out.println("Робітник: " + getName() + ", вік: " + getAge() + ", професія: " + profession + ", розряд: " + rank);
    }
}

class Engineer extends Person {
    private String specialty;
    private int experience;

    Engineer(String name, int age, String specialty, int experience) {
        super(name, age);
        this.specialty = specialty;
        this.experience = experience;
    }

    @Override
    void Show() {
        System.out.println("Інженер: " + getName() + ", вік: " + getAge() + ", спеціальність: " + specialty + ", стаж: " + experience + " р.");
    }
}

abstract class Pair {
    abstract Pair add(Pair p);
    abstract Pair subtract(Pair p);
    abstract Pair multiply(Pair p);
}

class Complex extends Pair {
    private double re, im;

    Complex(double re, double im) {
        this.re = re;
        this.im = im;
    }

    Pair add(Pair p) {
        Complex c = (Complex) p;
        return new Complex(re + c.re, im + c.im);
    }

    Pair subtract(Pair p) {
        Complex c = (Complex) p;
        return new Complex(re - c.re, im - c.im);
    }

    Pair multiply(Pair p) {
        Complex c = (Complex) p;
        return new Complex(re * c.re - im * c.im, re * c.im + im * c.re);
    }

    @Override
    public String toString() {
        return im < 0 ? re + " - " + (-im) + "i" : re + " + " + im + "i";
    }

    @Override
    public boolean equals(Object obj) {
        return obj instanceof Complex c && re == c.re && im == c.im;
    }
}

class Rational extends Pair {
    private int num, den;

    Rational(int num, int den) {
        if (den == 0) throw new IllegalArgumentException("Знаменник не може дорівнювати 0");
        if (den < 0) { num = -num; den = -den; }
        int g = gcd(Math.abs(num), den);
        this.num = num / g;
        this.den = den / g;
    }

    static int gcd(int a, int b) {
        return b == 0 ? (a == 0 ? 1 : a) : gcd(b, a % b);
    }

    Pair add(Pair p) {
        Rational r = (Rational) p;
        return new Rational(num * r.den + r.num * den, den * r.den);
    }

    Pair subtract(Pair p) {
        Rational r = (Rational) p;
        return new Rational(num * r.den - r.num * den, den * r.den);
    }

    Pair multiply(Pair p) {
        Rational r = (Rational) p;
        return new Rational(num * r.num, den * r.den);
    }

    @Override
    public String toString() {
        return num + "/" + den;
    }

    @Override
    public boolean equals(Object obj) {
        return obj instanceof Rational r && num == r.num && den == r.den;
    }
}

interface PairI {
    PairI add(PairI p);
    PairI subtract(PairI p);
    PairI multiply(PairI p);
}

class ComplexI implements PairI {
    private double re, im;

    ComplexI(double re, double im) {
        this.re = re;
        this.im = im;
    }

    public PairI add(PairI p) {
        ComplexI c = (ComplexI) p;
        return new ComplexI(re + c.re, im + c.im);
    }

    public PairI subtract(PairI p) {
        ComplexI c = (ComplexI) p;
        return new ComplexI(re - c.re, im - c.im);
    }

    public PairI multiply(PairI p) {
        ComplexI c = (ComplexI) p;
        return new ComplexI(re * c.re - im * c.im, re * c.im + im * c.re);
    }

    @Override
    public String toString() {
        return im < 0 ? re + " - " + (-im) + "i" : re + " + " + im + "i";
    }

    @Override
    public boolean equals(Object obj) {
        return obj instanceof ComplexI c && re == c.re && im == c.im;
    }
}

class RationalI implements PairI {
    private int num, den;

    RationalI(int num, int den) {
        if (den == 0) throw new IllegalArgumentException("Знаменник не може дорівнювати 0");
        if (den < 0) { num = -num; den = -den; }
        int g = Rational.gcd(Math.abs(num), den);
        this.num = num / g;
        this.den = den / g;
    }

    public PairI add(PairI p) {
        RationalI r = (RationalI) p;
        return new RationalI(num * r.den + r.num * den, den * r.den);
    }

    public PairI subtract(PairI p) {
        RationalI r = (RationalI) p;
        return new RationalI(num * r.den - r.num * den, den * r.den);
    }

    public PairI multiply(PairI p) {
        RationalI r = (RationalI) p;
        return new RationalI(num * r.num, den * r.den);
    }

    @Override
    public String toString() {
        return num + "/" + den;
    }

    @Override
    public boolean equals(Object obj) {
        return obj instanceof RationalI r && num == r.num && den == r.den;
    }
}

public class Main {
    static Scanner in = new Scanner(System.in, StandardCharsets.UTF_8);

    static String read(String text) {
        System.out.print(text);
        return in.nextLine().trim();
    }

    public static void main(String[] args) {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        while (true) {
            System.out.println("\n1 - Завдання 1 (персона, службовець, робітник, інженер)");
            System.out.println("2 - Завдання 2 (абстрактний клас Pair)");
            System.out.println("3 - Завдання 3 (інтерфейс Pair)");
            System.out.println("0 - Вихід");
            String choice = read("Оберіть завдання: ");
            if (choice.equals("1")) task1();
            else if (choice.equals("2")) task2();
            else if (choice.equals("3")) task3();
            else if (choice.equals("0")) return;
        }
    }

    static void task1() {
        int n = Integer.parseInt(read("Введіть кількість об'єктів: "));
        Person[] arr = new Person[n];
        for (int i = 0; i < n; i++) {
            System.out.println("\nОб'єкт " + (i + 1));
            int type = Integer.parseInt(read("1 - Персона, 2 - Службовець, 3 - Робітник, 4 - Інженер: "));
            String name = read("Ім'я: ");
            int age = Integer.parseInt(read("Вік: "));
            if (type == 2) arr[i] = new Employee(name, age, read("Посада: "), Double.parseDouble(read("Зарплата: ")));
            else if (type == 3) arr[i] = new Worker(name, age, read("Професія: "), Integer.parseInt(read("Розряд: ")));
            else if (type == 4) arr[i] = new Engineer(name, age, read("Спеціальність: "), Integer.parseInt(read("Стаж: ")));
            else arr[i] = new Person(name, age);
        }
        System.out.println("\nВведений масив:");
        for (Person p : arr) p.Show();
    }

    static void task2() {
        Pair[] a = { new Complex(2, 3), new Rational(1, 2) };
        Pair[] b = { new Complex(1, -4), new Rational(3, 4) };
        for (int i = 0; i < a.length; i++) {
            System.out.println("\nА = " + a[i] + ", В = " + b[i]);
            System.out.println("А + В = " + a[i].add(b[i]));
            System.out.println("А - В = " + a[i].subtract(b[i]));
            System.out.println("А * В = " + a[i].multiply(b[i]));
        }
        boolean[] comparisons = {
                new Complex(1, 2).equals(new Complex(1, 2)),
                new Complex(1, 2).equals(new Complex(2, 1)),
                new Rational(1, 2).equals(new Rational(2, 4)),
                new Rational(1, 2).equals(new Rational(1, 3))
        };
        System.out.println("\nРівність об'єктів: " + uk(comparisons[0]) + " " + uk(comparisons[1])
                + " " + uk(comparisons[2]) + " " + uk(comparisons[3]));
    }

    static void task3() {
        PairI[] a = { new ComplexI(2, 3), new RationalI(1, 2) };
        PairI[] b = { new ComplexI(1, -4), new RationalI(3, 4) };
        for (int i = 0; i < a.length; i++) {
            System.out.println("\nА = " + a[i] + ", В = " + b[i]);
            System.out.println("А + В = " + a[i].add(b[i]));
            System.out.println("А - В = " + a[i].subtract(b[i]));
            System.out.println("А * В = " + a[i].multiply(b[i]));
        }
        boolean[] comparisons = {
                new ComplexI(1, 2).equals(new ComplexI(1, 2)),
                new ComplexI(1, 2).equals(new ComplexI(2, 1)),
                new RationalI(1, 2).equals(new RationalI(2, 4)),
                new RationalI(1, 2).equals(new RationalI(1, 3))
        };
        System.out.println("\nРівність об'єктів: " + uk(comparisons[0]) + " " + uk(comparisons[1])
                + " " + uk(comparisons[2]) + " " + uk(comparisons[3]));
    }

    static String uk(boolean value) {
        return value ? "так" : "ні";
    }
}
