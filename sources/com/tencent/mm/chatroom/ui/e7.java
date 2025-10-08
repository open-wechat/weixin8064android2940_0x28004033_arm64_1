package com.tencent.mm.chatroom.ui;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SetLocalQQMobileEvent;
import dl.au;

/* loaded from: classes.dex */
public final class e7 implements i6 {

    /* renamed from: d */
    public final /* synthetic */ RoomStillNotifyMessageManagerUI f61217d;

    public e7(RoomStillNotifyMessageManagerUI roomStillNotifyMessageManagerUI) {
        this.f61217d = roomStillNotifyMessageManagerUI;
    }

    @Override // com.tencent.mm.chatroom.ui.i6
    public void M0(String userName, String nickName) {
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(nickName, "nickName");
        RoomStillNotifyMessageManagerUI roomStillNotifyMessageManagerUI = this.f61217d;
        roomStillNotifyMessageManagerUI.getClass();
        String string = roomStillNotifyMessageManagerUI.getContext().getString(R.string.lnu, nickName);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) roomStillNotifyMessageManagerUI.getContext(), 1, true);
        i1Var.q(string, 17, 0);
        i1Var.f198461i = new m7(roomStillNotifyMessageManagerUI);
        i1Var.f198469q = new n7(roomStillNotifyMessageManagerUI, userName);
        i1Var.u();
    }

    @Override // com.tencent.mm.chatroom.ui.i6
    public void x3(String userName, String remarkName, String nickName, boolean z16) {
        com.tencent.mm.storage.v9 v9VarG0;
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(remarkName, "remarkName");
        kotlin.jvm.internal.o.g(nickName, "nickName");
        RoomStillNotifyMessageManagerUI roomStillNotifyMessageManagerUI = this.f61217d;
        roomStillNotifyMessageManagerUI.getClass();
        if (com.tencent.mm.sdk.platformtools.x8.K0(remarkName) && (v9VarG0 = ((com.tencent.mm.storage.x9) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ra()).G0(userName)) != null && !com.tencent.mm.sdk.platformtools.x8.K0(v9VarG0.field_encryptUsername)) {
            remarkName = v9VarG0.field_conRemark;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RoomStillNotifyMessageManagerUI", "stranger.remarkName: " + remarkName, null);
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(userName)) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("Contact_User", userName);
        intent.putExtra("Contact_RemarkName", remarkName);
        com.tencent.mm.storage.e2 e2Var = (com.tencent.mm.storage.e2) ((oh5.n) roomStillNotifyMessageManagerUI.f60939m).getValue();
        if (e2Var != null) {
            intent.putExtra("Contact_RoomNickname", e2Var.I0(userName));
        }
        intent.putExtra("Contact_Nick", nickName);
        intent.putExtra("Contact_RoomMember", true);
        intent.putExtra("room_name", roomStillNotifyMessageManagerUI.N6());
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(userName, true);
        if (d3VarN != null && ((int) d3VarN.f61774x2) > 0 && d3VarN.u2()) {
            SetLocalQQMobileEvent setLocalQQMobileEvent = new SetLocalQQMobileEvent();
            au auVar = setLocalQQMobileEvent.f52108g;
            auVar.f212339a = intent;
            auVar.f212340b = userName;
            setLocalQQMobileEvent.e();
        }
        if (d3VarN != null && d3VarN.o2()) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10298, d3VarN.h1() + ",14");
        }
        if (z16) {
            intent.putExtra("Contact_Scene", 96);
        } else {
            intent.putExtra("Contact_Scene", 14);
        }
        intent.putExtra("Is_RoomOwner", true);
        intent.putExtra("Contact_ChatRoomId", roomStillNotifyMessageManagerUI.N6());
        oq4.l.j(roomStillNotifyMessageManagerUI.getContext(), Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
    }
}
