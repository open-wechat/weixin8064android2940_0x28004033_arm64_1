package androidx.appcompat.app;

/* loaded from: classes12.dex */
public class p implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ g0 f5054d;

    public p(g0 g0Var) {
        this.f5054d = g0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        g0 g0Var = this.f5054d;
        if ((g0Var.S & 1) != 0) {
            g0Var.n(0);
        }
        if ((g0Var.S & 4096) != 0) {
            g0Var.n(108);
        }
        g0Var.R = false;
        g0Var.S = 0;
    }
}
