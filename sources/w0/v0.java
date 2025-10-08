package w0;

import j1.r4;

/* loaded from: classes12.dex */
public final class v0 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0.o f388072d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f388073e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(y0.o oVar, boolean z16) {
        super(3);
        this.f388072d = oVar;
        this.f388073e = z16;
    }

    public static final boolean a(j1.u2 u2Var) {
        return ((Boolean) u2Var.getValue()).booleanValue();
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        v1.t tVar;
        v1.t composed = (v1.t) obj;
        ((Number) obj3).intValue();
        kotlin.jvm.internal.o.g(composed, "$this$composed");
        j1.y0 y0Var = (j1.y0) ((j1.o) obj2);
        y0Var.U(1871352361);
        y0Var.U(773894976);
        y0Var.U(-492369756);
        Object objY = y0Var.y();
        Object obj4 = j1.n.f275719a;
        if (objY == obj4) {
            j1.o1 o1Var = new j1.o1(j1.c2.h(th5.m.f364638d, y0Var));
            y0Var.g0(o1Var);
            objY = o1Var;
        }
        y0Var.o(false);
        kotlinx.coroutines.x0 x0Var = ((j1.o1) objY).f275755d;
        y0Var.o(false);
        y0Var.U(-492369756);
        Object objY2 = y0Var.y();
        if (objY2 == obj4) {
            objY2 = r4.c(null, null, 2, null);
            y0Var.g0(objY2);
        }
        y0Var.o(false);
        j1.u2 u2Var = (j1.u2) objY2;
        y0Var.U(-492369756);
        Object objY3 = y0Var.y();
        if (objY3 == obj4) {
            objY3 = r4.c(null, null, 2, null);
            y0Var.g0(objY3);
        }
        y0Var.o(false);
        j1.u2 u2Var2 = (j1.u2) objY3;
        y0Var.U(-492369756);
        Object objY4 = y0Var.y();
        if (objY4 == obj4) {
            objY4 = r4.c(Boolean.FALSE, null, 2, null);
            y0Var.g0(objY4);
        }
        y0Var.o(false);
        j1.u2 u2Var3 = (j1.u2) objY4;
        y0Var.U(-492369756);
        Object objY5 = y0Var.y();
        if (objY5 == obj4) {
            objY5 = new y1.d0();
            y0Var.g0(objY5);
        }
        y0Var.o(false);
        y1.d0 d0Var = (y1.d0) objY5;
        y0Var.U(-492369756);
        Object objY6 = y0Var.y();
        if (objY6 == obj4) {
            objY6 = new c1.h();
            y0Var.g0(objY6);
        }
        y0Var.o(false);
        c1.f bringIntoViewRequester = (c1.f) objY6;
        y0.o oVar = this.f388072d;
        j1.c2.a(oVar, new k0(u2Var, oVar), y0Var, 0);
        boolean z16 = this.f388073e;
        j1.c2.a(Boolean.valueOf(z16), new n0(z16, x0Var, u2Var, oVar), y0Var, 0);
        v1.t tVarA = v1.p.f377778d;
        if (z16) {
            if (a(u2Var3)) {
                y0Var.U(-492369756);
                Object objY7 = y0Var.y();
                if (objY7 == obj4) {
                    objY7 = new c1();
                    y0Var.g0(objY7);
                }
                y0Var.o(false);
                tVar = (v1.t) objY7;
            } else {
                tVar = tVarA;
            }
            v1.t tVarB = u2.s.b(tVarA, false, new p0(u2Var3, d0Var));
            q0 q0Var = new q0(u2Var2);
            androidx.compose.ui.platform.e3 e3Var = androidx.compose.ui.platform.e3.f6234d;
            v1.t tVarA2 = androidx.compose.ui.platform.f3.a(tVarB, e3Var, new q2(q0Var));
            kotlin.jvm.internal.o.g(tVarA2, "<this>");
            kotlin.jvm.internal.o.g(bringIntoViewRequester, "bringIntoViewRequester");
            v1.t tVarA3 = y1.c.a(y1.g0.a(v1.m.a(tVarA2, e3Var, new c1.k(bringIntoViewRequester)), d0Var).p(tVar), new u0(x0Var, u2Var3, bringIntoViewRequester, u2Var2, u2Var, this.f388072d));
            p2.f fVar = y1.w.f428689a;
            kotlin.jvm.internal.o.g(tVarA3, "<this>");
            tVarA = v1.m.a(tVarA3, e3Var, y1.v.f428688d);
        }
        y0Var.o(false);
        return tVarA;
    }
}
