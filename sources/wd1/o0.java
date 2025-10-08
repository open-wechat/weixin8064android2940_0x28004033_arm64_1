package wd1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes8.dex */
public class o0 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f390718d;

    public o0(c1 c1Var) {
        this.f390718d = c1Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        c1 c1Var = this.f390718d;
        c1Var.f390623n.setAlpha(0.0f);
        c1Var.f390623n.setVisibility(0);
    }
}
