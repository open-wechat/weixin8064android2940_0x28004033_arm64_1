package com.tencent.mm.plugin.lite.jsapi.comms;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.lite.ui.WxaLiteAppApiProxyUI;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class l5 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        if (((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.c()) {
            this.f134947f.a("has already bind phone number");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("LiteAppJsApiStartBindPhone", "startBindPhone", null);
        Intent intent = new Intent();
        intent.setClass(c(), WxaLiteAppApiProxyUI.class);
        intent.putExtra("proxyui_action_code_key", 17);
        int i16 = vz2.j.I + 1;
        vz2.j.I = i16;
        vz2.j.f387511J.put(Integer.valueOf(i16), this);
        intent.putExtra("callback_id", vz2.j.I);
        Context contextC = c();
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(contextC, arrayList.toArray(), "com/tencent/mm/plugin/lite/jsapi/comms/LiteAppJsApiStartBindPhone", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        contextC.startActivity((Intent) arrayList.get(0));
        ie0.a.f(contextC, "com/tencent/mm/plugin/lite/jsapi/comms/LiteAppJsApiStartBindPhone", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public void f(int i16, int i17, Intent intent) throws JSONException {
        if (i16 != 1000) {
            return;
        }
        if (((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.c()) {
            this.f134947f.b();
        } else {
            this.f134947f.a("bind phone fail");
        }
    }
}
