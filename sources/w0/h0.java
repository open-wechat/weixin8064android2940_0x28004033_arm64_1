package w0;

import j1.d5;
import j1.r4;

/* loaded from: classes12.dex */
public final class h0 implements r1 {

    /* renamed from: a, reason: collision with root package name */
    public static final h0 f387910a = new h0();

    @Override // w0.r1
    public s1 a(y0.n interactionSource, j1.o oVar, int i16) {
        kotlin.jvm.internal.o.g(interactionSource, "interactionSource");
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.U(1683566979);
        int i17 = i16 & 14;
        y0Var.U(-1692965168);
        y0Var.U(-492369756);
        Object objY = y0Var.y();
        int i18 = j1.o.f275753a;
        Object obj = j1.n.f275719a;
        if (objY == obj) {
            objY = r4.c(Boolean.FALSE, null, 2, null);
            y0Var.g0(objY);
        }
        y0Var.o(false);
        j1.u2 u2Var = (j1.u2) objY;
        int i19 = i17 & 14;
        j1.c2.c(interactionSource, new y0.u(interactionSource, u2Var, null), y0Var, i19);
        y0Var.o(false);
        y0Var.U(1206586544);
        y0Var.U(-492369756);
        Object objY2 = y0Var.y();
        if (objY2 == obj) {
            objY2 = r4.c(Boolean.FALSE, null, 2, null);
            y0Var.g0(objY2);
        }
        y0Var.o(false);
        j1.u2 u2Var2 = (j1.u2) objY2;
        j1.c2.c(interactionSource, new y0.l(interactionSource, u2Var2, null), y0Var, i19);
        y0Var.o(false);
        d5 d5VarA = y0.h.a(interactionSource, y0Var, i17);
        y0Var.U(1157296644);
        boolean zE = y0Var.e(interactionSource);
        Object objY3 = y0Var.y();
        if (zE || objY3 == obj) {
            objY3 = new g0(u2Var, u2Var2, d5VarA);
            y0Var.g0(objY3);
        }
        y0Var.o(false);
        g0 g0Var = (g0) objY3;
        y0Var.o(false);
        return g0Var;
    }
}
