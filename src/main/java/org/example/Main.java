package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        String[] months = {"январь","февраль","март","апрель","май","июнь","июль","август","сентябрь","октябрь","ноябрь","декабрь"};
        int[] dom = {31,28,31,30,31,30,31,31,30,31,30,31};
        int num = 0;
        System.out.println("Введите число от 1-12:");
        Scanner scanner = new Scanner(System.in);

        try {
            num = scanner.nextInt();
            System.out.println("Месяц:" + months[num-1] + " дней в месяце:" + dom[num-1]);
        } catch (Exception e) {
            System.out.println("Число: " + num + " недопустимое");
        }
        scanner.close();
    }
}
