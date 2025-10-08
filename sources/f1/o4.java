package f1;

/* loaded from: classes12.dex */
public final class o4 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f225224d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y0.o f225225e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o4(di5.l lVar, y0.o oVar) {
        super(3);
        this.f225224d = lVar;
        this.f225225e = oVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        v1.t composed = (v1.t) obj;
        ((Number) obj3).intValue();
        kotlin.jvm.internal.o.g(composed, "$this$composed");
        j1.y0 y0Var = (j1.y0) ((j1.o) obj2);
        y0Var.U(-102778667);
        y0Var.U(773894976);
        y0Var.U(-492369756);
        Object objY = y0Var.y();
        int i16 = j1.o.f275753a;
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
            objY2 = j1.r4.c(null, null, 2, null);
            y0Var.g0(objY2);
        }
        y0Var.o(false);
        j1.u2 u2Var = (j1.u2) objY2;
        j1.d5 d5VarE = j1.r4.e(this.f225224d, y0Var, 0);
        y0.o oVar = this.f225225e;
        j1.c2.a(oVar, new i4(u2Var, oVar), y0Var, 0);
        int i17 = v1.t.f377779a1;
        v1.p pVar = v1.p.f377778d;
        y0.o oVar2 = this.f225225e;
        v1.t tVarA = l2.x0.a(pVar, oVar2, new n4(x0Var, u2Var, oVar2, d5VarE, null));
        y0Var.o(false);
        return tVarA;
    }
}
