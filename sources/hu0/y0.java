package hu0;

/* loaded from: classes7.dex */
public final class y0 implements zq.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f265173a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e1 f265174b;

    public y0(int i16, e1 e1Var) {
        this.f265173a = i16;
        this.f265174b = e1Var;
    }

    @Override // zq.o
    public boolean a(zq.n nVar) {
        ml4.n0 n0Var = (ml4.n0) ((x2) nVar);
        n0Var.getClass();
        ol4.j jVarA = ol4.j.a(oh3.g2.z(this.f265174b));
        if (this.f265173a == 4) {
            return false;
        }
        jVarA.field_status = 2;
        n0Var.b(jVarA);
        return false;
    }
}
