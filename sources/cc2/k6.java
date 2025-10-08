package cc2;

import android.view.View;
import android.view.ViewTreeObserver;
import dz0.qa;

/* loaded from: classes.dex */
public final class k6 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l6 f22387d;

    public k6(l6 l6Var) {
        this.f22387d = l6Var;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        ViewTreeObserver viewTreeObserver;
        StringBuilder sb6 = new StringBuilder("onGlobalLayout height: ");
        l6 l6Var = this.f22387d;
        View view = l6Var.Q;
        sb6.append(view != null ? Integer.valueOf(view.getHeight()) : null);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMMBottomSheet", sb6.toString(), null);
        qa qaVar = (qa) bv4.n0.c(qa.class);
        View view2 = l6Var.Q;
        ((f12.a1) qaVar).Sa(l6Var, view2 != null ? view2.getHeight() : 0);
        View view3 = l6Var.Q;
        if (view3 == null || (viewTreeObserver = view3.getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.removeOnGlobalLayoutListener(this);
    }
}
