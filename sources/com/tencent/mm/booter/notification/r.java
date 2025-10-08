package com.tencent.mm.booter.notification;

import com.tencent.mm.autogen.events.DynamicConfigUpdatedEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;

/* loaded from: classes7.dex */
public final class r extends com.tencent.mm.sdk.event.n {
    public r() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        DynamicConfigUpdatedEvent event = (DynamicConfigUpdatedEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        if (!j1.a() || j1.s(eo4.e.class) == null) {
            return false;
        }
        String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("BizServiceMuteWhitelist");
        if (strD == null) {
            strD = "";
        }
        mh0.g gVar = mh0.g.f304931a;
        if (strD.equals(gVar.b("MXM_DynaCfg_BizServiceMuteWhitelist", ""))) {
            return false;
        }
        gVar.h("MXM_DynaCfg_BizServiceMuteWhitelist", strD);
        m2.j("MicroMsg.LightPushDynamicConfigUpdated", "update_MXM_DynaCfg_BizServiceMuteWhitelist", null);
        return false;
    }
}
