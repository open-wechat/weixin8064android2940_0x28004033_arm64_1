package vb1;

import com.tencent.mm.plugin.appbrand.appcache.WxaPkgWrappingInfo;
import com.tencent.mm.plugin.appbrand.appcache.jb;

/* loaded from: classes8.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public final String f380777a;

    /* renamed from: b, reason: collision with root package name */
    public final jb f380778b;

    public t(String appId, WxaPkgWrappingInfo pkgWrappingInfo) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(pkgWrappingInfo, "pkgWrappingInfo");
        this.f380777a = "MicroMsg.WAMagicBrushFramePkgReader(" + appId + ')';
        jb jbVar = new jb(new s(appId, pkgWrappingInfo, this), new r(this));
        jbVar.j();
        this.f380778b = jbVar;
    }
}
