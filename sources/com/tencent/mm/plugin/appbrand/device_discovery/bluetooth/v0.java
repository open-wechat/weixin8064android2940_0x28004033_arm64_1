package com.tencent.mm.plugin.appbrand.device_discovery.bluetooth;

import com.tencent.mm.autogen.mmdata.rpt.BLEDeviceMonitorStruct;

/* loaded from: classes8.dex */
public abstract class v0 {
    public static final void a(MonitoredBluetoothDeviceInfo monitoredBluetoothDeviceInfo, m1 event, e1 context) {
        kotlin.jvm.internal.o.g(monitoredBluetoothDeviceInfo, "<this>");
        kotlin.jvm.internal.o.g(event, "event");
        kotlin.jvm.internal.o.g(context, "context");
        BLEDeviceMonitorStruct bLEDeviceMonitorStruct = new BLEDeviceMonitorStruct();
        bLEDeviceMonitorStruct.f52654d = event.f73500d;
        String field_appId = monitoredBluetoothDeviceInfo.field_appId;
        kotlin.jvm.internal.o.f(field_appId, "field_appId");
        bLEDeviceMonitorStruct.f52655e = bLEDeviceMonitorStruct.b("AppId", com.tencent.mm.plugin.appbrand.utils.i1.a(field_appId), true);
        bLEDeviceMonitorStruct.f52656f = monitoredBluetoothDeviceInfo.field_versionType;
        String field_entryPackage = monitoredBluetoothDeviceInfo.field_entryPackage;
        kotlin.jvm.internal.o.f(field_entryPackage, "field_entryPackage");
        bLEDeviceMonitorStruct.f52660j = bLEDeviceMonitorStruct.b("EntryPackage", com.tencent.mm.plugin.appbrand.utils.i1.a(field_entryPackage), true);
        String field_wechatToken = monitoredBluetoothDeviceInfo.field_wechatToken;
        kotlin.jvm.internal.o.f(field_wechatToken, "field_wechatToken");
        bLEDeviceMonitorStruct.f52658h = bLEDeviceMonitorStruct.b("Sn", com.tencent.mm.plugin.appbrand.utils.i1.a(field_wechatToken), true);
        String field_bluetoothDeviceId = monitoredBluetoothDeviceInfo.field_bluetoothDeviceId;
        kotlin.jvm.internal.o.f(field_bluetoothDeviceId, "field_bluetoothDeviceId");
        bLEDeviceMonitorStruct.f52659i = bLEDeviceMonitorStruct.b("BluetoothDeviceid", com.tencent.mm.plugin.appbrand.utils.i1.a(field_bluetoothDeviceId), true);
        if (context.d() != null) {
            bLEDeviceMonitorStruct.f52657g = r5.f73518d;
        }
        if (context.c() != null) {
            bLEDeviceMonitorStruct.f52663m = r5.intValue();
        }
        String strB = context.b();
        if (strB != null) {
            bLEDeviceMonitorStruct.f52661k = bLEDeviceMonitorStruct.b("SessionId", com.tencent.mm.plugin.appbrand.utils.i1.a(strB), true);
        }
        String strA = context.a();
        if (strA != null) {
            bLEDeviceMonitorStruct.f52662l = bLEDeviceMonitorStruct.b("InstanceId", com.tencent.mm.plugin.appbrand.utils.i1.a(strA), true);
        }
        bLEDeviceMonitorStruct.k();
    }
}
