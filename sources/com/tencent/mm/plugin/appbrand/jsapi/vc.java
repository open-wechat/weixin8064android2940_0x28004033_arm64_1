package com.tencent.mm.plugin.appbrand.jsapi;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class vc extends f {
    public static final int CTRL_INDEX = 1373;
    public static final String NAME = "showGuideDialogAfterClose";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) throws JSONException {
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) lVar;
        if (c0Var == null || jSONObject == null) {
            return;
        }
        int iOptInt = jSONObject.optInt("type", -1);
        if (iOptInt >= 0) {
            com.tencent.mm.plugin.appbrand.s0 s0Var = com.tencent.mm.plugin.appbrand.s0.f83349a;
            if (iOptInt < ((List) ((oh5.n) com.tencent.mm.plugin.appbrand.s0.f83350b).getValue()).size()) {
                String appId = c0Var.getAppId();
                kotlin.jvm.internal.o.f(appId, "getAppId(...)");
                s0Var.a(appId, iOptInt, 1);
                String str = c0Var.getAppId() + "_need_show_#" + iOptInt + "_guide_dialog";
                com.tencent.mm.plugin.appbrand.app.k0 k0Var = com.tencent.mm.plugin.appbrand.app.k0.f70805a;
                com.tencent.mm.sdk.platformtools.r4 r4VarA = k0Var.a();
                if (r4VarA != null && r4VarA.getBoolean(str, true)) {
                    String str2 = com.tencent.mm.sdk.platformtools.z9.f182649a;
                    Bundle bundle = new Bundle();
                    bundle.putString("key_appid", c0Var.getAppId());
                    bundle.putInt("key_type", iOptInt);
                    bundle.putString("key_app_icon", c0Var.I0().i0().f258268f);
                    com.tencent.mm.ipcinvoker.extension.l.a(str2, bundle, tc.class, new uc(c0Var, i16, this));
                    com.tencent.mm.sdk.platformtools.r4 r4VarA2 = k0Var.a();
                    if (r4VarA2 != null) {
                        r4VarA2.putBoolean(str, false);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShowGuideDialogAfterClose", "illegal params", null);
        String str3 = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("errno", 101);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        c0Var.a(i16, u(str3, jSONObject2));
    }
}
