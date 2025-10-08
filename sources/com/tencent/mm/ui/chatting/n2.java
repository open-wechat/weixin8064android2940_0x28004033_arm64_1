package com.tencent.mm.ui.chatting;

import android.animation.Animator;

/* loaded from: classes10.dex */
public class n2 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChattingAnimFrame f189774d;

    public n2(ChattingAnimFrame chattingAnimFrame) {
        this.f189774d = chattingAnimFrame;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingAnimFrame", "onAnimationEnd: luckBag", null);
        ChattingAnimFrame chattingAnimFrame = this.f189774d;
        if (chattingAnimFrame.Q) {
            chattingAnimFrame.d();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingAnimFrame", "onAnimationStart: luckyBag", null);
        ChattingAnimFrame chattingAnimFrame = this.f189774d;
        if (chattingAnimFrame.K == 1) {
            chattingAnimFrame.G = chattingAnimFrame.f186568i * chattingAnimFrame.C;
            chattingAnimFrame.H = -chattingAnimFrame.L;
        }
    }
}
