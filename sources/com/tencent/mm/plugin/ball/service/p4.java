package com.tencent.mm.plugin.ball.service;

import android.animation.Animator;

/* loaded from: classes13.dex */
public class p4 extends k75.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o4 f87796d;

    public p4(o4 o4Var) {
        this.f87796d = o4Var;
    }

    @Override // k75.a, android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        a(animator);
        o4 o4Var = this.f87796d;
        zh1.x xVar = o4Var.f87792b.f87724h;
        if (xVar != null) {
            xVar.q0(true);
        }
        o4Var.f87792b.f87776n.q(true);
    }

    @Override // k75.a, android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        b(animator);
        o4 o4Var = this.f87796d;
        zh1.x xVar = o4Var.f87792b.f87724h;
        if (xVar != null) {
            xVar.q0(true);
        }
        o4Var.f87792b.f87776n.q(false);
    }
}
