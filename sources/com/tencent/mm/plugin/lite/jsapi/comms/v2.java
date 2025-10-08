package com.tencent.mm.plugin.lite.jsapi.comms;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.config.AppBrandCustomLoadingConfig;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchReferrer;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class v2 extends com.tencent.mm.plugin.lite.api.p {

    /* renamed from: g */
    public static final u2 f135186g = new u2();

    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        h21.z1 z1Var;
        h21.q0 q0Var;
        JSONObject jSONObjectOptJSONObject;
        Object obj;
        JSONObject jSONObjectOptJSONObject2;
        String str2;
        String str3;
        v2 v2Var;
        String strOptString = jSONObject.optString("targetAppId");
        String strOptString2 = jSONObject.optString("weAppUserName");
        String strOptString3 = jSONObject.optString("currentUrl");
        String strOptString4 = jSONObject.optString("referrerAppId");
        String strOptString5 = jSONObject.optString(WxaLiteAppInfo.KEY_EXTRA_DATA);
        String strOptString6 = jSONObject.optString("privateExtraData");
        String strOptString7 = jSONObject.optString("mode");
        Boolean boolValueOf = Boolean.valueOf(jSONObject.optBoolean("isRedirect", false));
        h21.z1 z1Var2 = h21.z1.f258425e;
        String strOptString8 = jSONObject.optString("enterType", FlattProperty.PROC_PUSH);
        if (!strOptString8.equals(FlattProperty.PROC_PUSH) && strOptString8.equals("modal")) {
            z1Var2 = h21.z1.f258424d;
        }
        h21.q0 q0Var2 = h21.q0.f258333d;
        String strOptString9 = jSONObject.optString("loadingDarkModeStyle");
        if (strOptString9 != null) {
            if (strOptString9.equals("dark")) {
                q0Var2 = h21.q0.f258335f;
            } else if (strOptString9.equals("light")) {
                q0Var2 = h21.q0.f258334e;
            }
        }
        int iOptInt = jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 1317);
        String strOptString10 = jSONObject.optString("sceneNote");
        String strOptString11 = jSONObject.optString("liteGameInfo");
        if (jSONObject.has("halfPage")) {
            z1Var = z1Var2;
            q0Var = q0Var2;
            jSONObjectOptJSONObject = jSONObject.optJSONObject("halfPage");
        } else {
            z1Var = z1Var2;
            q0Var = q0Var2;
            jSONObjectOptJSONObject = null;
        }
        if (jSONObject.has("singlePage")) {
            jSONObjectOptJSONObject2 = jSONObject.optJSONObject("singlePage");
            obj = "singlePage";
        } else {
            obj = "singlePage";
            jSONObjectOptJSONObject2 = null;
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObject.has("uiParam") ? jSONObject.optJSONObject("uiParam") : null;
        if (x8.K0(strOptString) && x8.K0(strOptString2)) {
            this.f134947f.a("invalid_targetAppId and weAppUserName");
            return;
        }
        j11.w0 w0Var = new j11.w0();
        JSONObject jSONObject2 = jSONObjectOptJSONObject;
        String strOptString12 = jSONObject.optString("envVersion");
        if (strOptString12 == null) {
            strOptString12 = "";
            str2 = strOptString12;
        } else {
            str2 = "";
        }
        int i16 = !strOptString12.equals("trial") ? !strOptString12.equals("develop") ? 0 : 1 : 2;
        if (!jSONObject.optBoolean("openDataChannel") || x8.K0(strOptString)) {
            str3 = strOptString11;
        } else {
            u2 u2Var = f135186g;
            u2Var.f135176c.dead();
            u2Var.f135176c.alive();
            u2Var.f135174a = strOptString;
            u2Var.f135175b = new r2(this);
            str3 = strOptString11;
            com.tencent.mm.sdk.platformtools.m2.j("LiteAppJsApiLaunchMiniProgram", "add app data callback. appId: %s", strOptString);
            ((t51.s) ((yr.b4) bv4.n0.c(yr.b4.class))).aa(strOptString, u2Var.f135175b);
        }
        String strOptString13 = jSONObject.optString(ConstantsKinda.INTENT_LITEAPP_PATH);
        if (x8.K0(strOptString)) {
            w0Var.f275950a = strOptString2;
        } else {
            w0Var.f275952b = strOptString;
        }
        w0Var.f275954c = i16;
        w0Var.f275960f = strOptString13;
        w0Var.f275967k = iOptInt;
        if (x8.K0(strOptString10)) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(eo.r0.a(strOptString3 == null ? str2 : strOptString3));
            sb6.append(":");
            sb6.append(strOptString4);
            sb6.append(":0");
            strOptString10 = sb6.toString();
        }
        w0Var.f275968l = strOptString10;
        AppBrandLaunchReferrer appBrandLaunchReferrer = new AppBrandLaunchReferrer();
        w0Var.f275975s = appBrandLaunchReferrer;
        appBrandLaunchReferrer.f72896f = strOptString5;
        appBrandLaunchReferrer.f72897g = strOptString6;
        appBrandLaunchReferrer.f72895e = strOptString4;
        appBrandLaunchReferrer.f72899i = strOptString3;
        appBrandLaunchReferrer.f72894d = 2;
        if (!x8.K0(jSONObject.optString("liteGameInfo"))) {
            AppBrandCustomLoadingConfig appBrandCustomLoadingConfig = new AppBrandCustomLoadingConfig();
            w0Var.X = appBrandCustomLoadingConfig;
            appBrandCustomLoadingConfig.f72776e = str3;
        }
        if (!strOptString7.equals("halfPage")) {
            v2Var = this;
            h21.q0 q0Var3 = q0Var;
            h21.z1 z1Var3 = z1Var;
            if (strOptString7.equals(obj)) {
                JSONObject jSONObject3 = jSONObjectOptJSONObject2;
                if (jSONObject3 != null) {
                    boolean zOptBoolean = jSONObject3.optBoolean("needShowTemplateNav");
                    boolean zOptBoolean2 = jSONObject3.optBoolean("hideCapsuleMenu");
                    String strOptString14 = jSONObject3.optString("capsuleMenuType");
                    boolean zOptBoolean3 = jSONObject3.optBoolean("showShareButton");
                    boolean zOptBoolean4 = jSONObject3.optBoolean("forceLightMode", false);
                    HalfScreenConfig.ShareActionConfig shareActionConfig = HalfScreenConfig.ShareActionConfig.f72968f;
                    if (zOptBoolean3) {
                        shareActionConfig = v2Var.y(jSONObject);
                    }
                    h21.a2 a2Var = h21.a2.f258100d;
                    if (zOptBoolean2) {
                        a2Var = h21.a2.f258102f;
                    } else if ("singleClose".equals(strOptString14)) {
                        a2Var = h21.a2.f258101e;
                    }
                    com.tencent.mm.plugin.appbrand.config.k kVar = new com.tencent.mm.plugin.appbrand.config.k();
                    kVar.f73098a = true;
                    kVar.f73108k = a2Var;
                    kVar.f73111n = zOptBoolean;
                    kVar.f73103f = z1Var3;
                    kVar.f73107j = zOptBoolean4;
                    kVar.f73115r = q0Var3;
                    kotlin.jvm.internal.o.g(shareActionConfig, "shareActionConfig");
                    kVar.f73118u = shareActionConfig;
                    w0Var.G = kVar.a();
                }
            } else if (jSONObjectOptJSONObject3 != null) {
                boolean zOptBoolean5 = jSONObjectOptJSONObject3.optBoolean("needShowTemplateNav");
                boolean zOptBoolean6 = jSONObjectOptJSONObject3.optBoolean("hideCapsuleMenu");
                String strOptString15 = jSONObjectOptJSONObject3.optString("capsuleMenuType");
                boolean zOptBoolean7 = jSONObjectOptJSONObject3.optBoolean("showShareButton");
                boolean zOptBoolean8 = jSONObjectOptJSONObject3.optBoolean("forceLightMode", false);
                HalfScreenConfig.ShareActionConfig shareActionConfig2 = HalfScreenConfig.ShareActionConfig.f72968f;
                if (zOptBoolean7) {
                    shareActionConfig2 = v2Var.y(jSONObject);
                }
                h21.a2 a2Var2 = h21.a2.f258100d;
                if (zOptBoolean6) {
                    a2Var2 = h21.a2.f258102f;
                } else if ("singleClose".equals(strOptString15)) {
                    a2Var2 = h21.a2.f258101e;
                }
                com.tencent.mm.plugin.appbrand.config.k kVar2 = new com.tencent.mm.plugin.appbrand.config.k();
                kVar2.f73098a = true;
                kVar2.f73108k = a2Var2;
                kVar2.f73111n = zOptBoolean5;
                kVar2.f73107j = zOptBoolean8;
                kVar2.f73103f = z1Var3;
                kVar2.f73115r = q0Var3;
                kotlin.jvm.internal.o.g(shareActionConfig2, "shareActionConfig");
                kVar2.f73118u = shareActionConfig2;
                w0Var.G = kVar2.a();
            }
        } else if (jSONObject2 != null) {
            w0Var.f275982z = 2;
            int iOptInt2 = jSONObject2.optInt("height", -2);
            boolean zOptBoolean9 = jSONObject2.optBoolean("enableFullScreenGesture");
            boolean zOptBoolean10 = jSONObject2.optBoolean("needShowTemplateNav");
            boolean zOptBoolean11 = jSONObject2.optBoolean("hideCapsuleMenu");
            String strOptString16 = jSONObject2.optString("capsuleMenuType");
            boolean zOptBoolean12 = jSONObject2.optBoolean("showShareButton");
            boolean zOptBoolean13 = jSONObject2.optBoolean("forbidFullScreenDragUpGesture", false);
            boolean zOptBoolean14 = jSONObject2.optBoolean("forceLightMode", false);
            HalfScreenConfig.ShareActionConfig shareActionConfig3 = HalfScreenConfig.ShareActionConfig.f72968f;
            v2Var = this;
            if (zOptBoolean12) {
                shareActionConfig3 = v2Var.y(jSONObject);
            }
            h21.a2 a2Var3 = h21.a2.f258100d;
            if (zOptBoolean11) {
                a2Var3 = h21.a2.f258102f;
            } else if ("singleClose".equals(strOptString16)) {
                a2Var3 = h21.a2.f258101e;
            }
            HalfScreenConfig.BackgroundShapeConfig backgroundShapeConfig = new HalfScreenConfig.BackgroundShapeConfig(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.c9), true, true, false, false);
            com.tencent.mm.plugin.appbrand.config.k kVar3 = new com.tencent.mm.plugin.appbrand.config.k();
            kVar3.f73098a = true;
            kVar3.f73099b = iOptInt2;
            kVar3.f73100c = -2;
            kVar3.f73101d = -2;
            kVar3.f73102e = -2;
            kVar3.f73103f = z1Var;
            kVar3.f73108k = a2Var3;
            kVar3.f73104g = true;
            kVar3.f73106i = backgroundShapeConfig;
            kVar3.f73116s = true;
            kVar3.f73107j = zOptBoolean14;
            kVar3.f73110m = zOptBoolean13;
            kVar3.f73115r = q0Var;
            kVar3.f73109l = zOptBoolean9;
            kVar3.f73111n = zOptBoolean10;
            kotlin.jvm.internal.o.g(shareActionConfig3, "shareActionConfig");
            kVar3.f73118u = shareActionConfig3;
            w0Var.G = kVar3.a();
        } else {
            v2Var = this;
        }
        w0Var.K = v2Var.z(boolValueOf.booleanValue());
        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("shareProductItem");
        if (jSONObjectOptJSONObject4 != null) {
            String str4 = str2;
            String finderUsername = jSONObjectOptJSONObject4.optString("finderUsername", str4);
            ((com.tencent.mm.feature.finder.live.j6) ((s00.b1) bv4.n0.c(s00.b1.class))).getClass();
            kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
            md2.w.f304256a.a(finderUsername, str4, w0Var);
            long jOptLong = jSONObjectOptJSONObject4.optLong("productId", 0L);
            ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).gc(jSONObjectOptJSONObject4.optString("entranceGMsgID", str4), w0Var);
            ((com.tencent.mm.feature.finder.live.z5) ((s00.a1) bv4.n0.c(s00.a1.class))).Ba(c(), w0Var, finderUsername, jOptLong);
        } else {
            ((oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Ia(c(), w0Var);
        }
        v2Var.f134947f.b();
    }

    public HalfScreenConfig.ShareActionConfig y(JSONObject jSONObject) {
        return HalfScreenConfig.ShareActionConfig.f72968f;
    }

    public j11.z0 z(boolean z16) {
        return new t2(this, z16);
    }
}
