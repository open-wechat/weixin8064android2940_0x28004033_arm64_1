package com.tencent.mm.chatroom.plugin.listener;

import com.tencent.mm.autogen.events.RevokeMsgEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.ds;

/* loaded from: classes7.dex */
public class n0 extends com.tencent.mm.sdk.event.n {
    public n0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        RevokeMsgEvent revokeMsgEvent = (RevokeMsgEvent) iEvent;
        if (!(revokeMsgEvent instanceof RevokeMsgEvent)) {
            return false;
        }
        ds dsVar = revokeMsgEvent.f52060g;
        m2.j("MicroMsg.RevokeReceiveMessageListener", "RevokeMsgEvent recall result:%s", km.j0.g(dsVar.f212649a, dsVar.f212651c.V0()));
        return false;
    }
}
