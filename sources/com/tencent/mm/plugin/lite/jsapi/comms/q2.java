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
public class q2 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        if (jSONObject == null) {
            this.f134947f.a("data is null");
            return;
        }
        String strOptString = jSONObject.optString("tousername");
        String strOptString2 = jSONObject.optString("extmsg");
        String strVb = ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).vb(str);
        if (x8.K0(strOptString)) {
            this.f134947f.a("fail: username is null");
            return;
        }
        HashMap map = new HashMap();
        map.put("tousername", strOptString);
        map.put("extmsg", strOptString2);
        map.put("url", strVb);
        Intent intent = new Intent();
        intent.setClass(c(), WxaLiteAppApiProxyUI.class);
        intent.putExtra("proxyui_action_code_key", 3);
        intent.putExtra("jump_to_biz_profile_params", map);
        int i16 = vz2.j.f387518g + 1;
        vz2.j.f387518g = i16;
        vz2.j.f387519h.put(Integer.valueOf(i16), this);
        intent.putExtra("callback_id", vz2.j.f387518g);
        Context contextC = c();
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(contextC, arrayList.toArray(), "com/tencent/mm/plugin/lite/jsapi/comms/LiteAppJsApiJumpToBizProfile", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        contextC.startActivity((Intent) arrayList.get(0));
        ie0.a.f(contextC, "com/tencent/mm/plugin/lite/jsapi/comms/LiteAppJsApiJumpToBizProfile", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public void m(int i16, int i17, Intent intent) throws JSONException {
        if (i16 == 3) {
            if (i17 == -1) {
                this.f134947f.b();
                return;
            }
            if (i17 == 0) {
                this.f134947f.a("canceled");
            } else if (i17 == 2 || i17 == 3) {
                this.f134947f.a("check_fail");
            } else {
                this.f134947f.a("fail");
                com.tencent.mm.sdk.platformtools.m2.e("LiteAppJsApiJumpToBizProfile", "unknown resultCode", null);
            }
        }
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 1;
    }
}
