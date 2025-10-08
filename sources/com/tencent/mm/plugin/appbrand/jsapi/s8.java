package com.tencent.mm.plugin.appbrand.jsapi;

import android.content.Intent;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class s8 implements ue.l {

    /* renamed from: a */
    public final /* synthetic */ t8 f78013a;

    /* renamed from: b */
    public final /* synthetic */ c0 f78014b;

    /* renamed from: c */
    public final /* synthetic */ int f78015c;

    public s8(t8 t8Var, c0 c0Var, int i16) {
        this.f78013a = t8Var;
        this.f78014b = c0Var;
        this.f78015c = i16;
    }

    @Override // ue.l
    public final boolean a(int i16, int i17, Intent intent) throws JSONException {
        String str;
        String str2;
        t8 t8Var = this.f78013a;
        if (t8Var.f78561g != i16) {
            return false;
        }
        int i18 = this.f78015c;
        c0 c0Var = this.f78014b;
        if (i17 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiOpenAddressEditor", "invoke, add cancel", null);
            t8Var.getClass();
            str = TextUtils.isEmpty(null) ? "cancel" : null;
            str2 = str != null ? str : "";
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errno", 1);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            c0Var.a(i18, t8Var.u(str2, jSONObject));
            return true;
        }
        if (-1 != i17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.JsApiOpenAddressEditor", "invoke, resultCode: " + i17, null);
            t8Var.getClass();
            str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            str2 = str != null ? str : "";
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 4);
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            c0Var.a(i18, t8Var.u(str2, jSONObject2));
            return true;
        }
        if (intent != null) {
            Map mapA = e.a(intent);
            if (mapA != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiOpenAddressEditor", "invoke, add ok", null);
                t8Var.getClass();
                String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                if (!(mapA instanceof HashMap)) {
                    mapA = new HashMap(mapA);
                }
                mapA.put("errno", 0);
                c0Var.a(i18, t8Var.t("ok", mapA));
                return true;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.JsApiOpenAddressEditor", "invoke, res is null", null);
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.JsApiOpenAddressEditor", "invoke, resultData is null", null);
        t8Var.getClass();
        str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
        str2 = str != null ? str : "";
        String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("errno", 4);
        } catch (Exception e18) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
        }
        c0Var.a(i18, t8Var.u(str2, jSONObject3));
        return true;
    }
}
