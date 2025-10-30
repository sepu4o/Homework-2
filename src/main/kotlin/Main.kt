package ru.netology

fun main() {
    // Задача 1.

    var amount: Int = 10000
    val commission: Double = 0.75
    val minCommission: Int = 35

    var totalCommission = (amount * commission) / 100
    val result1 = if (totalCommission < minCommission) minCommission else totalCommission.toInt()
    println("Комисcия за перевод составляет  $result1 рублей")

    // Задача 3.

    var standardDiscount = 0
    var purchasePrice: Int = 9000
    val isRegularCustomer: Boolean = true // true - постоянный покупатель, false - обычный

    if (purchasePrice > 1001 && purchasePrice <= 10000) standardDiscount = 100
    if (purchasePrice > 10001) standardDiscount = (purchasePrice * 0.05).toInt()

    var totalPrice = purchasePrice - standardDiscount

    if (isRegularCustomer) totalPrice = purchasePrice - (purchasePrice * 0.01).toInt()

    println("Сумма покупки со скидкой составляет $totalPrice рублей")

    // Задача 2.

    val likes = 15376
    val lastDigit = likes % 10
    val lastTwoDigits = likes % 100

    val result = if (lastDigit == 1 && lastTwoDigits != 11) {
        println("Понравилось $likes человеку")
    } else {
        println("Понравилось $likes людям")
    }

}