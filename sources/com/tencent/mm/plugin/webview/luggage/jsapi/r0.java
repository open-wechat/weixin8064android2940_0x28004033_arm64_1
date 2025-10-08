package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Intent;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.v9;
import java.util.HashMap;

/* loaded from: classes.dex */
public class r0 implements v9 {

    /* renamed from: d */
    public final /* synthetic */ zc.b f172413d;

    /* renamed from: e */
    public final /* synthetic */ s0 f172414e;

    public r0(s0 s0Var, zc.b bVar) {
        this.f172414e = s0Var;
        this.f172413d = bVar;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        zc.b bVar;
        Object obj;
        Object obj2;
        String str;
        s0 s0Var = this.f172414e;
        if (i16 == (s0Var.hashCode() & 65535)) {
            zc.b bVar2 = this.f172413d;
            ((MMActivity) ((com.tencent.mm.plugin.webview.luggage.e0) bVar2.f443391a).f443406d).mmSetOnActivityResultCallback(null);
            if (i17 != -1 || intent == null) {
                bVar = bVar2;
            } else {
                String stringExtra = intent.getStringExtra("nationalCode");
                boolean z16 = x8.f182599a;
                if (stringExtra == null) {
                    stringExtra = "";
                }
                String stringExtra2 = intent.getStringExtra("userName");
                if (stringExtra2 == null) {
                    stringExtra2 = "";
                }
                String stringExtra3 = intent.getStringExtra("telNumber");
                if (stringExtra3 == null) {
                    stringExtra3 = "";
                }
                String stringExtra4 = intent.getStringExtra("addressPostalCode");
                if (stringExtra4 == null) {
                    stringExtra4 = "";
                }
                String stringExtra5 = intent.getStringExtra("proviceFirstStageName");
                String str2 = stringExtra5 == null ? "" : stringExtra5;
                String stringExtra6 = intent.getStringExtra("addressCitySecondStageName");
                String str3 = stringExtra6 != null ? stringExtra6 : "";
                String stringExtra7 = intent.getStringExtra("addressCountiesThirdStageName");
                String str4 = stringExtra7 == null ? "" : stringExtra7;
                String stringExtra8 = intent.getStringExtra("addressCountiesFourStageName");
                if (stringExtra8 == null) {
                    stringExtra8 = "";
                }
                String stringExtra9 = intent.getStringExtra("addressDetailInfo");
                if (stringExtra9 == null) {
                    stringExtra9 = "";
                }
                if (TextUtils.isEmpty(stringExtra8) || stringExtra9.startsWith(stringExtra8)) {
                    obj = "addressDetailInfo";
                    obj2 = "proviceFirstStageName";
                    str = stringExtra9;
                } else {
                    obj = "addressDetailInfo";
                    obj2 = "proviceFirstStageName";
                    str = String.format("%s%s", stringExtra8, stringExtra9);
                }
                String str5 = str;
                String str6 = stringExtra9;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiEditAddress", "first =  " + str2 + " ; detail =" + stringExtra9 + "; second = " + str3 + " ; tel = " + stringExtra3 + "; third = " + str4, null);
                if (!x8.K0(stringExtra2)) {
                    HashMap map = new HashMap();
                    s0Var.getClass();
                    map.put("nationalCode", stringExtra.length() < 6 ? stringExtra : stringExtra.substring(0, 6));
                    map.put("nationalCodeFull", stringExtra);
                    map.put("userName", stringExtra2);
                    map.put("telNumber", stringExtra3);
                    map.put("addressPostalCode", stringExtra4);
                    map.put(obj2, str2);
                    map.put("addressCitySecondStageName", str3);
                    map.put("addressCountiesThirdStageName", str4);
                    map.put("addressStreetFourthStageName", stringExtra8);
                    map.put(obj, str5);
                    map.put("addressDetailInfoNew", str6);
                    bVar2.d(map);
                    return;
                }
                bVar = bVar2;
            }
            if (i17 == 0) {
                bVar.c("cancel", null);
            } else {
                bVar.c("fail", null);
            }
        }
    }
}
