package d35;

/* loaded from: classes.dex */
public final class j2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l2 f207891d;

    public j2(l2 l2Var) {
        this.f207891d = l2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l2 l2Var = this.f207891d;
        l2Var.M3().requestLayout();
        l2Var.M3().invalidate();
    }
}
