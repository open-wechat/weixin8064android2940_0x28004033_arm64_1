package com.tencent.mm.plugin.game.chatroom.view;

import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomPanel;

/* loaded from: classes9.dex */
public final class l0 implements tw4.z1 {

    /* renamed from: a */
    public final /* synthetic */ ChatRoomPanelController f130809a;

    public l0(ChatRoomPanelController chatRoomPanelController) {
        this.f130809a = chatRoomPanelController;
    }

    @Override // tw4.z1
    public final void a(int i16, int i17, boolean z16) {
        ChatroomPanel chatroomPanel;
        ChatRoomPanelController chatRoomPanelController = this.f130809a;
        chatRoomPanelController.f130513g.f256108b.setSelectedDot(i17);
        if (chatRoomPanelController.f130516m.get(Integer.valueOf(i17)) != null || (chatroomPanel = chatRoomPanelController.f130514h) == null) {
            return;
        }
        chatRoomPanelController.a(i17, chatroomPanel);
    }
}
