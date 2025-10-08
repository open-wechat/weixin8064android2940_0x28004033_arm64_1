package com.tencent.mm.plugin.game.chatroom.view;

/* loaded from: classes9.dex */
public class b2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameChatCommentFooter f130638d;

    public b2(GameChatCommentFooter gameChatCommentFooter) {
        this.f130638d = gameChatCommentFooter;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f130638d.f130532f.showVKB();
    }
}
