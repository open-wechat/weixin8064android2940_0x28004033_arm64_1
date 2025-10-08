package com.tencent.mm.chatroom.plugin.listener;

import com.tencent.mm.autogen.events.NotifyGroupToolsResetEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.sl;

/* loaded from: classes7.dex */
public class e0 extends com.tencent.mm.sdk.event.n {
    public e0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        NotifyGroupToolsResetEvent notifyGroupToolsResetEvent = (NotifyGroupToolsResetEvent) iEvent;
        if ((notifyGroupToolsResetEvent instanceof NotifyGroupToolsResetEvent) && notifyGroupToolsResetEvent.f51893g.f214103a != null) {
            rm.i iVarGa = ((nm.j) bv4.n0.c(nm.j.class)).ga();
            sl slVar = notifyGroupToolsResetEvent.f51893g;
            rm.h hVarX0 = iVarGa.x0(slVar.f214103a.V0());
            if (hVarX0 == null || hVarX0.field_queryState == 0) {
                slVar.f214103a.V0();
            } else {
                hVarX0.field_queryState = 0;
                m2.j("MicroMsg.NotifyGroupToolsResetListener", "NotifyGroupToolsResetEvent(%s) result:%s", slVar.f214103a.V0(), Boolean.valueOf(((nm.j) bv4.n0.c(nm.j.class)).ga().update(hVarX0, new String[0])));
            }
        }
        return false;
    }
}
