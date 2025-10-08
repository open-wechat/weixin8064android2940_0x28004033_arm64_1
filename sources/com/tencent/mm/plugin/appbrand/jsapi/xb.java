package com.tencent.mm.plugin.appbrand.jsapi;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchReferrer;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import com.tencent.mm.plugin.appbrand.ui.AppBrandUI;
import com.tencent.mm.ui.nk;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class xb extends f {
    private static final int CTRL_INDEX = -2;
    private static final String NAME = "restart";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        com.tencent.mm.plugin.appbrand.k6 k6VarT1;
        com.tencent.mm.plugin.appbrand.y yVar = (com.tencent.mm.plugin.appbrand.y) lVar;
        String strOptString = jSONObject.optString("url");
        boolean zOptBoolean = jSONObject.optBoolean("force", false);
        if (TextUtils.isEmpty(strOptString)) {
            yVar.a(i16, o("fail: empty url"));
            return;
        }
        if (yVar instanceof com.tencent.mm.plugin.appbrand.service.c0) {
            k6VarT1 = ((com.tencent.mm.plugin.appbrand.service.c0) yVar).I0();
        } else {
            if (!(yVar instanceof com.tencent.mm.plugin.appbrand.page.h7)) {
                yVar.a(i16, o("fail:internal error"));
                return;
            }
            k6VarT1 = ((com.tencent.mm.plugin.appbrand.page.h7) yVar).T1();
        }
        int iOptInt = jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, k6VarT1.D1());
        boolean zEquals = "halfPage".equals(jSONObject.optString("mode", "default"));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiRestart", "jsapi restart: url[%s], newScene[%d] force[%b]", strOptString, Integer.valueOf(iOptInt), Boolean.valueOf(zOptBoolean));
        AppBrandInitConfigWC appBrandInitConfigWCA0 = k6VarT1.a0();
        j11.w0 w0Var = new j11.w0();
        w0Var.f275950a = appBrandInitConfigWCA0.f28810x;
        w0Var.f275960f = strOptString;
        w0Var.f275954c = appBrandInitConfigWCA0.f72851g;
        w0Var.f275956d = appBrandInitConfigWCA0.L;
        w0Var.f275982z = zEquals ? 2 : 0;
        w0Var.f275967k = iOptInt;
        w0Var.f275968l = appBrandInitConfigWCA0.f28806v;
        w0Var.M = zOptBoolean;
        String strOptString2 = jSONObject.optString("privateExtraData");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(strOptString2)) {
            AppBrandLaunchReferrer appBrandLaunchReferrer = new AppBrandLaunchReferrer();
            w0Var.f275975s = appBrandLaunchReferrer;
            appBrandLaunchReferrer.f72894d = 10;
            appBrandLaunchReferrer.f72897g = strOptString2;
        }
        if (vt0.h.f385975a.b(appBrandInitConfigWCA0.f28810x, appBrandInitConfigWCA0.f72848d)) {
            w0Var.X = appBrandInitConfigWCA0.f28805u1;
        }
        Context contextU = k6VarT1.U();
        if (zEquals) {
            com.tencent.mm.plugin.appbrand.config.k kVar = new com.tencent.mm.plugin.appbrand.config.k();
            kVar.f73098a = true;
            kVar.f73099b = (nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a).y * 3) / 4;
            kVar.f73109l = true;
            h21.z1 z1Var = h21.z1.f258424d;
            kVar.f73103f = z1Var;
            kVar.f73106i = new HalfScreenConfig.BackgroundShapeConfig(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.f36490c9), true, true, false, false);
            kVar.f73104g = true;
            kVar.f73108k = h21.a2.f258101e;
            kVar.f73107j = true;
            kVar.f73111n = true;
            kVar.f73109l = true;
            kVar.f73114q = true;
            kVar.f73105h = new HalfScreenConfig.CloseWhenClickEmptyAreaConfig(com.tencent.mm.sdk.platformtools.a3.f181961b + ".ui.LauncherUI", z1Var);
            kVar.f73113p = h21.f2.f258169d;
            w0Var.G = kVar.a();
            if (contextU instanceof AppBrandUI) {
                AppBrandUI appBrandUI = (AppBrandUI) contextU;
                if (appBrandUI.w7() && appBrandUI.isTaskRoot()) {
                    contextU = com.tencent.mm.sdk.platformtools.a3.f181960a;
                }
            }
        }
        ((com.tencent.mm.plugin.appbrand.launching.oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Ia(contextU, w0Var);
    }
}
