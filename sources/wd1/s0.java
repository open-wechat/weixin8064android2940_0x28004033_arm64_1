package wd1;

import android.animation.Animator;

/* loaded from: classes4.dex */
public class s0 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f390745d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c1 f390746e;

    public s0(c1 c1Var, Runnable runnable) {
        this.f390746e = c1Var;
        this.f390745d = runnable;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f390746e.a();
        this.f390745d.run();
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
