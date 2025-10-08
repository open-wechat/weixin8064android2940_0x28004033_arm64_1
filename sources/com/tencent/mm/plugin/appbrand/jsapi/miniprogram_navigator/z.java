package com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator;

import android.text.TextUtils;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class z extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1306;
    public static final String NAME = "postMessageToReferrerMiniProgram";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject data, int i16) throws JSONException {
        String str;
        int i17;
        oh5.f0 f0Var;
        AppBrandRuntime appBrandRuntimeF0;
        oh5.f0 f0Var2;
        com.tencent.mm.plugin.appbrand.y env = (com.tencent.mm.plugin.appbrand.y) lVar;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(data, "data");
        Object objOpt = data.opt(WxaLiteAppInfo.KEY_EXTRA_DATA);
        if (objOpt == null) {
            String str2 = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
            String str3 = str2 != null ? str2 : "";
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errno", 101);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            env.a(i16, u(str3, jSONObject));
            return;
        }
        AppBrandRuntime runtime = env.getRuntime();
        ge.n nVar = runtime instanceof ge.n ? (ge.n) runtime : null;
        if (nVar != null) {
            int i18 = nVar.a0().D.f72894d;
            f0Var = oh5.f0.f319900a;
            if (1 == i18) {
                try {
                    appBrandRuntimeF0 = nVar.f0();
                } catch (IllegalAccessError unused) {
                    appBrandRuntimeF0 = nVar.f70471n;
                }
                if (appBrandRuntimeF0 != null) {
                    str = "";
                    i17 = 4;
                    appBrandRuntimeF0.e1(new y(appBrandRuntimeF0, nVar, objOpt, env, i16, this));
                    f0Var2 = f0Var;
                } else {
                    str = "";
                    i17 = 4;
                    f0Var2 = null;
                }
                if (f0Var2 == null) {
                    String str5 = TextUtils.isEmpty(null) ? "fail:internal error" : null;
                    if (str5 == null) {
                        str5 = str;
                    }
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("errno", i17);
                    } catch (Exception e17) {
                        m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
                    }
                    env.a(i16, u(str5, jSONObject2));
                    return;
                }
            } else {
                str = "";
                i17 = 4;
                String str7 = TextUtils.isEmpty(null) ? "fail:require miniprogram navigation" : null;
                if (str7 == null) {
                    str7 = str;
                }
                String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("errno", 301004);
                } catch (Exception e18) {
                    m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
                }
                env.a(i16, u(str7, jSONObject3));
            }
        } else {
            str = "";
            i17 = 4;
            f0Var = null;
        }
        if (f0Var == null) {
            String str9 = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            if (str9 == null) {
                str9 = str;
            }
            String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject4 = new JSONObject();
            try {
                jSONObject4.put("errno", i17);
            } catch (Exception e19) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e19);
            }
            env.a(i16, u(str9, jSONObject4));
        }
    }
}
