package com.tencent.mm.plugin.appbrand.jsapi.share;

import android.content.Intent;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.config.AppBrandWeishiParams;
import com.tencent.mm.plugin.appbrand.l9;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class x implements o {
    @Override // com.tencent.mm.plugin.appbrand.jsapi.share.o
    public void a(q qVar, com.tencent.mm.plugin.appbrand.service.c0 c0Var, JSONObject jSONObject) {
        qVar.D = false;
        String strOptString = jSONObject.optString("webpageUrl");
        if (x8.K0(strOptString)) {
            strOptString = l9.b(c0Var.getAppId());
        }
        qVar.A = strOptString;
        qVar.I.put("is_weishi_video", Boolean.TRUE);
        AppBrandInitConfigWC appBrandInitConfigWCA0 = c0Var.I0().a0();
        AppBrandWeishiParams appBrandWeishiParams = appBrandInitConfigWCA0.E;
        if (appBrandWeishiParams == null || x8.K0(appBrandWeishiParams.f72926g)) {
            return;
        }
        qVar.I.put("msg_img_path", appBrandInitConfigWCA0.E.f72926g);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.share.o
    public void b(q qVar, SendAppMessageTask sendAppMessageTask, com.tencent.mm.plugin.appbrand.service.c0 c0Var) {
        AppBrandInitConfigWC appBrandInitConfigWCA0 = c0Var.I0().a0();
        sendAppMessageTask.B = 3;
        AppBrandWeishiParams appBrandWeishiParams = appBrandInitConfigWCA0.E;
        if (appBrandWeishiParams != null) {
            sendAppMessageTask.f78167p0 = appBrandWeishiParams.f72927h;
            sendAppMessageTask.f78184x0 = appBrandWeishiParams.f72928i;
            sendAppMessageTask.f78187y0 = appBrandWeishiParams.f72929m;
            sendAppMessageTask.f78162l1 = appBrandWeishiParams.f72924e;
            if (x8.K0(sendAppMessageTask.f78166p)) {
                sendAppMessageTask.f78171r = appBrandInitConfigWCA0.E.f72925f;
                sendAppMessageTask.f78173s = false;
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.share.o
    public void c(q qVar, boolean z16) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16979, qVar.f78340v, qVar.f78326h, 0, 3);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.share.o
    public void d(q qVar, Intent intent) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.share.o
    public boolean e(q qVar) {
        String str = qVar.C;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        return str.startsWith("delayLoadFile://");
    }
}
