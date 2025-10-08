package k83;

/* loaded from: classes13.dex */
public final class z3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d4 f287690d;

    public z3(d4 d4Var) {
        this.f287690d = d4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q3 q3Var = this.f287690d.f287347d;
        if (q3Var != null) {
            boolean z16 = com.tencent.mm.plugin.multitalk.model.e3.sa().f141352e;
            n1 n1Var = q3Var.f287584m;
            if (n1Var != null) {
                n1Var.f287526g = z16;
                n1Var.a(z16, n1Var.f287525f);
            }
        }
    }
}
