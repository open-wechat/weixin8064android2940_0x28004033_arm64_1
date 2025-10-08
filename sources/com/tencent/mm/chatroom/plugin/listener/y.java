package com.tencent.mm.chatroom.plugin.listener;

import com.tencent.mm.autogen.events.GetChatRoomInfoDetailEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.jf;

/* loaded from: classes7.dex */
public class y extends com.tencent.mm.sdk.event.n {
    public y() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        GetChatRoomInfoDetailEvent getChatRoomInfoDetailEvent = (GetChatRoomInfoDetailEvent) iEvent;
        if (!(getChatRoomInfoDetailEvent instanceof GetChatRoomInfoDetailEvent) || x8.K0(getChatRoomInfoDetailEvent.f51728g.f213277a)) {
            return false;
        }
        s80.e eVar = (s80.e) bv4.n0.c(s80.e.class);
        jf jfVar = getChatRoomInfoDetailEvent.f51728g;
        ((r80.e) eVar).aa(jfVar.f213277a).m(jfVar.f213277a).b();
        m2.j("MicroMsg.GetChatRoomInfoDetailListener", "getChatRoomInfoDetailListener roomname:%s", jfVar.f213277a);
        return false;
    }
}
