package com.tencent.mm.plugin.game.chatroom.view;

import android.animation.Animator;
import android.widget.LinearLayout;

/* loaded from: classes9.dex */
public class s1 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameChatCommentFooter f130875d;

    public s1(GameChatCommentFooter gameChatCommentFooter) {
        this.f130875d = gameChatCommentFooter;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        GameChatCommentFooter gameChatCommentFooter = this.f130875d;
        gameChatCommentFooter.f130541r.setVisibility(8);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) gameChatCommentFooter.f130541r.getLayoutParams();
        layoutParams.height = gameChatCommentFooter.f130546w;
        gameChatCommentFooter.f130541r.setLayoutParams(layoutParams);
        gameChatCommentFooter.setFooterVisibilityImpl(8);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f130875d.f130541r.setVisibility(0);
    }
}
