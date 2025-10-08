package x0;

import j1.d5;
import j1.r4;

/* loaded from: classes12.dex */
public final class a3 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c2 f418631d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y1 f418632e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f3 f418633f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f418634g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ y0.o f418635h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ q1 f418636i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f418637m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3(c2 c2Var, y1 y1Var, f3 f3Var, boolean z16, y0.o oVar, q1 q1Var, boolean z17) {
        super(3);
        this.f418631d = c2Var;
        this.f418632e = y1Var;
        this.f418633f = f3Var;
        this.f418634g = z16;
        this.f418635h = oVar;
        this.f418636i = q1Var;
        this.f418637m = z17;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        q1 q1Var;
        v1.t composed = (v1.t) obj;
        ((Number) obj3).intValue();
        kotlin.jvm.internal.o.g(composed, "$this$composed");
        j1.y0 y0Var = (j1.y0) ((j1.o) obj2);
        y0Var.U(-759849188);
        v1.p pVar = v1.p.f377778d;
        androidx.compose.ui.platform.e3 e3Var = androidx.compose.ui.platform.e3.f6234d;
        c2 c2Var = this.f418631d;
        v1.t o1Var = c2Var != null ? new o1(c2Var, e3Var) : pVar;
        y0Var.U(773894976);
        y0Var.U(-492369756);
        Object objY = y0Var.y();
        Object obj4 = j1.n.f275719a;
        if (objY == obj4) {
            j1.o1 o1Var2 = new j1.o1(j1.c2.h(th5.m.f364638d, y0Var));
            y0Var.g0(o1Var2);
            objY = o1Var2;
        }
        y0Var.o(false);
        kotlinx.coroutines.x0 x0Var = ((j1.o1) objY).f275755d;
        y0Var.o(false);
        boolean z16 = this.f418634g;
        Boolean boolValueOf = Boolean.valueOf(z16);
        y1 y1Var = this.f418632e;
        f3 f3Var = this.f418633f;
        Object[] objArr = {x0Var, y1Var, f3Var, boolValueOf};
        y0Var.U(-568225417);
        boolean zE = false;
        for (int i16 = 0; i16 < 4; i16++) {
            zE |= y0Var.e(objArr[i16]);
        }
        Object objY2 = y0Var.y();
        if (zE || objY2 == obj4) {
            objY2 = new h(x0Var, y1Var, f3Var, z16);
            y0Var.g0(objY2);
        }
        y0Var.o(false);
        androidx.compose.ui.platform.d3 d3Var = w0.y0.f388092a;
        pVar.p(d3Var);
        w0.i0 i0Var = w0.i0.f387926d;
        p2.f fVar = y1.b0.f428635a;
        v1.t tVarP = d3Var.p(new y1.c0(i0Var, e3Var));
        p2.f fVar2 = y1.w.f428689a;
        kotlin.jvm.internal.o.g(tVarP, "<this>");
        v1.t tVarP2 = v1.m.a(tVarP, e3Var, y1.v.f428688d).p(((h) objY2).f418745n).p(o1Var);
        y0.o oVar = this.f418635h;
        y1 y1Var2 = this.f418632e;
        boolean z17 = this.f418634g;
        f3 f3Var2 = this.f418633f;
        c2 c2Var2 = this.f418631d;
        boolean z18 = this.f418637m;
        y0Var.U(-1385895063);
        y0Var.U(-1730189082);
        q1 q1Var2 = this.f418636i;
        if (q1Var2 == null) {
            y0Var.U(1107739818);
            v0.c0 c0VarA = u0.o1.a(y0Var, 0);
            y0Var.U(1157296644);
            boolean zE2 = y0Var.e(c0VarA);
            Object objY3 = y0Var.y();
            if (zE2 || objY3 == obj4) {
                objY3 = new n(c0VarA);
                y0Var.g0(objY3);
            }
            y0Var.o(false);
            y0Var.o(false);
            q1Var = (n) objY3;
        } else {
            q1Var = q1Var2;
        }
        y0Var.o(false);
        y0Var.U(-492369756);
        Object objY4 = y0Var.y();
        if (objY4 == obj4) {
            objY4 = r4.c(new k2.e(), null, 2, null);
            y0Var.g0(objY4);
        }
        y0Var.o(false);
        j1.u2 u2Var = (j1.u2) objY4;
        d5 d5VarE = r4.e(new m3(y1Var2, z17, u2Var, f3Var2, q1Var, c2Var2), y0Var, 0);
        Boolean boolValueOf2 = Boolean.valueOf(z18);
        y0Var.U(1157296644);
        boolean zE3 = y0Var.e(boolValueOf2);
        Object objY5 = y0Var.y();
        if (zE3 || objY5 == obj4) {
            objY5 = new c3(z18, d5VarE);
            y0Var.g0(objY5);
        }
        y0Var.o(false);
        k2.a aVar = (k2.a) objY5;
        y0Var.U(-492369756);
        Object objY6 = y0Var.y();
        if (objY6 == obj4) {
            objY6 = new k2(d5VarE);
            y0Var.g0(objY6);
        }
        y0Var.o(false);
        y0Var.U(-1485272842);
        y0Var.o(false);
        a aVar2 = a.f418622a;
        v1.t tVarA = k2.g.a(l2.x0.b(m1.c(tVarP2, new v2((k2) objY6), w2.f419009d, y1Var2, z18, oVar, new x2(d5VarE), new c1(null), new z2(u2Var, d5VarE, null), false), d5VarE, aVar2, new u2(aVar2, d5VarE, null)), aVar, (k2.e) u2Var.getValue());
        y0Var.o(false);
        v1.t tVarP3 = tVarA.p(this.f418637m ? x1.f419020d : pVar);
        y0Var.o(false);
        return tVarP3;
    }
}
