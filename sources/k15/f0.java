package k15;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import com.tencent.mm.ui.halfscreen.custom.MPWebSearchHomeHalfScreen;

/* loaded from: classes9.dex */
public final class f0 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MPWebSearchHomeHalfScreen f285641d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ValueAnimator f285642e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ValueAnimator.AnimatorUpdateListener f285643f;

    public f0(MPWebSearchHomeHalfScreen mPWebSearchHomeHalfScreen, ValueAnimator valueAnimator, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f285641d = mPWebSearchHomeHalfScreen;
        this.f285642e = valueAnimator;
        this.f285643f = animatorUpdateListener;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationEnd(animation);
        MPWebSearchHomeHalfScreen mPWebSearchHomeHalfScreen = this.f285641d;
        w65.d dVarD0 = MPWebSearchHomeHalfScreen.d0(mPWebSearchHomeHalfScreen);
        if (dVarD0 != null) {
            dVarD0.c(false, false, 0);
        }
        w65.d dVarD02 = MPWebSearchHomeHalfScreen.d0(mPWebSearchHomeHalfScreen);
        if (dVarD02 != null) {
            dVarD02.b();
        }
        di5.a aVar = mPWebSearchHomeHalfScreen.f195648e.f295157f;
        if (aVar != null) {
            aVar.invoke();
        }
        ValueAnimator valueAnimator = this.f285642e;
        valueAnimator.removeListener(this);
        valueAnimator.removeUpdateListener(this.f285643f);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationStart(animation);
        w65.d dVarD0 = MPWebSearchHomeHalfScreen.d0(this.f285641d);
        if (dVarD0 != null) {
            dVarD0.c(false, true, 0);
        }
    }
}
