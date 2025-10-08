package com.tencent.mm.plugin.appbrand.jsapi;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class g8 extends f {
    public static final int CTRL_INDEX = -2;
    public static final String NAME = "notifyDirectGameStabMask";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) throws JSONException {
        com.tencent.mm.plugin.appbrand.y yVar = (com.tencent.mm.plugin.appbrand.y) lVar;
        AppBrandRuntime runtime = yVar != null ? yVar.getRuntime() : null;
        if (runtime != null && runtime.r0() && (runtime instanceof com.tencent.mm.plugin.appbrand.k6)) {
            ((com.tencent.mm.plugin.appbrand.k6) runtime).g1(new f8(runtime, yVar, i16, this));
            return;
        }
        if (yVar != null) {
            String str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            if (str == null) {
                str = "";
            }
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 4);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            yVar.a(i16, u(str, jSONObject2));
        }
    }
}
