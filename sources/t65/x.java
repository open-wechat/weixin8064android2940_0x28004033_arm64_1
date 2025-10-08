package t65;

import android.animation.ValueAnimator;

/* loaded from: classes3.dex */
public final class x implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ f0 f361918d;

    /* renamed from: e */
    public final /* synthetic */ int f361919e;

    public x(f0 f0Var, int i16) {
        this.f361918d = f0Var;
        this.f361919e = i16;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        kotlin.jvm.internal.o.g(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        f0 f0Var = this.f361918d;
        if (fFloatValue <= 0.1f) {
            f0Var.D3().setAlpha(10 * fFloatValue);
        } else if (fFloatValue >= 0.9f) {
            f0Var.D3().setAlpha((1.0f - fFloatValue) * 10);
        }
        f0Var.D3().setTranslationY(fFloatValue * (this.f361919e - f0Var.D3().getHeight()));
    }
}
