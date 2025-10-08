package j1;

/* loaded from: classes12.dex */
public final class b2 extends g3 {

    /* renamed from: b, reason: collision with root package name */
    public final q4 f275562b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(q4 policy, di5.a defaultFactory) {
        super(defaultFactory);
        kotlin.jvm.internal.o.g(policy, "policy");
        kotlin.jvm.internal.o.g(defaultFactory, "defaultFactory");
        this.f275562b = policy;
    }

    @Override // j1.l1
    public d5 a(Object obj, o oVar, int i16) {
        y0 y0Var = (y0) oVar;
        y0Var.U(-84026900);
        y0Var.U(-492369756);
        Object objY = y0Var.y();
        int i17 = o.f275753a;
        if (objY == n.f275719a) {
            objY = r4.b(obj, this.f275562b);
            y0Var.g0(objY);
        }
        y0Var.o(false);
        u2 u2Var = (u2) objY;
        u2Var.setValue(obj);
        y0Var.o(false);
        return u2Var;
    }
}
