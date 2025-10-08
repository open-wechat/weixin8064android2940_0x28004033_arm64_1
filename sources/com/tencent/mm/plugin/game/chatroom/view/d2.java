package com.tencent.mm.plugin.game.chatroom.view;

/* loaded from: classes9.dex */
public class d2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f130662d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f130663e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ GameChatCommentFooter f130664f;

    public d2(GameChatCommentFooter gameChatCommentFooter, int i16, boolean z16) {
        this.f130664f = gameChatCommentFooter;
        this.f130662d = i16;
        this.f130663e = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = this.f130662d;
        GameChatCommentFooter gameChatCommentFooter = this.f130664f;
        gameChatCommentFooter.setFooterVisibilityImpl(i16);
        q2 q2Var = gameChatCommentFooter.C;
        if (q2Var != null) {
            q2Var.c(this.f130663e);
        }
    }
}
