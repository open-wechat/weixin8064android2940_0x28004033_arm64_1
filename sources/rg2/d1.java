package rg2;

import android.os.SystemClock;

/* loaded from: classes9.dex */
public final class d1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z1 f345686d;

    public d1(z1 z1Var) {
        this.f345686d = z1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        qh2.d.f337028a.h(0, 10000);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        z1 z1Var = this.f345686d;
        z1Var.f345862J = jElapsedRealtime - z1Var.I;
    }
}
