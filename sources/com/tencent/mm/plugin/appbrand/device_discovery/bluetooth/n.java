package com.tencent.mm.plugin.appbrand.device_discovery.bluetooth;

import kotlin.Result;

/* loaded from: classes8.dex */
public final class n implements de5.h {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f73501d;

    public n(di5.l lVar) {
        this.f73501d = lVar;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "GetAllMonitoredBluetoothDeviceInfo#" + hashCode();
    }

    @Override // java.lang.Runnable
    public void run() {
        Result.Companion companion = Result.INSTANCE;
        this.f73501d.invoke(Result.m310boximpl(Result.m311constructorimpl(k0.f73475a.f())));
    }
}
