package com.tencent.mm.plugin.appbrand.device_discovery.bluetooth;

import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public final class u {

    /* renamed from: a */
    public static final u f73532a = new u();

    /* renamed from: b */
    public static final boolean f73533b = a3.q();

    /* renamed from: c */
    public static final Set f73534c;

    static {
        Set setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
        kotlin.jvm.internal.o.f(setNewSetFromMap, "newSetFromMap(...)");
        f73534c = setNewSetFromMap;
    }

    public final void a(String appId, String wechatToken, di5.l callback) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(wechatToken, "wechatToken");
        kotlin.jvm.internal.o.g(callback, "callback");
        p21.a.f323746a.a("MicroMsg.AppBrandMonitoredBluetoothDeviceService", "deleteInfoAsync, appId: " + appId + ", wechatToken: " + wechatToken);
        if (!f73533b) {
            df0.a.b(new AppBrandMonitoredBluetoothDeviceService$DeleteInfoParams(appId, wechatToken), j.f73472d, new k(callback));
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).q(new i(callback, appId, wechatToken), "MicroMsg.AppBrandMonitoredBluetoothDeviceService");
    }

    public final void b(di5.l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        p21.a.f323746a.a("MicroMsg.AppBrandMonitoredBluetoothDeviceService", "getAllInfoAsync");
        if (!f73533b) {
            df0.a.b(IPCVoid.f64407d, o.f73507d, new p(callback));
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).q(new n(callback), "MicroMsg.AppBrandMonitoredBluetoothDeviceService");
    }

    public final void c(MonitoredBluetoothDeviceInfo info, di5.l callback) {
        kotlin.jvm.internal.o.g(info, "info");
        kotlin.jvm.internal.o.g(callback, "callback");
        p21.a aVar = p21.a.f323746a;
        if (p21.a.f323747b) {
            com.tencent.mm.plugin.appbrand.debugger.console.n0.f73265a.b().logD(0L, null, null, null, 0, 0, 0L, 0L, "MicroMsg.AppBrandMonitoredBluetoothDeviceService: setInfoAsync");
        }
        if (!f73533b) {
            df0.a.b(info, r.f73526d, new s(callback));
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).q(new q(callback, info), "MicroMsg.AppBrandMonitoredBluetoothDeviceService");
    }

    public final void d(String appId, String deviceId) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(deviceId, "deviceId");
        p21.a aVar = p21.a.f323746a;
        aVar.a("MicroMsg.AppBrandMonitoredBluetoothDeviceService", "statWeAppConnectGattSuccess, appId: " + appId + ", deviceId: " + deviceId);
        if (!f73534c.contains(appId)) {
            aVar.a("MicroMsg.AppBrandMonitoredBluetoothDeviceService", "statWeAppConnectGattSuccess, we dont care");
        } else if (f73533b) {
            k0.f73475a.k(appId, deviceId);
        } else {
            df0.a.c(new AppBrandMonitoredBluetoothDeviceService$WeAppConnectGattSuccessInfo(appId, deviceId), t.f73530d, null, 4, null);
        }
    }
}
