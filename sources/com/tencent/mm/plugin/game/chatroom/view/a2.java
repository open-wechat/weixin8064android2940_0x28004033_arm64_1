package com.tencent.mm.plugin.game.chatroom.view;

import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class a2 implements a45.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameChatCommentFooter f130617d;

    public a2(GameChatCommentFooter gameChatCommentFooter) {
        this.f130617d = gameChatCommentFooter;
    }

    @Override // a45.e
    public void K5(String str) {
        this.f130617d.f130537n.setVisibility(8);
    }

    @Override // a45.e
    public void f1(String str) {
        int iB = com.tencent.mm.ui.tools.q3.b(1000, str);
        GameChatCommentFooter gameChatCommentFooter = this.f130617d;
        if (iB > 5) {
            gameChatCommentFooter.f130537n.setVisibility(8);
            return;
        }
        gameChatCommentFooter.f130537n.setText(String.valueOf(iB));
        gameChatCommentFooter.f130537n.setTextColor(gameChatCommentFooter.getResources().getColor(R.color.BW_100_Alpha_0_5));
        gameChatCommentFooter.f130537n.setVisibility(0);
    }

    @Override // a45.e
    public void z0(String str) {
        GameChatCommentFooter gameChatCommentFooter = this.f130617d;
        gameChatCommentFooter.f130537n.setText(com.tencent.mm.ui.tools.q3.b(1000, str));
        gameChatCommentFooter.f130537n.setTextColor(gameChatCommentFooter.getResources().getColor(R.color.f35373ac));
        gameChatCommentFooter.f130537n.setVisibility(0);
    }
}
