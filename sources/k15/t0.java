package k15;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.view.Window;
import com.tencent.mm.ui.halfscreen.custom.MPWebSearchHomeHalfScreen;

/* loaded from: classes9.dex */
public final class t0 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MPWebSearchHomeHalfScreen f285698d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ValueAnimator f285699e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ValueAnimator.AnimatorUpdateListener f285700f;

    public t0(MPWebSearchHomeHalfScreen mPWebSearchHomeHalfScreen, ValueAnimator valueAnimator, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f285698d = mPWebSearchHomeHalfScreen;
        this.f285699e = valueAnimator;
        this.f285700f = animatorUpdateListener;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        Window window;
        Window window2;
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationEnd(animation);
        MPWebSearchHomeHalfScreen mPWebSearchHomeHalfScreen = this.f285698d;
        w65.d dVarD0 = MPWebSearchHomeHalfScreen.d0(mPWebSearchHomeHalfScreen);
        if (dVarD0 != null) {
            dVarD0.c(true, false, 0);
        }
        Dialog dialog = mPWebSearchHomeHalfScreen.getDialog();
        if (dialog != null && (window2 = dialog.getWindow()) != null) {
            window2.setWindowAnimations(0);
        }
        Dialog dialog2 = mPWebSearchHomeHalfScreen.getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            window.setSoftInputMode(48);
        }
        ValueAnimator valueAnimator = this.f285699e;
        valueAnimator.removeListener(this);
        valueAnimator.removeUpdateListener(this.f285700f);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationStart(animation);
        w65.d dVarD0 = MPWebSearchHomeHalfScreen.d0(this.f285698d);
        if (dVarD0 != null) {
            dVarD0.c(true, true, 0);
        }
    }
}
