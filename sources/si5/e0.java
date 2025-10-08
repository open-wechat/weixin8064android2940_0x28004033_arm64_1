package si5;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import lj5.a1;
import ph5.h0;
import ph5.q1;

/* loaded from: classes14.dex */
public final class e0 {

    /* renamed from: a, reason: collision with root package name */
    public static final e0 f356693a = new e0();

    /* renamed from: b, reason: collision with root package name */
    public static final Set f356694b;

    /* renamed from: c, reason: collision with root package name */
    public static final Set f356695c;

    /* renamed from: d, reason: collision with root package name */
    public static final Set f356696d;

    /* renamed from: e, reason: collision with root package name */
    public static final Set f356697e;

    /* renamed from: f, reason: collision with root package name */
    public static final Set f356698f;

    /* renamed from: g, reason: collision with root package name */
    public static final Set f356699g;

    /* renamed from: h, reason: collision with root package name */
    public static final Set f356700h;

    static {
        a1 a1Var = a1.f298408a;
        f356694b = q1.h(a1Var.d("Collection", "toArray()[Ljava/lang/Object;", "toArray([Ljava/lang/Object;)[Ljava/lang/Object;"), "java/lang/annotation/Annotation.annotationType()Ljava/lang/Class;");
        List<bk5.e> listI = ph5.c0.i(bk5.e.BOOLEAN, bk5.e.CHAR);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (bk5.e eVar : listI) {
            String strH = eVar.j().f().h();
            kotlin.jvm.internal.o.f(strH, "asString(...)");
            StringBuilder sb6 = new StringBuilder();
            String str = eVar.f16883e;
            if (str == null) {
                bk5.e.a(11);
                throw null;
            }
            sb6.append(str);
            sb6.append("Value()");
            sb6.append(eVar.h());
            h0.u(linkedHashSet, a1Var.c(strH, sb6.toString()));
        }
        f356695c = q1.g(q1.g(q1.g(q1.g(q1.g(q1.g(linkedHashSet, a1Var.d("List", "sort(Ljava/util/Comparator;)V", "reversed()Ljava/util/List;")), a1Var.c("String", "codePointAt(I)I", "codePointBefore(I)I", "codePointCount(II)I", "compareToIgnoreCase(Ljava/lang/String;)I", "concat(Ljava/lang/String;)Ljava/lang/String;", "contains(Ljava/lang/CharSequence;)Z", "contentEquals(Ljava/lang/CharSequence;)Z", "contentEquals(Ljava/lang/StringBuffer;)Z", "endsWith(Ljava/lang/String;)Z", "equalsIgnoreCase(Ljava/lang/String;)Z", "getBytes()[B", "getBytes(II[BI)V", "getBytes(Ljava/lang/String;)[B", "getBytes(Ljava/nio/charset/Charset;)[B", "getChars(II[CI)V", "indexOf(I)I", "indexOf(II)I", "indexOf(Ljava/lang/String;)I", "indexOf(Ljava/lang/String;I)I", "intern()Ljava/lang/String;", "isEmpty()Z", "lastIndexOf(I)I", "lastIndexOf(II)I", "lastIndexOf(Ljava/lang/String;)I", "lastIndexOf(Ljava/lang/String;I)I", "matches(Ljava/lang/String;)Z", "offsetByCodePoints(II)I", "regionMatches(ILjava/lang/String;II)Z", "regionMatches(ZILjava/lang/String;II)Z", "replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "replace(CC)Ljava/lang/String;", "replaceFirst(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;", "split(Ljava/lang/String;I)[Ljava/lang/String;", "split(Ljava/lang/String;)[Ljava/lang/String;", "startsWith(Ljava/lang/String;I)Z", "startsWith(Ljava/lang/String;)Z", "substring(II)Ljava/lang/String;", "substring(I)Ljava/lang/String;", "toCharArray()[C", "toLowerCase()Ljava/lang/String;", "toLowerCase(Ljava/util/Locale;)Ljava/lang/String;", "toUpperCase()Ljava/lang/String;", "toUpperCase(Ljava/util/Locale;)Ljava/lang/String;", "trim()Ljava/lang/String;", "isBlank()Z", "lines()Ljava/util/stream/Stream;", "repeat(I)Ljava/lang/String;")), a1Var.c("Double", "isInfinite()Z", "isNaN()Z")), a1Var.c("Float", "isInfinite()Z", "isNaN()Z")), a1Var.c("Enum", "getDeclaringClass()Ljava/lang/Class;", "finalize()V")), a1Var.c("CharSequence", "isEmpty()Z"));
        f356696d = a1Var.d("List", "getFirst()Ljava/lang/Object;", "getLast()Ljava/lang/Object;");
        f356697e = q1.g(q1.g(q1.g(q1.g(q1.g(q1.g(a1Var.c("CharSequence", "codePoints()Ljava/util/stream/IntStream;", "chars()Ljava/util/stream/IntStream;"), a1Var.d("Iterator", "forEachRemaining(Ljava/util/function/Consumer;)V")), a1Var.c("Iterable", "forEach(Ljava/util/function/Consumer;)V", "spliterator()Ljava/util/Spliterator;")), a1Var.c("Throwable", "setStackTrace([Ljava/lang/StackTraceElement;)V", "fillInStackTrace()Ljava/lang/Throwable;", "getLocalizedMessage()Ljava/lang/String;", "printStackTrace()V", "printStackTrace(Ljava/io/PrintStream;)V", "printStackTrace(Ljava/io/PrintWriter;)V", "getStackTrace()[Ljava/lang/StackTraceElement;", "initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;", "getSuppressed()[Ljava/lang/Throwable;", "addSuppressed(Ljava/lang/Throwable;)V")), a1Var.d("Collection", "spliterator()Ljava/util/Spliterator;", "parallelStream()Ljava/util/stream/Stream;", "stream()Ljava/util/stream/Stream;", "removeIf(Ljava/util/function/Predicate;)Z")), a1Var.d("List", "replaceAll(Ljava/util/function/UnaryOperator;)V", "addFirst(Ljava/lang/Object;)V", "addLast(Ljava/lang/Object;)V", "removeFirst()Ljava/lang/Object;", "removeLast()Ljava/lang/Object;")), a1Var.d("Map", "getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "forEach(Ljava/util/function/BiConsumer;)V", "replaceAll(Ljava/util/function/BiFunction;)V", "merge(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "computeIfPresent(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "replace(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z", "replace(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;", "compute(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;"));
        f356698f = q1.g(q1.g(a1Var.d("Collection", "removeIf(Ljava/util/function/Predicate;)Z"), a1Var.d("List", "replaceAll(Ljava/util/function/UnaryOperator;)V", "sort(Ljava/util/Comparator;)V")), a1Var.d("Map", "computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;", "computeIfPresent(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "compute(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "merge(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "remove(Ljava/lang/Object;Ljava/lang/Object;)Z", "replaceAll(Ljava/util/function/BiFunction;)V", "replace(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "replace(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z"));
        bk5.e eVar2 = bk5.e.BOOLEAN;
        bk5.e eVar3 = bk5.e.BYTE;
        List listI2 = ph5.c0.i(eVar2, eVar3, bk5.e.DOUBLE, bk5.e.FLOAT, eVar3, bk5.e.INT, bk5.e.LONG, bk5.e.SHORT);
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        Iterator it = listI2.iterator();
        while (it.hasNext()) {
            String strH2 = ((bk5.e) it.next()).j().f().h();
            kotlin.jvm.internal.o.f(strH2, "asString(...)");
            String[] strArrA = a1Var.a("Ljava/lang/String;");
            h0.u(linkedHashSet2, a1Var.c(strH2, (String[]) Arrays.copyOf(strArrA, strArrA.length)));
        }
        String[] strArrA2 = a1Var.a("D");
        Set setG = q1.g(linkedHashSet2, a1Var.c("Float", (String[]) Arrays.copyOf(strArrA2, strArrA2.length)));
        String[] strArrA3 = a1Var.a("[C", "[CII", "[III", "[BIILjava/lang/String;", "[BIILjava/nio/charset/Charset;", "[BLjava/lang/String;", "[BLjava/nio/charset/Charset;", "[BII", "[B", "Ljava/lang/StringBuffer;", "Ljava/lang/StringBuilder;");
        f356699g = q1.g(setG, a1Var.c("String", (String[]) Arrays.copyOf(strArrA3, strArrA3.length)));
        String[] strArrA4 = a1Var.a("Ljava/lang/String;Ljava/lang/Throwable;ZZ");
        f356700h = a1Var.c("Throwable", (String[]) Arrays.copyOf(strArrA4, strArrA4.length));
    }

    public final boolean a(sj5.e fqName) {
        kotlin.jvm.internal.o.g(fqName, "fqName");
        if (kotlin.jvm.internal.o.b(fqName, qi5.w.f337537h)) {
            return true;
        }
        return ((HashMap) qi5.w.f337533d0).get(fqName) != null;
    }
}
