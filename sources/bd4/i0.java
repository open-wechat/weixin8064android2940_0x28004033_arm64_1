package bd4;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewManager;
import android.view.WindowManager;

/* loaded from: classes3.dex */
public final class i0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WindowManager.LayoutParams f14568d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z0 f14569e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f14570f;

    public i0(WindowManager.LayoutParams layoutParams, z0 z0Var, View view) {
        this.f14568d = layoutParams;
        this.f14569e = z0Var;
        this.f14570f = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animator) {
        kotlin.jvm.internal.o.g(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        WindowManager.LayoutParams layoutParams = this.f14568d;
        layoutParams.y = iIntValue;
        ViewManager viewManager = this.f14569e.f14648d;
        if (viewManager != null) {
            viewManager.updateViewLayout(this.f14570f, layoutParams);
        }
    }
}
