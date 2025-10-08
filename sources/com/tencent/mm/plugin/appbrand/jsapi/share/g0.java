package com.tencent.mm.plugin.appbrand.jsapi.share;

import android.text.TextUtils;
import com.tencent.mm.modelmulti.WxaInfo;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.appbrand.utils.d5;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class g0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 1454;
    private static final String NAME = "shareEmojiMessage";

    /* renamed from: g, reason: collision with root package name */
    public final int f78248g = je.a.a(this);

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        String strD;
        String strC;
        WxaInfo wxaInfoA;
        String str;
        String str2;
        t8 t8Var = (t8) lVar;
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.JsApiShareEmojiMessage", "shareEmojiMessage data: " + jSONObject, null);
        if (t8Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("Luggage.JsApiShareEmojiMessage", "shareEmojiMessage fail, env is null", null);
            return;
        }
        if (jSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.s("Luggage.JsApiShareEmojiMessage", "shareEmojiMessage fail, data is null", null);
            str = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
            str2 = str != null ? str : "";
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 101);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            t8Var.a(i16, u(str2, jSONObject2));
            return;
        }
        String strOptString = jSONObject.optString("imagePath", "");
        if (x8.K0(strOptString)) {
            com.tencent.mm.sdk.platformtools.m2.s("Luggage.JsApiShareEmojiMessage", "shareEmojiMessage fail, imagePath is fail", null);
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
        boolean zOptBoolean = jSONObject.optBoolean("useForChatTool", false);
        boolean zOptBoolean2 = jSONObject.optBoolean("needShowEntrance", true);
        String strOptString2 = jSONObject.optString("entrancePath", "");
        if (zOptBoolean) {
            wg0.a aVarI1 = t8Var.getRuntime().i1(g21.c.class);
            kotlin.jvm.internal.o.d(aVarI1);
            strD = ((v41.g) ((g21.c) aVarI1)).d();
        } else {
            strD = "";
        }
        if (zOptBoolean) {
            wg0.a aVarI12 = t8Var.getRuntime().i1(g21.c.class);
            kotlin.jvm.internal.o.d(aVarI12);
            strC = ((v41.g) ((g21.c) aVarI12)).c();
        } else {
            strC = "";
        }
        if (zOptBoolean2) {
            AppBrandRuntime runtime = t8Var.getRuntime();
            kotlin.jvm.internal.o.f(runtime, "getRuntime(...)");
            kotlin.jvm.internal.o.d(strOptString2);
            wxaInfoA = k2.a(runtime, strOptString2);
        } else {
            wxaInfoA = null;
        }
        kotlin.jvm.internal.o.d(strOptString);
        d5.b(t8Var, strOptString, null, new f0(t8Var, i16, this, wxaInfoA, strC, strD));
    }
}
