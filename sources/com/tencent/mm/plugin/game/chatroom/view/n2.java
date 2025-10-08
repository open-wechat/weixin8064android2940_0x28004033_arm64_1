package com.tencent.mm.plugin.game.chatroom.view;

import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.pluginsdk.ui.chat.i8;

/* loaded from: classes9.dex */
public class n2 implements i8 {

    /* renamed from: a */
    public final /* synthetic */ GameChatCommentFooter f130835a;

    public n2(GameChatCommentFooter gameChatCommentFooter) {
        this.f130835a = gameChatCommentFooter;
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.i8
    public void a(boolean z16, int i16) {
        this.f130835a.f130531J = z16;
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.i8
    public void b(IEmojiInfo iEmojiInfo) {
        q2 q2Var = this.f130835a.C;
        if (q2Var != null) {
            q2Var.d(iEmojiInfo);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.i8
    public void c() {
    }
}
