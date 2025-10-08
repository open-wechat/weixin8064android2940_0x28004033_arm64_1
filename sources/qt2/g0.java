package qt2;

/* loaded from: classes10.dex */
public class g0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f339822d;

    public g0(h0 h0Var) {
        this.f339822d = h0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        h0 h0Var = this.f339822d;
        if (h0Var.f339847h.f130131o.getVisibility() == 0) {
            h0Var.f339847h.f130131o.animate().alpha(0.0f).setDuration(300L).withEndAction(new f0(this)).start();
        }
    }
}
