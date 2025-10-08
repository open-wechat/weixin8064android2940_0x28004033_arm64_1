package wd1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes10.dex */
public class s1 extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ Runnable f390747d;

    /* renamed from: e */
    public final /* synthetic */ u1 f390748e;

    public s1(u1 u1Var, Runnable runnable) {
        this.f390748e = u1Var;
        this.f390747d = runnable;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.f390748e.f390759c = null;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        Runnable runnable = this.f390747d;
        if (runnable != null) {
            runnable.run();
        }
        this.f390748e.f390759c = null;
    }
}
