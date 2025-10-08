package o91;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.RelativeLayout;

/* loaded from: classes7.dex */
public final class j implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d */
    public final /* synthetic */ View f317405d;

    /* renamed from: e */
    public final /* synthetic */ c0 f317406e;

    public j(View view, c0 c0Var) {
        this.f317405d = view;
        this.f317406e = c0Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        this.f317405d.getViewTreeObserver().removeOnPreDrawListener(this);
        c0 c0Var = this.f317406e;
        RelativeLayout relativeLayout = c0Var.f317379x;
        if (relativeLayout == null) {
            kotlin.jvm.internal.o.o("mRootView");
            throw null;
        }
        ViewParent parent = relativeLayout.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup == null) {
            return true;
        }
        int measuredHeight = viewGroup.getMeasuredHeight();
        RelativeLayout relativeLayout2 = c0Var.f317379x;
        if (relativeLayout2 == null) {
            kotlin.jvm.internal.o.o("mRootView");
            throw null;
        }
        if (measuredHeight <= relativeLayout2.getMeasuredHeight()) {
            return true;
        }
        RelativeLayout relativeLayout3 = c0Var.f317379x;
        if (relativeLayout3 == null) {
            kotlin.jvm.internal.o.o("mRootView");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = relativeLayout3.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = viewGroup.getMeasuredHeight();
        }
        RelativeLayout relativeLayout4 = c0Var.f317379x;
        if (relativeLayout4 != null) {
            relativeLayout4.requestLayout();
            return true;
        }
        kotlin.jvm.internal.o.o("mRootView");
        throw null;
    }
}
