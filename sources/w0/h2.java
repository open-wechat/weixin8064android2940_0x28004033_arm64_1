package w0;

import android.view.View;
import j1.d5;
import j1.r4;

/* loaded from: classes12.dex */
public final class h2 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f387913d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f387914e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f387915f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f387916g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ s2 f387917h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ j2 f387918i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(di5.l lVar, di5.l lVar2, float f16, di5.l lVar3, s2 s2Var, j2 j2Var) {
        super(3);
        this.f387913d = lVar;
        this.f387914e = lVar2;
        this.f387915f = f16;
        this.f387916g = lVar3;
        this.f387917h = s2Var;
        this.f387918i = j2Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        v1.t composed = (v1.t) obj;
        ((Number) obj3).intValue();
        kotlin.jvm.internal.o.g(composed, "$this$composed");
        j1.y0 y0Var = (j1.y0) ((j1.o) obj2);
        y0Var.U(-454877003);
        View view = (View) y0Var.i(androidx.compose.ui.platform.a1.f6191f);
        i3.f fVar = (i3.f) y0Var.i(androidx.compose.ui.platform.m2.f6320e);
        y0Var.U(-492369756);
        Object objY = y0Var.y();
        Object obj4 = j1.n.f275719a;
        if (objY == obj4) {
            objY = r4.c(new z1.e(z1.e.f441009d), null, 2, null);
            y0Var.g0(objY);
        }
        y0Var.o(false);
        j1.u2 u2Var = (j1.u2) objY;
        d5 d5VarE = r4.e(this.f387913d, y0Var, 0);
        d5 d5VarE2 = r4.e(this.f387914e, y0Var, 0);
        float f16 = this.f387915f;
        d5 d5VarE3 = r4.e(Float.valueOf(f16), y0Var, 0);
        d5 d5VarE4 = r4.e(this.f387916g, y0Var, 0);
        y0Var.U(-492369756);
        Object objY2 = y0Var.y();
        if (objY2 == obj4) {
            objY2 = r4.a(new g2(fVar, d5VarE, u2Var));
            y0Var.g0(objY2);
        }
        y0Var.o(false);
        d5 d5Var = (d5) objY2;
        y0Var.U(-492369756);
        Object objY3 = y0Var.y();
        if (objY3 == obj4) {
            objY3 = r4.a(new f2(d5Var));
            y0Var.g0(objY3);
        }
        y0Var.o(false);
        d5 d5Var2 = (d5) objY3;
        y0Var.U(-492369756);
        Object objY4 = y0Var.y();
        if (objY4 == obj4) {
            objY4 = kotlinx.coroutines.flow.q2.b(1, 0, zk5.u.DROP_OLDEST, 2, null);
            y0Var.g0(objY4);
        }
        y0Var.o(false);
        kotlinx.coroutines.flow.h2 h2Var = (kotlinx.coroutines.flow.h2) objY4;
        if (this.f387917h.a()) {
            f16 = 0.0f;
        }
        Float fValueOf = Float.valueOf(f16);
        j2 j2Var = j2.f387943d;
        j2 j2Var2 = this.f387918i;
        j1.c2.f(new Object[]{view, fVar, fValueOf, j2Var2, Boolean.valueOf(kotlin.jvm.internal.o.b(j2Var2, j2Var))}, new a2(this.f387917h, this.f387918i, view, fVar, this.f387915f, h2Var, d5VarE4, d5Var2, d5Var, d5VarE2, u2Var, d5VarE3, null), y0Var, 8);
        v1.t tVarB = u2.s.b(x1.j.a(o2.f1.a(composed, new b2(u2Var)), new c2(h2Var)), false, new e2(d5Var));
        y0Var.o(false);
        return tVarB;
    }
}
