//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
// Задача 1
        var dog = 8.0;
        var cat = 3.6;
        var paper = 763789;
        System.out.println(dog);
        System.out.println(cat);
        System.out.println(paper);
//Задача 2
        dog = dog + 4;
        cat = cat + 4;
        paper = paper + 4;
        System.out.println(dog);
        System.out.println(cat);
        System.out.println(paper);
//Задача 3
        dog = dog - 3.5;
        cat = cat - 1.6;
        paper = paper - 7639;
        System.out.println(dog);
        System.out.println(cat);
        System.out.println(paper);
//Задача 4
        var friend = 19;
        System.out.println(friend);
        friend = friend + 2;
        System.out.println(friend);
        friend = friend / 7;
        System.out.println(friend);
//Задача 5
        var frog = 3.5;
        System.out.println(frog);
        frog = frog * 10;
        System.out.println(frog);
        frog = frog / 3.5;
        System.out.println(frog);
        frog = frog + 4;
        System.out.println(frog);

//Задача 6
        var boxer1Weight = 78.2;
        var boxer2Weight = 82.7;
        var boxersWeight = boxer1Weight + boxer2Weight;
        System.out.println("Общая масса боксеров " + boxersWeight + " кг");
        var boxersWeightDifference = boxer2Weight - boxer1Weight;
        System.out.println("Второй боксер тяжелее первого на  " + boxersWeightDifference + " кг");

//Задача 7
        var boxersWeightDiff = boxer2Weight % boxer1Weight;
        System.out.println("Второй боксер тяжелее первого на  " + boxersWeightDiff + " кг");

//Задача 8
        var workingTime = 640;
        var shiftTime = 8;
        var emploeesNumber = workingTime / shiftTime;
        System.out.println("Всего работников в компании " + emploeesNumber + " человек");
        emploeesNumber = emploeesNumber + 94;
        var workingTimeNew = emploeesNumber * shiftTime;
        System.out.println("Если в компании работает " + emploeesNumber + " человек, то всего " + workingTimeNew + " часов работы может быть поделено между сотрудниками");

    }
}