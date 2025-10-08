package com.tencent.mm.plugin.game.chatroom.view;

import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.pluginsdk.ui.chat.p7;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes9.dex */
public class o2 implements p7 {

    /* renamed from: a */
    public final /* synthetic */ GameChatCommentFooter f130844a;

    public o2(GameChatCommentFooter gameChatCommentFooter) {
        this.f130844a = gameChatCommentFooter;
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.p7
    public void clear() {
        GameChatCommentFooter gameChatCommentFooter = this.f130844a;
        MMEditText mMEditText = gameChatCommentFooter.f130536m;
        if (mMEditText != null) {
            mMEditText.setText("");
            ChatFooterPanel chatFooterPanel = gameChatCommentFooter.f130541r;
            if (chatFooterPanel != null) {
                chatFooterPanel.setToSendText("");
            }
        }
    }
}
