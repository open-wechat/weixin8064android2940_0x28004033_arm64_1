package p64;

import java.util.Comparator;

/* loaded from: classes10.dex */
public final class b0 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        e64.o1 o1Var = (e64.o1) obj;
        kotlin.jvm.internal.o.d(o1Var);
        e64.g0 g0VarE = g0.e(o1Var, true);
        Integer numValueOf = Integer.valueOf(g0VarE != null ? g0VarE.f219096n : 0);
        e64.o1 o1Var2 = (e64.o1) obj2;
        kotlin.jvm.internal.o.d(o1Var2);
        e64.g0 g0VarE2 = g0.e(o1Var2, true);
        return rh5.a.b(numValueOf, Integer.valueOf(g0VarE2 != null ? g0VarE2.f219096n : 0));
    }
}
