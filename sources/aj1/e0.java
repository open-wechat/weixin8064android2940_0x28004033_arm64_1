package aj1;

/* loaded from: classes10.dex */
public class e0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h0 f3878d;

    public e0(h0 h0Var) {
        this.f3878d = h0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        h0 h0Var = this.f3878d;
        if (h0Var.f3900r) {
            f0 f0Var = h0Var.f3887e;
            if (f0Var != null) {
                f0Var.a(h0Var.f3883a, false, h0Var.f3898p);
            }
            h0Var.e();
        }
    }
}
