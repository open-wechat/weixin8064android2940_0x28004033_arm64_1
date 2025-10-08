package com.tencent.mm.plugin.game.chatroom.view;

import android.view.View;
import com.tencent.mm.autogen.events.ChatRoomLocateInfoEvent;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomSeq;
import com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.Notification;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class q0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ Notification f130863d;

    /* renamed from: e */
    public final /* synthetic */ ChatRoomStateView f130864e;

    public q0(ChatRoomStateView chatRoomStateView, Notification notification) {
        this.f130864e = chatRoomStateView;
        this.f130863d = notification;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/chatroom/view/ChatRoomStateView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ChatRoomStateView chatRoomStateView = this.f130864e;
        if (!bu2.y.e(chatRoomStateView.f130525o).f18036a) {
            Notification notification = this.f130863d;
            JumpInfo jumpInfo = notification.jump_info;
            if (jumpInfo.jump_type != 3 || jumpInfo.chatroom_seq == null) {
                bu2.y.h(chatRoomStateView.f130517d, jumpInfo);
            } else {
                ChatRoomLocateInfoEvent chatRoomLocateInfoEvent = new ChatRoomLocateInfoEvent();
                ChatroomSeq chatroomSeq = notification.jump_info.chatroom_seq;
                int i16 = chatroomSeq.channel_id;
                dl.d2 d2Var = chatRoomLocateInfoEvent.f51385g;
                d2Var.f212546a = i16;
                d2Var.f212547b = chatroomSeq.seq;
                d2Var.f212548c = true;
                chatRoomLocateInfoEvent.e();
            }
            if (notification.click_after_close) {
                chatRoomStateView.f130530t.c(0L, 0L);
                rg0.j1.d().g(new eu2.x(chatRoomStateView.f130525o, 2, notification.f130294id));
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/game/chatroom/view/ChatRoomStateView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
