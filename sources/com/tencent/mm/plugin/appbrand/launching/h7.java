package com.tencent.mm.plugin.appbrand.launching;

/* loaded from: classes8.dex */
public class h7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.k6 f79775d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ILaunchWxaAppInfoNotify$PluginIpcWrapper f79776e;

    public h7(com.tencent.mm.plugin.appbrand.k6 k6Var, ILaunchWxaAppInfoNotify$PluginIpcWrapper iLaunchWxaAppInfoNotify$PluginIpcWrapper) {
        this.f79775d = k6Var;
        this.f79776e = iLaunchWxaAppInfoNotify$PluginIpcWrapper;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f79775d.O1.n(this.f79776e.f79562f);
    }
}
