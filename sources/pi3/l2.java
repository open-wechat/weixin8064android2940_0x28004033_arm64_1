package pi3;

/* loaded from: classes3.dex */
public final class l2 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q2 f327612d;

    public l2(q2 q2Var) {
        this.f327612d = q2Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        if (((qe0.o) obj).f335922b) {
            return;
        }
        q2 q2Var = this.f327612d;
        if (q2Var.E().E3(4)) {
            return;
        }
        q2Var.F();
    }
}
