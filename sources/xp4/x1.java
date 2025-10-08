package xp4;

import android.animation.Animator;

/* loaded from: classes7.dex */
public class x1 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d2 f426172d;

    public x1(y1 y1Var, d2 d2Var) {
        this.f426172d = d2Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        d2 d2Var = this.f426172d;
        if (d2Var != null) {
            d2Var.a();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        d2 d2Var = this.f426172d;
        if (d2Var != null) {
            d2Var.a();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
