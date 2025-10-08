package com.tencent.mm.plugin.game.chatroom.view;

import android.view.View;
import com.tencent.mm.plugin.game.autogen.chatroom.Notification;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class r0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ Notification f130869d;

    /* renamed from: e */
    public final /* synthetic */ ChatRoomStateView f130870e;

    public r0(ChatRoomStateView chatRoomStateView, Notification notification) {
        this.f130870e = chatRoomStateView;
        this.f130869d = notification;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/chatroom/view/ChatRoomStateView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ChatRoomStateView chatRoomStateView = this.f130870e;
        chatRoomStateView.f130530t.c(0L, 0L);
        rg0.j1.d().g(new eu2.x(chatRoomStateView.f130525o, 3, this.f130869d.f130294id));
        ie0.a.h(this, "com/tencent/mm/plugin/game/chatroom/view/ChatRoomStateView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
