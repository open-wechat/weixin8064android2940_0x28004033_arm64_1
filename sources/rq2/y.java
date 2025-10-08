package rq2;

/* loaded from: classes11.dex */
public final class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f348619d;

    public y(f0 f0Var) {
        this.f348619d = f0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f0 f0Var = this.f348619d;
        f0Var.f348566a.f55324e = f0.a(f0Var);
        f0Var.f348567b = f0Var.f348566a.f55324e;
        f0Var.f348568c = 1;
    }
}
