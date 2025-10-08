package com.tencent.mm.plugin.game.luggage.jsapi;

import android.os.Bundle;

@ve0.a
/* loaded from: classes3.dex */
class m5 implements com.tencent.mm.ipcinvoker.j {
    private m5() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        Bundle bundle = (Bundle) obj;
        int i16 = bundle.getInt("chatVcSelectTab");
        String string = bundle.getString("game_msg_ui_from_msgid");
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.GAME_ENTRANCE_MSG_TAB_TYPE_INT_SYNC, Integer.valueOf(i16));
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.GAME_INTERACTIVE_MSG_ID_STRING_SYNC, string);
        rVar.a(new Bundle());
    }
}
