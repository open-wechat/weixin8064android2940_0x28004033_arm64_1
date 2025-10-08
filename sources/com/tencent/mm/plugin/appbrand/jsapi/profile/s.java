package com.tencent.mm.plugin.appbrand.jsapi.profile;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.share.j2;
import com.tencent.mm.plugin.appbrand.l9;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.ui.qc;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import nt0.k2;
import ph5.c1;
import tw4.e1;

/* loaded from: classes7.dex */
public class s implements qc {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f77933d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f77934e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f77935f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ t8 f77936g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f77937h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Context f77938i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f77939m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Bundle f77940n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f77941o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ w f77942p;

    public s(w wVar, String str, String str2, String str3, t8 t8Var, int i16, Context context, String str4, Bundle bundle, int i17) {
        this.f77942p = wVar;
        this.f77933d = str;
        this.f77934e = str2;
        this.f77935f = str3;
        this.f77936g = t8Var;
        this.f77937h = i16;
        this.f77938i = context;
        this.f77939m = str4;
        this.f77940n = bundle;
        this.f77941o = i17;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        if (i16 != 1) {
            HashMap map = new HashMap();
            ArrayList arrayList = new ArrayList();
            HashMap map2 = new HashMap();
            map2.put("eventID", 30);
            arrayList.add(map2);
            map.put("reportInfo", arrayList);
            map.put("actionResult", 2);
            t8 t8Var = this.f77936g;
            int i18 = this.f77937h;
            w wVar = this.f77942p;
            wVar.getClass();
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            map.put("errno", 0);
            t8Var.a(i18, wVar.t("ok", map));
            m2.j("MicroMsg.ShareSpecificWeapp", "action fail, eventID: %s", 30);
            return;
        }
        boolean z16 = intent != null && intent.getBooleanExtra("finish_by_forward_to_wework", false);
        m2.j("MicroMsg.ShareSpecificWeapp", "mmOnActivityResult, finishByForwardToWeWork: %b", Boolean.valueOf(z16));
        if (z16) {
            String string = j2.a(this.f77933d, 0).toString();
            String str2 = this.f77934e;
            String str3 = this.f77935f;
            HashMap map3 = new HashMap();
            map3.put("actionResult", 1);
            HashMap mapH = c1.h(new oh5.l("shareId", string), new oh5.l("shareActionType", 0), new oh5.l("shareTitle", str2), new oh5.l("imageUrl", str3));
            mapH.put("eventID", 33);
            ArrayList arrayList2 = new ArrayList(1);
            arrayList2.add(mapH);
            map3.put("reportInfo", arrayList2);
            t8 t8Var2 = this.f77936g;
            int i19 = this.f77937h;
            w wVar2 = this.f77942p;
            wVar2.getClass();
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            map3.put("errno", 0);
            t8Var2.a(i19, wVar2.t("ok", map3));
            e1.S(this.f77938i, a3.f181964e.getString(R.string.f46532yi));
            m2.j("MicroMsg.ShareSpecificWeapp", "action success", null);
            return;
        }
        if (i17 == -1) {
            String stringExtra = intent == null ? null : intent.getStringExtra("Select_Conv_User");
            if (stringExtra == null || stringExtra.length() == 0) {
                m2.j("MicroMsg.ShareSpecificWeapp", "mmOnActivityResult fail, toUser is null", null);
                return;
            }
            m2.j("MicroMsg.ShareSpecificWeapp", "result success toUser : %s ", stringExtra);
            String stringExtra2 = intent.getStringExtra("custom_send_text");
            k2.d().c(k2.a("wxapp_" + this.f77933d), true).i("prePublishId", "wxapp_" + this.f77933d);
            rn0.q qVar = new rn0.q();
            qVar.f347423f = this.f77934e;
            qVar.f347435i = 33;
            qVar.f347430g2 = this.f77939m;
            qVar.f347434h2 = this.f77933d;
            qVar.f347438i2 = 1;
            qVar.I1 = "wxapp_" + this.f77933d;
            qVar.f347499y = this.f77935f;
            qVar.f347439j = l9.b(this.f77933d);
            qVar.f347487v = this.f77939m;
            qVar.f347491w = this.f77934e;
            rn0.a aVar = new rn0.a();
            aVar.f347175o = this.f77940n.getInt("tradingGuaranteeFlag");
            aVar.f347176p = this.f77940n.getInt("showRelievedBuyFlag");
            aVar.f347179s = this.f77940n.getInt("showFinancialLicenseFlag");
            aVar.L = this.f77941o;
            qVar.f(aVar);
            Bundle bundle = new Bundle();
            bundle.putString(FFmpegMetadataRetriever.METADATA_KEY_TITLE, qVar.f347423f);
            bundle.putInt("type", qVar.f347435i);
            bundle.putString("appbrandUsername", qVar.f347430g2);
            bundle.putString("appbrandAppId", qVar.f347434h2);
            bundle.putInt("appbrandType", qVar.f347438i2);
            bundle.putString("publisherId", qVar.I1);
            bundle.putString("thumburl", qVar.f347499y);
            bundle.putString("url", qVar.f347439j);
            bundle.putString("srcUsername", qVar.f347487v);
            bundle.putString("srcDisplayname", qVar.f347491w);
            bundle.putInt("appbrandTradingGuaranteeFlag", aVar.f347175o);
            bundle.putInt("showRelievedBuyFlag", aVar.f347176p);
            bundle.putInt("showFinancialLicenseFlag", aVar.f347179s);
            bundle.putInt("wxaTradeCommentScore", aVar.L);
            bundle.putString("editText", stringExtra2);
            ArrayList<String> arrayListP1 = x8.P1(stringExtra.split(","));
            bundle.putStringArrayList("toUserList", arrayListP1);
            HashMap map4 = new HashMap();
            ArrayList arrayList3 = new ArrayList();
            map4.put("reportInfo", arrayList3);
            Iterator<String> it = arrayListP1.iterator();
            int i26 = 0;
            while (it.hasNext()) {
                String next = it.next();
                int i27 = i26 + 1;
                qVar.f347446k2 = j2.a(this.f77933d, i26).toString();
                arrayList3.add(new r(this, next.endsWith("@chatroom") ? 31 : 30, qVar));
                i26 = i27;
            }
            com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, bundle, v.class, null);
            map4.put("actionResult", 1);
            t8 t8Var3 = this.f77936g;
            int i28 = this.f77937h;
            w wVar3 = this.f77942p;
            wVar3.getClass();
            String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
            map4.put("errno", 0);
            t8Var3.a(i28, wVar3.t("ok", map4));
            e1.S(this.f77938i, a3.f181964e.getString(R.string.f46532yi));
            m2.j("MicroMsg.ShareSpecificWeapp", "action success", null);
        }
    }
}
