package d1;

import android.view.View;
import androidx.compose.ui.platform.a1;
import androidx.compose.ui.platform.d3;
import androidx.compose.ui.platform.e3;
import j1.d5;
import j1.n;
import j1.r4;
import j1.u2;
import j1.y0;
import kotlin.jvm.internal.q;
import l2.x0;
import u2.s;
import v1.m;
import v1.p;
import v1.t;
import w0.d0;
import w0.e0;
import w0.f0;
import w0.l1;
import w0.r1;
import w0.v1;
import y0.o;

/* loaded from: classes12.dex */
public final class i extends q implements di5.q {

    /* renamed from: d */
    public final /* synthetic */ di5.a f207414d;

    /* renamed from: e */
    public final /* synthetic */ boolean f207415e;

    /* renamed from: f */
    public final /* synthetic */ o f207416f;

    /* renamed from: g */
    public final /* synthetic */ r1 f207417g;

    /* renamed from: h */
    public final /* synthetic */ u2.h f207418h;

    /* renamed from: i */
    public final /* synthetic */ v2.a f207419i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(di5.a aVar, boolean z16, o oVar, r1 r1Var, u2.h hVar, v2.a aVar2) {
        super(3);
        this.f207414d = aVar;
        this.f207415e = z16;
        this.f207416f = oVar;
        this.f207417g = r1Var;
        this.f207418h = hVar;
        this.f207419i = aVar2;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        t composed = (t) obj;
        ((Number) obj3).intValue();
        kotlin.jvm.internal.o.g(composed, "$this$composed");
        y0 y0Var = (y0) ((j1.o) obj2);
        y0Var.U(2121285826);
        y0Var.U(-492369756);
        Object objY = y0Var.y();
        Object obj4 = n.f275719a;
        if (objY == obj4) {
            objY = r4.c(null, null, 2, null);
            y0Var.g0(objY);
        }
        y0Var.o(false);
        u2 u2Var = (u2) objY;
        p pVar = p.f377778d;
        u2.h hVar = this.f207418h;
        v2.a aVar = this.f207419i;
        boolean z16 = this.f207415e;
        di5.a aVar2 = this.f207414d;
        t tVarB = s.b(pVar, true, new h(hVar, aVar, z16, aVar2));
        d5 d5VarE = r4.e(aVar2, y0Var, 0);
        y0Var.U(-2134919160);
        o oVar = this.f207416f;
        if (z16) {
            d0.a(oVar, u2Var, y0Var, 48);
        }
        y0Var.o(false);
        int i16 = f0.f387878b;
        y0Var.U(-1990508712);
        e0 e0Var = new e0((View) y0Var.i(a1.f6191f));
        y0Var.o(false);
        y0Var.U(-492369756);
        Object objY2 = y0Var.y();
        if (objY2 == obj4) {
            objY2 = r4.c(Boolean.TRUE, null, 2, null);
            y0Var.g0(objY2);
        }
        y0Var.o(false);
        u2 u2Var2 = (u2) objY2;
        t tVarB2 = x0.b(pVar, oVar, Boolean.valueOf(z16), new f(this.f207415e, this.f207416f, u2Var, r4.e(new c(u2Var2, e0Var), y0Var, 0), d5VarE, null));
        y0Var.U(-492369756);
        Object objY3 = y0Var.y();
        if (objY3 == obj4) {
            objY3 = new b(u2Var2);
            y0Var.g0(objY3);
        }
        y0Var.o(false);
        t tVarA = v1.a(composed.p((t) objY3).p(tVarB), oVar, this.f207417g);
        kotlin.jvm.internal.o.g(tVarA, "<this>");
        e3 e3Var = e3.f6234d;
        t tVarA2 = m.a(tVarA, e3Var, new l1(oVar, z16));
        d3 d3Var = w0.y0.f388092a;
        kotlin.jvm.internal.o.g(tVarA2, "<this>");
        t tVarP = m.a(tVarA2, e3Var, new w0.x0(z16, oVar)).p(tVarB2);
        y0Var.o(false);
        return tVarP;
    }
}
