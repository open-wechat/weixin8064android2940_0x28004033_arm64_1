package com.tencent.mm.plugin.lite.jsapi.comms;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.lite.ui.WxaLiteAppApiProxyUI;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import dz0.w6;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import nt0.g9;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class h2 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        if (jSONObject == null) {
            this.f134947f.a("fail: data is null");
            return;
        }
        HashMap map = new HashMap();
        map.put("chat_username", jSONObject.optString("chat_username"));
        Intent intent = new Intent();
        intent.setClass(c(), WxaLiteAppApiProxyUI.class);
        intent.putExtra("proxyui_action_code_key", 10);
        intent.putExtra("get_msg_proof_items_params", map);
        int i16 = vz2.j.f387532u + 1;
        vz2.j.f387532u = i16;
        vz2.j.f387533v.put(Integer.valueOf(i16), this);
        intent.putExtra("callback_id", vz2.j.f387532u);
        Context contextC = c();
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(contextC, arrayList.toArray(), "com/tencent/mm/plugin/lite/jsapi/comms/LiteAppJsApiGetMsgProofItems", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        contextC.startActivity((Intent) arrayList.get(0));
        ie0.a.f(contextC, "com/tencent/mm/plugin/lite/jsapi/comms/LiteAppJsApiGetMsgProofItems", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public void l(int i16, int i17, Intent intent) throws JSONException {
        if (i17 != -1) {
            this.f134947f.a("select chat record : cancel");
            return;
        }
        if (intent == null) {
            this.f134947f.a("select chat record : fail");
            return;
        }
        long[] longArrayExtra = intent.getLongArrayExtra("k_outside_expose_proof_item_list");
        String stringExtra = intent.getStringExtra("k_username");
        ArrayList arrayList = new ArrayList();
        boolean z16 = false;
        if (longArrayExtra != null) {
            for (long j16 : longArrayExtra) {
                arrayList.add(sn0.g0.ch(stringExtra, j16));
            }
        }
        int size = arrayList.size();
        String[] strArr = new String[size];
        String[] strArr2 = new String[size];
        String[] strArr3 = new String[size];
        int[] iArr = new int[size];
        int[] iArr2 = new int[size];
        String[] strArr4 = new String[size];
        int i18 = 0;
        while (i18 < size) {
            i8 i8Var = (i8) arrayList.get(i18);
            strArr[i18] = String.valueOf(i8Var.P0());
            if (intent.getBooleanExtra("k_is_group_chat", z16)) {
                if (i8Var.isVideo()) {
                    strArr2[i18] = g9.u(i8Var.Q0());
                } else {
                    strArr2[i18] = g9.u(i8Var.j());
                }
                strArr3[i18] = g9.s(i8Var.j());
            } else {
                if (i8Var.isVideo()) {
                    strArr2[i18] = i8Var.Q0();
                } else {
                    strArr2[i18] = i8Var.j();
                }
                if (com.tencent.mm.storage.d3.O3(i8Var.V0())) {
                    ((w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).getClass();
                    strArr3[i18] = com.tencent.mm.plugin.finder.service.m4.f118706a.h(i8Var.V0());
                } else if (com.tencent.mm.storage.d3.x4(i8Var.V0())) {
                    strArr3[i18] = ((b54.i0) ((s44.y0) bv4.n0.c(s44.y0.class))).aa(i8Var.V0());
                } else {
                    strArr3[i18] = i8Var.V0();
                }
            }
            if (i8Var.J0() == 1) {
                if (com.tencent.mm.storage.d3.O3(i8Var.V0())) {
                    ((w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).getClass();
                    strArr3[i18] = com.tencent.mm.plugin.finder.service.m4.f118706a.f(i8Var.V0());
                } else {
                    strArr3[i18] = nt0.w1.s();
                }
            }
            if (strArr2[i18] == null) {
                strArr2[i18] = "";
            }
            if (strArr3[i18] == null) {
                strArr3[i18] = "";
            }
            if (i8Var.n2()) {
                iArr[i18] = 49;
            } else {
                iArr[i18] = i8Var.getType();
            }
            iArr2[i18] = (int) (i8Var.getCreateTime() / 1000);
            Map mapC = da.c(i8Var.G, "msgsource", null);
            if (mapC != null && mapC.get(".msgsource.signature") != null) {
                strArr4[i18] = (String) mapC.get(".msgsource.signature");
                if (mapC.get(".msgsource.realcreatetime") != null) {
                    iArr2[i18] = x8.O((String) mapC.get(".msgsource.realcreatetime"), (int) (i8Var.getCreateTime() / 1000));
                }
            }
            i18++;
            z16 = false;
        }
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        for (int i19 = 0; i19 < size; i19++) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("newMsgId", strArr[i19]);
                jSONObject2.put("content", strArr2[i19]);
                jSONObject2.put("sender", strArr3[i19]);
                jSONObject2.put("msgType", iArr[i19]);
                jSONObject2.put("msgTime", iArr2[i19]);
                jSONObject2.put("msgSignature", strArr4[i19]);
                jSONArray.put(jSONObject2);
            } catch (JSONException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("LiteAppJsApiGetMsgProofItems", "GetMsgProofItems exception " + e16.getMessage(), null);
            }
        }
        try {
            jSONObject.put("result", jSONArray);
        } catch (JSONException e17) {
            com.tencent.mm.sdk.platformtools.m2.e("LiteAppJsApiGetMsgProofItems", "GetMsgProofItems exception " + e17.getMessage(), null);
        }
        this.f134947f.d(jSONObject, false);
    }
}
