package w92;

import android.animation.ValueAnimator;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class e implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ g f389926d;

    public e(g gVar) {
        this.f389926d = gVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        g gVar = this.f389926d;
        ViewGroup giftRootView = gVar.getGiftRootView();
        if (giftRootView != null) {
            giftRootView.setAlpha(fFloatValue);
        }
        ViewGroup giftRootView2 = gVar.getGiftRootView();
        if (giftRootView2 == null) {
            return;
        }
        giftRootView2.setTranslationX(is4.a.b(gVar.getContext(), 12) * fFloatValue);
    }
}
