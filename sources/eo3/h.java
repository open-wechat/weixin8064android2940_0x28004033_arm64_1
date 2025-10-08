package eo3;

import android.animation.ValueAnimator;

/* loaded from: classes13.dex */
public final class h implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ k f222501d;

    public h(k kVar) {
        this.f222501d = kVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        k kVar = this.f222501d;
        if (fFloatValue <= 0.0f) {
            kVar.f222514e.setAlpha((int) ((fFloatValue + 1.0f) * 255));
        } else {
            kVar.f222514e.setAlpha((int) ((1.0f - fFloatValue) * 255));
        }
        kVar.f222510a.a();
    }
}
