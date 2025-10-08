package c3;

import w2.m1;

/* loaded from: classes12.dex */
public abstract class f0 {
    public static final w2.d a(e0 e0Var) {
        kotlin.jvm.internal.o.g(e0Var, "<this>");
        w2.d dVar = e0Var.f19282a;
        dVar.getClass();
        long j16 = e0Var.f19283b;
        return dVar.subSequence(m1.f(j16), m1.e(j16));
    }

    public static final w2.d b(e0 e0Var, int i16) {
        kotlin.jvm.internal.o.g(e0Var, "<this>");
        long j16 = e0Var.f19283b;
        int iE = m1.e(j16);
        int iE2 = m1.e(j16) + i16;
        w2.d dVar = e0Var.f19282a;
        return dVar.subSequence(iE, Math.min(iE2, dVar.f388478d.length()));
    }

    public static final w2.d c(e0 e0Var, int i16) {
        kotlin.jvm.internal.o.g(e0Var, "<this>");
        long j16 = e0Var.f19283b;
        return e0Var.f19282a.subSequence(Math.max(0, m1.f(j16) - i16), m1.f(j16));
    }
}
