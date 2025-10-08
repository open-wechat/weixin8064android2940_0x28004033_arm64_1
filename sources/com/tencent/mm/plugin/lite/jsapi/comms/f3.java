package com.tencent.mm.plugin.lite.jsapi.comms;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.lite.ui.WxaLiteAppApiProxyUI;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class f3 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j("LiteAppJsApiOpenCTID", "Invoke openCTID", null);
        if (jSONObject == null) {
            this.f134947f.a("data is null");
            return;
        }
        String strOptString = jSONObject.optString("orgID");
        String strOptString2 = jSONObject.optString("appID");
        String strOptString3 = jSONObject.optString("bizSeq");
        String strOptString4 = jSONObject.optString("type");
        if (x8.K0(strOptString) || x8.K0(strOptString2)) {
            this.f134947f.a("invalid arguments");
            return;
        }
        HashMap map = new HashMap();
        map.put("orgID", strOptString);
        map.put("appID", strOptString2);
        map.put("bizSeq", strOptString3);
        map.put("type", strOptString4);
        Intent intent = new Intent();
        intent.setClass(c(), WxaLiteAppApiProxyUI.class);
        intent.putExtra("proxyui_action_code_key", 18);
        int i16 = vz2.j.K + 1;
        vz2.j.K = i16;
        vz2.j.L.put(Integer.valueOf(i16), this);
        intent.putExtra("callback_id", vz2.j.K);
        intent.putExtra("open_ctid_params", map);
        Context contextC = c();
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(contextC, arrayList.toArray(), "com/tencent/mm/plugin/lite/jsapi/comms/LiteAppJsApiOpenCTID", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        contextC.startActivity((Intent) arrayList.get(0));
        ie0.a.f(contextC, "com/tencent/mm/plugin/lite/jsapi/comms/LiteAppJsApiOpenCTID", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public void n(int i16, int i17, Intent intent) throws JSONException {
        if (i16 != 18) {
            return;
        }
        StringBuilder sb6 = new StringBuilder("JsApiOpenCTID onActivityResult requestCode: ");
        sb6.append(i16);
        sb6.append(", resultCode: ");
        sb6.append(i17);
        sb6.append(", retData: ");
        sb6.append(intent == null);
        com.tencent.mm.sdk.platformtools.m2.j("LiteAppJsApiOpenCTID", sb6.toString(), null);
        if (i17 != -1 || intent == null) {
            this.f134947f.a("open CTID fail");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            String stringExtra = intent.getStringExtra("resultCode");
            if (stringExtra == null) {
                stringExtra = "";
            }
            jSONObject.put("resultCode", stringExtra);
            String stringExtra2 = intent.getStringExtra("resultDesc");
            if (stringExtra2 == null) {
                stringExtra2 = "";
            }
            jSONObject.put("resultDesc", stringExtra2);
            String stringExtra3 = intent.getStringExtra("idCardAuthData");
            if (stringExtra3 == null) {
                stringExtra3 = "";
            }
            jSONObject.put("idCardAuthData", stringExtra3);
            String stringExtra4 = intent.getStringExtra("certPwdData");
            if (stringExtra4 == null) {
                stringExtra4 = "";
            }
            jSONObject.put("certPwdData", stringExtra4);
            String stringExtra5 = intent.getStringExtra("resultData");
            jSONObject.put("resultData", stringExtra5 != null ? stringExtra5 : "");
            this.f134947f.d(jSONObject, false);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("LiteAppJsApiOpenCTID", "json exception: %s", e16.getMessage());
            this.f134947f.a("open CTID json exception");
        }
    }
}
