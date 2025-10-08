package com.tencent.mm.plugin.appbrand.config;

import com.tencent.luggage.sdk.config.AppBrandInitConfigLU;
import com.tencent.luggage.sdk.config.AppBrandSysConfigLU;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.config.AppBrandGlobalSystemConfig;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final String f73095a = w9.a(R.string.fyj);

    public static String a(AppBrandSysConfigLU appBrandSysConfigLU) {
        AppBrandGlobalSystemConfig.HttpSetting httpSetting;
        AppBrandGlobalSystemConfig appBrandGlobalSystemConfig = appBrandSysConfigLU.Y;
        String str = (appBrandGlobalSystemConfig == null || (httpSetting = appBrandGlobalSystemConfig.f72796s) == null) ? "" : httpSetting.f72828n;
        if (x8.K0(str)) {
            str = f73095a;
        }
        return "https://" + str + "/" + appBrandSysConfigLU.f258267e + "/" + appBrandSysConfigLU.f258277r.pkgVersion + "/page-frame.html";
    }

    public static com.tencent.mm.plugin.appbrand.jsapi.file.f b(AppBrandInitConfigLU appBrandInitConfigLU) {
        WxaAttributes$WxaDynamicInfo$Setting wxaAttributes$WxaDynamicInfo$Setting = appBrandInitConfigLU.R;
        AppBrandGlobalSystemConfig appBrandGlobalSystemConfigB = AppBrandGlobalSystemConfig.b();
        com.tencent.mm.plugin.appbrand.jsapi.file.f fVar = new com.tencent.mm.plugin.appbrand.jsapi.file.f();
        long j16 = appBrandGlobalSystemConfigB.f72783g;
        fVar.f76278e = j16;
        if (j16 <= 0) {
            fVar.f76278e = 300L;
        }
        long j17 = wxaAttributes$WxaDynamicInfo$Setting.f73000s;
        fVar.f76277d = j17;
        if (j17 <= 0) {
            fVar.f76277d = 10L;
        }
        long j18 = wxaAttributes$WxaDynamicInfo$Setting.f73001t;
        fVar.f76279f = j18;
        if (j18 <= 0) {
            fVar.f76279f = 300L;
        }
        long j19 = wxaAttributes$WxaDynamicInfo$Setting.f73002u;
        fVar.f76280g = j19;
        if (j19 <= 0) {
            fVar.f76280g = 100L;
        }
        long j26 = appBrandGlobalSystemConfigB.P;
        fVar.f76281h = j26;
        if (j26 <= 0) {
            fVar.f76281h = 30L;
        }
        long j27 = wxaAttributes$WxaDynamicInfo$Setting.N;
        fVar.f76282i = j27;
        if (j27 <= 0) {
            fVar.f76282i = 200L;
        }
        return fVar;
    }

    public static boolean c(AppBrandSysConfigLU appBrandSysConfigLU) {
        boolean z16 = appBrandSysConfigLU.f258277r.f71036d == 1 || appBrandSysConfigLU.f258277r.f71036d == 2;
        return appBrandSysConfigLU.f28832z ? (z16 && appBrandSysConfigLU.f28831y) ? false : true : (z16 && appBrandSysConfigLU.f28828w) ? false : true;
    }
}
