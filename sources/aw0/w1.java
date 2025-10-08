package aw0;

/* loaded from: classes7.dex */
public class w1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a2 f10024d;

    public w1(a2 a2Var) {
        this.f10024d = a2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        a2 a2Var = this.f10024d;
        t0 t0Var = a2Var.f9685i;
        if (t0Var != null) {
            t0Var.e();
        }
        a2Var.f9685i = null;
    }
}
