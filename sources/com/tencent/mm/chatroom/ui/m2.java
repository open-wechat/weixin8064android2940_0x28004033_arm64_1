package com.tencent.mm.chatroom.ui;

import android.content.Intent;
import android.view.View;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.autogen.events.SetLocalQQMobileEvent;
import dl.au;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class m2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n2 f61375d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.d3 f61376e;

    public m2(n2 n2Var, com.tencent.mm.storage.d3 d3Var) {
        this.f61375d = n2Var;
        this.f61376e = d3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        com.tencent.mm.storage.v9 v9VarG0;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatroom/ui/GroupAdminMemberViewHolder$fillContent$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        n2 n2Var = this.f61375d;
        k2 k2Var = n2Var.f61401f;
        if (k2Var != null) {
            com.tencent.mm.storage.d3 d3Var = this.f61376e;
            String strH1 = d3Var.h1();
            kotlin.jvm.internal.o.f(strH1, "getUsername(...)");
            String strH = n2.h(n2Var, d3Var);
            String strS0 = d3Var.S0();
            kotlin.jvm.internal.o.f(strS0, "getNickname(...)");
            GroupAdminManagerUI groupAdminManagerUI = (GroupAdminManagerUI) k2Var;
            if (com.tencent.mm.sdk.platformtools.x8.K0(strH) && (v9VarG0 = ((com.tencent.mm.storage.x9) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ra()).G0(strH1)) != null && !com.tencent.mm.sdk.platformtools.x8.K0(v9VarG0.field_encryptUsername)) {
                strH = v9VarG0.field_conRemark;
            }
            if (!com.tencent.mm.sdk.platformtools.x8.K0(strH1)) {
                Intent intent = new Intent();
                intent.putExtra("Contact_User", strH1);
                intent.putExtra("Contact_RemarkName", strH);
                com.tencent.mm.storage.e2 e2Var = groupAdminManagerUI.f60815e;
                if (e2Var != null) {
                    intent.putExtra("Contact_RoomNickname", e2Var.I0(strH1));
                }
                intent.putExtra("Contact_Nick", strS0);
                intent.putExtra("Contact_RoomMember", true);
                intent.putExtra("room_name", groupAdminManagerUI.f60816f);
                com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(strH1, true);
                if (d3VarN != null && ((int) d3VarN.f61774x2) > 0 && d3VarN.u2()) {
                    SetLocalQQMobileEvent setLocalQQMobileEvent = new SetLocalQQMobileEvent();
                    au auVar = setLocalQQMobileEvent.f52108g;
                    auVar.f212339a = intent;
                    auVar.f212340b = strH1;
                    setLocalQQMobileEvent.e();
                }
                if (d3VarN != null && d3VarN.o2()) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10298, d3VarN.h1() + ",14");
                }
                intent.putExtra("Contact_Scene", 96);
                intent.putExtra("Is_RoomOwner", true);
                intent.putExtra("Contact_ChatRoomId", groupAdminManagerUI.f60816f);
                oq4.l.j(groupAdminManagerUI.getContext(), Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
            }
        }
        ie0.a.h(this, "com/tencent/mm/chatroom/ui/GroupAdminMemberViewHolder$fillContent$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
