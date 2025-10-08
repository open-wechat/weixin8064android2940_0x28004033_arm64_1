package b91;

import com.tencent.mm.plugin.appbrand.appcache.WxaPkgWrappingInfo;
import com.tencent.mm.plugin.appbrand.appcache.WxaRuntimeModulePluginListMap;
import com.tencent.mm.plugin.appbrand.appcache.g0;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaVersionInfo;

/* loaded from: classes8.dex */
public final class t implements s {

    /* renamed from: a, reason: collision with root package name */
    public final WxaPkgWrappingInfo f13213a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WxaAttributes$WxaVersionInfo f13214b;

    public t(ub1.h hVar, int i16, WxaAttributes$WxaVersionInfo wxaAttributes$WxaVersionInfo) {
        this.f13214b = wxaAttributes$WxaVersionInfo;
        WxaPkgWrappingInfo wxaPkgWrappingInfo = new WxaPkgWrappingInfo();
        this.f13213a = wxaPkgWrappingInfo;
        wxaPkgWrappingInfo.pkgVersion = g0.b(hVar.f371816b) ? hVar.f371817c.f73023d : 0;
        wxaPkgWrappingInfo.f71036d = i16;
        wxaPkgWrappingInfo.f71012md5 = wxaAttributes$WxaVersionInfo.f73026g;
        wxaPkgWrappingInfo.f71041i = new WxaRuntimeModulePluginListMap();
    }
}
