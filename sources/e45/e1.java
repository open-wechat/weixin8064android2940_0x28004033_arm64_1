package e45;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;

/* loaded from: classes3.dex */
public final class e1 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f218518d;

    public e1(i1 i1Var) {
        this.f218518d = i1Var;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        i1 i1Var = this.f218518d;
        i1Var.I3().c().getViewTreeObserver().removeOnGlobalLayoutListener(this);
        ViewGroup.LayoutParams layoutParams = i1Var.I3().c().getLayoutParams();
        if (layoutParams != null) {
            int height = i1Var.I3().c().getHeight();
            oh5.g gVar = i1Var.f218534e;
            if (height > ((Number) ((oh5.n) gVar).getValue()).intValue()) {
                layoutParams.height = ((Number) ((oh5.n) gVar).getValue()).intValue();
                i1Var.I3().c().setLayoutParams(layoutParams);
                i1Var.I3().c().postInvalidate();
            }
        }
    }
}
