package com.tencent.mm.plugin.game.chatroom.view;

/* loaded from: classes9.dex */
public class h2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f130738d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ GameChatCommentFooter f130739e;

    public h2(GameChatCommentFooter gameChatCommentFooter, boolean z16) {
        this.f130739e = gameChatCommentFooter;
        this.f130738d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = this.f130738d;
        GameChatCommentFooter gameChatCommentFooter = this.f130739e;
        if (!z16) {
            gameChatCommentFooter.f130541r.setVisibility(0);
        } else {
            int i16 = GameChatCommentFooter.N;
            gameChatCommentFooter.k();
        }
    }
}
