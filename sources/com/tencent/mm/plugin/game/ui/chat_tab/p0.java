package com.tencent.mm.plugin.game.ui.chat_tab;

import com.tencent.mm.autogen.events.GameLifecycleNotifyEvent;
import com.tencent.mm.ipcinvoker.type.IPCInteger;
import dl.re;

@ve0.a
/* loaded from: classes6.dex */
class p0 implements com.tencent.mm.ipcinvoker.j {
    private p0() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        int i16 = ((IPCInteger) obj).f64404d;
        GameLifecycleNotifyEvent gameLifecycleNotifyEvent = new GameLifecycleNotifyEvent();
        re reVar = gameLifecycleNotifyEvent.f51710g;
        reVar.f213990a = "com.tencent.mm.game.ACTION_EXIT";
        reVar.f213991b = i16;
        gameLifecycleNotifyEvent.e();
    }
}
