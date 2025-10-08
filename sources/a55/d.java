package a55;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewManager;
import android.view.WindowManager;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class d implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WindowManager.LayoutParams f1304d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n f1305e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f1306f;

    public d(WindowManager.LayoutParams layoutParams, n nVar, View view) {
        this.f1304d = layoutParams;
        this.f1305e = nVar;
        this.f1306f = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animator) {
        o.g(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        WindowManager.LayoutParams layoutParams = this.f1304d;
        layoutParams.y = iIntValue;
        ViewManager viewManager = this.f1305e.f1322a;
        if (viewManager != null) {
            viewManager.updateViewLayout(this.f1306f, layoutParams);
        }
    }
}
