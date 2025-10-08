package k15;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import com.tencent.mm.ui.halfscreen.custom.CircleToSearchHalfScreen;

/* loaded from: classes9.dex */
public final class o extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CircleToSearchHalfScreen f285685d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ValueAnimator f285686e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ValueAnimator.AnimatorUpdateListener f285687f;

    public o(CircleToSearchHalfScreen circleToSearchHalfScreen, ValueAnimator valueAnimator, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f285685d = circleToSearchHalfScreen;
        this.f285686e = valueAnimator;
        this.f285687f = animatorUpdateListener;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationEnd(animation);
        CircleToSearchHalfScreen circleToSearchHalfScreen = this.f285685d;
        w65.d dVarD0 = CircleToSearchHalfScreen.d0(circleToSearchHalfScreen);
        if (dVarD0 != null) {
            dVarD0.c(false, false, 0);
        }
        w65.d dVarD02 = CircleToSearchHalfScreen.d0(circleToSearchHalfScreen);
        if (dVarD02 != null) {
            dVarD02.b();
        }
        di5.a aVar = circleToSearchHalfScreen.f195648e.f295157f;
        if (aVar != null) {
            aVar.invoke();
        }
        ValueAnimator valueAnimator = this.f285686e;
        valueAnimator.removeListener(this);
        valueAnimator.removeUpdateListener(this.f285687f);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationStart(animation);
        w65.d dVarD0 = CircleToSearchHalfScreen.d0(this.f285685d);
        if (dVarD0 != null) {
            dVarD0.c(false, true, 0);
        }
    }
}
