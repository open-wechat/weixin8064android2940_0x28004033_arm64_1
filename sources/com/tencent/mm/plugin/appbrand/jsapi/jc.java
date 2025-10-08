package com.tencent.mm.plugin.appbrand.jsapi;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class jc extends f {
    private static final int CTRL_INDEX = 1129;
    private static final String NAME = "sendSms";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) throws JSONException {
        String str;
        String str2;
        com.tencent.mm.plugin.appbrand.t8 t8Var = (com.tencent.mm.plugin.appbrand.t8) lVar;
        if (t8Var == null || jSONObject == null) {
            return;
        }
        String strOptString = jSONObject.optString("content", "");
        int length = strOptString.length();
        Pattern patternCompile = Pattern.compile("[\\x00-\\x7f]+");
        kotlin.jvm.internal.o.f(patternCompile, "compile(...)");
        boolean zMatches = patternCompile.matcher(strOptString).matches();
        if ((zMatches && length > 160) || (!zMatches && length > 70)) {
            str = TextUtils.isEmpty(null) ? "fail:the content of the text message exceeds the limit" : null;
            str2 = str != null ? str : "";
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 1517001);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            t8Var.a(i16, u(str2, jSONObject2));
            return;
        }
        String strA = eo.r0.a(jSONObject.optString("phoneNumber", ""));
        Context f139119d = t8Var.getF139119d();
        Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse("smsto:" + strA));
        intent.putExtra("sms_body", strOptString);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(f139119d, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/jsapi/JsApiSendSms", "invoke", "(Lcom/tencent/mm/plugin/appbrand/AppBrandService;Lorg/json/JSONObject;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        f139119d.startActivity((Intent) arrayList.get(0));
        ie0.a.f(f139119d, "com/tencent/mm/plugin/appbrand/jsapi/JsApiSendSms", "invoke", "(Lcom/tencent/mm/plugin/appbrand/AppBrandService;Lorg/json/JSONObject;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        str = TextUtils.isEmpty(null) ? "ok" : null;
        str2 = str != null ? str : "";
        String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("errno", 0);
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
        }
        t8Var.a(i16, u(str2, jSONObject3));
    }
}
