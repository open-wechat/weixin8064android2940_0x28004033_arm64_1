package com.tencent.mm.chatroom.plugin.listener;

import com.tencent.mm.autogen.events.RevokeNativeMsgEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.es;

/* loaded from: classes7.dex */
public class k0 extends com.tencent.mm.sdk.event.n {
    public k0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        RevokeNativeMsgEvent revokeNativeMsgEvent = (RevokeNativeMsgEvent) iEvent;
        if (!(revokeNativeMsgEvent instanceof RevokeNativeMsgEvent)) {
            return false;
        }
        es esVar = revokeNativeMsgEvent.f52061g;
        m2.j("MicroMsg.RevokeNativeMessageListener", "RevokeNativeMsgEvent recall result:%s", km.j0.g(esVar.f212741a, esVar.f212743c));
        return false;
    }
}
