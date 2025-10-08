package lj5;

/* loaded from: classes14.dex */
public abstract class e1 {
    public static final Object a(g0 g0Var, Object possiblyPrimitiveType, boolean z16) {
        bk5.e eVar;
        kotlin.jvm.internal.o.g(g0Var, "<this>");
        kotlin.jvm.internal.o.g(possiblyPrimitiveType, "possiblyPrimitiveType");
        if (!z16) {
            return possiblyPrimitiveType;
        }
        h0 h0Var = (h0) g0Var;
        f0 f0Var = (f0) possiblyPrimitiveType;
        if (!(f0Var instanceof e0) || (eVar = ((e0) f0Var).f298433i) == null) {
            return f0Var;
        }
        String strE = bk5.d.c(eVar.j()).e();
        kotlin.jvm.internal.o.f(strE, "getInternalName(...)");
        return h0Var.b(strE);
    }
}
