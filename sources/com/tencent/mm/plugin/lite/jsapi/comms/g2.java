package com.tencent.mm.plugin.lite.jsapi.comms;

import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class g2 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j("LiteAppJsApiGetLiteAppPackageInfo", "Invoke getLiteAppPackageInfo", null);
        String strOptString = jSONObject.optString("appId");
        if (x8.K0(strOptString)) {
            this.f134947f.a("invalid appId");
            return;
        }
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).getClass();
        WxaLiteAppInfo wxaLiteAppInfoY = com.tencent.mm.plugin.lite.logic.z0.r().y(strOptString);
        if (wxaLiteAppInfoY == null) {
            this.f134947f.a("cannot find app");
            return;
        }
        String strHc = ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).hc(wxaLiteAppInfoY.path, strOptString, wxaLiteAppInfoY.signatureKey);
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("appId", strOptString);
            jSONObject2.put("patchId", wxaLiteAppInfoY.patchId);
            jSONObject2.put("type", wxaLiteAppInfoY.type);
            jSONObject2.put(gl.d4.COL_UPDATETIME, wxaLiteAppInfoY.updateTime);
            jSONObject2.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, strHc);
        } catch (JSONException unused) {
        }
        this.f134947f.d(jSONObject2, false);
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 1;
    }
}
