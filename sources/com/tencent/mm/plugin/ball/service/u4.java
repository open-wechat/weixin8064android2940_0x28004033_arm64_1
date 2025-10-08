package com.tencent.mm.plugin.ball.service;

import android.animation.Animator;

/* loaded from: classes13.dex */
public class u4 extends k75.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k75.a f87829d;

    public u4(m4 m4Var, k75.a aVar) {
        this.f87829d = aVar;
    }

    @Override // k75.a, android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        a(animation);
        k75.a aVar = this.f87829d;
        if (aVar != null) {
            aVar.onAnimationCancel(animation);
        }
    }

    @Override // k75.a, android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        b(animation);
        k75.a aVar = this.f87829d;
        if (aVar != null) {
            aVar.onAnimationEnd(animation);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public void onAnimationPause(Animator animator) {
        super.onAnimationPause(animator);
        k75.a aVar = this.f87829d;
        if (aVar != null) {
            aVar.onAnimationPause(animator);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        super.onAnimationRepeat(animator);
        k75.a aVar = this.f87829d;
        if (aVar != null) {
            aVar.onAnimationRepeat(animator);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public void onAnimationResume(Animator animator) {
        super.onAnimationResume(animator);
        k75.a aVar = this.f87829d;
        if (aVar != null) {
            aVar.onAnimationResume(animator);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        super.onAnimationStart(animator);
        k75.a aVar = this.f87829d;
        if (aVar != null) {
            aVar.onAnimationStart(animator);
        }
    }
}
