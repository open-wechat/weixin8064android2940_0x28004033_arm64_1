package com.tencent.mm.plugin.appbrand.jsapi;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class f5 extends f {

    @Deprecated
    public static final int CTRL_INDEX = 1427;

    @Deprecated
    public static final String NAME = "disableContextMenu";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) throws JSONException {
        com.tencent.mm.plugin.appbrand.y yVar = (com.tencent.mm.plugin.appbrand.y) lVar;
        ah0.v.V(new e5(yVar, this, jSONObject != null ? jSONObject.optBoolean("disable", false) : false, i16));
        if (yVar != null) {
            String str = TextUtils.isEmpty(null) ? "ok" : null;
            if (str == null) {
                str = "";
            }
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 0);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            yVar.a(i16, u(str, jSONObject2));
        }
    }
}
