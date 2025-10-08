package a10;

/* loaded from: classes11.dex */
public final class e0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rq2.f0 f357d;

    public e0(rq2.f0 f0Var) {
        this.f357d = f0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        rq2.f0 f0Var = this.f357d;
        if (f0Var != null) {
            f0Var.b(new rq2.y(f0Var));
        }
    }
}
