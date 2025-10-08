package com.tencent.mm.plugin.lite.jsapi.comms;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.lite.ui.WxaLiteAppApiProxyUI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class m4 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) {
        Intent intent = new Intent();
        intent.setClass(com.tencent.mm.sdk.platformtools.a3.f181960a, WxaLiteAppApiProxyUI.class);
        intent.putExtra("proxyui_action_code_key", 11);
        int i16 = vz2.j.f387534w + 1;
        vz2.j.f387534w = i16;
        vz2.j.f387535x.put(Integer.valueOf(i16), this);
        intent.putExtra("callback_id", vz2.j.f387534w);
        Context contextC = c();
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(contextC, arrayList.toArray(), "com/tencent/mm/plugin/lite/jsapi/comms/LiteAppJsApiSelectBank", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        contextC.startActivity((Intent) arrayList.get(0));
        ie0.a.f(contextC, "com/tencent/mm/plugin/lite/jsapi/comms/LiteAppJsApiSelectBank", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public void u(int i16, int i17, Intent intent) throws JSONException {
        if (intent == null) {
            this.f134947f.a("cancel");
            return;
        }
        String stringExtra = intent.getStringExtra("bank_name");
        String stringExtra2 = intent.getStringExtra("bank_icon");
        String stringExtra3 = intent.getStringExtra("bank_type");
        HashMap map = new HashMap();
        map.put("bankType", stringExtra3);
        map.put("bankName", stringExtra);
        map.put("bankIcon", stringExtra2);
        this.f134947f.c(map);
    }
}
