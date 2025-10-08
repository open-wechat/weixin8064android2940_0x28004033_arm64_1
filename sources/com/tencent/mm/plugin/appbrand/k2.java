package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public class k2 implements com.tencent.mm.ipcinvoker.t0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntime f79142d;

    public k2(AppBrandRuntime appBrandRuntime) {
        this.f79142d = appBrandRuntime;
    }

    @Override // com.tencent.mm.ipcinvoker.t0
    public void h() {
        this.f79142d.B.set(true);
        this.f79142d.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntime", "onDisconnect: appId=[%s]", this.f79142d.f70470m);
    }
}
