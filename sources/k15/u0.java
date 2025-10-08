package k15;

import android.animation.ValueAnimator;
import com.tencent.mm.ui.halfscreen.custom.MPWebSearchHomeHalfScreen;

/* loaded from: classes9.dex */
public final class u0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MPWebSearchHomeHalfScreen f285702d;

    public u0(MPWebSearchHomeHalfScreen mPWebSearchHomeHalfScreen) {
        this.f285702d = mPWebSearchHomeHalfScreen;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Float f16 = animatedValue instanceof Float ? (Float) animatedValue : null;
        float fFloatValue = f16 != null ? f16.floatValue() : 0.0f;
        MPWebSearchHomeHalfScreen mPWebSearchHomeHalfScreen = this.f285702d;
        mPWebSearchHomeHalfScreen.E = fFloatValue;
        w65.d dVarD0 = MPWebSearchHomeHalfScreen.d0(mPWebSearchHomeHalfScreen);
        if (dVarD0 != null) {
            dVarD0.a(1.0f - fFloatValue);
        }
    }
}
