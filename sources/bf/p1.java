package bf;

/* loaded from: classes8.dex */
public final class p1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c2 f14971d;

    public p1(c2 c2Var) {
        this.f14971d = c2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c2 c2Var = this.f14971d;
        if (c2Var.e() && c2Var.f14880g != null) {
            v1 v1Var = c2Var.f14883m;
            if (v1Var != null) {
                v1Var.notifyDataSetChanged();
            } else {
                kotlin.jvm.internal.o.o("recycleViewAdapter");
                throw null;
            }
        }
    }
}
