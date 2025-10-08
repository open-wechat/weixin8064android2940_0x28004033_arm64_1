package e55;

import android.view.ViewTreeObserver;

/* loaded from: classes12.dex */
public class l implements ViewTreeObserver.OnDrawListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0 f218830a;

    public l(e0 e0Var) {
        this.f218830a = e0Var;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public void onDraw() {
        e0 e0Var = this.f218830a;
        if (e0Var.f218746f != null) {
            e0Var.U.post(e0Var.f218747g);
        }
    }
}
