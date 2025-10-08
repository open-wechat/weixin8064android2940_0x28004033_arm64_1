package f92;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class b implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ d f227499d;

    public b(d dVar) {
        this.f227499d = dVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        d dVar = this.f227499d;
        ViewGroup giftRootView = dVar.getGiftRootView();
        if (giftRootView != null) {
            giftRootView.setAlpha(fFloatValue);
        }
        ViewGroup giftRootView2 = dVar.getGiftRootView();
        if (giftRootView2 == null) {
            return;
        }
        giftRootView2.setTranslationX(is4.a.b(dVar.getContext(), 32) * fFloatValue);
    }
}
