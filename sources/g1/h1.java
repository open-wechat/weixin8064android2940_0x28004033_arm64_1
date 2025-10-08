package g1;

import androidx.compose.ui.platform.m2;
import j1.r4;
import j1.u2;

/* loaded from: classes12.dex */
public final class h1 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f234844d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(y0 y0Var) {
        super(3);
        this.f234844d = y0Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        v1.t composed = (v1.t) obj;
        ((Number) obj3).intValue();
        kotlin.jvm.internal.o.g(composed, "$this$composed");
        j1.y0 y0Var = (j1.y0) ((j1.o) obj2);
        y0Var.U(1980580247);
        i3.f fVar = (i3.f) y0Var.i(m2.f6320e);
        y0Var.U(-492369756);
        Object objY = y0Var.y();
        int i16 = j1.o.f275753a;
        if (objY == j1.n.f275719a) {
            objY = r4.c(new i3.q(0L), null, 2, null);
            y0Var.g0(objY);
        }
        y0Var.o(false);
        u2 u2Var = (u2) objY;
        d1 d1Var = new d1(this.f234844d, u2Var);
        g1 g1Var = new g1(fVar, u2Var);
        v0.t tVar = h0.f234840a;
        v1.t tVarB = v1.m.b(composed, null, new c0(d1Var, g1Var), 1, null);
        y0Var.o(false);
        return tVarB;
    }
}
