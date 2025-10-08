package be3;

import android.view.ViewPropertyAnimator;
import android.widget.RelativeLayout;

/* loaded from: classes13.dex */
public final class l0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f14760d;

    public l0(q0 q0Var) {
        this.f14760d = q0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        q0 q0Var = this.f14760d;
        RelativeLayout relativeLayout = (RelativeLayout) ((oh5.n) q0Var.f14777d).getValue();
        if (relativeLayout != null && (viewPropertyAnimatorAnimate = relativeLayout.animate()) != null) {
            viewPropertyAnimatorAnimate.alpha(1.0f);
            viewPropertyAnimatorAnimate.setDuration(300L);
            viewPropertyAnimatorAnimate.start();
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate2 = q0Var.E3().animate();
        if (viewPropertyAnimatorAnimate2 != null) {
            viewPropertyAnimatorAnimate2.alpha(1.0f);
            viewPropertyAnimatorAnimate2.setDuration(150L);
            viewPropertyAnimatorAnimate2.setStartDelay(250L);
            viewPropertyAnimatorAnimate2.start();
        }
    }
}
