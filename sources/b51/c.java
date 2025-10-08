package b51;

import android.app.Activity;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Pair;
import bv4.n0;
import com.tencent.luggage.sdk.config.AppBrandInitConfigLU;
import com.tencent.mm.plugin.appbrand.app.PluginAppBrand;
import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;
import com.tencent.mm.plugin.appbrand.j9;
import com.tencent.mm.plugin.appbrand.jsapi.f;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.k9;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.z;
import java.util.concurrent.atomic.AtomicBoolean;
import l90.e;
import m90.h;
import org.json.JSONException;
import org.json.JSONObject;
import qi1.d;

/* loaded from: classes8.dex */
public class c extends f {
    private static final int CTRL_INDEX = 1372;
    public static final String NAME = "addToDesktop";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) throws JSONException, Resources.NotFoundException {
        t8 t8Var = (t8) lVar;
        int i17 = uk.b.f373543a;
        m2.j("MicroMsg.JsApiAddDesktop", "data:%s", jSONObject);
        boolean z16 = PluginAppBrand.getProcessSharedPrefs().getBoolean("key_sendtodesktop_no_more_show_permission_notify_dialog", false);
        String appId = t8Var.getAppId();
        Activity activityP0 = t8Var.p0();
        AppBrandSysConfigWC appBrandSysConfigWC = (AppBrandSysConfigWC) t8Var.b(AppBrandSysConfigWC.class);
        AppBrandInitConfigLU appBrandInitConfigLU = (AppBrandInitConfigLU) t8Var.getRuntime().a0();
        String str = appBrandInitConfigLU.f28810x;
        if (activityP0 == null || TextUtils.isEmpty(str)) {
            m2.j("MicroMsg.JsApiAddDesktop", "performItemClick failed, context or username is null or nil.", null);
            String str2 = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            String str3 = str2 == null ? "" : str2;
            String str4 = z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 4);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            t8Var.a(i16, u(str3, jSONObject2));
            return;
        }
        j9 j9Var = new j9(appBrandInitConfigLU.f28811x0, appBrandSysConfigWC.Z, appBrandInitConfigLU.f72849e, appBrandSysConfigWC.f258267e, str);
        h hVar = (h) n0.c(h.class);
        a aVar = new a(this);
        ((e) hVar).getClass();
        Pair pairI = d.i(activityP0, appId, z16, true, aVar);
        int i18 = appBrandSysConfigWC.f258277r.f71036d;
        int iIntValue = ((Integer) pairI.first).intValue();
        int iIntValue2 = ((Integer) pairI.second).intValue();
        k9.f(activityP0, j9Var, i18);
        x3.h(new b(this, new AtomicBoolean(false), activityP0, j9Var, i18, iIntValue, iIntValue2, z16));
        String str5 = TextUtils.isEmpty(null) ? "ok" : null;
        String str6 = str5 == null ? "" : str5;
        String str7 = z.f182616a;
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("errno", 0);
        } catch (Exception e17) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
        }
        t8Var.a(i16, u(str6, jSONObject3));
    }
}
