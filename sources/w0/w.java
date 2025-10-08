package w0;

import android.view.View;
import j1.d5;
import j1.r4;

/* loaded from: classes12.dex */
public final class w extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f388075d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f388076e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y0.o f388077f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r1 f388078g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f388079h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ u2.h f388080i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(di5.a aVar, boolean z16, y0.o oVar, r1 r1Var, String str, u2.h hVar) {
        super(3);
        this.f388075d = aVar;
        this.f388076e = z16;
        this.f388077f = oVar;
        this.f388078g = r1Var;
        this.f388079h = str;
        this.f388080i = hVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        v1.t composed = (v1.t) obj;
        ((Number) obj3).intValue();
        kotlin.jvm.internal.o.g(composed, "$this$composed");
        j1.y0 y0Var = (j1.y0) ((j1.o) obj2);
        y0Var.U(92076020);
        di5.a onClick = this.f388075d;
        d5 d5VarE = r4.e(onClick, y0Var, 0);
        y0Var.U(-492369756);
        Object objY = y0Var.y();
        Object obj4 = j1.n.f275719a;
        if (objY == obj4) {
            objY = r4.c(null, null, 2, null);
            y0Var.g0(objY);
        }
        y0Var.o(false);
        j1.u2 u2Var = (j1.u2) objY;
        y0Var.U(1841981204);
        boolean z16 = this.f388076e;
        y0.o interactionSource = this.f388077f;
        if (z16) {
            d0.a(interactionSource, u2Var, y0Var, 48);
        }
        y0Var.o(false);
        int i16 = f0.f387878b;
        y0Var.U(-1990508712);
        e0 e0Var = new e0((View) y0Var.i(androidx.compose.ui.platform.a1.f6191f));
        y0Var.o(false);
        y0Var.U(-492369756);
        Object objY2 = y0Var.y();
        if (objY2 == obj4) {
            objY2 = r4.c(Boolean.TRUE, null, 2, null);
            y0Var.g0(objY2);
        }
        y0Var.o(false);
        j1.u2 u2Var2 = (j1.u2) objY2;
        v1.t gestureModifiers = l2.x0.b(v1.p.f377778d, interactionSource, Boolean.valueOf(z16), new v(this.f388076e, this.f388077f, u2Var, r4.e(new s(u2Var2, e0Var), y0Var, 0), d5VarE, null));
        y0Var.U(-492369756);
        Object objY3 = y0Var.y();
        if (objY3 == obj4) {
            objY3 = new r(u2Var2);
            y0Var.g0(objY3);
        }
        y0Var.o(false);
        v1.t other = (v1.t) objY3;
        kotlin.jvm.internal.o.g(other, "other");
        boolean z17 = this.f388076e;
        String str = this.f388079h;
        u2.h hVar = this.f388080i;
        kotlin.jvm.internal.o.g(gestureModifiers, "gestureModifiers");
        kotlin.jvm.internal.o.g(interactionSource, "interactionSource");
        kotlin.jvm.internal.o.g(onClick, "onClick");
        v1.t tVarB = u2.s.b(other, true, new z(hVar, str, null, null, z17, onClick));
        a0 a0Var = new a0(z17, onClick);
        p2.f fVar = j2.f.f276124a;
        kotlin.jvm.internal.o.g(tVarB, "<this>");
        androidx.compose.ui.platform.e3 e3Var = androidx.compose.ui.platform.e3.f6234d;
        v1.t tVarA = v1.a(androidx.compose.ui.platform.f3.a(tVarB, e3Var, new j2.d(a0Var, null)), interactionSource, this.f388078g);
        kotlin.jvm.internal.o.g(tVarA, "<this>");
        v1.t tVarA2 = v1.m.a(tVarA, e3Var, new l1(interactionSource, z17));
        androidx.compose.ui.platform.d3 d3Var = y0.f388092a;
        kotlin.jvm.internal.o.g(tVarA2, "<this>");
        v1.t tVarP = v1.m.a(tVarA2, e3Var, new x0(z17, interactionSource)).p(gestureModifiers);
        y0Var.o(false);
        return tVarP;
    }
}
