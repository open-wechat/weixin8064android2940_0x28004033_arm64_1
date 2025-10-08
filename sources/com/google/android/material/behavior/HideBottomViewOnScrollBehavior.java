package com.google.android.material.behavior;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import n9.a;

/* loaded from: classes12.dex */
public class HideBottomViewOnScrollBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {

    /* renamed from: d, reason: collision with root package name */
    public int f25981d;

    /* renamed from: e, reason: collision with root package name */
    public int f25982e;

    /* renamed from: f, reason: collision with root package name */
    public ViewPropertyAnimator f25983f;

    public HideBottomViewOnScrollBehavior() {
        this.f25981d = 0;
        this.f25982e = 2;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean f(CoordinatorLayout coordinatorLayout, View view, int i16) {
        this.f25981d = view.getMeasuredHeight();
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void l(CoordinatorLayout coordinatorLayout, View view, View view2, int i16, int i17, int i18, int i19) {
        int i26 = this.f25982e;
        if (i26 != 1 && i17 > 0) {
            x(view);
        } else {
            if (i26 == 2 || i17 >= 0) {
                return;
            }
            y(view);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean r(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i16) {
        return i16 == 2;
    }

    public final void w(View view, int i16, long j16, TimeInterpolator timeInterpolator) {
        this.f25983f = view.animate().translationY(i16).setInterpolator(timeInterpolator).setDuration(j16).setListener(new a(this));
    }

    public void x(View view) {
        ViewPropertyAnimator viewPropertyAnimator = this.f25983f;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            view.clearAnimation();
        }
        this.f25982e = 1;
        w(view, this.f25981d, 175L, m9.a.f303590c);
    }

    public void y(View view) {
        ViewPropertyAnimator viewPropertyAnimator = this.f25983f;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            view.clearAnimation();
        }
        this.f25982e = 2;
        w(view, 0, 225L, m9.a.f303591d);
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f25981d = 0;
        this.f25982e = 2;
    }
}
