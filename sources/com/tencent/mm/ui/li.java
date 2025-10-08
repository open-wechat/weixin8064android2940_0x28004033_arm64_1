package com.tencent.mm.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.xl;
import com.tencent.mm.pluginsdk.ui.ProfileHdHeadImg;
import com.tencent.mm.pluginsdk.ui.applet.ContactListExpandPreference;
import com.tencent.mm.repairer.config.chatting.RepairerConfigStrictDuplicateGroupCheck;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import org.json.JSONException;

/* loaded from: classes7.dex */
public class li implements xp4.c2 {

    /* renamed from: a */
    public final /* synthetic */ SingleChatInfoUI f195933a;

    public li(SingleChatInfoUI singleChatInfoUI) {
        this.f195933a = singleChatInfoUI;
    }

    @Override // xp4.c2
    public void a(ViewGroup viewGroup, View view, int i16) {
    }

    @Override // xp4.c2
    public void b(ViewGroup viewGroup, View view, int i16) {
    }

    @Override // xp4.c2
    public void c(ViewGroup viewGroup, View view, int i16) {
        boolean z16 = SingleChatInfoUI.f185479y;
        SingleChatInfoUI singleChatInfoUI = this.f195933a;
        singleChatInfoUI.getClass();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10170, "1");
        LinkedList linkedList = new LinkedList();
        linkedList.add(singleChatInfoUI.f185487o);
        linkedList.add(nt0.w1.s());
        String strC1 = com.tencent.mm.sdk.platformtools.x8.c1(linkedList, ",");
        Intent intent = new Intent();
        intent.putExtra("titile", singleChatInfoUI.getString(R.string.fw));
        intent.putExtra("list_type", 0);
        com.tencent.mm.ui.contact.h5.e();
        intent.putExtra("list_attr", com.tencent.mm.ui.contact.h5.f193828d);
        intent.putExtra("always_select_contact", strC1);
        intent.putExtra("recommend_chatroom", true);
        intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2);
        intent.putExtra("block_contact", com.tencent.mm.sdk.platformtools.x8.J1(com.tencent.mm.ui.contact.h5.c(), ","));
        intent.putExtra("key_create_chatroom_from_username", singleChatInfoUI.f185487o);
        if (qy1.d.g().c(new RepairerConfigStrictDuplicateGroupCheck()) == 1) {
            d05.j0.a(intent, b35.i1.class);
            d05.j0.a(intent, b35.l1.class);
            intent.putExtra("from_create_group_scene", 3);
            d05.j0.a(intent, b35.r.class);
            d05.j0.a(intent, i45.s0.class);
            d05.j0.a(intent, b35.r0.class);
            d05.j0.a(intent, i45.n.class);
            d05.j0.a(intent, d35.f.class);
        } else {
            d05.j0.a(intent, i45.b1.class);
            d05.j0.a(intent, b35.a0.class);
            d05.j0.a(intent, i45.z0.class);
            d05.j0.a(intent, b35.g1.class);
            d05.j0.a(intent, um.f0.class);
        }
        d05.j0.a(intent, k35.f.class);
        d05.j0.a(intent, b35.i.class);
        d05.j0.a(intent, d35.s3.class);
        d05.j0.a(intent, d35.j4.class);
        d05.j0.a(intent, d35.w2.class);
        d05.j0.a(intent, d35.l2.class);
        d05.j0.a(intent, d35.s.class);
        d05.j0.a(intent, d35.f3.class);
        d05.j0.a(intent, d35.l3.class);
        oq4.l.u(singleChatInfoUI, ".ui.mvvm.MvvmContactListUI", intent, null);
    }

    @Override // xp4.c2
    public void d(ViewGroup viewGroup, View view, int i16) {
        ContactListExpandPreference contactListExpandPreference = this.f195933a.f185483h;
        if (contactListExpandPreference != null) {
            contactListExpandPreference.V();
        }
    }

    @Override // xp4.c2
    public void e(ViewGroup viewGroup, View view, int i16) throws JSONException, Resources.NotFoundException {
        com.tencent.mm.storage.v9 v9VarG0;
        SingleChatInfoUI singleChatInfoUI = this.f195933a;
        String strC = zw.a.c(singleChatInfoUI.f185483h, i16);
        String strB = zw.a.b(singleChatInfoUI.f185483h, i16);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (strB == null) {
            strB = "";
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(strB) && (v9VarG0 = ((com.tencent.mm.storage.x9) nt0.n8.b().C()).G0(strC)) != null && !com.tencent.mm.sdk.platformtools.x8.K0(v9VarG0.field_encryptUsername)) {
            strB = v9VarG0.field_conRemark;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(strC)) {
            return;
        }
        if (com.tencent.mm.storage.d3.O3(singleChatInfoUI.f185487o)) {
            ((dz0.a8) ((pp2.i9) bv4.n0.c(pp2.i9.class))).getClass();
            fk2.o oVar = fk2.p.f230537d;
            oVar.f230509e++;
            com.tencent.mm.sdk.platformtools.m2.j("RecordFinderChatProfile", "incChatInfoClickCount:" + oVar.f230509e, null);
            ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).getClass();
            com.tencent.mm.plugin.finder.service.m4 m4Var = com.tencent.mm.plugin.finder.service.m4.f118706a;
            String strH = m4Var.h(singleChatInfoUI.f185487o);
            if (com.tencent.mm.storage.d3.L3(strH)) {
                Intent intent = new Intent();
                intent.putExtra("finder_username", strH);
                ((dz0.a8) ((pp2.i9) bv4.n0.c(pp2.i9.class))).fa(viewGroup.getContext(), intent, 0L, null, 0, 10, false, -1);
                ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                b32.a1.f11528a.t(viewGroup.getContext(), intent);
                return;
            }
            if (!com.tencent.mm.storage.d3.N3(strH)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SingleChatInfoUI", "talkerName :".concat(strH), null);
                return;
            }
            Intent intent2 = new Intent();
            pp2.ua uaVarPa = ((com.tencent.mm.plugin.finder.service.t1) ((pp2.i5) bv4.n0.c(pp2.i5.class))).Pa(strH);
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            xl xlVar = xl.f125343a;
            xlVar.b(uaVarPa, intent2);
            ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).getClass();
            String strC2 = m4Var.c(strH, 3);
            intent2.putExtra("IsPoster", true);
            intent2.putExtra("Action", 1);
            intent2.putExtra("SessionId", strC2);
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            xlVar.g(viewGroup.getContext(), intent2, 2);
            return;
        }
        if (com.tencent.mm.storage.d3.x4(singleChatInfoUI.f185487o)) {
            Intent intent3 = new Intent(singleChatInfoUI, (Class<?>) ProfileHdHeadImg.class);
            intent3.putExtra(gl.d4.COL_USERNAME, singleChatInfoUI.f185487o);
            ((b54.x) ((s44.w0) bv4.n0.c(s44.w0.class))).sa(singleChatInfoUI.f185487o, 154);
            SingleChatInfoUI singleChatInfoUI2 = this.f195933a;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent3);
            Collections.reverse(arrayList);
            ie0.a.d(singleChatInfoUI2, arrayList.toArray(), "com/tencent/mm/ui/SingleChatInfoUI$6", "onItemNormalClick", "(Landroid/view/ViewGroup;Landroid/view/View;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            singleChatInfoUI2.startActivity((Intent) arrayList.get(0));
            ie0.a.f(singleChatInfoUI2, "com/tencent/mm/ui/SingleChatInfoUI$6", "onItemNormalClick", "(Landroid/view/ViewGroup;Landroid/view/View;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return;
        }
        if (com.tencent.mm.storage.d3.T3(singleChatInfoUI.f185487o)) {
            ((cw2.m0) bv4.n0.c(cw2.m0.class)).ga(singleChatInfoUI.getContext(), singleChatInfoUI.f185487o, 1);
            return;
        }
        if (com.tencent.mm.storage.d3.g4(strC)) {
            sx0.f.a(strC, 10, 0);
        }
        Intent intent4 = new Intent();
        intent4.putExtra("Contact_User", strC);
        intent4.putExtra("Contact_RemarkName", strB);
        String strA = zw.a.a(singleChatInfoUI.f185483h, i16);
        intent4.putExtra("Contact_Nick", strA != null ? strA : "");
        intent4.putExtra("Contact_RoomMember", true);
        intent4.putExtra("CONTACT_INFO_UI_SOURCE", 9);
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(strC, true);
        if (d3VarN != null && ((int) d3VarN.f61774x2) > 0 && d3VarN.u2()) {
            com.tencent.mm.ui.contact.f1.c(intent4, strC);
        }
        intent4.putExtra("Kdel_from", 0);
        oq4.l.n(singleChatInfoUI, Scopes.PROFILE, ".ui.ContactInfoUI", intent4, 0);
    }
}
