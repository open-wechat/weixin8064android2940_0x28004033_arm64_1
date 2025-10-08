package k15;

import android.animation.ValueAnimator;
import com.tencent.mm.ui.halfscreen.custom.CircleToSearchHalfScreen;

/* loaded from: classes9.dex */
public final class p implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CircleToSearchHalfScreen f285689d;

    public p(CircleToSearchHalfScreen circleToSearchHalfScreen) {
        this.f285689d = circleToSearchHalfScreen;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Float f16 = animatedValue instanceof Float ? (Float) animatedValue : null;
        float fFloatValue = f16 != null ? f16.floatValue() : 0.0f;
        w65.d dVarD0 = CircleToSearchHalfScreen.d0(this.f285689d);
        if (dVarD0 != null) {
            dVarD0.a(1.0f - fFloatValue);
        }
    }
}
