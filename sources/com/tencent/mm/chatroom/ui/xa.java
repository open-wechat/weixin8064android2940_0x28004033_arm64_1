package com.tencent.mm.chatroom.ui;

import android.content.Intent;
import android.view.View;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.autogen.events.SetLocalQQMobileEvent;
import dl.au;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class xa implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ab f61623d;

    public xa(ab abVar) {
        this.f61623d = abVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        com.tencent.mm.storage.v9 v9VarG0;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatroom/ui/SelectMemberUI$SelectMemberAdapter$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int iIntValue = ((Integer) view.getTag()).intValue();
        ab abVar = this.f61623d;
        ra item = abVar.getItem(iIntValue);
        if (item == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SelectMemberAdapter", "item is null", null);
            ie0.a.h(this, "com/tencent/mm/chatroom/ui/SelectMemberUI$SelectMemberAdapter$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        com.tencent.mm.storage.d3 d3Var = item.f61503a;
        if (d3Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SelectMemberAdapter", "contact is null", null);
            ie0.a.h(this, "com/tencent/mm/chatroom/ui/SelectMemberUI$SelectMemberAdapter$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        SelectMemberUI selectMemberUI = abVar.f61105o;
        String strH1 = d3Var.h1();
        String strS0 = d3Var.S0();
        selectMemberUI.getClass();
        String str = (!com.tencent.mm.sdk.platformtools.x8.K0(null) || (v9VarG0 = ((com.tencent.mm.storage.x9) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ra()).G0(strH1)) == null || com.tencent.mm.sdk.platformtools.x8.K0(v9VarG0.field_encryptUsername)) ? null : v9VarG0.field_conRemark;
        if (!com.tencent.mm.sdk.platformtools.x8.K0(strH1)) {
            Intent intent = new Intent();
            intent.putExtra("Contact_User", strH1);
            intent.putExtra("Contact_RemarkName", str);
            com.tencent.mm.storage.e2 e2Var = selectMemberUI.f61038o;
            if (e2Var != null) {
                intent.putExtra("Contact_RoomNickname", e2Var.I0(strH1));
            }
            intent.putExtra("Contact_Nick", strS0);
            intent.putExtra("Contact_RoomMember", true);
            intent.putExtra("room_name", selectMemberUI.f61039p);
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
            intent.putExtra("Contact_Scene", 14);
            intent.putExtra("Is_RoomOwner", true);
            intent.putExtra("Contact_ChatRoomId", selectMemberUI.f61039p);
            oq4.l.j(selectMemberUI, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
        }
        ie0.a.h(this, "com/tencent/mm/chatroom/ui/SelectMemberUI$SelectMemberAdapter$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
