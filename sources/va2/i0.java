package va2;

import android.animation.ValueAnimator;
import android.view.ViewGroup;

/* loaded from: classes6.dex */
public final class i0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ k0 f380579d;

    public i0(k0 k0Var) {
        this.f380579d = k0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        k0 k0Var = this.f380579d;
        ViewGroup giftRootView = k0Var.getGiftRootView();
        if (giftRootView != null) {
            giftRootView.setAlpha(fFloatValue);
        }
        ViewGroup giftRootView2 = k0Var.getGiftRootView();
        if (giftRootView2 == null) {
            return;
        }
        giftRootView2.setTranslationX(is4.a.b(k0Var.getContext(), 12) * fFloatValue);
    }
}
