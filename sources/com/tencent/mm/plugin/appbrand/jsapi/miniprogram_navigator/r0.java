package com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator;

import android.os.PersistableBundle;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import com.tencent.mm.plugin.appbrand.i6;
import com.tencent.mm.plugin.appbrand.launching.g5;
import com.tencent.mm.plugin.appbrand.launching.params.LaunchParcel;
import com.tencent.mm.sdk.platformtools.m2;
import h21.e2;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class r0 extends i0 {

    /* renamed from: b, reason: collision with root package name */
    public static final r0 f77405b = new r0();

    @Override // com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.i0
    public int a(HalfScreenConfig halfScreenConfig) {
        if (halfScreenConfig != null && halfScreenConfig.c()) {
            return halfScreenConfig.D == e2.f258156e ? 3 : 2;
        }
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.i0
    public e65.d c(com.tencent.mm.plugin.appbrand.y yVar, d dVar, LaunchParcel launchParcel, JSONObject jSONObject) {
        if (yVar.getRuntime() == null || yVar.getRuntime().R || yVar.getRuntime().q0()) {
            m2.e("MicroMsg.MiniProgramNavigatorWC", "prepareInitConfig but component not working, targetAppId:%s, callbackId:%d", launchParcel.f80016e, Integer.valueOf(dVar.f77348a));
            return ma5.h.c(null);
        }
        g5 g5Var = g5.f79741a;
        if (g5Var.d(launchParcel.f80016e)) {
            m2.j("MicroMsg.MiniProgramNavigatorWC", "prepareInitConfig %s->%s, force versionType=1", yVar.getAppId(), launchParcel.f80016e);
            launchParcel.f80018g = 1;
        }
        if (g5Var.e()) {
            m2.j("MicroMsg.MiniProgramNavigatorWC", "prepareInitConfig %s->%s, force versionType=2", yVar.getAppId(), launchParcel.f80016e);
            launchParcel.f80018g = 2;
        }
        i6.a(yVar.getAppId()).f73908d = launchParcel.f80016e;
        i6.a(yVar.getAppId()).f73909e = launchParcel.f80020i;
        String strOptString = jSONObject.optString("adUxInfo", null);
        if (!TextUtils.isEmpty(strOptString)) {
            if (launchParcel.f80037w == null) {
                launchParcel.f80037w = new PersistableBundle();
            }
            launchParcel.f80037w.putString("adUxInfo", strOptString);
        }
        he3.a.c("AppBrandRuntime", "navigateToMiniProgram", strOptString, "data");
        String strOptString2 = jSONObject.optString("commonUxInfo");
        if (!TextUtils.isEmpty(strOptString2)) {
            if (launchParcel.f80037w == null) {
                launchParcel.f80037w = new PersistableBundle();
            }
            launchParcel.f80037w.putString("commonUxInfo", strOptString2);
        }
        he3.a.d("AppBrandRuntime", "navigateToMiniProgram", strOptString2, "data");
        if (vt0.h.f385975a.b(launchParcel.f80015d, launchParcel.f80016e) && launchParcel.F != 1) {
            new k31.d();
            launchParcel.S = k31.d.class.getName();
        }
        return ma5.h.a().s(new q0(this, yVar, launchParcel, dVar, jSONObject));
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.i0
    public boolean d(com.tencent.mm.plugin.appbrand.y yVar, LaunchParcel launchParcel, f fVar) {
        e eVar = e.PROCEED;
        g0 g0Var = (g0) fVar;
        h0 h0Var = g0Var.f77372b;
        m2.j("MicroMsg.MiniProgramNavigator", "navigateTo fromAppID(%s) targetAppID(%s), navigation performOverride(%s)", h0Var.f77375c, h0Var.f77376d, eVar);
        g0Var.f77371a.c(Boolean.TRUE);
        return true;
    }
}
