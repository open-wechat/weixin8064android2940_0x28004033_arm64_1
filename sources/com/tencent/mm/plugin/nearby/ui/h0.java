package com.tencent.mm.plugin.nearby.ui;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.autogen.events.SetLocalQQMobileEvent;
import com.tencent.mm.cache.MCacheItem;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.e9;
import dl.au;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import r53.i3;
import vr.v1;
import wq4.i70;
import wq4.pv3;

/* loaded from: classes9.dex */
public class h0 implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NearbyFriendsUI f143315d;

    public h0(NearbyFriendsUI nearbyFriendsUI) {
        this.f143315d = nearbyFriendsUI;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/nearby/ui/NearbyFriendsUI$6", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        NearbyFriendsUI nearbyFriendsUI = this.f143315d;
        int i17 = nearbyFriendsUI.f143274u <= 0 ? i16 : i16 - 1;
        if (oo4.a.c() && nearbyFriendsUI.f143278y != null) {
            i17--;
        }
        if (nearbyFriendsUI.f143273t) {
            i17--;
        }
        if (i17 < 0 || i17 >= ((LinkedList) nearbyFriendsUI.f143267n).size()) {
            ie0.a.h(this, "com/tencent/mm/plugin/nearby/ui/NearbyFriendsUI$6", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        pv3 pv3Var = (pv3) ((LinkedList) nearbyFriendsUI.f143267n).get(i17);
        if (pv3Var.f407694m == 10000) {
            l0 l0Var = (l0) ((HashMap) nearbyFriendsUI.f143268o).get(pv3Var.f407688d);
            l0Var.f143347l |= 1;
            int i18 = l0Var.f143343h;
            if (i18 == 1) {
                AppBrandStatObject appBrandStatObject = new AppBrandStatObject();
                appBrandStatObject.f82713f = 1134;
                ((oc) ((b5) bv4.n0.c(b5.class))).Fa(this.f143315d, l0Var.f143344i, "", 0, 0, "", appBrandStatObject);
            } else if (i18 == 2) {
                Intent intent = new Intent();
                intent.putExtra("rawUrl", l0Var.f143344i);
                intent.putExtra("geta8key_scene", 25);
                intent.putExtra("stastic_scene", 12);
                oq4.l.j(nearbyFriendsUI.getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
            }
            ie0.a.h(this, "com/tencent/mm/plugin/nearby/ui/NearbyFriendsUI$6", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        String str = pv3Var.f407688d;
        d3 d3VarN = ((u1) ((i3) rg0.j1.s(i3.class))).fa().n(str, true);
        if (d3VarN.u2()) {
            Intent intent2 = new Intent();
            intent2.putExtra("Contact_User", str);
            intent2.putExtra("Contact_Scene", 18);
            intent2.putExtra("Sns_from_Scene", 18);
            intent2.putExtra("lbs_ticket", pv3Var.C);
            intent2.putExtra("Contact_IsLbsGotoChatting", true);
            if (str != null && str.length() > 0) {
                if (d3VarN.o2()) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10298, str.concat(",18"));
                }
                SetLocalQQMobileEvent setLocalQQMobileEvent = new SetLocalQQMobileEvent();
                au auVar = setLocalQQMobileEvent.f52108g;
                auVar.f212339a = intent2;
                auVar.f212340b = str;
                setLocalQQMobileEvent.e();
                intent2.putExtra("CONTACT_INFO_UI_SOURCE", 5);
                intent2.putExtra("CONTACT_INFO_UI_SUB_SOURCE", 501);
                ((ur.d) ((v1) bv4.n0.c(v1.class))).f375172d.i(intent2, nearbyFriendsUI);
            }
        } else {
            Intent intent3 = new Intent();
            intent3.putExtra("Contact_User", pv3Var.f407688d);
            intent3.putExtra("Contact_Alias", pv3Var.f407699r);
            intent3.putExtra("Contact_Nick", pv3Var.f407689e);
            intent3.putExtra("Contact_Distance", pv3Var.f407693i);
            intent3.putExtra("Contact_Signature", pv3Var.f407692h);
            intent3.putExtra("Contact_RegionCode", e9.q(pv3Var.f407705x, pv3Var.f407690f, pv3Var.f407691g));
            intent3.putExtra("Contact_Sex", pv3Var.f407694m);
            intent3.putExtra("Contact_IsLBSFriend", true);
            intent3.putExtra("Contact_Scene", 18);
            intent3.putExtra("Contact_VUser_Info", pv3Var.f407697p);
            intent3.putExtra("Contact_VUser_Info_Flag", pv3Var.f407696o);
            intent3.putExtra("Contact_KWeibo_flag", pv3Var.f407702u);
            intent3.putExtra("Contact_KWeibo", pv3Var.f407700s);
            intent3.putExtra("Contact_KWeiboNick", pv3Var.f407701t);
            intent3.putExtra("Contact_KSnsIFlag", pv3Var.f407704w.f399500d);
            intent3.putExtra("Contact_KSnsBgId", pv3Var.f407704w.f399502f);
            intent3.putExtra("Contact_KSnsBgUrl", pv3Var.f407704w.f399501e);
            intent3.putExtra("lbs_ticket", pv3Var.C);
            intent3.putExtra("Contact_IsLbsGotoChatting", true);
            if (pv3Var.A != null) {
                gl.f1 f1Var = new gl.f1();
                f1Var.field_brandList = pv3Var.A;
                i70 i70Var = pv3Var.B;
                f1Var.field_brandFlag = i70Var.f401386d;
                f1Var.field_brandIconURL = i70Var.f401389g;
                f1Var.field_extInfo = i70Var.f401387e;
                f1Var.field_brandInfo = i70Var.f401388f;
                intent3.putExtra("KBrandInfo_item", new MCacheItem(f1Var));
            }
            intent3.putExtra("Sns_from_Scene", 18);
            intent3.putExtra("CONTACT_INFO_UI_SOURCE", 5);
            intent3.putExtra("CONTACT_INFO_UI_SUB_SOURCE", 501);
            ((ur.d) ((v1) bv4.n0.c(v1.class))).f375172d.i(intent3, nearbyFriendsUI);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/nearby/ui/NearbyFriendsUI$6", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
