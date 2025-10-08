package hr4;

import java.util.concurrent.Callable;

/* loaded from: classes11.dex */
public class e0 implements Callable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f264587d;

    public e0(f0 f0Var) {
        this.f264587d = f0Var;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        f0 f0Var = this.f264587d;
        f0Var.c();
        long j16 = f0Var.f264575m - f0Var.f264578p.f264593a;
        long j17 = f0Var.f264579q.f264564e;
        o0.a(4, "MicroMsg.recovery.safePointLazy", "recovery interval = " + j16 + ", min = " + j17);
        if (j17 > 0 && j16 < j17) {
            o0.a(4, "MicroMsg.recovery.safePointLazy", "too fast, skip and do nothing");
            f0Var.f264588r.set(false);
            return null;
        }
        f0Var.e();
        f0Var.i(true);
        f0Var.m();
        return null;
    }
}
