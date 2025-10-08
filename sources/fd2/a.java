package fd2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.drawable.Drawable;
import android.view.View;
import n5.m1;

/* loaded from: classes3.dex */
public final class a extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public boolean f227866d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m1 f227867e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f227868f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m1 f227869g;

    public a(m1 m1Var, int i16, m1 m1Var2) {
        this.f227867e = m1Var;
        this.f227868f = i16;
        this.f227869g = m1Var2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        if (this.f227866d) {
            m1 m1Var = this.f227867e;
            View view = m1Var != null ? m1Var.f308818b : null;
            if (view == null) {
                return;
            }
            view.setBackground(null);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        View view;
        Drawable background;
        Drawable.ConstantState constantState;
        View view2;
        kotlin.jvm.internal.o.g(animation, "animation");
        Drawable drawableNewDrawable = null;
        m1 m1Var = this.f227867e;
        if (((m1Var == null || (view2 = m1Var.f308818b) == null) ? null : view2.getBackground()) != null || this.f227868f <= 0) {
            return;
        }
        View view3 = m1Var != null ? m1Var.f308818b : null;
        if (view3 != null) {
            m1 m1Var2 = this.f227869g;
            if (m1Var2 != null && (view = m1Var2.f308818b) != null && (background = view.getBackground()) != null && (constantState = background.getConstantState()) != null) {
                drawableNewDrawable = constantState.newDrawable();
            }
            view3.setBackground(drawableNewDrawable);
        }
        this.f227866d = true;
    }
}
