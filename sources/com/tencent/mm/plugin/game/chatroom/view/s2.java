package com.tencent.mm.plugin.game.chatroom.view;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class s2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameChatListView f130876d;

    public s2(GameChatListView gameChatListView) {
        this.f130876d = gameChatListView;
    }

    @Override // java.lang.Runnable
    public void run() {
        GameChatListView gameChatListView = this.f130876d;
        if (gameChatListView.f130567o2.getTag() != null) {
            View view = gameChatListView.f130567o2;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/game/chatroom/view/GameChatListView$4", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/game/chatroom/view/GameChatListView$4", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            gameChatListView.f130567o2.setTag(null);
        }
    }
}
