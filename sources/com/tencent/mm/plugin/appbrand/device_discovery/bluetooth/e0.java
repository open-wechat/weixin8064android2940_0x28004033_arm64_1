package com.tencent.mm.plugin.appbrand.device_discovery.bluetooth;

/* loaded from: classes8.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MonitoredBluetoothDeviceInfo f73451d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(MonitoredBluetoothDeviceInfo monitoredBluetoothDeviceInfo) {
        super(1);
        this.f73451d = monitoredBluetoothDeviceInfo;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        o1 runningState = (o1) obj;
        kotlin.jvm.internal.o.g(runningState, "runningState");
        v0.a(this.f73451d, m1.f73495h, new d0(runningState));
        return oh5.f0.f319900a;
    }
}
