package com.tencent.mm.plugin.lite.jsapi.comms;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.lite.ui.WxaLiteAppApiProxyUI;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class l extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        if (jSONObject == null) {
            this.f134947f.a("fail: data is null");
            return;
        }
        String strOptString = jSONObject.optString("card_list");
        String strOptString2 = jSONObject.optString("srcUsername");
        String strOptString3 = jSONObject.optString("url");
        String strOptString4 = jSONObject.optString("consumedCardId");
        String strOptString5 = jSONObject.optString("template_id");
        if (x8.K0(strOptString)) {
            this.f134947f.a("fail: cardlist is null");
            return;
        }
        HashMap map = new HashMap();
        map.put("card_list", strOptString);
        map.put("srcUsername", strOptString2);
        map.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, String.valueOf(7));
        map.put("url", strOptString3);
        map.put("consumedCardId", strOptString4);
        map.put("template_id", strOptString5);
        Intent intent = new Intent();
        intent.setClass(c(), WxaLiteAppApiProxyUI.class);
        intent.putExtra("proxyui_action_code_key", 1);
        intent.putExtra("batch_add_card_params", map);
        int i16 = vz2.j.f387514c + 1;
        vz2.j.f387514c = i16;
        vz2.j.f387515d.put(Integer.valueOf(i16), this);
        intent.putExtra("callback_id", vz2.j.f387514c);
        Context contextC = c();
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(contextC, arrayList.toArray(), "com/tencent/mm/plugin/lite/jsapi/comms/LiteAppJsApiBatchAddCard", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        contextC.startActivity((Intent) arrayList.get(0));
        ie0.a.f(contextC, "com/tencent/mm/plugin/lite/jsapi/comms/LiteAppJsApiBatchAddCard", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public void e(int i16, int i17, Intent intent) throws JSONException {
        if (i16 == 1) {
            HashMap map = new HashMap();
            if (intent != null) {
                String stringExtra = intent.getStringExtra("card_list");
                boolean z16 = x8.f182599a;
                if (stringExtra == null) {
                    stringExtra = "";
                }
                map.put("card_list", stringExtra);
            }
            if (i17 == -1) {
                this.f134947f.c(map);
                return;
            }
            if ((intent != null ? intent.getIntExtra("result_code", 2) : 2) == 2) {
                this.f134947f.a("fail");
            } else {
                this.f134947f.a("cancel");
            }
        }
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 1;
    }
}
