package va2;

import android.animation.ValueAnimator;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class r implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ t f380606d;

    public r(t tVar) {
        this.f380606d = tVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        t tVar = this.f380606d;
        ViewGroup giftRootView = tVar.getGiftRootView();
        if (giftRootView != null) {
            giftRootView.setAlpha(fFloatValue);
        }
        ViewGroup giftRootView2 = tVar.getGiftRootView();
        if (giftRootView2 == null) {
            return;
        }
        giftRootView2.setTranslationX(is4.a.b(tVar.getContext(), 12) * fFloatValue);
    }
}
