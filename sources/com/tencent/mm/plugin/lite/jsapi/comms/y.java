package com.tencent.mm.plugin.lite.jsapi.comms;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.tencent.mm.plugin.lite.ui.WxaLiteAppApiProxyUI;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class y extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        if (jSONObject == null) {
            this.f134947f.a("param is null");
            return;
        }
        String strOptString = jSONObject.optString("src");
        int iOptInt = jSONObject.optInt("width");
        int iOptInt2 = jSONObject.optInt("height");
        if (TextUtils.isEmpty(strOptString)) {
            com.tencent.mm.sdk.platformtools.m2.e("LiteAppJsApiCropImage", "cropImage fail, src is null", null);
            this.f134947f.a("cropImage fail, src is null");
            return;
        }
        if (iOptInt < 0 || iOptInt2 < 0) {
            com.tencent.mm.sdk.platformtools.m2.e("LiteAppJsApiCropImage", "cropImage fail, src is null", null);
            this.f134947f.a("cropImage fail,  width or height is illegal");
            return;
        }
        HashMap map = new HashMap();
        map.put("src", strOptString);
        map.put("width", String.valueOf(iOptInt));
        map.put("height", String.valueOf(iOptInt2));
        map.put("appId", this.f134947f.f134944a.f335424b);
        map.put("appUuid", String.valueOf(this.f134947f.f134944a.f335423a));
        Intent intent = new Intent();
        intent.setClass(c(), WxaLiteAppApiProxyUI.class);
        intent.putExtra("proxyui_action_code_key", 12);
        intent.putExtra("crop_image_params", map);
        int i16 = vz2.j.A + 1;
        vz2.j.A = i16;
        vz2.j.B.put(Integer.valueOf(i16), this);
        intent.putExtra("callback_id", vz2.j.A);
        Context contextC = c();
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(contextC, arrayList.toArray(), "com/tencent/mm/plugin/lite/jsapi/comms/LiteAppJsApiCropImage", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        contextC.startActivity((Intent) arrayList.get(0));
        ie0.a.f(contextC, "com/tencent/mm/plugin/lite/jsapi/comms/LiteAppJsApiCropImage", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public void h(int i16, int i17, Intent intent) throws JSONException {
        if (i16 == 1000) {
            if (intent == null) {
                com.tencent.mm.sdk.platformtools.m2.e("LiteAppJsApiCropImage", "onActivityResult: data null", null);
                this.f134947f.a("data is null");
                return;
            }
            String stringExtra = intent.getStringExtra("CropImage_OutputPath");
            if (stringExtra == null) {
                com.tencent.mm.sdk.platformtools.m2.e("LiteAppJsApiCropImage", "onActivityResult: crop path null", null);
                this.f134947f.a("crop path is null");
                return;
            }
            if (i17 != -1) {
                w6.h(stringExtra);
                this.f134947f.a("cancel");
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(((xb0.h4) ((yb0.m3) bv4.n0.c(yb0.m3.class))).da(stringExtra).f172704e);
            ((xb0.h4) ((yb0.m3) bv4.n0.c(yb0.m3.class))).getClass();
            String strG = com.tencent.mm.plugin.webview.model.j5.g(arrayList);
            HashMap map = new HashMap();
            map.put("localIds", strG);
            this.f134947f.c(map);
        }
    }
}
