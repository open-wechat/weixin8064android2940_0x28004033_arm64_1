package cb1;

import android.os.SystemClock;

/* loaded from: classes8.dex */
public final class l0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ j0 f21593d;

    /* renamed from: e */
    public final /* synthetic */ m0 f21594e;

    public l0(j0 j0Var, m0 m0Var) {
        this.f21593d = j0Var;
        this.f21594e = m0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        j0 j0Var = this.f21593d;
        j0Var.f21570f = jUptimeMillis;
        m0 m0Var = this.f21594e;
        boolean zD = m0Var.d(m0Var.f21615d, j0Var);
        if (zD) {
            j0Var.f21572h = 0;
        }
        if (j0Var.f21565a == 1) {
            m0Var.d(m0Var.f21617f, j0Var);
        }
        if (zD) {
            m0Var.b();
        }
    }
}
