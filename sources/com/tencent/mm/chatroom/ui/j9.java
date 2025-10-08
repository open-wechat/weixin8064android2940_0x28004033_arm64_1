package com.tencent.mm.chatroom.ui;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SetLocalQQMobileEvent;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dl.au;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public class j9 implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SeeRoomMemberUI f61323d;

    public j9(SeeRoomMemberUI seeRoomMemberUI) {
        this.f61323d = seeRoomMemberUI;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) throws ClassNotFoundException {
        com.tencent.mm.storage.e2 e2Var;
        com.tencent.mm.storage.v9 v9VarG0;
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatroom/ui/SeeRoomMemberUI$5", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        SeeRoomMemberUI seeRoomMemberUI = this.f61323d;
        if (i16 > seeRoomMemberUI.f60997f.getCount() - 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SeeRoomMemberUI", "[onItemClick]count=%s position=%s", Integer.valueOf(seeRoomMemberUI.f60997f.getCount()), Integer.valueOf(i16));
            ie0.a.h(this, "com/tencent/mm/chatroom/ui/SeeRoomMemberUI$5", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        int i17 = seeRoomMemberUI.f60997f.getItem(i16).f61437a;
        if (i17 == 2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SeeRoomMemberUI", "[onItemClick] Add member", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(219L, 6L, 1L, true);
            seeRoomMemberUI.getClass();
            iw.i iVar = (iw.i) bv4.n0.c(iw.i.class);
            String str = seeRoomMemberUI.f61000i;
            ((hw.a) iVar).getClass();
            String strC1 = com.tencent.mm.sdk.platformtools.x8.c1(nt0.s1.m(str), ",");
            Intent intent = new Intent();
            intent.putExtra("titile", seeRoomMemberUI.getString(R.string.f45901fx));
            intent.putExtra("list_type", 1);
            com.tencent.mm.ui.contact.h5.e();
            intent.putExtra("list_attr", com.tencent.mm.ui.contact.h5.f193827c);
            intent.putExtra("always_select_contact", strC1);
            intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 4);
            intent.putExtra("KBlockOpenImFav", com.tencent.mm.storage.d3.A4(seeRoomMemberUI.f61000i));
            intent.putExtra("is_select_record_msg_mode", com.tencent.mm.storage.d3.A4(seeRoomMemberUI.f61000i));
            intent.putExtra("menu_mode", 2);
            intent.putExtra("chatroomName", seeRoomMemberUI.f61000i);
            oq4.l.v(seeRoomMemberUI, ".ui.contact.SelectContactUI", intent, 1);
            ie0.a.h(this, "com/tencent/mm/chatroom/ui/SeeRoomMemberUI$5", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        if (i17 == 3) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SeeRoomMemberUI", "[onItemClick] Delete member", null);
            seeRoomMemberUI.getClass();
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(219L, 8L, 1L, true);
            iw.i iVar2 = (iw.i) bv4.n0.c(iw.i.class);
            String str2 = seeRoomMemberUI.f61000i;
            ((hw.a) iVar2).getClass();
            List listM = nt0.s1.m(str2);
            String strC12 = com.tencent.mm.sdk.platformtools.x8.c1(listM, ",");
            int size = ((LinkedList) listM).size();
            Intent intent2 = new Intent();
            intent2.putExtra("RoomInfo_Id", seeRoomMemberUI.f61000i);
            intent2.putExtra("Is_Chatroom", true);
            intent2.putExtra("Chatroom_member_list", strC12);
            intent2.putExtra("room_member_count", size);
            intent2.putExtra("Is_RoomOwner", seeRoomMemberUI.f61009u);
            com.tencent.mm.ui.contact.h5.e();
            intent2.putExtra("list_attr", com.tencent.mm.ui.contact.h5.f193827c);
            intent2.putExtra("room_name", seeRoomMemberUI.f61000i);
            intent2.putExtra("room_owner_name", seeRoomMemberUI.f60998g.field_roomowner);
            intent2.setClass(seeRoomMemberUI, SelectDelMemberUI.class);
            seeRoomMemberUI.startActivityForResult(intent2, 2);
            ie0.a.h(this, "com/tencent/mm/chatroom/ui/SeeRoomMemberUI$5", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        if (i17 == 1) {
            com.tencent.mm.storage.d3 d3Var = seeRoomMemberUI.f60997f.getItem(i16).f61438b;
            if (d3Var == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SeeRoomMemberUI", "cont is null", null);
                ie0.a.h(this, "com/tencent/mm/chatroom/ui/SeeRoomMemberUI$5", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
                return;
            }
            seeRoomMemberUI.f61003o = d3Var.h1();
            String strS0 = d3Var.S0();
            String strL6 = SeeRoomMemberUI.L6(seeRoomMemberUI.f60998g, seeRoomMemberUI.f61003o);
            if (com.tencent.mm.sdk.platformtools.x8.K0(strL6)) {
                seeRoomMemberUI.f61002n = d3Var.l2();
            } else {
                seeRoomMemberUI.f61002n = strL6;
            }
            com.tencent.mm.ui.contact.b9.a(seeRoomMemberUI.f61008t.getText().toString(), 1, 6, i16 + 1);
            String str3 = seeRoomMemberUI.f61003o;
            String str4 = seeRoomMemberUI.f61002n;
            seeRoomMemberUI.getClass();
            if (com.tencent.mm.sdk.platformtools.x8.K0(str4) && (v9VarG0 = ((com.tencent.mm.storage.x9) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ra()).G0(str3)) != null && !com.tencent.mm.sdk.platformtools.x8.K0(v9VarG0.field_encryptUsername)) {
                str4 = v9VarG0.field_conRemark;
            }
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
                Intent intent3 = new Intent();
                intent3.putExtra("Contact_User", str3);
                intent3.putExtra("Contact_RemarkName", str4);
                if (seeRoomMemberUI.f61004p && (e2Var = seeRoomMemberUI.f60998g) != null) {
                    intent3.putExtra("Contact_RoomNickname", e2Var.I0(str3));
                }
                intent3.putExtra("Contact_Nick", strS0);
                intent3.putExtra("Contact_RoomMember", true);
                intent3.putExtra("room_name", seeRoomMemberUI.f61006r);
                com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str3, true);
                if (d3VarN != null && ((int) d3VarN.f61774x2) > 0 && d3VarN.u2()) {
                    SetLocalQQMobileEvent setLocalQQMobileEvent = new SetLocalQQMobileEvent();
                    au auVar = setLocalQQMobileEvent.f52108g;
                    auVar.f212339a = intent3;
                    auVar.f212340b = str3;
                    setLocalQQMobileEvent.e();
                }
                if (seeRoomMemberUI.f61004p) {
                    if (d3VarN != null && d3VarN.o2()) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10298, d3VarN.h1() + ",14");
                    }
                    intent3.putExtra("Contact_Scene", 14);
                } else if (seeRoomMemberUI.f61005q) {
                    intent3.putExtra("Contact_Scene", 44);
                    if (!nt0.w1.K(d3VarN.h1())) {
                        intent3.putExtra("Contact_IsLBSFriend", true);
                    }
                }
                intent3.putExtra("Is_RoomOwner", seeRoomMemberUI.f61009u);
                intent3.putExtra("Contact_ChatRoomId", seeRoomMemberUI.f61000i);
                intent3.putExtra("CONTACT_INFO_UI_SOURCE", 10);
                oq4.l.j(seeRoomMemberUI, Scopes.PROFILE, ".ui.ContactInfoUI", intent3, null);
            }
        }
        ie0.a.h(this, "com/tencent/mm/chatroom/ui/SeeRoomMemberUI$5", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
