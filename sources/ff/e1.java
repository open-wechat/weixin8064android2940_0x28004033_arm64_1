package ff;

import android.view.MotionEvent;

/* loaded from: classes8.dex */
public class e1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public MotionEvent f228487d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i0 f228488e;

    public e1(i0 i0Var, t0 t0Var) {
        this.f228488e = i0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        i0 i0Var = this.f228488e;
        if (!i0Var.f228519v || i0Var.f228514q == 0 || i0Var.f228515r == 0) {
            return;
        }
        i0Var.A(this.f228487d.getX(), this.f228487d.getY());
    }
}
