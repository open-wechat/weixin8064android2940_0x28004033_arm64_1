package com.tencent.mm.plugin.appbrand.jsapi;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class ua extends f {

    @Deprecated
    public static final int CTRL_INDEX = 678;

    @Deprecated
    public static final String NAME = "predownloadMiniProgramPackage";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        if (jSONObject == null || lVar == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiPredownloadMiniProgramPackage", "invoke with appId:" + lVar.getAppId() + ", data:" + jSONObject + ", callbackId:" + i16, null);
        String strOptString = jSONObject.optString(gl.d4.COL_USERNAME);
        String strOptString2 = jSONObject.optString("appId");
        boolean z16 = true;
        if (strOptString == null || strOptString.length() == 0) {
            if (strOptString2 != null && strOptString2.length() != 0) {
                z16 = false;
            }
            if (z16) {
                lVar.a(i16, o("fail:invalid data"));
                return;
            }
        }
        String strOptString3 = jSONObject.optString(ConstantsKinda.INTENT_LITEAPP_PATH);
        String strOptString4 = jSONObject.optString("moduleName");
        int iOptInt = jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
        com.tencent.mm.plugin.appbrand.service.k5 k5Var = new com.tencent.mm.plugin.appbrand.service.k5();
        k5Var.f83527a = strOptString;
        k5Var.f83528b = strOptString2;
        k5Var.f83530d = strOptString3;
        k5Var.f83531e = strOptString4;
        k5Var.f83529c = iOptInt;
        k5Var.f83532f = new sa(strOptString2, strOptString4, iOptInt, lVar, i16, this);
        zs4.b.g(new ta(lVar, k5Var));
        ((com.tencent.mm.plugin.appbrand.service.m5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.m5.class)).u3(k5Var);
    }
}
