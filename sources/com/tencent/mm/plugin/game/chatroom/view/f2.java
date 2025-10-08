package com.tencent.mm.plugin.game.chatroom.view;

import android.animation.Animator;

/* loaded from: classes9.dex */
public class f2 implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ GameChatCommentFooter f130701d;

    public f2(GameChatCommentFooter gameChatCommentFooter) {
        this.f130701d = gameChatCommentFooter;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        GameChatCommentFooter gameChatCommentFooter = this.f130701d;
        gameChatCommentFooter.f130541r.setVisibility(0);
        q2 q2Var = gameChatCommentFooter.C;
        if (q2Var != null) {
            q2Var.b();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f130701d.f130541r.setVisibility(0);
    }
}
