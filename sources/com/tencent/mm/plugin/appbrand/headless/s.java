package com.tencent.mm.plugin.appbrand.headless;

import android.os.PersistableBundle;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.MonitoredBluetoothDeviceInfo;
import com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.m1;
import com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.w0;
import com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.y0;
import com.tencent.mm.plugin.appbrand.jsapi.bluetooth.h0;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.sdk.platformtools.m2;
import j11.v0;

/* loaded from: classes8.dex */
public final class s implements da1.c {

    /* renamed from: a */
    public final /* synthetic */ y f73876a;

    /* renamed from: b */
    public final /* synthetic */ k6 f73877b;

    /* renamed from: c */
    public final /* synthetic */ di5.a f73878c;

    public s(y yVar, k6 k6Var, di5.a aVar) {
        this.f73876a = yVar;
        this.f73877b = k6Var;
        this.f73878c = aVar;
    }

    @Override // da1.c
    public final void b(da1.f fVar) {
        MonitoredBluetoothDeviceInfo monitoredBluetoothDeviceInfo;
        m2.j("MicroMsg.AppBrandHeadlessStartService.RemoteLoader", "run()-ensureEntryModuleLoadedAndCallback, appId:" + this.f73876a.f73888d.f72848d + ", instanceId:" + this.f73876a.f73888d.f28808w + ", sessionId:" + this.f73876a.f73888d.f28806v + ", loadModuleResult:" + fVar, null);
        if (da1.f.OK != fVar) {
            v0 v0Var = this.f73876a.f73891g;
            if (v0Var != null) {
                v0.b(v0Var, -9, null, 2, null);
            }
            this.f73878c.invoke();
            return;
        }
        r11.h hVar = this.f73877b.M;
        hVar.getClass();
        hVar.f341413a.t(r11.u.AWAKE_IN_BACKGROUND, null);
        y yVar = this.f73876a;
        if (yVar.f73892h != null) {
            k6 runtime = this.f73877b;
            AppBrandInitConfigWC config = yVar.f73888d;
            kotlin.jvm.internal.o.g(runtime, "runtime");
            kotlin.jvm.internal.o.g(config, "config");
            p21.a aVar = p21.a.f323746a;
            aVar.a("MicroMsg.AppBrand.DeliverOnMonitoredBluetoothDeviceFoundTask", "deliverOnBluetoothDeviceFound, runtime(" + runtime.f70470m + ')');
            PersistableBundle persistableBundle = config.V;
            PersistableBundle persistableBundle2 = persistableBundle != null ? persistableBundle.getPersistableBundle("DeviceDiscovery_bluetoothDeviceInfo") : null;
            if (persistableBundle2 != null) {
                monitoredBluetoothDeviceInfo = new MonitoredBluetoothDeviceInfo();
                monitoredBluetoothDeviceInfo.field_appId = persistableBundle2.getString("appid");
                monitoredBluetoothDeviceInfo.field_bluetoothDeviceId = persistableBundle2.getString("bluetoothDeviceId");
                monitoredBluetoothDeviceInfo.field_wechatToken = persistableBundle2.getString("deviceId");
                monitoredBluetoothDeviceInfo.field_versionType = persistableBundle2.getInt("envVersion");
                monitoredBluetoothDeviceInfo.field_entryPackage = persistableBundle2.getString("entryPackage");
            } else {
                monitoredBluetoothDeviceInfo = null;
            }
            boolean z16 = (persistableBundle != null ? persistableBundle.getInt("DeviceDiscovery_isBluetoothDeviceConnected") : 0) != 0;
            StringBuilder sb6 = new StringBuilder("deliverOnBluetoothDeviceFound, appId: ");
            sb6.append(monitoredBluetoothDeviceInfo != null ? monitoredBluetoothDeviceInfo.field_appId : null);
            sb6.append(", deviceId: ");
            sb6.append(monitoredBluetoothDeviceInfo != null ? monitoredBluetoothDeviceInfo.field_bluetoothDeviceId : null);
            sb6.append(", isConnected: ");
            sb6.append(z16);
            aVar.a("MicroMsg.AppBrand.DeliverOnMonitoredBluetoothDeviceFoundTask", sb6.toString());
            if (monitoredBluetoothDeviceInfo == null || !monitoredBluetoothDeviceInfo.isValid()) {
                aVar.b("MicroMsg.AppBrand.DeliverOnMonitoredBluetoothDeviceFoundTask", "deliverOnBluetoothDeviceFound, deviceInfo is invalid");
            } else {
                com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.v0.a(monitoredBluetoothDeviceInfo, m1.f73496i, new w0(runtime));
                aVar.a("MicroMsg.AppBrand.DeliverOnMonitoredBluetoothDeviceFoundTask", "onFound, appId: " + monitoredBluetoothDeviceInfo.field_appId + ", deviceId: " + monitoredBluetoothDeviceInfo.field_bluetoothDeviceId + ", isConnected: " + z16);
                new h0(monitoredBluetoothDeviceInfo).u(new y0(z16, monitoredBluetoothDeviceInfo));
            }
        }
        v0 v0Var2 = this.f73876a.f73891g;
        if (v0Var2 != null) {
            v0Var2.onSuccess();
        }
        this.f73878c.invoke();
    }
}
