package uj;

import android.animation.Animator;

/* loaded from: classes13.dex */
public class n implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ o f373384d;

    public n(o oVar) {
        this.f373384d = oVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.f373384d.f373358a = true;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f373384d.f373358a = true;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f373384d.f373358a = false;
    }
}
