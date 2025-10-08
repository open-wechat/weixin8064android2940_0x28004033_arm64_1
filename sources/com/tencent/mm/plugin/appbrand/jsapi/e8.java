package com.tencent.mm.plugin.appbrand.jsapi;

import android.content.Context;
import android.graphics.Color;
import android.os.PersistableBundle;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchReferrer;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class e8 extends f {
    public static final int CTRL_INDEX = 251;
    public static final String NAME = "navigateToMiniProgram";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l env, JSONObject data, int i16) {
        String strOptString;
        i0 i0Var;
        JSONObject jSONObjectOptJSONObject;
        int color;
        int i17;
        String strA;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(data, "data");
        ((tk0.a0) ((tk0.r) bv4.n0.c(tk0.r.class))).aa(tk0.t.f365127d);
        String strOptString2 = data.optString("envVersion");
        com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.b bVar = com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.b.RELEASE;
        int i18 = com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.b.a(strOptString2, bVar).f77340d;
        s00.s0 s0Var = (s00.s0) bv4.n0.c(s00.s0.class);
        String appId = env.getAppId();
        kotlin.jvm.internal.o.f(appId, "getAppId(...)");
        if (((com.tencent.mm.feature.finder.live.o1) s0Var).da(data, i18, appId)) {
            i0Var = new i0("ok", new Object[0]);
            i0Var.a(new HashMap());
        } else {
            j11.w0 w0Var = new j11.w0();
            w0Var.f275952b = data.optString("appId");
            w0Var.f275950a = data.optString("userName");
            w0Var.f275960f = data.optString(ConstantsKinda.INTENT_LITEAPP_PATH);
            w0Var.f275967k = data.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE);
            if (env.getAppId().equals("MagicAdMiniProgram")) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(w0Var.f275952b);
                sb6.append(':');
                String[] strArr = new String[5];
                if (com.tencent.mm.sdk.platformtools.a3.q()) {
                    strA = rg0.j1.b().j();
                    kotlin.jvm.internal.o.d(strA);
                } else {
                    strA = rj.v.a(rg0.m.i());
                    kotlin.jvm.internal.o.d(strA);
                }
                strArr[0] = "hash=".concat(strA);
                strArr[1] = "ts=" + System.currentTimeMillis();
                strArr[2] = "host=";
                strArr[3] = "version=" + tq4.lf.f366626g;
                strArr[4] = "device=2";
                sb6.append(ym5.l.k(strArr, "&"));
                sb6.append("::");
                sb6.append(data.optString("sceneNote"));
                strOptString = sb6.toString();
            } else {
                strOptString = data.optString("sceneNote");
            }
            w0Var.f275968l = strOptString;
            w0Var.f275954c = com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.b.a(data.optString("envVersion"), bVar).f77340d;
            w0Var.f275969m = data.optInt("preScene", 0);
            w0Var.f275970n = data.optString("preSceneNote");
            if (data.has(WxaLiteAppInfo.KEY_EXTRA_DATA)) {
                AppBrandLaunchReferrer appBrandLaunchReferrer = new AppBrandLaunchReferrer();
                appBrandLaunchReferrer.f72895e = env.getAppId();
                appBrandLaunchReferrer.f72896f = data.optString(WxaLiteAppInfo.KEY_EXTRA_DATA);
                w0Var.f275975s = appBrandLaunchReferrer;
            }
            if (data.has("devuin")) {
                w0Var.f275958e = rj.v.b(data.optString("devuin"));
            }
            if (data.has("adUxInfo")) {
                PersistableBundle persistableBundle = new PersistableBundle();
                persistableBundle.putString("adUxInfo", data.optString("adUxInfo"));
                w0Var.f275966j = persistableBundle;
            }
            if (kotlin.jvm.internal.o.b(data.optString("mode"), "halfPage") && (jSONObjectOptJSONObject = data.optJSONObject("halfPage")) != null) {
                String strOptString3 = jSONObjectOptJSONObject.optString("capsuleMenuType");
                int iB = -2;
                int iB2 = dk0.b.b(Integer.valueOf(jSONObjectOptJSONObject.optInt("landscapeWidth", -2)));
                double dOptDouble = jSONObjectOptJSONObject.optDouble("height");
                if (Double.isNaN(dOptDouble)) {
                    iB = -1;
                } else {
                    if (!(dOptDouble == 0.0d)) {
                        iB = dk0.b.b(Double.valueOf(dOptDouble));
                    }
                }
                int iIntValue = Integer.valueOf(iB).intValue();
                HalfScreenConfig.BackgroundShapeConfig backgroundShapeConfig = new HalfScreenConfig.BackgroundShapeConfig((float) jSONObjectOptJSONObject.optDouble("cornerRadius", 35.0d), true, true, false, false, 24, null);
                h21.a2 a2Var = jSONObjectOptJSONObject.optBoolean("hideCapsuleMenu") ? h21.a2.f258102f : kotlin.jvm.internal.o.b(strOptString3, "singleClose") ? h21.a2.f258101e : h21.a2.f258100d;
                boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("forceLightMode");
                boolean zOptBoolean2 = jSONObjectOptJSONObject.optBoolean("needShowTemplateNav");
                boolean zOptBoolean3 = jSONObjectOptJSONObject.optBoolean("enableFullScreenGesture");
                h21.z1 z1Var = jSONObjectOptJSONObject.optBoolean("usePushAnimation", false) ? h21.z1.f258425e : h21.z1.f258424d;
                String strOptString4 = jSONObjectOptJSONObject.optString("backgroundColor", "");
                kotlin.jvm.internal.o.f(strOptString4, "optString(...)");
                if (strOptString4.length() < 7) {
                    i17 = HalfScreenConfig.Z;
                } else {
                    if (strOptString4.length() == 9) {
                        StringBuilder sb7 = new StringBuilder("#");
                        String strSubstring = strOptString4.substring(7, 9);
                        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                        sb7.append(strSubstring);
                        String strSubstring2 = strOptString4.substring(1, 7);
                        kotlin.jvm.internal.o.f(strSubstring2, "substring(...)");
                        sb7.append(strSubstring2);
                        strOptString4 = sb7.toString();
                    }
                    try {
                        color = Color.parseColor(strOptString4);
                    } catch (IllegalArgumentException unused) {
                        color = HalfScreenConfig.Z;
                    }
                    i17 = color;
                }
                boolean zOptBoolean4 = jSONObjectOptJSONObject.optBoolean("forbidFullScreenDragUpGesture", false);
                boolean z16 = !jSONObjectOptJSONObject.optBoolean("hideSimulatedNativeLeftReturnButton", false);
                String strOptString5 = jSONObjectOptJSONObject.optString("loadingDarkModeStyle", data.optString("loadingDarkModeStyle"));
                w0Var.G = new HalfScreenConfig(true, iIntValue, z1Var, true, backgroundShapeConfig, zOptBoolean, null, a2Var, zOptBoolean3, zOptBoolean2, null, null, false, zOptBoolean4, kotlin.jvm.internal.o.b(strOptString5, "dark") ? h21.q0.f258335f : kotlin.jvm.internal.o.b(strOptString5, "light") ? h21.q0.f258334e : h21.q0.f258333d, true, i17, null, 0, 0, iB2, false, z16, false, null, false, null, 0, false, null, false, 0, false, false, false, false, null, null, null, false, null, null, false, -7463872, 2047, null);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SurfaceApp.JsApiNavigateToMiniProgram", "launch: " + w0Var.f275952b + ", " + w0Var.f275960f + ", " + w0Var.f275967k + ", sceneNote:" + w0Var.f275968l + ", " + w0Var.f275956d + ", " + w0Var.f275969m + ", " + w0Var.f275970n + ", " + w0Var.G, null);
            Context f139119d = env.getF139119d();
            if (f139119d.getResources().getConfiguration().orientation != 1 && !kotlin.jvm.internal.o.b(data.optString("mode"), "halfPage")) {
                ((com.tencent.mm.feature.finder.live.o1) ((s00.s0) bv4.n0.c(s00.s0.class))).aa();
            }
            ((com.tencent.mm.plugin.appbrand.launching.oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Ia(f139119d, w0Var);
            i0Var = new i0("ok", new Object[0]);
            i0Var.a(new HashMap());
        }
        env.a(i16, r(i0Var.f76511b, i0Var.f76510a));
    }
}
