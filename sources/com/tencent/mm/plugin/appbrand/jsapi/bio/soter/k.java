package com.tencent.mm.plugin.appbrand.jsapi.bio.soter;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class k extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 277;
    public static final String NAME = "startSoterAuthentication";

    public static void C(k kVar, l lVar, int i16, Bundle bundle, String str) {
        int i17;
        String string;
        String string2;
        String string3;
        byte b16;
        kVar.getClass();
        String string4 = "";
        if (bundle != null) {
            i17 = bundle.getInt("err_code");
            string = bundle.getString("err_msg");
            string2 = bundle.getString("result_json");
            string3 = bundle.getString("result_json_signature");
            b16 = bundle.getByte("use_mode");
        } else {
            i17 = -1;
            string = "not returned";
            string2 = "";
            string3 = string2;
            b16 = 0;
        }
        JSONArray jSONArrayB = a.b(b16);
        if (jSONArrayB.length() > 0) {
            try {
                string4 = jSONArrayB.getString(0);
            } catch (JSONException e16) {
                m2.n("MicroMsg.JsApiStartSoterAuthentication", e16, "hy: json error in callback", new Object[0]);
            }
        }
        HashMap map = new HashMap(5);
        map.put("authMode", string4);
        map.put("errCode", Integer.valueOf(i17));
        map.put("resultJSON", string2);
        map.put("resultJSONSignature", string3);
        if ("fail".equals(str)) {
            str = str + " " + string;
        }
        lVar.a(i16, kVar.r(str, map));
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        String str;
        m2.j("MicroMsg.JsApiStartSoterAuthentication", "hy: JsApiStartSoterAuthentication", null);
        Activity activityA = mt4.a.a(lVar.getContext());
        if (activityA == null) {
            m2.e("MicroMsg.JsApiStartSoterAuthentication", "JsApiStartSoterAuthentication context is null, appId is %s", lVar.getAppId());
            lVar.a(i16, o("fail:internal error invalid android context"));
            return;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("requestAuthModes");
        String strOptString = jSONObject.optString("challenge");
        String strOptString2 = jSONObject.optString("authContent");
        Intent intent = new Intent();
        intent.setClassName(activityA, "com.tencent.mm.plugin.soter.ui.SoterAuthenticationUIWC");
        Object[] objArr = new Object[1];
        objArr[0] = jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray.toString() : null;
        m2.j("MicroMsg.AppBrandSoterTranslateUtil", "hy: translating string array: %s", objArr);
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
            str = "0x00";
        } else {
            byte bA = 0;
            for (int i17 = 0; i17 < jSONArrayOptJSONArray.length(); i17++) {
                try {
                    bA = (byte) (bA | a.a(jSONArrayOptJSONArray.getString(i17)));
                } catch (JSONException e16) {
                    m2.n("MicroMsg.AppBrandSoterTranslateUtil", e16, "hy: json error in translate", new Object[0]);
                }
            }
            str = "0x" + Integer.toHexString(bA);
            m2.j("MicroMsg.AppBrandSoterTranslateUtil", "hy: translated bitsetStr: %s", str);
        }
        intent.putExtra("auth_mode", str);
        intent.putExtra("challenge", strOptString);
        intent.putExtra("auth_content", strOptString2);
        intent.putExtra("key_soter_fp_mp_scene", 0);
        ue.h.a(activityA).f(new j(this, lVar, i16));
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(1000);
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.k(activityA, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/jsapi/bio/soter/JsApiStartSoterAuthentication", "invoke", "(Lcom/tencent/mm/plugin/appbrand/jsapi/AppBrandComponent;Lorg/json/JSONObject;I)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
    }
}
