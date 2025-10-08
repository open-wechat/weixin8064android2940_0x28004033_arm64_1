package cv3;

import android.animation.Animator;

/* loaded from: classes4.dex */
public abstract class f implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public boolean f206450d = true;

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.f206450d = true;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        this.f206450d = false;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f206450d = false;
    }
}
