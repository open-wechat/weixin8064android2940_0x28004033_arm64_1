package w92;

import android.animation.ValueAnimator;
import android.view.ViewGroup;

/* loaded from: classes7.dex */
public final class l implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f389934d;

    public l(o oVar) {
        this.f389934d = oVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        o oVar = this.f389934d;
        ViewGroup giftRootView = oVar.getGiftRootView();
        if (giftRootView != null) {
            giftRootView.setAlpha(fFloatValue);
        }
        ViewGroup giftRootView2 = oVar.getGiftRootView();
        if (giftRootView2 == null) {
            return;
        }
        giftRootView2.setTranslationX(is4.a.b(oVar.getContext(), 12) * fFloatValue);
    }
}
