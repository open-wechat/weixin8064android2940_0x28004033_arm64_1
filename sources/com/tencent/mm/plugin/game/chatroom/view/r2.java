package com.tencent.mm.plugin.game.chatroom.view;

import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomMsgPack;

/* loaded from: classes9.dex */
public class r2 implements j3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GameChatListView f130872a;

    public r2(GameChatListView gameChatListView) {
        this.f130872a = gameChatListView;
    }

    public void a(i3 i3Var) {
        GameChatListView gameChatListView = this.f130872a;
        gameChatListView.f130574v2 = false;
        long j16 = i3Var.f130760e.size() > 0 ? ((ChatroomMsgPack) i3Var.f130760e.get(0)).seq : 0L;
        com.tencent.mm.sdk.platformtools.m2.j("GameChatRoom.GameChatListView", "onTopLoadMore topSeq:%d", Long.valueOf(j16));
        rg0.j1.d().g(new eu2.e(gameChatListView.f130557e2, 0L, j16, 1, 0L, gameChatListView.f130558f2));
    }
}
