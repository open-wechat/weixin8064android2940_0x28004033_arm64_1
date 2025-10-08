package com.tencent.mm.plugin.ball.service;

import android.animation.Animator;

/* loaded from: classes13.dex */
public class t4 extends k75.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f87827d;

    public t4(m4 m4Var, Runnable runnable) {
        this.f87827d = runnable;
    }

    @Override // k75.a, android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        a(animator);
        Runnable runnable = this.f87827d;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // k75.a, android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        b(animator);
        Runnable runnable = this.f87827d;
        if (runnable != null) {
            runnable.run();
        }
    }
}
