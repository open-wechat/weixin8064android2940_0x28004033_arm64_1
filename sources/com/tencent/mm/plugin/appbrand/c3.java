package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public class c3 implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntime f72608d;

    public c3(AppBrandRuntime appBrandRuntime) {
        this.f72608d = appBrandRuntime;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntime", "hideSplash complete, appId:%s", this.f72608d.f70470m);
        this.f72608d.f70480s = null;
        return null;
    }
}
