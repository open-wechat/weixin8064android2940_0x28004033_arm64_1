package com.tencent.mm.plugin.ball.service;

import android.animation.Animator;

/* loaded from: classes13.dex */
public class n4 extends k75.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m4 f87789d;

    public n4(m4 m4Var) {
        this.f87789d = m4Var;
    }

    @Override // k75.a, android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        a(animator);
        this.f87789d.f87776n.q(true);
    }

    @Override // k75.a, android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        b(animator);
        this.f87789d.f87776n.q(false);
    }
}
