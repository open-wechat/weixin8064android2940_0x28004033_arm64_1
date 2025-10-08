package com.tencent.mm.plugin.appbrand.device_discovery.bluetooth;

import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes8.dex */
public final class q implements de5.h {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f73523d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MonitoredBluetoothDeviceInfo f73524e;

    public q(di5.l lVar, MonitoredBluetoothDeviceInfo monitoredBluetoothDeviceInfo) {
        this.f73523d = lVar;
        this.f73524e = monitoredBluetoothDeviceInfo;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "SetMonitoredBluetoothDeviceInfo#" + hashCode();
    }

    @Override // java.lang.Runnable
    public void run() {
        Object objM311constructorimpl;
        if (k0.f73475a.i(this.f73524e)) {
            Result.Companion companion = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(oh5.f0.f319900a);
        } else {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(new j1(null, 1, null)));
        }
        this.f73523d.invoke(Result.m310boximpl(objM311constructorimpl));
    }
}
