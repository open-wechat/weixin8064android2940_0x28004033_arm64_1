package uk2;

import android.animation.Animator;

/* loaded from: classes3.dex */
public final class q1 extends cv3.f {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s1 f373815e;

    public q1(s1 s1Var) {
        this.f373815e = s1Var;
    }

    @Override // cv3.f, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        s1 s1Var = this.f373815e;
        s1Var.f373834h.requestFocus();
        s1.a(s1Var);
    }
}
