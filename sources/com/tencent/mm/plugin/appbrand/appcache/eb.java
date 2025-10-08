package com.tencent.mm.plugin.appbrand.appcache;

/* loaded from: classes8.dex */
public final class eb extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxaPluginPkgInfo f71135d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eb(WxaPluginPkgInfo wxaPluginPkgInfo) {
        super(0);
        this.f71135d = wxaPluginPkgInfo;
    }

    @Override // di5.a
    public Object invoke() {
        return new h8(this.f71135d.pkgPath);
    }
}
