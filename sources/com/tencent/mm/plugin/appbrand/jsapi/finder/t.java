package com.tencent.mm.plugin.appbrand.jsapi.finder;

import android.app.Activity;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.finder.view.fi;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;
import v52.d5;

/* loaded from: classes8.dex */
public final class t extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1291;
    public static final String NAME = "insertFinderWidget";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) lVar;
        if (jSONObject == null || c0Var == null) {
            return;
        }
        try {
            ((d5) bv4.n0.c(d5.class)).getClass();
            com.tencent.mm.plugin.appbrand.widget.d0 d0Var = (com.tencent.mm.plugin.appbrand.widget.d0) fi.class.newInstance();
            com.tencent.mm.plugin.appbrand.widget.h hVar = c0Var.I0().f79176x2;
            kotlin.jvm.internal.o.d(d0Var);
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            hVar.getClass();
            k6 k6Var = hVar.f85883a;
            if (k6Var.U() != null) {
                Activity activityU = k6Var.U();
                kotlin.jvm.internal.o.d(activityU);
                d0Var.b(activityU, string, new com.tencent.mm.plugin.appbrand.widget.e(d0Var, hVar));
            }
            String str = TextUtils.isEmpty(null) ? "ok" : null;
            if (str == null) {
                str = "";
            }
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 0);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            c0Var.a(i16, u(str, jSONObject2));
        } catch (Exception e17) {
            m2.e("MicroMsg.JsApiInsertFinderWidget", "insertFinderWidget error, " + e17, null);
            c0Var.a(i16, o("fail:" + e17));
        }
    }
}
