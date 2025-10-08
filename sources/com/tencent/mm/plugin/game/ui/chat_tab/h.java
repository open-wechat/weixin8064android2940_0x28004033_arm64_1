package com.tencent.mm.plugin.game.ui.chat_tab;

import android.os.Bundle;

/* loaded from: classes9.dex */
public class h implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ ChatRoomTabUI f132831d;

    public h(ChatRoomTabUI chatRoomTabUI) {
        this.f132831d = chatRoomTabUI;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        Bundle bundle = (Bundle) obj;
        if (bundle != null) {
            this.f132831d.f132666t = bundle.getInt("msg_unread_count");
            this.f132831d.f132667u = bundle.getInt("notify_unread_count");
            this.f132831d.f132668v = bundle.getInt("game_life_unread_count");
            this.f132831d.f132669w = bundle.getBoolean("has_chat_room_unread_msg");
            ((rd5.t0) rd5.t0.f344539d).B(new g(this));
        }
    }
}
