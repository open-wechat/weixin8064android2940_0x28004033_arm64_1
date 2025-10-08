package com.tencent.mm.plugin.game.chatroom.view;

import android.view.View;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomJumpDetail;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class y implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatroomJumpDetail f130948d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ChatRoomFooterView f130949e;

    public y(ChatRoomFooterView chatRoomFooterView, ChatroomJumpDetail chatroomJumpDetail) {
        this.f130949e = chatRoomFooterView;
        this.f130948d = chatroomJumpDetail;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/chatroom/view/ChatRoomFooterView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ChatRoomFooterView chatRoomFooterView = this.f130949e;
        int iH = bu2.y.h(chatRoomFooterView.f130480d, this.f130948d.jump_info);
        com.tencent.mm.game.report.g.f64197a.k(1003L, 3L, iH != 1 ? iH != 2 ? iH != 3 ? -1L : 28L : 7L : 6L, 0L, chatRoomFooterView.f130490q, chatRoomFooterView.f130489p, "", "", "");
        ie0.a.h(this, "com/tencent/mm/plugin/game/chatroom/view/ChatRoomFooterView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
