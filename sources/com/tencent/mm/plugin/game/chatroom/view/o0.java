package com.tencent.mm.plugin.game.chatroom.view;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public class o0 implements d4 {

    /* renamed from: d */
    public final /* synthetic */ ChatRoomStateView f130843d;

    public o0(ChatRoomStateView chatRoomStateView) {
        this.f130843d = chatRoomStateView;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        ChatRoomStateView chatRoomStateView = this.f130843d;
        if (!x8.K0(chatRoomStateView.f130528r)) {
            chatRoomStateView.a();
            return true;
        }
        chatRoomStateView.f130524n.setText("");
        chatRoomStateView.f130524n.setVisibility(8);
        return true;
    }
}
