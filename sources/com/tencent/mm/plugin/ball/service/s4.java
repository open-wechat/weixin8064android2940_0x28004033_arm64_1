package com.tencent.mm.plugin.ball.service;

import android.animation.Animator;

/* loaded from: classes13.dex */
public class s4 extends k75.a {
    public s4(m4 m4Var) {
    }

    @Override // k75.a
    public void a(Animator animator) {
        super.a(animator);
    }

    @Override // k75.a, android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        b(animation);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        super.onAnimationStart(animator);
    }
}
