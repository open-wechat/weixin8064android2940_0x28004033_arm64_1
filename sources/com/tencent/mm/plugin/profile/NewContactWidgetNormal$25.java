package com.tencent.mm.plugin.profile;

import com.tencent.mm.autogen.events.ChatroomMemberInviteerUpdatedEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import dl.g2;

/* loaded from: classes7.dex */
class NewContactWidgetNormal$25 extends IListener<ChatroomMemberInviteerUpdatedEvent> {

    /* renamed from: d */
    public final /* synthetic */ l f144576d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewContactWidgetNormal$25(l lVar, androidx.lifecycle.y yVar) {
        super(yVar);
        this.f144576d = lVar;
        this.__eventId = 896186802;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        ChatroomMemberInviteerUpdatedEvent chatroomMemberInviteerUpdatedEvent = (ChatroomMemberInviteerUpdatedEvent) iEvent;
        g2 g2Var = chatroomMemberInviteerUpdatedEvent.f51388g;
        m2.j("MicroMsg.NewContactWidgetNormal", "[ChatroomMemberInviterUpdatedEvent callback] username:%s inviter:%s", g2Var.f212895a, g2Var.f212896b);
        g2 g2Var2 = chatroomMemberInviteerUpdatedEvent.f51388g;
        if (x8.K0(g2Var2.f212895a) || !g2Var2.f212895a.equals(this.f144576d.f144802e.h1()) || x8.K0(g2Var2.f212896b)) {
            return false;
        }
        x3.h(new g0(this, chatroomMemberInviteerUpdatedEvent));
        return false;
    }
}
