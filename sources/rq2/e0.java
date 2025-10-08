package rq2;

/* loaded from: classes11.dex */
public final class e0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f348563d;

    public e0(f0 f0Var) {
        this.f348563d = f0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f0 f0Var = this.f348563d;
        long jA = f0.a(f0Var);
        long j16 = f0Var.f348567b;
        int i16 = f0Var.f348568c;
        long j17 = (j16 * i16) + jA;
        int i17 = i16 + 1;
        f0Var.f348568c = i17;
        f0Var.f348567b = j17 / i17;
    }
}
