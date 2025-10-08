package com.tencent.mm.plugin.appbrand.jsapi.bluetooth;

import com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.MonitoredBluetoothDeviceInfo;
import com.tencent.mm.plugin.appbrand.jsapi.m5;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class h0 extends m5 {
    public static final int CTRL_INDEX = 1090;
    public static final String NAME = "onMonitoredBluetoothDeviceFound";

    /* renamed from: i, reason: collision with root package name */
    public final MonitoredBluetoothDeviceInfo f75569i;

    public h0(MonitoredBluetoothDeviceInfo deviceInfo) {
        kotlin.jvm.internal.o.g(deviceInfo, "deviceInfo");
        this.f75569i = deviceInfo;
        String str = deviceInfo.field_appId;
        String str2 = deviceInfo.field_bluetoothDeviceId;
        m2.j("MicroMsg.AppBrand.MonitoredBluetoothDevices", "<init>#OnMonitoredBluetoothDeviceFoundEvent, appId: " + str + ", deviceId: " + str2, null);
        s("bluetoothDeviceId", str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void u(di5.l r9) {
        /*
            r8 = this;
            com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.MonitoredBluetoothDeviceInfo r0 = r8.f75569i
            java.lang.String r0 = r0.field_appId
            com.tencent.mm.plugin.appbrand.k6 r1 = com.tencent.mm.plugin.appbrand.l.b(r0)
            r2 = 0
            if (r1 == 0) goto L10
            com.tencent.mm.plugin.appbrand.t8 r1 = r1.f70473p
            com.tencent.mm.plugin.appbrand.service.c0 r1 = (com.tencent.mm.plugin.appbrand.service.c0) r1
            goto L11
        L10:
            r1 = r2
        L11:
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L29
            com.tencent.mm.plugin.appbrand.jsapi.i r5 = r1.f76755s
            if (r5 == 0) goto L24
            com.tencent.mm.plugin.appbrand.jsruntime.t r6 = r1.getJsRuntime()
            java.lang.String r7 = "onMonitoredBluetoothDeviceFound"
            boolean r5 = r5.c(r7, r6)
            goto L25
        L24:
            r5 = r3
        L25:
            if (r3 != r5) goto L29
            r5 = r3
            goto L2a
        L29:
            r5 = r4
        L2a:
            if (r5 != 0) goto L6a
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "dispatchWhenReady, dispatchWhenRuntimeReady, appService exists: "
            r5.<init>(r6)
            if (r1 == 0) goto L36
            goto L37
        L36:
            r3 = r4
        L37:
            r5.append(r3)
            java.lang.String r1 = r5.toString()
            java.lang.String r3 = "MicroMsg.AppBrand.MonitoredBluetoothDevices"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r1, r2)
            kotlin.jvm.internal.o.d(r0)
            com.tencent.mm.plugin.appbrand.jsapi.bluetooth.b0 r1 = new com.tencent.mm.plugin.appbrand.jsapi.bluetooth.b0
            r1.<init>(r8, r9)
            com.tencent.mm.plugin.appbrand.k6 r9 = com.tencent.mm.plugin.appbrand.l.b(r0)
            if (r9 == 0) goto L5a
            com.tencent.mm.plugin.appbrand.jsapi.bluetooth.e0 r2 = new com.tencent.mm.plugin.appbrand.jsapi.bluetooth.e0
            r2.<init>(r1, r9)
            r9.e1(r2)
            r2 = r9
        L5a:
            if (r2 != 0) goto L81
            com.tencent.mm.plugin.appbrand.jsapi.bluetooth.g0 r9 = new com.tencent.mm.plugin.appbrand.jsapi.bluetooth.g0
            r9.<init>(r0, r1)
            com.tencent.mm.plugin.appbrand.jsapi.bluetooth.d0 r1 = new com.tencent.mm.plugin.appbrand.jsapi.bluetooth.d0
            r1.<init>(r9, r0)
            com.tencent.mm.plugin.appbrand.x0.a(r0, r1)
            goto L81
        L6a:
            r8.p(r1)
            r8.m()
            com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.m1 r0 = com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.m1.f73498n
            com.tencent.mm.plugin.appbrand.jsapi.bluetooth.c0 r2 = new com.tencent.mm.plugin.appbrand.jsapi.bluetooth.c0
            r2.<init>(r1)
            com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.MonitoredBluetoothDeviceInfo r3 = r8.f75569i
            com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.v0.a(r3, r0, r2)
            if (r9 == 0) goto L81
            r9.invoke(r1)
        L81:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.jsapi.bluetooth.h0.u(di5.l):void");
    }
}
