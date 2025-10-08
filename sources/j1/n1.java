package j1;

/* loaded from: classes12.dex */
public abstract class n1 {
    public static final void a(h3[] values, di5.p content, o oVar, int i16) {
        l1.f fVarF0;
        boolean z16;
        kotlin.jvm.internal.o.g(values, "values");
        kotlin.jvm.internal.o.g(content, "content");
        Object obj = e1.f275590a;
        y0 y0Var = (y0) oVar;
        y0Var.V(-1390796515);
        l1.f fVarK = y0Var.k(null);
        y0Var.R(201, e1.f275591b);
        y0Var.R(203, e1.f275593d);
        u0 u0Var = new u0(values, fVarK);
        kotlin.jvm.internal.m0.e(u0Var, 2);
        l1.f fVar = (l1.f) u0Var.invoke(y0Var, 1);
        y0Var.o(false);
        if (y0Var.L) {
            fVarF0 = y0Var.f0(fVarK, fVar);
            y0Var.H = true;
            z16 = false;
        } else {
            i4 i4Var = y0Var.E;
            Object objG = i4Var.g(i4Var.f275648f, 0);
            if (objG == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<androidx.compose.runtime.CompositionLocal<kotlin.Any?>, androidx.compose.runtime.State<kotlin.Any?>>{ androidx.compose.runtime.ComposerKt.CompositionLocalMap }");
            }
            l1.f fVar2 = (l1.f) objG;
            i4 i4Var2 = y0Var.E;
            Object objG2 = i4Var2.g(i4Var2.f275648f, 1);
            if (objG2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<androidx.compose.runtime.CompositionLocal<kotlin.Any?>, androidx.compose.runtime.State<kotlin.Any?>>{ androidx.compose.runtime.ComposerKt.CompositionLocalMap }");
            }
            l1.f fVar3 = (l1.f) objG2;
            if (y0Var.v() && kotlin.jvm.internal.o.b(fVar3, fVar)) {
                y0Var.f275869m += y0Var.E.n();
                z16 = false;
                fVarF0 = fVar2;
            } else {
                fVarF0 = y0Var.f0(fVarK, fVar);
                z16 = !kotlin.jvm.internal.o.b(fVarF0, fVar2);
            }
        }
        if (z16 && !y0Var.L) {
            y0Var.f275878v.put(Integer.valueOf(y0Var.E.f275648f), fVarF0);
        }
        boolean z17 = y0Var.f275879w;
        g2 g2Var = y0Var.f275880x;
        g2Var.b(z17 ? 1 : 0);
        y0Var.f275879w = z16;
        y0Var.I = fVarF0;
        y0Var.P(202, e1.f275592c, false, fVarF0);
        content.invoke(y0Var, Integer.valueOf((i16 >> 3) & 14));
        y0Var.o(false);
        y0Var.o(false);
        y0Var.f275879w = g2Var.a() != 0;
        y0Var.I = null;
        e4 e4VarQ = y0Var.q();
        if (e4VarQ == null) {
            return;
        }
        ((k3) e4VarQ).f275697d = new m1(values, content, i16);
    }

    public static g3 b(q4 policy, di5.a defaultFactory, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            policy = g5.f275617a;
        }
        kotlin.jvm.internal.o.g(policy, "policy");
        kotlin.jvm.internal.o.g(defaultFactory, "defaultFactory");
        return new b2(policy, defaultFactory);
    }

    public static final g3 c(di5.a defaultFactory) {
        kotlin.jvm.internal.o.g(defaultFactory, "defaultFactory");
        return new e5(defaultFactory);
    }
}
