package he2;

import android.animation.Animator;

/* loaded from: classes3.dex */
public final class z0 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d1 f260937d;

    public z0(d1 d1Var) {
        this.f260937d = d1Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        d1 d1Var = this.f260937d;
        d1Var.f260780e = false;
        d1Var.f260776a.invalidate();
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        d1 d1Var = this.f260937d;
        d1Var.f260780e = false;
        d1Var.f260776a.invalidate();
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        d1 d1Var = this.f260937d;
        d1Var.f260783h = 0.0f;
        d1Var.f260780e = true;
        d1Var.f260776a.invalidate();
    }
}
