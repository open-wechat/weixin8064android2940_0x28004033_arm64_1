package com.tencent.mm.plugin.appbrand.report.quality;

import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaVersionInfo;

/* loaded from: classes8.dex */
public abstract class g1 {
    public static final void a(String appId, int i16, WxaAttributes$WxaVersionInfo wxaVersionInfo, boolean z16, int i17) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(wxaVersionInfo, "wxaVersionInfo");
        if (i17 <= 120) {
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1906, i17);
        com.tencent.mm.plugin.appbrand.report.s0.i(appId, com.tencent.mm.plugin.appbrand.appcache.g0.b(i16) ? wxaVersionInfo.f73023d : 0, i16, 1906, i17, 1);
    }
}
