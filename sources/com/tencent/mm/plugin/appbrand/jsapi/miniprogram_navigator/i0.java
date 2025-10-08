package com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator;

import android.text.TextUtils;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchReferrer;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import com.tencent.mm.plugin.appbrand.launching.params.LaunchParcel;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.step.KSProcessWeAppLaunch;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class i0 implements h {

    /* renamed from: a */
    public static final i0 f77380a = new i0();

    public int a(HalfScreenConfig halfScreenConfig) {
        return 0;
    }

    public final void b(com.tencent.mm.plugin.appbrand.y yVar, String str, int i16, String str2, d dVar, JSONObject jSONObject, HalfScreenConfig halfScreenConfig, g gVar) {
        com.tencent.mm.plugin.appbrand.keylogger.w.j(KSProcessWeAppLaunch.class, str);
        com.tencent.mm.plugin.appbrand.keylogger.w.a(KSProcessWeAppLaunch.class, str, String.format("Network:%s", w4.l(yVar.getRuntime().f70463d)));
        m2.j("MicroMsg.MiniProgramNavigator", "navigateTo fromAppID(%s) targetAppID(%s) sourceType:%d, callbackId:%d", yVar.getAppId(), str, Integer.valueOf(dVar.f77354g), Integer.valueOf(dVar.f77348a));
        String appId = yVar.getAppId();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(WxaLiteAppInfo.KEY_EXTRA_DATA);
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("privateExtraData");
        boolean z16 = jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject2.optBoolean("isDirectGame", false);
        p5 p5VarL0 = yVar instanceof p5 ? (p5) yVar : ((t8) yVar).l0();
        String strF1 = p5VarL0 != null ? p5VarL0.f1() : "";
        ge.n nVar = (ge.n) yVar.getRuntime();
        String str3 = yVar.getAppId() + ":" + nVar.a0().f28806v + ":" + (nVar.a0().f28816z + 1000);
        AppBrandStatObject appBrandStatObjectH1 = nVar.H1();
        AppBrandStatObject appBrandStatObject = new AppBrandStatObject();
        int i17 = dVar.f77349b;
        appBrandStatObject.f82713f = i17 != 0 ? i17 : 1037;
        appBrandStatObject.f82716i = appBrandStatObjectH1.f82716i;
        if (i17 != 0 && !x8.K0(dVar.f77350c)) {
            str3 = String.format("%s:%s", str3, dVar.f77350c);
        }
        appBrandStatObject.f82714g = str3;
        appBrandStatObject.f82711d = dVar.f77351d;
        appBrandStatObject.f82712e = dVar.f77352e;
        appBrandStatObject.f82717m = dVar.f77355h;
        AppBrandLaunchReferrer appBrandLaunchReferrer = new AppBrandLaunchReferrer();
        appBrandLaunchReferrer.f72895e = yVar.getAppId();
        appBrandLaunchReferrer.f72896f = jSONObjectOptJSONObject == null ? "{}" : jSONObjectOptJSONObject.toString();
        appBrandLaunchReferrer.f72897g = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.toString() : "{}";
        appBrandLaunchReferrer.f72894d = 1;
        appBrandLaunchReferrer.f72899i = strF1;
        appBrandLaunchReferrer.f72901n = dVar.f77354g;
        appBrandLaunchReferrer.f72900m = dVar.f77353f;
        String str4 = dVar.f77356i;
        appBrandLaunchReferrer.f72902o = str4;
        if (!TextUtils.isEmpty(str4)) {
            AppBrandLaunchReferrer.OpenBusinessViewExtraArgs openBusinessViewExtraArgs = new AppBrandLaunchReferrer.OpenBusinessViewExtraArgs();
            appBrandLaunchReferrer.f72903p = openBusinessViewExtraArgs;
            openBusinessViewExtraArgs.f72908d = dVar.f77358k;
            openBusinessViewExtraArgs.f72909e = dVar.f77359l;
        }
        JSONObject jSONObjectA = zc1.v.a(jSONObject.optJSONObject("externalFileRefs"), yVar.getFileSystem());
        if (jSONObjectA != null) {
            appBrandLaunchReferrer.f72907t = jSONObjectA.toString();
        }
        LaunchParcel launchParcel = new LaunchParcel();
        launchParcel.f80015d = null;
        launchParcel.f80016e = str;
        launchParcel.f80017f = 0;
        launchParcel.f80018g = i16;
        if (jSONObject.has("devuin")) {
            launchParcel.f80019h = rj.v.b(jSONObject.optString("devuin"));
        }
        launchParcel.f80020i = str2;
        launchParcel.f80024o = appBrandStatObject;
        launchParcel.f80025p = appBrandLaunchReferrer;
        launchParcel.f80028q = null;
        launchParcel.d();
        launchParcel.H = halfScreenConfig == null ? HalfScreenConfig.Y : halfScreenConfig;
        launchParcel.V = nVar.a0().f28817z1;
        launchParcel.W = nVar.a0().A1;
        launchParcel.F = a(halfScreenConfig);
        launchParcel.f80014J = dVar.f77357j;
        launchParcel.f80031r1 = z16;
        zc1.e0 e0Var = new zc1.e0();
        ((e65.q) ((e65.q) e65.u.d()).m(nVar).s(new h0(this, e0Var, nVar, appId, str, yVar, launchParcel)).s(new d0(this, yVar, dVar, launchParcel, jSONObject)).s(new c0(this, e0Var, yVar, gVar, launchParcel))).p(new b0(this, gVar, nVar, e0Var));
    }

    public e65.d c(com.tencent.mm.plugin.appbrand.y yVar, d dVar, LaunchParcel launchParcel, JSONObject jSONObject) {
        return e65.u.e(null);
    }

    public boolean d(com.tencent.mm.plugin.appbrand.y yVar, LaunchParcel launchParcel, f fVar) {
        return false;
    }
}
