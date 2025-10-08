package r93;

import android.view.ViewTreeObserver;
import com.tencent.mm.plugin.multitask.ui.panel.MultiTaskCoordinatorLayout;

/* loaded from: classes9.dex */
public final class u implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e0 f343630d;

    public u(e0 e0Var) {
        this.f343630d = e0Var;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        ViewTreeObserver viewTreeObserver;
        MultiTaskCoordinatorLayout multiTaskCoordinatorLayout = this.f343630d.f343569m;
        if (multiTaskCoordinatorLayout != null && (viewTreeObserver = multiTaskCoordinatorLayout.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnGlobalLayoutListener(this);
        }
        ((rd5.t0) rd5.t0.f344539d).B(new t(this.f343630d));
    }
}
