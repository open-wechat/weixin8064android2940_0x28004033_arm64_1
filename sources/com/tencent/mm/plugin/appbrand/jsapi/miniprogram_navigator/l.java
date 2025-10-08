package com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator;

import android.text.TextUtils;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchReferrer;
import com.tencent.mm.plugin.appbrand.launching.params.LaunchParcel;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.w0;
import com.tencent.mm.plugin.appbrand.x0;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gl.d4;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class l extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 166;
    public static final String NAME = "launchMiniProgram";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        com.tencent.luggage.sdk.jsapi.component.service.x xVar = (com.tencent.luggage.sdk.jsapi.component.service.x) lVar;
        String strOptString = jSONObject.optString("appId", null);
        String strOptString2 = jSONObject.optString(d4.COL_USERNAME);
        boolean z16 = !x8.K0(strOptString2) && xVar.I0().a0().f28816z == 7;
        if (!z16 && x8.K0(strOptString)) {
            xVar.a(i16, o("fail:invalid data"));
            return;
        }
        if (!z16 && strOptString.equals(xVar.getAppId())) {
            xVar.a(i16, o("fail target appId is the same as the caller appId"));
            return;
        }
        String strOptString3 = jSONObject.optString(ConstantsKinda.INTENT_LITEAPP_PATH, null);
        String strOptString4 = jSONObject.optString(WxaLiteAppInfo.KEY_EXTRA_DATA, null);
        String strOptString5 = jSONObject.optString("privateExtraData", null);
        int iOptInt = jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, -1);
        String strOptString6 = jSONObject.optString("sceneNote", null);
        int i17 = b.a(jSONObject.optString("envVersion"), b.RELEASE).f77340d;
        LaunchParcel launchParcel = new LaunchParcel();
        if (z16) {
            launchParcel.f80015d = strOptString2;
        } else {
            launchParcel.f80016e = strOptString;
        }
        launchParcel.f80018g = i17;
        launchParcel.f80020i = strOptString3;
        AppBrandStatObject appBrandStatObject = new AppBrandStatObject();
        if (iOptInt != -1) {
            appBrandStatObject.f82713f = iOptInt;
        } else {
            appBrandStatObject.f82713f = 1037;
        }
        if (TextUtils.isEmpty(strOptString6)) {
            appBrandStatObject.f82714g = xVar.getAppId() + ":" + xVar.I0().a0().f28806v;
        } else {
            appBrandStatObject.f82714g = strOptString6;
        }
        if (jSONObject.has("preScene")) {
            appBrandStatObject.f82711d = jSONObject.optInt("preScene", 0);
            appBrandStatObject.f82712e = jSONObject.optString("preSceneNote");
        }
        launchParcel.f80014J = jSONObject.optBoolean("noRelaunchIfPathUnchanged", false);
        h7 h7VarL0 = ((com.tencent.mm.plugin.appbrand.service.c0) xVar).l0();
        String strF1 = h7VarL0 != null ? h7VarL0.f1() : "";
        AppBrandLaunchReferrer appBrandLaunchReferrer = new AppBrandLaunchReferrer();
        appBrandLaunchReferrer.f72895e = xVar.getAppId();
        appBrandLaunchReferrer.f72896f = strOptString4;
        appBrandLaunchReferrer.f72897g = strOptString5;
        appBrandLaunchReferrer.f72894d = 1;
        appBrandLaunchReferrer.f72899i = strF1;
        launchParcel.f80024o = appBrandStatObject;
        launchParcel.f80025p = appBrandLaunchReferrer;
        launchParcel.B = new k(this, xVar, i16);
        if (C(xVar, jSONObject, i16)) {
            x0.g(xVar.getAppId(), w0.LAUNCH_MINI_PROGRAM);
            ((com.tencent.mm.plugin.appbrand.launching.a) com.tencent.mm.plugin.appbrand.launching.precondition.x.f80161a).a(xVar.getF139119d(), launchParcel);
        }
    }

    public boolean C(com.tencent.luggage.sdk.jsapi.component.service.x xVar, JSONObject jSONObject, int i16) {
        return true;
    }
}
