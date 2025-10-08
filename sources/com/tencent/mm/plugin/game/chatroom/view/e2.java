package com.tencent.mm.plugin.game.chatroom.view;

import android.animation.ValueAnimator;
import android.widget.LinearLayout;

/* loaded from: classes9.dex */
public class e2 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ GameChatCommentFooter f130690d;

    public e2(GameChatCommentFooter gameChatCommentFooter) {
        this.f130690d = gameChatCommentFooter;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        GameChatCommentFooter gameChatCommentFooter = this.f130690d;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) gameChatCommentFooter.f130541r.getLayoutParams();
        layoutParams.height = iIntValue;
        gameChatCommentFooter.f130541r.setLayoutParams(layoutParams);
    }
}
