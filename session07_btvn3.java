package session07_btvn3;

import java.util.Scanner;

public class session07_btvn3 {
    public static void main(String[] args) {
        // Tao may nhap
        Scanner sc = new Scanner(System.in);

        // Khoi tao doi tuong Person 1
        Person person1 = new Person();
        System.out.println("Nhap ten nguoi thu nhat: ");
        person1.setName(sc.nextLine());
        System.out.println("Nhap tuoi nguoi thu nhat: ");
        person1.setAge(Integer.parseInt(sc.nextLine()));

        // Khoi toa doi tuong person 2
        Person person2 = new Person();
        System.out.println("Nhap ten nguoi thu hai: ");
        person2.setName(sc.nextLine());
        System.out.println("Nhap tuoi nguoi thu hai: ");
        person2.setAge(Integer.parseInt(sc.nextLine()));

        // So sanh tuoi
        if (person1.getAge() > person2.getAge()){
            System.out.println(person1.getName()+ " lon tuoi hon "+ person2.getName());
        }else if (person1.getAge() < person2.getAge()) {
            System.out.println(person1.getName()+ " nho tuoi hon "+ person2.getName());
        }else {
            System.out.println("Ca 2 bang tuoi");
        }

        // Dong may nhap
        sc.close();

    }
}
