package com.tencent.mm.plugin.game.ui.chat_tab;

import android.os.Bundle;
import com.tencent.mm.autogen.events.GetUnreadGameMsgCountEvent;
import dl.vg;

/* loaded from: classes6.dex */
public class g1 implements com.tencent.mm.ipcinvoker.r {
    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        Bundle bundle = (Bundle) obj;
        if (bundle != null) {
            int i16 = bundle.getInt("msg_unread_count");
            int i17 = bundle.getInt("notify_unread_count");
            boolean z16 = bundle.getBoolean("has_chat_room_unread_msg");
            boolean z17 = bundle.getBoolean("bottom_red_dot");
            int i18 = bundle.getInt("game_life_unread_count");
            GetUnreadGameMsgCountEvent getUnreadGameMsgCountEvent = new GetUnreadGameMsgCountEvent();
            vg vgVar = getUnreadGameMsgCountEvent.f51766g;
            vgVar.f214354a = i16;
            vgVar.f214355b = i17;
            vgVar.f214356c = i18;
            vgVar.f214357d = z16;
            vgVar.f214358e = z17;
            getUnreadGameMsgCountEvent.e();
        }
    }
}
