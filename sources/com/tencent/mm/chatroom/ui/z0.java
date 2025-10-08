package com.tencent.mm.chatroom.ui;

import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.autogen.events.SetLocalQQMobileEvent;
import com.tencent.mm.autogen.mmdata.rpt.OpenIMChatRoomLogStruct;
import com.tencent.mm.pluginsdk.ui.applet.ContactListExpandPreference;
import dl.au;

/* loaded from: classes7.dex */
public class z0 implements xp4.c2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ChatroomInfoUI f61643a;

    public z0(ChatroomInfoUI chatroomInfoUI) {
        this.f61643a = chatroomInfoUI;
    }

    @Override // xp4.c2
    public void a(ViewGroup viewGroup, View view, int i16) throws ClassNotFoundException {
        boolean z16 = ChatroomInfoUI.Y;
        this.f61643a.U6();
    }

    @Override // xp4.c2
    public void b(ViewGroup viewGroup, View view, int i16) {
    }

    @Override // xp4.c2
    public void c(ViewGroup viewGroup, View view, int i16) {
        boolean z16 = ChatroomInfoUI.Y;
        this.f61643a.T6();
    }

    @Override // xp4.c2
    public void d(ViewGroup viewGroup, View view, int i16) {
        ContactListExpandPreference contactListExpandPreference = this.f61643a.f60775t;
        if (contactListExpandPreference != null) {
            contactListExpandPreference.V();
        }
    }

    @Override // xp4.c2
    public void e(ViewGroup viewGroup, View view, int i16) {
        com.tencent.mm.storage.e2 e2Var;
        ChatroomInfoUI chatroomInfoUI = this.f61643a;
        String strC = zw.a.c(chatroomInfoUI.f60775t, i16);
        String strB = zw.a.b(chatroomInfoUI.f60775t, i16);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (strB == null) {
            strB = "";
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(strB)) {
            rg0.j1.i();
            com.tencent.mm.storage.v9 v9VarG0 = ((com.tencent.mm.storage.x9) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ra()).G0(strC);
            if (v9VarG0 != null && !com.tencent.mm.sdk.platformtools.x8.K0(v9VarG0.field_encryptUsername)) {
                strB = v9VarG0.field_conRemark;
            }
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(strC)) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("Contact_User", strC);
        intent.putExtra("Contact_RemarkName", strB);
        if (chatroomInfoUI.f60768m && (e2Var = chatroomInfoUI.G) != null) {
            intent.putExtra("Contact_RoomNickname", e2Var.I0(strC));
        }
        String strA = zw.a.a(chatroomInfoUI.f60775t, i16);
        intent.putExtra("Contact_Nick", strA != null ? strA : "");
        intent.putExtra("Contact_RoomMember", true);
        intent.putExtra("room_name", chatroomInfoUI.f60769n.h1());
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(strC, true);
        if (d3VarN != null && ((int) d3VarN.f61774x2) > 0 && d3VarN.u2()) {
            SetLocalQQMobileEvent setLocalQQMobileEvent = new SetLocalQQMobileEvent();
            au auVar = setLocalQQMobileEvent.f52108g;
            auVar.f212339a = intent;
            auVar.f212340b = strC;
            setLocalQQMobileEvent.e();
        }
        if (chatroomInfoUI.f60768m) {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.idkeyStat(219L, 9L, 1L, true);
            if (d3VarN != null && d3VarN.o2()) {
                g0Var.kvStat(10298, d3VarN.h1() + ",14");
            }
            intent.putExtra("Contact_Scene", 14);
        }
        intent.putExtra("Is_RoomOwner", chatroomInfoUI.C);
        intent.putExtra("Contact_ChatRoomId", chatroomInfoUI.B);
        if (com.tencent.mm.storage.d3.h4(chatroomInfoUI.B)) {
            OpenIMChatRoomLogStruct openIMChatRoomLogStruct = new OpenIMChatRoomLogStruct();
            openIMChatRoomLogStruct.p(chatroomInfoUI.B);
            openIMChatRoomLogStruct.f56867e = 12L;
            openIMChatRoomLogStruct.k();
        }
        intent.putExtra("CONTACT_INFO_UI_SOURCE", 8);
        oq4.l.j(chatroomInfoUI, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
    }
}
