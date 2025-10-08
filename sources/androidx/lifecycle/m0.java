package androidx.lifecycle;

/* loaded from: classes11.dex */
public class m0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ q0 f7312d;

    public m0(q0 q0Var) {
        this.f7312d = q0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        q0 q0Var = this.f7312d;
        int i16 = q0Var.f7317e;
        b0 b0Var = q0Var.f7321i;
        if (i16 == 0) {
            q0Var.f7318f = true;
            b0Var.f(m.ON_PAUSE);
        }
        if (q0Var.f7316d == 0 && q0Var.f7318f) {
            b0Var.f(m.ON_STOP);
            q0Var.f7319g = true;
        }
    }
}
