package lj5;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;

/* loaded from: classes14.dex */
public final class a1 {

    /* renamed from: a, reason: collision with root package name */
    public static final a1 f298408a = new a1();

    public final String[] a(String... signatures) {
        kotlin.jvm.internal.o.g(signatures, "signatures");
        ArrayList arrayList = new ArrayList(signatures.length);
        for (String str : signatures) {
            arrayList.add("<init>(" + str + ")V");
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public final Set b(String internalName, String... signatures) {
        kotlin.jvm.internal.o.g(internalName, "internalName");
        kotlin.jvm.internal.o.g(signatures, "signatures");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (String str : signatures) {
            linkedHashSet.add(internalName + '.' + str);
        }
        return linkedHashSet;
    }

    public final Set c(String name, String... signatures) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(signatures, "signatures");
        return b(f(name), (String[]) Arrays.copyOf(signatures, signatures.length));
    }

    public final Set d(String name, String... signatures) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(signatures, "signatures");
        return b(g(name), (String[]) Arrays.copyOf(signatures, signatures.length));
    }

    public final String e(String name) {
        kotlin.jvm.internal.o.g(name, "name");
        return "java/util/function/".concat(name);
    }

    public final String f(String name) {
        kotlin.jvm.internal.o.g(name, "name");
        return "java/lang/".concat(name);
    }

    public final String g(String name) {
        kotlin.jvm.internal.o.g(name, "name");
        return "java/util/".concat(name);
    }
}
