package e55;

/* loaded from: classes12.dex */
public class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public boolean f218841d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e0 f218842e;

    public n(e0 e0Var, k kVar) {
        this.f218842e = e0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f218841d) {
            return;
        }
        e0 e0Var = this.f218842e;
        e0Var.U.removeCallbacks(this);
        if (e0Var.E()) {
            if (e0Var.U.getLayout() != null) {
                e0Var.U.O();
            }
            e0Var.U.postDelayed(this, 500L);
        }
    }
}
