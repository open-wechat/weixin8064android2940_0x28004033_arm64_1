package com.tencent.mm.plugin.game.chatroom.view;

import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class e0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatRoomListView f130671d;

    public e0(ChatRoomListView chatRoomListView) {
        this.f130671d = chatRoomListView;
    }

    @Override // java.lang.Runnable
    public void run() {
        ChatRoomListView chatRoomListView = this.f130671d;
        chatRoomListView.f130496b2 = chatRoomListView.f130495a2.getHeight();
        int height = chatRoomListView.getHeight();
        int iComputeVerticalScrollExtent = chatRoomListView.computeVerticalScrollExtent();
        int iComputeVerticalScrollRange = chatRoomListView.computeVerticalScrollRange();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatRoomListView", "mMinFooterHeight:%d, listViewHeight:%d, extentHeight:%d, rangeHeight:%d", Integer.valueOf(chatRoomListView.f130496b2), Integer.valueOf(height), Integer.valueOf(iComputeVerticalScrollExtent), Integer.valueOf(iComputeVerticalScrollRange));
        int i16 = ((iComputeVerticalScrollExtent - iComputeVerticalScrollRange) - chatRoomListView.f130496b2) / 2;
        if (i16 > 0) {
            ChatRoomFooterView chatRoomFooterView = chatRoomListView.f130495a2;
            View view = chatRoomFooterView.f130487n;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/game/chatroom/view/ChatRoomFooterView", "extendEmptyLayout", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/game/chatroom/view/ChatRoomFooterView", "extendEmptyLayout", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) chatRoomFooterView.f130487n.getLayoutParams();
            layoutParams.topMargin += i16;
            layoutParams.bottomMargin += i16;
            chatRoomFooterView.f130487n.setLayoutParams(layoutParams);
        }
    }
}
