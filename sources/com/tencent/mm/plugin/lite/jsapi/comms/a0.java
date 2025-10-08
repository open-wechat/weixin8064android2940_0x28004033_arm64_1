package com.tencent.mm.plugin.lite.jsapi.comms;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.tencent.map.sdk.comps.vis.VisualLayer;
import com.tencent.mm.plugin.lite.ui.WxaLiteAppApiProxyUI;
import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class a0 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        if (jSONObject == null) {
            this.f134947f.a("param is null");
            return;
        }
        String strOptString = jSONObject.optString("src");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("editingOptions");
        if (TextUtils.isEmpty(strOptString)) {
            com.tencent.mm.sdk.platformtools.m2.e("LiteAppJsApiEditImage", "cropImage fail, src is null", null);
            this.f134947f.a("cropImage fail, src is null");
            return;
        }
        HashMap map = new HashMap();
        map.put("src", strOptString);
        map.put("appId", this.f134947f.f134944a.f335424b);
        map.put("appUuid", String.valueOf(this.f134947f.f134944a.f335423a));
        map.put("editingOptions", jSONObjectOptJSONObject == null ? "" : jSONObjectOptJSONObject.toString());
        Intent intent = new Intent();
        intent.setClass(c(), WxaLiteAppApiProxyUI.class);
        intent.putExtra("proxyui_action_code_key", 13);
        intent.putExtra("edit_image_params", map);
        int i16 = vz2.j.C + 1;
        vz2.j.C = i16;
        vz2.j.D.put(Integer.valueOf(i16), this);
        intent.putExtra("callback_id", vz2.j.C);
        Context contextC = c();
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(contextC, arrayList.toArray(), "com/tencent/mm/plugin/lite/jsapi/comms/LiteAppJsApiEditImage", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        contextC.startActivity((Intent) arrayList.get(0));
        ie0.a.f(contextC, "com/tencent/mm/plugin/lite/jsapi/comms/LiteAppJsApiEditImage", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public void k(int i16, int i17, Intent intent) throws JSONException {
        if (i16 == 1000) {
            if (i17 != -1) {
                this.f134947f.a("cancel");
                return;
            }
            CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel = (CaptureDataManager$CaptureVideoNormalModel) intent.getParcelableExtra("KSEGMENTMEDIAINFO");
            if (captureDataManager$CaptureVideoNormalModel == null) {
                this.f134947f.a(VisualLayer.OnLayerStatusChangedListener.LayerStatusMsg.MSG_ERR_INTERNAL_ERROR);
                return;
            }
            String str = captureDataManager$CaptureVideoNormalModel.f146448f;
            if (TextUtils.isEmpty(str) || !w6.k(str)) {
                this.f134947f.a(VisualLayer.OnLayerStatusChangedListener.LayerStatusMsg.MSG_ERR_INTERNAL_ERROR);
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(((xb0.h4) ((yb0.m3) bv4.n0.c(yb0.m3.class))).da(str).f172704e);
            ((xb0.h4) ((yb0.m3) bv4.n0.c(yb0.m3.class))).getClass();
            String strG = com.tencent.mm.plugin.webview.model.j5.g(arrayList);
            HashMap map = new HashMap();
            map.put("localIds", strG);
            this.f134947f.c(map);
        }
    }
}
