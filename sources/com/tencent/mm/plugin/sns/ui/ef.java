package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.view.View;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.autogen.events.SetLocalQQMobileEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class ef implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f158475d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ff f158476e;

    public ef(ff ffVar, int i16) {
        this.f158476e = ffVar;
        this.f158475d = i16;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        com.tencent.mm.storage.v9 v9VarG0;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI$ChatroomMemberAdapter$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsChatRoomMemberUI$ChatroomMemberAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI$ChatroomMemberAdapter");
        gf gfVar = this.f158476e.f158569f;
        SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI$ChatroomMemberAdapter");
        af afVar = (af) gfVar;
        afVar.getClass();
        SnsMethodCalculate.markStartTimeMs("onItemClick", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI$1");
        int i16 = SnsChatRoomMemberUI.f157094t;
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI");
        SnsChatRoomMemberUI snsChatRoomMemberUI = afVar.f158011a;
        ff ffVar = snsChatRoomMemberUI.f157096f;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI");
        int i17 = this.f158475d;
        ffVar.a(i17).getClass();
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI");
        ff ffVar2 = snsChatRoomMemberUI.f157096f;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI");
        com.tencent.mm.storage.d3 d3Var = ffVar2.a(i17).f158373a;
        if (d3Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsChatRoomMemberUI", "cont is null", null);
            SnsMethodCalculate.markEndTimeMs("onItemClick", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI$1");
        } else {
            String strH1 = d3Var.h1();
            String strS0 = d3Var.S0();
            SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI");
            com.tencent.mm.storage.e2 e2Var = snsChatRoomMemberUI.f157097g;
            SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI");
            String strK6 = SnsChatRoomMemberUI.K6(snsChatRoomMemberUI, e2Var, strH1);
            if (com.tencent.mm.sdk.platformtools.x8.K0(strK6)) {
                strK6 = d3Var.l2();
            }
            SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI");
            SnsMethodCalculate.markStartTimeMs("goToContactInfo", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI");
            if (com.tencent.mm.sdk.platformtools.x8.K0(strK6) && (v9VarG0 = ((com.tencent.mm.storage.x9) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ra()).G0(strH1)) != null && !com.tencent.mm.sdk.platformtools.x8.K0(v9VarG0.field_encryptUsername)) {
                strK6 = v9VarG0.field_conRemark;
            }
            if (com.tencent.mm.sdk.platformtools.x8.K0(strH1)) {
                SnsMethodCalculate.markEndTimeMs("goToContactInfo", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI");
            } else {
                Intent intent = new Intent();
                intent.putExtra("Contact_User", strH1);
                intent.putExtra("Contact_RemarkName", strK6);
                com.tencent.mm.storage.e2 e2Var2 = snsChatRoomMemberUI.f157097g;
                if (e2Var2 != null) {
                    intent.putExtra("Contact_RoomNickname", e2Var2.I0(strH1));
                }
                intent.putExtra("Contact_Nick", strS0);
                intent.putExtra("Contact_RoomMember", true);
                intent.putExtra("room_name", snsChatRoomMemberUI.f157101n);
                com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(strH1, true);
                if (d3VarN != null && ((int) d3VarN.f61774x2) > 0 && d3VarN.u2()) {
                    SetLocalQQMobileEvent setLocalQQMobileEvent = new SetLocalQQMobileEvent();
                    dl.au auVar = setLocalQQMobileEvent.f52108g;
                    auVar.f212339a = intent;
                    auVar.f212340b = strH1;
                    setLocalQQMobileEvent.e();
                }
                if (d3VarN != null && d3VarN.o2()) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10298, d3VarN.h1() + ",14");
                }
                intent.putExtra("Contact_Scene", 14);
                intent.putExtra("Is_RoomOwner", snsChatRoomMemberUI.f157102o);
                intent.putExtra("Contact_ChatRoomId", snsChatRoomMemberUI.f157098h);
                intent.putExtra("CONTACT_INFO_UI_SOURCE", snsChatRoomMemberUI.f157106s);
                oq4.l.j(snsChatRoomMemberUI, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
                SnsMethodCalculate.markEndTimeMs("goToContactInfo", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI");
            }
            SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI");
            SnsMethodCalculate.markEndTimeMs("onItemClick", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI$1");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsChatRoomMemberUI$ChatroomMemberAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI$ChatroomMemberAdapter$1");
    }
}
