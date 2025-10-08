package com.tencent.mm.plugin.appbrand.appcache;

/* loaded from: classes8.dex */
public final class db extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxaPluginPkgInfo f71120d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public db(WxaPluginPkgInfo wxaPluginPkgInfo) {
        super(1);
        this.f71120d = wxaPluginPkgInfo;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        x3 it = (x3) obj;
        kotlin.jvm.internal.o.g(it, "it");
        WxaPluginPkgInfo wxaPluginPkgInfo = this.f71120d;
        it.f71636a = wxaPluginPkgInfo.provider;
        it.f71637b = wxaPluginPkgInfo.pkgVersion();
        it.f71638c = wxaPluginPkgInfo.checksumMd5();
        return oh5.f0.f319900a;
    }
}
