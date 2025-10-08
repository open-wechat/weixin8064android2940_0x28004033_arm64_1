package com.tencent.mm.plugin.appbrand.device_discovery.bluetooth;

import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.appbrand.t8;

/* loaded from: classes8.dex */
public final class y0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f73550d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MonitoredBluetoothDeviceInfo f73551e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(boolean z16, MonitoredBluetoothDeviceInfo monitoredBluetoothDeviceInfo) {
        super(1);
        this.f73550d = z16;
        this.f73551e = monitoredBluetoothDeviceInfo;
    }

    public static final void a(MonitoredBluetoothDeviceInfo monitoredBluetoothDeviceInfo) {
        u uVar = u.f73532a;
        String field_appId = monitoredBluetoothDeviceInfo.field_appId;
        kotlin.jvm.internal.o.f(field_appId, "field_appId");
        p21.a aVar = p21.a.f323746a;
        aVar.a("MicroMsg.AppBrandMonitoredBluetoothDeviceService", "stopStatWeApp\uff0c appId: ".concat(field_appId));
        u.f73534c.remove(field_appId);
        k0 k0Var = k0.f73475a;
        String field_appId2 = monitoredBluetoothDeviceInfo.field_appId;
        kotlin.jvm.internal.o.f(field_appId2, "field_appId");
        aVar.a("MicroMsg.AppBrandMonitoredBluetoothDeviceServiceCore", "statWeAppSuspend, appId: ".concat(field_appId2));
        df0.a.c(new IPCString(field_appId2), i0.f73468d, null, 4, null);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        t8 appService = (t8) obj;
        kotlin.jvm.internal.o.g(appService, "appService");
        if (this.f73550d) {
            p21.a.f323746a.a("MicroMsg.AppBrand.DeliverOnMonitoredBluetoothDeviceFoundTask", "doAfterDispatch, isConnected, not need stat");
        } else {
            u uVar = u.f73532a;
            String field_appId = this.f73551e.field_appId;
            kotlin.jvm.internal.o.f(field_appId, "field_appId");
            p21.a aVar = p21.a.f323746a;
            aVar.a("MicroMsg.AppBrandMonitoredBluetoothDeviceService", "startStatWeApp\uff0c appId: ".concat(field_appId));
            if (u.f73534c.add(field_appId)) {
                r11.h hVar = appService.getRuntime().M;
                if (hVar == null) {
                    MonitoredBluetoothDeviceInfo monitoredBluetoothDeviceInfo = this.f73551e;
                    aVar.b("MicroMsg.AppBrand.DeliverOnMonitoredBluetoothDeviceFoundTask", "doAfterDispatch, appRunningStateController is null");
                    a(monitoredBluetoothDeviceInfo);
                } else if (r11.b.DESTROYED == hVar.b()) {
                    aVar.b("MicroMsg.AppBrand.DeliverOnMonitoredBluetoothDeviceFoundTask", "doAfterDispatch, weApp is destroyed");
                    a(this.f73551e);
                } else if (r11.b.SUSPEND == hVar.b()) {
                    a(this.f73551e);
                } else {
                    hVar.a(new x0(hVar, this.f73551e));
                }
            } else {
                aVar.a("MicroMsg.AppBrand.DeliverOnMonitoredBluetoothDeviceFoundTask", "doAfterDispatch, already start stat");
            }
        }
        return oh5.f0.f319900a;
    }
}
