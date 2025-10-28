fun main() {
//    🧩 1️⃣ Проверка допустимого времени
//
//    Попросить пользователя ввести два значения:
//    — час (0–23)
//    — минуты (0–59)
//
//    Если время находится в пределах рабочего дня (с 9:00 до 18:00 включительно) — вывести
//
//    “Рабочее время”
//
//    иначе
//
//    “Не рабочее время”.
    print("час(0-23): ")
    val hour = readlnOrNull()?.toIntOrNull() ?: return
    print("минуты (0–59): ")
    val min = readlnOrNull()?.toIntOrNull() ?: return

    when {
        hour in 9 until 19 && min == 0 -> println("Рабочее время")
        hour in 9 .. 17 && min in 0..59 -> println("Рабочее время")
        else -> println("Не рабочее время")
    }

//    🧩 2️⃣ Игра “допуск к миссии”
//
//    Пользователь вводит три параметра:
//    •  возраст,
//    •  уровень энергии (0–100),
//    •  наличие допуска (true/false).
//
//    Миссию можно начать, если:
//    •  возраст больше или равен 18,
//    •  энергия не меньше 50,
//    •  и есть допуск.
//
//    Вывести:
//
//    “Миссия разрешена”
//    или
//    “Условия не выполнены”.

    val age = readlnOrNull()?.toByteOrNull() ?: return
    val energy = readlnOrNull()?.toByteOrNull() ?: return
    val access = readlnOrNull()?.toBoolean() ?: return
    val accessLevel: String = when {
        age >= 18 && energy >= 50 && access -> "Миссия разрешена"
        else -> "Условия не выполнены"
    }
    println(accessLevel)

//    🧩 3️⃣ Проверка пароля
//
//    Пользователь вводит строку — пароль.
//    Пароль считается надежным, если:
//    •  длина не меньше 8 символов,
//    •  содержит хотя бы одну цифру,
//    •  и не содержит пробелов.
//
//    Вывести:
//
//    “Пароль надёжный”
//    или
//    “Пароль не подходит”.
//
//    💡 Придётся комбинировать &&, !, contains, length, и проверку на цифры (any { it.isDigit() }).

    print("Введите пароль: ")
    val password = readlnOrNull() ?: return
    val hasDigit = password.any{it.isDigit()}
    val hasWhiteSpace = password.any{it.isWhitespace()}

    val matchPassword: String = when {
        password.length >= 8 && hasDigit && !hasWhiteSpace -> "Пароль надёжный"
        else -> "Пароль не подходит"
    }
    println(matchPassword)

//    🧩 4️⃣ Температура и осадки
//
//    Пользователь вводит температуру и информацию, идёт ли дождь (true/false).
//
//    Вывести:
//    •  “Можно гулять”, если температура выше 15 и дождя нет.
//    •  “Возьми зонт”, если температура выше 15 и дождь идёт.
//    •  “Лучше остаться дома”, если температура 15 и ниже.
//
//    🧠 Тут нужно объединить &&, ||, и ! в одном блоке.
    print("Введите температуру: ")
    val temp = readlnOrNull()?.toByteOrNull() ?: return
    print("Идёт ли дождь: ")
    val goRain = readlnOrNull()?.toBoolean() ?: return

    val canGo: String =
        when {
            temp > 15 && !goRain -> "Можно гулять"
            temp > 15 && goRain -> "Возьми зонт"
            temp <= 15 -> "Лучше остаться дома"
            else -> return
        }
    println(canGo)

//    🧩 5️⃣ Проверка корректности данных
//
//    Пользователь вводит:
//    •  возраст,
//    •  вес,
//    •  рост.
//
//    Данные считаются валидными, если:
//    •  возраст больше 0 и меньше 120,
//    •  вес больше 20 и меньше 250,
//    •  рост больше 100 и меньше 250.
//
//    Если все условия выполняются → “Данные корректны”.
//    Если хотя бы одно неверно → “Ошибка во вводе данных”.
//
//    💭 Задача на аккуратную комбинацию && и ||, без лишних скобок.

    val age1 = readlnOrNull()?.toByteOrNull() ?: return
    val weight = readlnOrNull()?.toByteOrNull() ?: return
    val height = readlnOrNull()?.toByteOrNull() ?: return

    val validData: String = when {
        age1 in 1..119 && weight in 21..249 && height in 101..249 -> "Данные корректны"
        else -> "Ошибка во вводе данных"
    }
    println(validData)
}
