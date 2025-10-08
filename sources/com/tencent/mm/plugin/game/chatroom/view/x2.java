package com.tencent.mm.plugin.game.chatroom.view;

import java.util.Iterator;

/* loaded from: classes9.dex */
public class x2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameChatListView f130938d;

    public x2(GameChatListView gameChatListView) {
        this.f130938d = gameChatListView;
    }

    @Override // java.lang.Runnable
    public void run() {
        k3 k3Var;
        GameChatListView gameChatListView = this.f130938d;
        if (gameChatListView.A2.size() == 0) {
            return;
        }
        Iterator it = gameChatListView.A2.iterator();
        while (true) {
            if (!it.hasNext()) {
                k3Var = null;
                break;
            } else {
                k3Var = (k3) it.next();
                if (!k3Var.f130797b) {
                    break;
                }
            }
        }
        if (k3Var != null) {
            gameChatListView.setNoticeTag(k3Var);
        }
    }
}
