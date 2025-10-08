package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaDynamicInfo$Setting;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaVersionInfo;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;

/* loaded from: classes8.dex */
public class c0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandInitConfigWC f79649d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppBrandStatObject f79650e;

    public c0(AppBrandInitConfigWC appBrandInitConfigWC, AppBrandStatObject appBrandStatObject) {
        this.f79649d = appBrandInitConfigWC;
        this.f79650e = appBrandStatObject;
    }

    @Override // java.lang.Runnable
    public void run() {
        AppBrandInitConfigWC appBrandInitConfigWC = this.f79649d;
        AppBrandStatObject appBrandStatObject = this.f79650e;
        com.tencent.mm.plugin.appbrand.backgroundfetch.o0 o0Var = new com.tencent.mm.plugin.appbrand.backgroundfetch.o0();
        o0Var.f72448a = appBrandInitConfigWC.f72848d;
        o0Var.f72449b = appBrandInitConfigWC.f28810x;
        o0Var.f72455h = appBrandInitConfigWC.f72853i;
        o0Var.f72451d = appBrandInitConfigWC.L;
        o0Var.f72454g = appBrandStatObject.f82713f;
        o0Var.f72450c = appBrandInitConfigWC.f28808w;
        if (appBrandInitConfigWC.f72862a2 != null) {
            o0Var.f72452e = appBrandInitConfigWC.f72862a2.f83044f;
            o0Var.f72453f = appBrandInitConfigWC.f72862a2.f83045g;
        }
        WxaAttributes$WxaDynamicInfo$Setting wxaAttributes$WxaDynamicInfo$Setting = appBrandInitConfigWC.R;
        if (wxaAttributes$WxaDynamicInfo$Setting != null) {
            o0Var.f72456i = wxaAttributes$WxaDynamicInfo$Setting.A ? 1 : 0;
        }
        o0Var.f72465r = System.currentTimeMillis();
        WxaAttributes$WxaVersionInfo wxaAttributes$WxaVersionInfo = appBrandInitConfigWC.N;
        String str = wxaAttributes$WxaVersionInfo != null ? wxaAttributes$WxaVersionInfo.f73024e : "";
        boolean z16 = true;
        if (!com.tencent.mm.plugin.appbrand.backgroundfetch.h.c(appBrandInitConfigWC)) {
            o0Var.f72458k = g11.j.a(appBrandInitConfigWC) ? 1 : 0;
            String str2 = appBrandInitConfigWC.f72848d;
            String str3 = appBrandInitConfigWC.f28810x;
            String str4 = appBrandInitConfigWC.f72853i;
            int i16 = appBrandStatObject.f82713f;
            com.tencent.mm.plugin.appbrand.backgroundfetch.t0 t0Var = new com.tencent.mm.plugin.appbrand.backgroundfetch.t0(appBrandInitConfigWC.f28808w);
            if (com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppBrandBackgroundFetchDataHandler", "preFetchData, username is null", null);
                return;
            } else {
                h65.b bVarD = com.tencent.mm.plugin.appbrand.backgroundfetch.h.d(str4);
                com.tencent.mm.plugin.appbrand.backgroundfetch.h.e(str2, str3, (String) bVarD.a(0), (String) bVarD.a(1), str, i16, null, o0Var, t0Var);
                return;
            }
        }
        String str5 = appBrandInitConfigWC.f72848d;
        String str6 = appBrandInitConfigWC.f28810x;
        String str7 = appBrandInitConfigWC.f72853i;
        String str8 = appBrandInitConfigWC.f28808w;
        int i17 = appBrandStatObject.f82713f;
        int i18 = appBrandInitConfigWC.I1;
        if (i18 <= 0) {
            i18 = appBrandInitConfigWC.U1 ? yt4.g0.N.f439617e : yt4.g0.M.f439617e;
        }
        com.tencent.mm.plugin.appbrand.backgroundfetch.t0 t0Var2 = new com.tencent.mm.plugin.appbrand.backgroundfetch.t0(str8);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppBrandBackgroundFetchDataHandler", "preFetchDataWithLocation, appid:%s, username:%s, instanceId:%s, scene:%d, sysAuthBiz:%d", str5, str6, str8, Integer.valueOf(i17), Integer.valueOf(i18));
        h65.b bVarD2 = com.tencent.mm.plugin.appbrand.backgroundfetch.h.d(str7);
        String str9 = (String) bVarD2.a(0);
        String str10 = (String) bVarD2.a(1);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!com.tencent.mm.sdk.platformtools.l2.a() && !com.tencent.mm.sdk.platformtools.l2.b()) {
            z16 = false;
        }
        yt4.i0 i0VarPa = ((yt4.e1) ((yt4.n0) bv4.n0.c(yt4.n0.class))).Pa(com.tencent.mm.sdk.platformtools.a3.f181960a, "android.permission.ACCESS_FINE_LOCATION", i18);
        o0Var.f72459l = System.currentTimeMillis() - jCurrentTimeMillis;
        if (z16 && i0VarPa == yt4.i0.GRANTED) {
            ((rd5.t0) rd5.t0.f344539d).p(new com.tencent.mm.plugin.appbrand.backgroundfetch.e(str8, o0Var, System.currentTimeMillis(), str5, str6, str9, str10, str, i17, t0Var2));
            return;
        }
        o0Var.f72458k = 2;
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.AppBrandBackgroundFetchDataHandler", "preFetchDataWithLocation fail, locationEnable:" + z16 + ", permissionResult:" + i0VarPa, null);
        com.tencent.mm.plugin.appbrand.backgroundfetch.h.e(str5, str6, str9, str10, str, i17, null, o0Var, t0Var2);
    }
}
