package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.t8;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class s5 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1162;
    public static final String NAME = "cropImage";

    /* renamed from: g */
    public final int f77206g = je.a.a(this);

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        String str;
        String str2;
        t8 t8Var = (t8) lVar;
        Context f139119d = t8Var.getF139119d();
        if (f139119d == null || !(f139119d instanceof Activity)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiCropImage", "cropImage fail,  pageContext is null", null);
            str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            str2 = str != null ? str : "";
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 4);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            t8Var.a(i16, u(str2, jSONObject2));
            return;
        }
        if (jSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiCropImage", "cropImage fail,  data is null", null);
            str = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
            str2 = str != null ? str : "";
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("errno", 101);
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            t8Var.a(i16, u(str2, jSONObject3));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiCropImage", "data:%s", jSONObject);
        String path = jSONObject.optString("src");
        int iOptInt = jSONObject.optInt("width", 0);
        int iOptInt2 = jSONObject.optInt("height", 0);
        if (TextUtils.isEmpty(path)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiCropImage", "cropImage fail,  src is null", null);
            str = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
            str2 = str != null ? str : "";
            String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject4 = new JSONObject();
            try {
                jSONObject4.put("errno", 101);
            } catch (Exception e18) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
            }
            t8Var.a(i16, u(str2, jSONObject4));
            return;
        }
        if (iOptInt > 0 && iOptInt2 > 0) {
            r5 r5Var = new r5(this, path, t8Var, i16, iOptInt2, iOptInt);
            kotlin.jvm.internal.o.g(path, "path");
            if (!wk5.i0.w(path, "http://", false) && !wk5.i0.w(path, "https://", false)) {
                wk5.i0.w(path, "wxfile://", false);
            }
            com.tencent.mm.plugin.appbrand.utils.d0.c(t8Var, path, null, new com.tencent.mm.plugin.appbrand.utils.b5(r5Var, wk5.i0.w(path, "wxfile://", false)));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiCropImage", "cropImage fail,  width or height is illegal", null);
        str = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
        str2 = str != null ? str : "";
        String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject5 = new JSONObject();
        try {
            jSONObject5.put("errno", 101);
        } catch (Exception e19) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e19);
        }
        t8Var.a(i16, u(str2, jSONObject5));
    }
}
