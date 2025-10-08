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
public class k extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        if (jSONObject == null) {
            this.f134947f.a("data is null");
            return;
        }
        ((l20.e) ((m20.e) bv4.n0.c(m20.e.class))).getClass();
        if (!com.tencent.mm.model.gdpr.g.a()) {
            y(str, jSONObject, z16);
            return;
        }
        String strOptString = jSONObject.optString(gl.d4.COL_USERNAME);
        if (x8.K0(strOptString)) {
            this.f134947f.a("username is null");
            return;
        }
        ((l20.e) ((m20.e) bv4.n0.c(m20.e.class))).aa(com.tencent.mm.sdk.platformtools.a3.f181960a, com.tencent.mm.model.gdpr.a.BIZ, strOptString, new j(this, str, jSONObject, z16));
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public void d(int i16) throws JSONException {
        if (i16 != -2) {
            if (i16 == -1) {
                this.f134947f.a("fail");
                return;
            } else if (i16 == 0) {
                this.f134947f.a("cancel");
                return;
            } else if (i16 != 1) {
                this.f134947f.a("fail");
                return;
            }
        }
        this.f134947f.b();
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 0;
    }

    public final void y(String str, JSONObject jSONObject, boolean z16) {
        String strOptString = jSONObject.optString("webtype");
        String strOptString2 = jSONObject.optString(gl.d4.COL_USERNAME);
        String strOptString3 = jSONObject.optString(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE);
        String strOptString4 = jSONObject.optString("scenenote");
        String strOptString5 = jSONObject.optString("profileReportInfo");
        if (strOptString == null || strOptString.length() == 0 || strOptString2 == null || strOptString2.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("LiteAppJsApiAddContact", "addContact fail, invalid arguments, webType = " + strOptString + ", username" + strOptString2, null);
            this.f134947f.a("addContact: fail");
            return;
        }
        int iO = x8.O(strOptString, -1);
        if (iO == -1) {
            com.tencent.mm.sdk.platformtools.m2.e("LiteAppJsApiAddContact", "addContact fail, parseInt fail, str = ".concat(strOptString), null);
            this.f134947f.a("addContact: fail");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("LiteAppJsApiAddContact", "addContact scene = %s, sceneNote = %s", strOptString3, strOptString4);
        HashMap map = new HashMap();
        map.put("webtype", strOptString);
        map.put(gl.d4.COL_USERNAME, strOptString2);
        map.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, strOptString3);
        map.put("addscene", String.valueOf(iO));
        map.put("scenenote", strOptString4);
        map.put("profileReportInfo", strOptString5);
        Intent intent = new Intent();
        intent.setClass(c(), WxaLiteAppApiProxyUI.class);
        intent.putExtra("proxyui_action_code_key", 2);
        int i16 = vz2.j.f387516e + 1;
        vz2.j.f387516e = i16;
        vz2.j.f387517f.put(Integer.valueOf(i16), this);
        intent.putExtra("callback_id", vz2.j.f387516e);
        intent.putExtra("add_contact_params", map);
        Context contextC = c();
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(contextC, arrayList.toArray(), "com/tencent/mm/plugin/lite/jsapi/comms/LiteAppJsApiAddContact", "addContact", "(Ljava/lang/String;Lorg/json/JSONObject;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        contextC.startActivity((Intent) arrayList.get(0));
        ie0.a.f(contextC, "com/tencent/mm/plugin/lite/jsapi/comms/LiteAppJsApiAddContact", "addContact", "(Ljava/lang/String;Lorg/json/JSONObject;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
