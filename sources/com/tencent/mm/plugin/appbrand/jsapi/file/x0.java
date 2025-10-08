package com.tencent.mm.plugin.appbrand.jsapi.file;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class x0 extends com.tencent.mm.plugin.appbrand.jsapi.z0 {
    public static final int CTRL_INDEX = -2;
    public static final String NAME = "loadLibFiles";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.z0
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public String A(com.tencent.mm.plugin.appbrand.y yVar, JSONObject jSONObject, com.tencent.mm.plugin.appbrand.jsruntime.c0 c0Var) throws JSONException {
        String str;
        String str2;
        ICommLibReader iCommLibReaderZ;
        JSONArray jSONArrayOptJSONArray;
        if (c0Var == null) {
            str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            str2 = str != null ? str : "";
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 4);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            String strU = u(str2, jSONObject2);
            kotlin.jvm.internal.o.f(strU, "makeReturnJson(...)");
            return strU;
        }
        if (yVar == null || (iCommLibReaderZ = yVar.z()) == null) {
            str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            str2 = str != null ? str : "";
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("errno", 4);
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            String strU2 = u(str2, jSONObject3);
            kotlin.jvm.internal.o.f(strU2, "makeReturnJson(...)");
            return strU2;
        }
        if (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("paths")) == null) {
            String strO = o("fail:invalid data");
            kotlin.jvm.internal.o.f(strO, "makeReturnJson(...)");
            return strO;
        }
        je.e.b(jSONArrayOptJSONArray, new w0(iCommLibReaderZ, c0Var));
        String str5 = TextUtils.isEmpty(null) ? "ok" : null;
        str2 = str5 != null ? str5 : "";
        String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject4 = new JSONObject();
        try {
            jSONObject4.put("errno", 0);
        } catch (Exception e18) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
        }
        String strU3 = u(str2, jSONObject4);
        kotlin.jvm.internal.o.f(strU3, "makeReturnJson(...)");
        return strU3;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.j0
    public boolean m() {
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.z0
    public String z(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject) {
        com.tencent.mm.plugin.appbrand.y yVar = (com.tencent.mm.plugin.appbrand.y) lVar;
        return A(yVar, jSONObject, yVar != null ? yVar.getF139120e() : null);
    }
}
