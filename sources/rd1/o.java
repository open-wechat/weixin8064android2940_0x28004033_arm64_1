package rd1;

import android.animation.ValueAnimator;

/* loaded from: classes8.dex */
public final class o implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ q f344432d;

    public o(q qVar) {
        this.f344432d = qVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this.f344432d.setAlpha(ji5.p.e(((Float) animatedValue).floatValue(), 0.0f, 1.0f));
    }
}
