package com.tencent.mm.plugin.appbrand.jsapi.share;

import com.tencent.mm.modelmulti.WxaInfo;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig;

/* loaded from: classes6.dex */
public abstract class k2 {
    public static final WxaInfo a(AppBrandRuntime runtime, String enterPath) {
        kotlin.jvm.internal.o.g(runtime, "runtime");
        kotlin.jvm.internal.o.g(enterPath, "enterPath");
        String str = runtime.f70470m;
        if (str == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareImageHelper", "resolveWxaInfo, appId is null", null);
            return null;
        }
        AppBrandInitConfig appBrandInitConfigA0 = runtime.a0();
        String str2 = appBrandInitConfigA0 != null ? appBrandInitConfigA0.f72849e : null;
        if (str2 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareImageHelper", "resolveWxaInfo, nickname is null", null);
            return null;
        }
        AppBrandInitConfig appBrandInitConfigA02 = runtime.a0();
        String str3 = appBrandInitConfigA02 != null ? appBrandInitConfigA02.f72850f : null;
        if (str3 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareImageHelper", "resolveWxaInfo, iconUrl is null", null);
            return null;
        }
        WxaInfo wxaInfo = new WxaInfo(str, str2, str3, enterPath, "1", 1, runtime.f70472o.f72851g);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareImageHelper", "resolveWxaInfo, screenshotInfo: " + wxaInfo, null);
        return wxaInfo;
    }
}
