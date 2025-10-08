package g1;

import j1.c2;
import j1.d5;
import j1.r4;

/* loaded from: classes12.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f234795d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f234796e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(di5.a aVar, di5.l lVar) {
        super(3);
        this.f234795d = aVar;
        this.f234796e = lVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        v1.t composed = (v1.t) obj;
        ((Number) obj3).intValue();
        kotlin.jvm.internal.o.g(composed, "$this$composed");
        j1.y0 y0Var = (j1.y0) ((j1.o) obj2);
        y0Var.U(759876635);
        y0Var.U(-1589795249);
        y0Var.U(-492369756);
        Object objY = y0Var.y();
        Object obj4 = j1.n.f275719a;
        if (objY == obj4) {
            objY = r4.a(this.f234795d);
            y0Var.g0(objY);
        }
        y0Var.o(false);
        d5 d5Var = (d5) objY;
        y0Var.U(-492369756);
        Object objY2 = y0Var.y();
        if (objY2 == obj4) {
            objY2 = new v0.d(new z1.e(((z1.e) d5Var.getValue()).f441011a), h0.f234841b, new z1.e(h0.f234842c));
            y0Var.g0(objY2);
        }
        y0Var.o(false);
        v0.d dVar = (v0.d) objY2;
        c2.c(oh5.f0.f319900a, new g0(d5Var, dVar, null), y0Var, 0);
        v0.q qVar = dVar.f377403c;
        y0Var.o(false);
        v1.t tVar = (v1.t) this.f234796e.invoke(new b0(qVar));
        y0Var.o(false);
        return tVar;
    }
}
