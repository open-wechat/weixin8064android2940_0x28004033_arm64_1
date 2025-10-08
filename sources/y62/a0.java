package y62;

/* loaded from: classes13.dex */
public final class a0 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f430200d;

    public a0(b0 b0Var) {
        this.f430200d = b0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Boolean bool = (Boolean) obj;
        androidx.lifecycle.j0 j0VarL4 = ((zd2.v0) this.f430200d.business(zd2.v0.class)).L4();
        if (j0VarL4 != null ? kotlin.jvm.internal.o.b(j0VarL4.getValue(), Boolean.TRUE) : false) {
            ei0.v0 v0Var = qb2.nc.f334685c;
            Object obj2 = v0Var != null ? v0Var.f221503t : null;
            sh0.t tVar = obj2 instanceof sh0.t ? (sh0.t) obj2 : null;
            if (tVar != null) {
                kotlin.jvm.internal.o.d(bool);
                boolean zBooleanValue = bool.booleanValue();
                tVar.b();
                tVar.f356124i = zBooleanValue;
                ri0.j0 j0Var = tVar.f356117b;
                if (zBooleanValue) {
                    j0Var.t(new sh0.j(tVar));
                } else {
                    j0Var.t(new sh0.k(tVar));
                }
                j0Var.f346186t = zBooleanValue;
                if (zBooleanValue) {
                    j0Var.t(new ri0.q(j0Var));
                } else {
                    j0Var.t(new ri0.r(j0Var));
                }
                j0Var.t(new sh0.n(tVar, zBooleanValue));
            }
        }
    }
}
