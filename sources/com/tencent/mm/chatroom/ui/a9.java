package com.tencent.mm.chatroom.ui;

import android.content.Intent;
import android.view.View;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.autogen.events.SetLocalQQMobileEvent;
import dl.au;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class a9 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f61094d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b9 f61095e;

    public a9(b9 b9Var, int i16) {
        this.f61095e = b9Var;
        this.f61094d = i16;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        com.tencent.mm.storage.v9 v9VarG0;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatroom/ui/SeeRoomManagerUI$ManagerAdapter$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        b9 b9Var = this.f61095e;
        ArrayList arrayList2 = (ArrayList) b9Var.f61119d;
        int i16 = this.f61094d;
        int i17 = ((y8) arrayList2.get(i16)).f61639a;
        if (i17 == 1) {
            com.tencent.mm.storage.d3 d3Var = ((y8) ((ArrayList) b9Var.f61119d).get(i16)).f61640b;
            SeeRoomManagerUI seeRoomManagerUI = b9Var.f61121f;
            String strH1 = d3Var.h1();
            b9Var.getClass();
            String strF0 = !com.tencent.mm.sdk.platformtools.x8.K0(d3Var.F0()) ? d3Var.F0() : b9Var.f61121f.f60991f.I0(d3Var.h1());
            if (com.tencent.mm.sdk.platformtools.x8.K0(strF0)) {
                strF0 = d3Var.k2();
            }
            if (!d3Var.u2()) {
                com.tencent.mm.storage.v9 v9VarG02 = ((com.tencent.mm.storage.x9) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ra()).G0(d3Var.h1());
                if (v9VarG02 != null && !com.tencent.mm.sdk.platformtools.x8.K0(v9VarG02.field_conRemark)) {
                    strF0 = v9VarG02.field_conRemark;
                }
            }
            String strS0 = d3Var.S0();
            int i18 = SeeRoomManagerUI.f60989m;
            seeRoomManagerUI.getClass();
            if (com.tencent.mm.sdk.platformtools.x8.K0(strF0) && (v9VarG0 = ((com.tencent.mm.storage.x9) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ra()).G0(strH1)) != null && !com.tencent.mm.sdk.platformtools.x8.K0(v9VarG0.field_encryptUsername)) {
                strF0 = v9VarG0.field_conRemark;
            }
            if (!com.tencent.mm.sdk.platformtools.x8.K0(strH1)) {
                Intent intent = new Intent();
                intent.putExtra("Contact_User", strH1);
                intent.putExtra("Contact_RemarkName", strF0);
                com.tencent.mm.storage.e2 e2Var = seeRoomManagerUI.f60991f;
                if (e2Var != null) {
                    intent.putExtra("Contact_RoomNickname", e2Var.I0(strH1));
                }
                intent.putExtra("Contact_Nick", strS0);
                intent.putExtra("Contact_RoomMember", true);
                intent.putExtra("room_name", seeRoomManagerUI.f60992g);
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
                intent.putExtra("Contact_ChatRoomId", seeRoomManagerUI.f60992g);
                oq4.l.j(seeRoomManagerUI, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
            }
        } else if (i17 == 2) {
            Intent intent2 = new Intent(b9Var.f61121f, (Class<?>) SelectAddRoomManagerUI.class);
            intent2.putExtra("RoomInfo_Id", b9Var.f61121f.f60992g);
            b9Var.f61121f.startActivityForResult(intent2, 0);
        } else if (i17 == 3) {
            Intent intent3 = new Intent(b9Var.f61121f, (Class<?>) SelectDelRoomManagerUI.class);
            intent3.putExtra("RoomInfo_Id", b9Var.f61121f.f60992g);
            SeeRoomManagerUI seeRoomManagerUI2 = b9Var.f61121f;
            seeRoomManagerUI2.getClass();
            LinkedList linkedList = new LinkedList();
            Iterator it = ((ArrayList) seeRoomManagerUI2.f60993h.f61119d).iterator();
            while (it.hasNext()) {
                y8 y8Var = (y8) it.next();
                if (y8Var.f61639a == 1) {
                    linkedList.add(y8Var.f61640b.h1());
                }
            }
            intent3.putExtra("RoomManagers", com.tencent.mm.sdk.platformtools.x8.c1(linkedList, ","));
            b9Var.f61121f.startActivityForResult(intent3, 1);
        }
        ie0.a.h(this, "com/tencent/mm/chatroom/ui/SeeRoomManagerUI$ManagerAdapter$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
