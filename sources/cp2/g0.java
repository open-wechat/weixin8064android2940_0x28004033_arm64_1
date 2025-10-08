package cp2;

import wq4.n62;

/* loaded from: classes.dex */
public final class g0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k0 f205157a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n62 f205158b;

    public g0(k0 k0Var, n62 n62Var) {
        this.f205157a = k0Var;
        this.f205158b = n62Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        k0 k0Var = this.f205157a;
        k0Var.A.b();
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            n62 n62Var = this.f205158b;
            if (n62Var != null) {
                n62Var.set(4, 1);
            }
            if (n62Var != null) {
                n62Var.set(3, 0);
            }
            k0Var.t1();
        }
        return oh5.f0.f319900a;
    }
}
