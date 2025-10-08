package com.tencent.mm.plugin.profile;

import android.content.res.Resources;
import com.tencent.mm.autogen.events.ChatroomMemberInviteerUpdatedEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import nt0.w6;
import nt0.x7;

/* loaded from: classes7.dex */
public class g0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatroomMemberInviteerUpdatedEvent f144618d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ NewContactWidgetNormal$25 f144619e;

    public g0(NewContactWidgetNormal$25 newContactWidgetNormal$25, ChatroomMemberInviteerUpdatedEvent chatroomMemberInviteerUpdatedEvent) {
        this.f144619e = newContactWidgetNormal$25;
        this.f144618d = chatroomMemberInviteerUpdatedEvent;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        ChatroomMemberInviteerUpdatedEvent chatroomMemberInviteerUpdatedEvent = this.f144618d;
        String str = chatroomMemberInviteerUpdatedEvent.f51388g.f212896b;
        NewContactWidgetNormal$25 newContactWidgetNormal$25 = this.f144619e;
        newContactWidgetNormal$25.f144576d.f144801d.getIntent().putExtra("inviteer", str);
        String strE = j1.e(newContactWidgetNormal$25.f144576d.f144810p, chatroomMemberInviteerUpdatedEvent.f51388g.f212896b);
        m2.j("MicroMsg.NewContactWidgetNormal", "[ChatroomMemberInviterUpdatedEvent callback] inviter:%s inviterDisplayName:%s", str, strE);
        if (!x8.K0(strE)) {
            l lVar = newContactWidgetNormal$25.f144576d;
            lVar.t(lVar.f144803f, lVar.f144801d, str, strE, lVar.f144802e, lVar.f144810p);
        } else {
            ((LinkedList) newContactWidgetNormal$25.f144576d.f144814t).add(str);
            ((w6) x7.a()).a(str, "", new f0(this, str));
        }
    }
}
