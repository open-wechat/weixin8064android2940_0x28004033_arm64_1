package com.tencent.mm.plugin.appbrand.jsapi;

import android.content.Intent;
import android.text.TextUtils;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class u4 implements ue.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.t8 f78568a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f78569b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ w4 f78570c;

    public u4(com.tencent.mm.plugin.appbrand.t8 t8Var, int i16, w4 w4Var) {
        this.f78568a = t8Var;
        this.f78569b = i16;
        this.f78570c = w4Var;
    }

    @Override // ue.k
    public final void onResult(int i16, Intent intent) throws JSONException {
        String str;
        String str2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChoosePhoneNumberAreaCode", "resultCode: " + i16 + ", data:" + intent, null);
        w4 w4Var = this.f78570c;
        int i17 = this.f78569b;
        com.tencent.mm.plugin.appbrand.t8 t8Var = this.f78568a;
        if (i16 != 100) {
            w4Var.getClass();
            str = TextUtils.isEmpty(null) ? "cancel" : null;
            str2 = str != null ? str : "";
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errno", 1);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            t8Var.a(i17, w4Var.u(str2, jSONObject));
            return;
        }
        String stringExtra = intent.getStringExtra("country_name");
        String stringExtra2 = intent.getStringExtra("couttry_code");
        if (stringExtra2 == null || stringExtra2.length() == 0) {
            if (stringExtra == null || stringExtra.length() == 0) {
                w4Var.getClass();
                str = TextUtils.isEmpty(null) ? "cancel" : null;
                str2 = str != null ? str : "";
                String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("errno", 1);
                } catch (Exception e17) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
                }
                t8Var.a(i17, w4Var.u(str2, jSONObject2));
                return;
            }
        }
        HashMap map = new HashMap();
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        map.put("areaCode", stringExtra2);
        map.put("areaName", stringExtra != null ? stringExtra : "");
        w4Var.getClass();
        String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
        map.put("errno", 0);
        t8Var.a(i17, w4Var.t("ok", map));
    }
}
