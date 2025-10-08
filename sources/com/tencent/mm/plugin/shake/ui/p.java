package com.tencent.mm.plugin.shake.ui;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import com.tencent.mm.autogen.mmdata.rpt.ShakeActionReportStruct;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import dl.jx;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import nt0.n8;
import vr.v1;

/* loaded from: classes9.dex */
public class p implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f152566d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ShakeItemListUI f152567e;

    public p(ShakeItemListUI shakeItemListUI, int i16) {
        this.f152567e = shakeItemListUI;
        this.f152566d = i16;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        String str;
        String str2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/shake/ui/ShakeItemListUI$3", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        eq3.r rVar = (eq3.r) this.f152567e.f152343g.getItem(i16);
        if (rVar == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/shake/ui/ShakeItemListUI$3", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        eq3.s sVarMa = eq3.h0.ma();
        sVarMa.getClass();
        rVar.field_insertBatch = 1;
        rVar.f223175p0 = 1024;
        if (-1 != sVarMa.f223178d.e("shakeitem1", rVar.convertTo(), "shakeItemID=? and insertBatch=?", new String[]{"" + rVar.field_shakeItemID, "2"})) {
            sVarMa.doNotify();
        }
        int i17 = rVar.field_type;
        if (i17 == 4) {
            String str3 = rVar.field_reserved3;
            if (str3 == null || !str3.equals("newShake")) {
                ShakeItemListUI shakeItemListUI = this.f152567e;
                shakeItemListUI.getClass();
                if (jq3.v.b(rVar.field_lvbuffer, 0L) == null) {
                    shakeItemListUI.L6(rVar);
                } else {
                    Intent intent = new Intent();
                    if (iv0.q.a()) {
                        iv0.m.i(jq3.v.b(rVar.field_lvbuffer, 0L));
                    } else {
                        iv0.m.j();
                        intent.putExtra("key_mode", 1);
                        intent.putExtra("KGlobalShakeMusic", true);
                        x3.h(new iv0.a(jq3.v.b(rVar.field_lvbuffer, 0L)));
                    }
                    intent.putExtra("key_scene", 3);
                    intent.putExtra("session_id", aq3.b.f8730a);
                    oq4.l.j(shakeItemListUI, "music", ".ui.MusicMainUI", intent, null);
                    ShakeActionReportStruct shakeActionReportStruct = new ShakeActionReportStruct();
                    rd5.u0 u0Var = rd5.t0.f344539d;
                    aq3.a aVar = new aq3.a(shakeActionReportStruct, 103);
                    rd5.t0 t0Var = (rd5.t0) u0Var;
                    t0Var.getClass();
                    t0Var.w(aVar, 100L, null);
                }
            } else {
                this.f152567e.L6(rVar);
            }
            ie0.a.h(this, "com/tencent/mm/plugin/shake/ui/ShakeItemListUI$3", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        if (i17 == 11) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ShakeItemListUI shakeItemListUI2 = this.f152567e;
            if (jCurrentTimeMillis - shakeItemListUI2.f152341e > 2000) {
                shakeItemListUI2.f152341e = System.currentTimeMillis();
                String str4 = rVar.field_reserved3;
                if (str4 == null || str4.split(",").length != 3 || rVar.field_reserved3.split(",")[0] == null || rVar.field_reserved3.split(",")[0].equals("")) {
                    Intent intent2 = new Intent();
                    intent2.putExtra("rawUrl", rVar.y0());
                    intent2.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 27);
                    intent2.putExtra("stastic_scene", 5);
                    oq4.l.j(a3.f181960a, "webview", ".ui.tools.WebViewUI", intent2, null);
                } else {
                    String[] strArrSplit = rVar.field_reserved3.split(",");
                    StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
                    jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
                    jxVar.f213336a = strArrSplit[0];
                    String str5 = strArrSplit[1];
                    boolean z16 = x8.f182599a;
                    jxVar.f213337b = str5 != null ? str5 : "";
                    jxVar.f213338c = Integer.parseInt(strArrSplit[2]);
                    startAppBrandUIFromOuterEvent.f52195g.f213339d = i51.l.CTRL_INDEX;
                    startAppBrandUIFromOuterEvent.e();
                }
                if (this.f152567e.f152342f) {
                    jq3.r.g(rVar);
                    try {
                        str2 = new String(rVar.field_lvbuffer, ProtocolPackage.ServerEncoding);
                    } catch (UnsupportedEncodingException e16) {
                        m2.n("MicroMsg.ShakeIbeaconService", e16, "%s", "Unsupported");
                        str2 = null;
                    }
                    if (str2 != null) {
                        String[] strArrSplit2 = str2.split(",");
                        if (strArrSplit2.length == 4) {
                            String str6 = strArrSplit2[1];
                            String str7 = strArrSplit2[2];
                            String str8 = strArrSplit2[3];
                            x8.O(str7, 0);
                            x8.O(str8, 0);
                        }
                    }
                }
            }
            ie0.a.h(this, "com/tencent/mm/plugin/shake/ui/ShakeItemListUI$3", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        if (jq3.z.d(i17)) {
            jq3.z.c(rVar, this.f152567e, true);
            ShakeActionReportStruct shakeActionReportStruct2 = new ShakeActionReportStruct();
            rd5.u0 u0Var2 = rd5.t0.f344539d;
            aq3.a aVar2 = new aq3.a(shakeActionReportStruct2, 104);
            rd5.t0 t0Var2 = (rd5.t0) u0Var2;
            t0Var2.getClass();
            t0Var2.w(aVar2, 100L, null);
            ie0.a.h(this, "com/tencent/mm/plugin/shake/ui/ShakeItemListUI$3", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        String str9 = rVar.field_username;
        d3 d3VarN = ((o3) n8.b().r()).n(str9, true);
        d3VarN.getClass();
        if (d3VarN.u2()) {
            Intent intent3 = new Intent();
            intent3.putExtra("Contact_User", str9);
            str = "onItemClick";
            intent3.putExtra("Contact_Scene", this.f152566d == rVar.field_sex ? 23 : 24);
            intent3.putExtra("Sns_from_Scene", 22);
            if (str9 != null && str9.length() > 0) {
                if (d3VarN.o2()) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10298, rVar.field_username + "," + intent3.getIntExtra("Contact_Scene", 23));
                    intent3.putExtra("Contact_Scene", 23);
                }
                intent3.putExtra("CONTACT_INFO_UI_SOURCE", 31);
                intent3.putExtra("CONTACT_INFO_UI_SUB_SOURCE", 3104);
                ((ur.d) ((v1) bv4.n0.c(v1.class))).f375172d.i(intent3, this.f152567e);
            }
        } else {
            str = "onItemClick";
            Intent intent4 = new Intent();
            intent4.putExtra("Contact_User", rVar.field_username);
            intent4.putExtra("Contact_Nick", rVar.field_nickname);
            intent4.putExtra("Contact_Distance", rVar.field_distance);
            intent4.putExtra("Contact_Signature", rVar.field_signature);
            intent4.putExtra("Contact_Province", rVar.D0());
            intent4.putExtra("Contact_City", rVar.y0());
            intent4.putExtra("Contact_Sex", rVar.field_sex);
            intent4.putExtra("Contact_IsLBSFriend", true);
            intent4.putExtra("Contact_VUser_Info", rVar.field_reserved3);
            intent4.putExtra("Contact_VUser_Info_Flag", rVar.field_reserved1);
            intent4.putExtra("Contact_Scene", this.f152566d == rVar.field_sex ? 23 : 24);
            intent4.putExtra("Sns_from_Scene", 22);
            intent4.putExtra("Contact_KSnsIFlag", rVar.field_snsFlag);
            intent4.putExtra("Contact_KSnsBgUrl", rVar.field_sns_bgurl);
            if ((rVar.field_reserved1 & 8) > 0) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10298, rVar.field_username + "," + intent4.getIntExtra("Contact_Scene", 23));
            }
            intent4.putExtra("CONTACT_INFO_UI_SOURCE", 31);
            intent4.putExtra("CONTACT_INFO_UI_SUB_SOURCE", 3104);
            ((ur.d) ((v1) bv4.n0.c(v1.class))).f375172d.i(intent4, this.f152567e);
        }
        ShakeActionReportStruct shakeActionReportStruct3 = new ShakeActionReportStruct();
        shakeActionReportStruct3.f57410h = i16 + 1;
        shakeActionReportStruct3.f57408f = shakeActionReportStruct3.b("ToUsername", rVar.field_username, true);
        shakeActionReportStruct3.f57413k = x8.K0(rVar.field_signature) ? 1L : 2L;
        shakeActionReportStruct3.f57411i = rVar.field_sex;
        shakeActionReportStruct3.f57412j = shakeActionReportStruct3.b("ToUinDistanceStr", rVar.field_distance, true);
        rd5.u0 u0Var3 = rd5.t0.f344539d;
        aq3.a aVar3 = new aq3.a(shakeActionReportStruct3, 101);
        rd5.t0 t0Var3 = (rd5.t0) u0Var3;
        t0Var3.getClass();
        t0Var3.w(aVar3, 100L, null);
        ie0.a.h(this, "com/tencent/mm/plugin/shake/ui/ShakeItemListUI$3", "android/widget/AdapterView$OnItemClickListener", str, "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
