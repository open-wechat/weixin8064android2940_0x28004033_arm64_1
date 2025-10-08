package ph5;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes10.dex */
public abstract class t0 {
    public static final Map a(s0 s0Var) {
        kotlin.jvm.internal.o.g(s0Var, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator itB = s0Var.b();
        while (itB.hasNext()) {
            Object objA = s0Var.a(itB.next());
            Object f0Var = linkedHashMap.get(objA);
            if (f0Var == null && !linkedHashMap.containsKey(objA)) {
                f0Var = new kotlin.jvm.internal.f0();
            }
            kotlin.jvm.internal.f0 f0Var2 = (kotlin.jvm.internal.f0) f0Var;
            f0Var2.f292775d++;
            linkedHashMap.put(objA, f0Var2);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            kotlin.jvm.internal.o.e(entry, "null cannot be cast to non-null type kotlin.collections.MutableMap.MutableEntry<K of kotlin.collections.GroupingKt__GroupingJVMKt.mapValuesInPlace$lambda$4, R of kotlin.collections.GroupingKt__GroupingJVMKt.mapValuesInPlace$lambda$4>");
            if ((entry instanceof ei5.a) && !(entry instanceof ei5.e)) {
                kotlin.jvm.internal.m0.j(entry, "kotlin.collections.MutableMap.MutableEntry");
                throw null;
            }
            entry.setValue(Integer.valueOf(((kotlin.jvm.internal.f0) entry.getValue()).f292775d));
        }
        return kotlin.jvm.internal.m0.c(linkedHashMap);
    }
}
