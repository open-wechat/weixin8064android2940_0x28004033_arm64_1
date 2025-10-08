package wz2;

import bv4.n0;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchReferrer;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.plugin.lite.api.p;
import com.tencent.mm.sdk.platformtools.x8;
import j11.w0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class b extends p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        if (jSONObject == null) {
            this.f134947f.a("data is null");
            return;
        }
        w0 w0Var = new w0();
        AppBrandLaunchReferrer appBrandLaunchReferrer = new AppBrandLaunchReferrer();
        w0Var.f275975s = appBrandLaunchReferrer;
        appBrandLaunchReferrer.f72895e = jSONObject.optString("referrerAppId");
        w0Var.f275975s.f72894d = 2;
        w0Var.f275952b = jSONObject.optString("targetAppId");
        w0Var.f275960f = jSONObject.optString(ConstantsKinda.INTENT_LITEAPP_PATH);
        String strOptString = jSONObject.optString("envVersion");
        strOptString.getClass();
        w0Var.f275954c = strOptString.equals("trial") ? 2 : !strOptString.equals("develop") ? 0 : 1;
        w0Var.f275967k = 1055;
        if (x8.K0(w0Var.f275952b) || x8.K0(w0Var.f275960f)) {
            this.f134947f.a("fail");
        } else {
            ((oc) ((b5) n0.c(b5.class))).Pa(w0Var, new a(this));
        }
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 1;
    }
}
