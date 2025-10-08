package com.tencent.mm.plugin.appbrand.launching;

/* loaded from: classes8.dex */
public class i7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.k6 f79796d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ILaunchWxaAppInfoNotify$AppidABTestIpcWrapper f79797e;

    public i7(com.tencent.mm.plugin.appbrand.k6 k6Var, ILaunchWxaAppInfoNotify$AppidABTestIpcWrapper iLaunchWxaAppInfoNotify$AppidABTestIpcWrapper) {
        this.f79796d = k6Var;
        this.f79797e = iLaunchWxaAppInfoNotify$AppidABTestIpcWrapper;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f79796d.O1.l(this.f79797e.f79556f);
    }
}
