package x61;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class n0 extends com.tencent.mm.plugin.appbrand.jsapi.z0 {
    private static final int CTRL_INDEX = 1063;
    private static final String NAME = "openSystemSetting";

    /* renamed from: g, reason: collision with root package name */
    public static final oh5.g f420955g = oh5.h.a(m0.f420953d);

    @Override // com.tencent.mm.plugin.appbrand.jsapi.z0
    public String z(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject) throws JSONException {
        String str;
        String str2;
        String str3;
        if (lVar == null) {
            m2.s("MicroMsg.AppBrand.JsApiOpenSystemSetting", "invoke, env is null", null);
            str3 = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            str2 = str3 != null ? str3 : "";
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 4);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            String strU = u(str2, jSONObject2);
            kotlin.jvm.internal.o.f(strU, "makeReturnJson(...)");
            return strU;
        }
        Context context = lVar.getContext();
        if (context == null) {
            m2.s("MicroMsg.AppBrand.JsApiOpenSystemSetting", "invoke, context is null", null);
            str3 = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            str2 = str3 != null ? str3 : "";
            String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("errno", 4);
            } catch (Exception e17) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            String strU2 = u(str2, jSONObject3);
            kotlin.jvm.internal.o.f(strU2, "makeReturnJson(...)");
            return strU2;
        }
        if (jSONObject == null || !jSONObject.has("type")) {
            m2.s("MicroMsg.AppBrand.JsApiOpenSystemSetting", "invoke, data is illegal, data: " + jSONObject, null);
            str = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
            str2 = str != null ? str : "";
            String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject4 = new JSONObject();
            try {
                jSONObject4.put("errno", 101);
            } catch (Exception e18) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
            }
            String strU3 = u(str2, jSONObject4);
            kotlin.jvm.internal.o.f(strU3, "makeReturnJson(...)");
            return strU3;
        }
        String strOptString = jSONObject.optString("type");
        m2.j("MicroMsg.AppBrand.JsApiOpenSystemSetting", "invoke, openType: " + strOptString, null);
        di5.l lVar2 = (di5.l) ((Map) ((oh5.n) f420955g).getValue()).get(strOptString);
        if (lVar2 == null) {
            m2.s("MicroMsg.AppBrand.JsApiOpenSystemSetting", "invoke, openAction is null", null);
            str = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
            str2 = str != null ? str : "";
            String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject5 = new JSONObject();
            try {
                jSONObject5.put("errno", 101);
            } catch (Exception e19) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e19);
            }
            String strU4 = u(str2, jSONObject5);
            kotlin.jvm.internal.o.f(strU4, "makeReturnJson(...)");
            return strU4;
        }
        if (((Boolean) lVar2.invoke(context)).booleanValue()) {
            str = TextUtils.isEmpty(null) ? "ok" : null;
            str2 = str != null ? str : "";
            String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject6 = new JSONObject();
            try {
                jSONObject6.put("errno", 0);
            } catch (Exception e26) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e26);
            }
            String strU5 = u(str2, jSONObject6);
            kotlin.jvm.internal.o.f(strU5, "makeReturnJson(...)");
            return strU5;
        }
        m2.j("MicroMsg.AppBrand.JsApiOpenSystemSetting", "invoke, open fail", null);
        str = TextUtils.isEmpty(null) ? "fail:settings page not found" : null;
        str2 = str != null ? str : "";
        String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject7 = new JSONObject();
        try {
            jSONObject7.put("errno", 102101);
        } catch (Exception e27) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e27);
        }
        String strU6 = u(str2, jSONObject7);
        kotlin.jvm.internal.o.f(strU6, "makeReturnJson(...)");
        return strU6;
    }
}
