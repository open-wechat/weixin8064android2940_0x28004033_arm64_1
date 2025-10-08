package cz;

/* loaded from: classes8.dex */
public final class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f206982d;

    public y(f0 f0Var) {
        this.f206982d = f0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f0 f0Var = this.f206982d;
        f0.aa(f0Var, f0Var.f206934m.incrementAndGet());
    }
}
