package com.tencent.mm.plugin.game.chatroom.view;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class w2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f130927d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ GameChatListView f130928e;

    public w2(GameChatListView gameChatListView, int i16) {
        this.f130928e = gameChatListView;
        this.f130927d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        GameChatListView gameChatListView = this.f130928e;
        LinearLayoutManager linearLayoutManager = gameChatListView.f130572t2;
        int i16 = this.f130927d;
        View viewFindViewByPosition = linearLayoutManager.findViewByPosition(i16);
        if (viewFindViewByPosition != null) {
            int measuredHeight = gameChatListView.getMeasuredHeight() - viewFindViewByPosition.getMeasuredHeight();
            LinearLayoutManager linearLayoutManager2 = gameChatListView.f130572t2;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(measuredHeight));
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(linearLayoutManager2, arrayList.toArray(), "com/tencent/mm/plugin/game/chatroom/view/GameChatListView$7", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            linearLayoutManager2.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
            ie0.a.f(linearLayoutManager2, "com/tencent/mm/plugin/game/chatroom/view/GameChatListView$7", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        }
    }
}
