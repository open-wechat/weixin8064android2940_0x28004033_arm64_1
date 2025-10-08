package he2;

import android.animation.ValueAnimator;

/* loaded from: classes3.dex */
public final class y0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d1 f260935d;

    public y0(d1 d1Var) {
        this.f260935d = d1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        d1 d1Var = this.f260935d;
        d1Var.f260783h = fFloatValue;
        if (d1Var.f260783h >= d1Var.f260779d) {
            d1Var.a().cancel();
        }
        d1Var.f260776a.invalidate();
    }
}
