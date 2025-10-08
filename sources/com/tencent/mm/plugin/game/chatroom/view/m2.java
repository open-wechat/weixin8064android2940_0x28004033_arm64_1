package com.tencent.mm.plugin.game.chatroom.view;

import android.view.KeyEvent;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes7.dex */
public class m2 implements com.tencent.mm.pluginsdk.ui.k0 {

    /* renamed from: a */
    public final /* synthetic */ GameChatCommentFooter f130832a;

    public m2(GameChatCommentFooter gameChatCommentFooter) {
        this.f130832a = gameChatCommentFooter;
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void a(String str) {
        StringBuilder sb6 = new StringBuilder();
        GameChatCommentFooter gameChatCommentFooter = this.f130832a;
        sb6.append(gameChatCommentFooter.f130536m.getText().toString());
        sb6.append(str);
        if (com.tencent.mm.ui.tools.q3.e(sb6.toString(), com.tencent.mm.ui.tools.o3.MODE_CHINESE_AS_2) <= 1000) {
            gameChatCommentFooter.f130536m.m(str);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void b() {
        GameChatCommentFooter gameChatCommentFooter = this.f130832a;
        MMEditText mMEditText = gameChatCommentFooter.f130536m;
        if (mMEditText == null || mMEditText.getInputConnection() == null) {
            return;
        }
        gameChatCommentFooter.f130536m.getInputConnection().sendKeyEvent(new KeyEvent(0, 67));
        gameChatCommentFooter.f130536m.getInputConnection().sendKeyEvent(new KeyEvent(1, 67));
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void c(boolean z16) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void d() {
    }
}
