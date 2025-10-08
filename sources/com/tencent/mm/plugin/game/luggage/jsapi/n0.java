package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class n0 extends com.tencent.mm.plugin.webview.luggage.jsapi.s5 {
    @Override // zc.c
    public String b() {
        return "getLiteAppSwitch";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) throws JSONException {
        JSONObject jSONObjectE;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObjectE = com.tencent.mm.plugin.webview.luggage.util.g.e(str);
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiGetLiteAppSwitch", e16, "", new Object[0]);
        }
        if (jSONObjectE != null && jSONObjectE.has("appId")) {
            String string = jSONObjectE.getString("appId");
            boolean zYc = ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).yc(string);
            boolean z16 = v9.f182561c || zYc;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetLiteAppSwitch", "isLiteAppCanOpen value: %s", Boolean.valueOf(zYc));
            boolean z17 = jSONObjectE.has("needPkg") ? jSONObjectE.getBoolean("needPkg") : true;
            WxaLiteAppInfo wxaLiteAppInfoZb = ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Zb(string);
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.B(1293L, 80L, 1L);
            if (z16) {
                g0Var.B(1293L, 81L, 1L);
                if (wxaLiteAppInfoZb == null) {
                    if (((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Db() == null) {
                        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).getClass();
                        com.tencent.mm.plugin.lite.logic.z0.r().h(null);
                    }
                    ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Ia(string, null);
                    if (z17) {
                        g0Var.B(1293L, 82L, 1L);
                        z16 = false;
                    }
                }
            }
            StringBuilder sb6 = new StringBuilder();
            sb6.append(string);
            sb6.append(",");
            sb6.append(z17 ? 1 : 0);
            sb6.append(",");
            sb6.append(z16 ? 1 : 0);
            g0Var.kvStat(20982, sb6.toString());
            StringBuilder sb7 = new StringBuilder("debug:false, coolassist:");
            sb7.append(v9.f182561c);
            sb7.append(", enable:");
            sb7.append(zYc);
            sb7.append(",info:");
            sb7.append(wxaLiteAppInfoZb == null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetLiteAppSwitch", sb7.toString(), null);
            jSONObject.put(TPReportKeys.LiveExKeys.LIVE_EX_DEFINATION_SWICH, z16);
            q5Var.a(null, jSONObject);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiGetLiteAppSwitch", "invalid appId", null);
        jSONObject.put(TPReportKeys.LiveExKeys.LIVE_EX_DEFINATION_SWICH, false);
        q5Var.a(null, jSONObject);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }
}
