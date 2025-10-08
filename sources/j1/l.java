package j1;

/* loaded from: classes12.dex */
public abstract class l {
    public static final void a() {
        throw new IllegalStateException("Invalid applier".toString());
    }

    public static final g1 b(o oVar, int i16) {
        y0 y0Var = (y0) oVar;
        y0Var.U(-1165786124);
        y0Var.R(206, e1.f275595f);
        Object objY = y0Var.y();
        p pVar = objY instanceof p ? (p) objY : null;
        if (pVar == null) {
            pVar = new p(new q(y0Var, y0Var.M, y0Var.f275873q));
            y0Var.g0(pVar);
        }
        l1.f scope = y0Var.k(null);
        q qVar = pVar.f275759d;
        qVar.getClass();
        kotlin.jvm.internal.o.g(scope, "scope");
        ((p4) qVar.f275771e).setValue(scope);
        y0Var.o(false);
        y0Var.o(false);
        return pVar.f275759d;
    }
}
