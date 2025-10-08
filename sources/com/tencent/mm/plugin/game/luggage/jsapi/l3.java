package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class l3 extends com.tencent.mm.plugin.webview.luggage.jsapi.r5 {
    @Override // zc.c
    public String b() {
        return "preloadLiteApp";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
        JSONObject jSONObjectE = com.tencent.mm.plugin.webview.luggage.util.g.e(str);
        String strOptString = jSONObjectE.optString("appId");
        if (x8.K0(strOptString)) {
            q5Var.a("preloadLiteApp fail. appId is null", null);
            return;
        }
        if (Boolean.valueOf(jSONObjectE.optBoolean("onlyUpdate", false)).booleanValue()) {
            if (((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Zb(strOptString) == null) {
                q5Var.a("preloadLiteApp update success.", null);
                return;
            } else {
                ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Ia(strOptString, null);
                q5Var.a("preloadLiteApp update success.", null);
                return;
            }
        }
        if (Boolean.valueOf(jSONObjectE.optBoolean("onlyDownload", false)).booleanValue()) {
            ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Ia(strOptString, null);
            q5Var.a("preloadLiteApp download success.", null);
        } else {
            ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).ld(context, strOptString, jSONObjectE.has(ConstantsKinda.INTENT_LITEAPP_PATH) ? jSONObjectE.optString(ConstantsKinda.INTENT_LITEAPP_PATH) : "", Boolean.valueOf(jSONObjectE.optBoolean("onlyPreLoadBaseLib", false)).booleanValue() ? "updateBaseLibPath" : "preloadLiteApp");
            q5Var.a("preloadLiteApp success.", null);
        }
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }
}
