package x0;

import j1.d5;
import j1.r4;

/* loaded from: classes12.dex */
public final class l1 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d */
    public final /* synthetic */ di5.p f418841d;

    /* renamed from: e */
    public final /* synthetic */ y0.o f418842e;

    /* renamed from: f */
    public final /* synthetic */ di5.a f418843f;

    /* renamed from: g */
    public final /* synthetic */ di5.l f418844g;

    /* renamed from: h */
    public final /* synthetic */ di5.q f418845h;

    /* renamed from: i */
    public final /* synthetic */ di5.q f418846i;

    /* renamed from: m */
    public final /* synthetic */ y1 f418847m;

    /* renamed from: n */
    public final /* synthetic */ boolean f418848n;

    /* renamed from: o */
    public final /* synthetic */ boolean f418849o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(di5.p pVar, y0.o oVar, di5.a aVar, di5.l lVar, di5.q qVar, di5.q qVar2, y1 y1Var, boolean z16, boolean z17) {
        super(3);
        this.f418841d = pVar;
        this.f418842e = oVar;
        this.f418843f = aVar;
        this.f418844g = lVar;
        this.f418845h = qVar;
        this.f418846i = qVar2;
        this.f418847m = y1Var;
        this.f418848n = z16;
        this.f418849o = z17;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        v1.t composed = (v1.t) obj;
        ((Number) obj3).intValue();
        kotlin.jvm.internal.o.g(composed, "$this$composed");
        j1.y0 y0Var = (j1.y0) ((j1.o) obj2);
        y0Var.U(-1487259950);
        e2 e2Var = (e2) this.f418841d.invoke(y0Var, 0);
        y0Var.U(-492369756);
        Object objY = y0Var.y();
        int i16 = j1.o.f275753a;
        Object obj4 = j1.n.f275719a;
        if (objY == obj4) {
            objY = r4.c(null, null, 2, null);
            y0Var.g0(objY);
        }
        y0Var.o(false);
        j1.u2 u2Var = (j1.u2) objY;
        y0.o oVar = this.f418842e;
        j1.c2.a(oVar, new e1(u2Var, oVar), y0Var, 0);
        y0Var.U(-492369756);
        Object objY2 = y0Var.y();
        if (objY2 == obj4) {
            objY2 = zk5.z.a(Integer.MAX_VALUE, null, null, 6, null);
            y0Var.g0(objY2);
        }
        y0Var.o(false);
        zk5.w wVar = (zk5.w) objY2;
        d5 d5VarE = r4.e(this.f418843f, y0Var, 0);
        d5 d5VarE2 = r4.e(this.f418844g, y0Var, 0);
        j1.c2.c(e2Var, new g1(wVar, e2Var, r4.e(new t0(this.f418845h, this.f418846i, u2Var, oVar), y0Var, 0), null), y0Var, 0);
        int i17 = v1.t.f377779a1;
        v1.p pVar = v1.p.f377778d;
        Boolean boolValueOf = Boolean.valueOf(this.f418848n);
        Boolean boolValueOf2 = Boolean.valueOf(this.f418849o);
        y1 y1Var = this.f418847m;
        Object[] objArr = {y1Var, boolValueOf, boolValueOf2};
        k1 k1Var = new k1(this.f418848n, d5VarE2, d5VarE, y1Var, wVar, this.f418849o, null);
        l2.l lVar = l2.x0.f295282a;
        boolean z16 = androidx.compose.ui.platform.f3.f6243a;
        v1.t tVarA = v1.m.a(pVar, androidx.compose.ui.platform.e3.f6234d, new l2.w0(objArr, k1Var));
        y0Var.o(false);
        return tVarA;
    }
}
