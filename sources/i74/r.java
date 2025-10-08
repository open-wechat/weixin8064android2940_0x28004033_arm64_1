package i74;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewManager;
import android.view.WindowManager;

/* loaded from: classes3.dex */
public final class r implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WindowManager.LayoutParams f268124d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c0 f268125e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f268126f;

    public r(WindowManager.LayoutParams layoutParams, c0 c0Var, View view) {
        this.f268124d = layoutParams;
        this.f268125e = c0Var;
        this.f268126f = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animator) {
        kotlin.jvm.internal.o.g(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        WindowManager.LayoutParams layoutParams = this.f268124d;
        layoutParams.y = iIntValue;
        ViewManager viewManager = this.f268125e.f268081a;
        if (viewManager != null) {
            viewManager.updateViewLayout(this.f268126f, layoutParams);
        }
    }
}
