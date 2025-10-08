package f03;

import android.view.ViewGroup;
import android.view.ViewParent;

/* loaded from: classes12.dex */
public final class a0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e0 f224806d;

    public a0(e0 e0Var) {
        this.f224806d = e0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e0 e0Var = this.f224806d;
        if (e0Var.f224817g.getParent() != null) {
            ViewParent parent = e0Var.f224817g.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(e0Var.f224817g);
            }
        }
    }
}
