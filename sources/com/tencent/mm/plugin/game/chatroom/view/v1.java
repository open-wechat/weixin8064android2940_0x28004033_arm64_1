package com.tencent.mm.plugin.game.chatroom.view;

import android.animation.Animator;
import android.view.ViewGroup;

/* loaded from: classes9.dex */
public class v1 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y1 f130917d;

    public v1(y1 y1Var) {
        this.f130917d = y1Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        y1 y1Var = this.f130917d;
        ViewGroup.LayoutParams layoutParams = y1Var.f130953d.f130539p.getLayoutParams();
        GameChatCommentFooter gameChatCommentFooter = y1Var.f130953d;
        layoutParams.width = gameChatCommentFooter.f130549z;
        gameChatCommentFooter.f130539p.setLayoutParams(layoutParams);
        y1Var.f130953d.f130539p.setAlpha(1.0f);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        y1 y1Var = this.f130917d;
        y1Var.f130953d.f130539p.setVisibility(0);
        ViewGroup.LayoutParams layoutParams = y1Var.f130953d.f130539p.getLayoutParams();
        GameChatCommentFooter gameChatCommentFooter = y1Var.f130953d;
        layoutParams.width = gameChatCommentFooter.f130549z;
        gameChatCommentFooter.f130539p.setLayoutParams(layoutParams);
        y1Var.f130953d.f130539p.setAlpha(1.0f);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f130917d.f130953d.f130539p.setVisibility(0);
    }
}
