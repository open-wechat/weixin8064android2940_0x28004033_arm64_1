package rc2;

import android.animation.Animator;

/* loaded from: classes3.dex */
public final class z0 implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ e1 f344341d;

    public z0(e1 e1Var) {
        this.f344341d = e1Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        e1 e1Var = this.f344341d;
        e1Var.n().setVisibility(8);
        e1Var.n().n();
        e1Var.f344192w = false;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f344341d.n().setAlpha(1.0f);
    }
}
