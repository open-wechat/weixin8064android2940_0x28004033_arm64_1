package com.tencent.mm.plugin.game.luggage.jsapi;

import com.tencent.mm.autogen.events.SetGameTabEvent;
import com.tencent.mm.ipcinvoker.type.IPCString;

@ve0.a
/* loaded from: classes6.dex */
class v4 implements com.tencent.mm.ipcinvoker.j {
    private v4() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        SetGameTabEvent setGameTabEvent = new SetGameTabEvent();
        setGameTabEvent.f52107g.f214780a = ((IPCString) obj).f64406d;
        setGameTabEvent.e();
    }
}
