package com.tencent.mm.plugin.game.chatroom.view;

import android.animation.Animator;

/* loaded from: classes9.dex */
public class x1 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y1 f130937d;

    public x1(y1 y1Var) {
        this.f130937d = y1Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.f130937d.f130953d.f130539p.setVisibility(8);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f130937d.f130953d.f130539p.setVisibility(8);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f130937d.f130953d.f130539p.setVisibility(0);
    }
}
