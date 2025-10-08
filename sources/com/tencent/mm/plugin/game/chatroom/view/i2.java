package com.tencent.mm.plugin.game.chatroom.view;

/* loaded from: classes9.dex */
public class i2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f130757d;

    /* renamed from: e */
    public final /* synthetic */ GameChatCommentFooter f130758e;

    public i2(GameChatCommentFooter gameChatCommentFooter, boolean z16) {
        this.f130758e = gameChatCommentFooter;
        this.f130757d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f130757d) {
            int i16 = GameChatCommentFooter.N;
            this.f130758e.g();
        }
    }
}
