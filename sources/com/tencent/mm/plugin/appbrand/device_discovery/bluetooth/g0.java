package com.tencent.mm.plugin.appbrand.device_discovery.bluetooth;

import android.util.ArraySet;
import android.util.Pair;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes8.dex */
public final class g0 implements com.tencent.mm.plugin.appbrand.headless.p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f73453a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MonitoredBluetoothDeviceInfo f73454b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z f73455c;

    public g0(String str, MonitoredBluetoothDeviceInfo monitoredBluetoothDeviceInfo, z zVar) {
        this.f73453a = str;
        this.f73454b = monitoredBluetoothDeviceInfo;
        this.f73455c = zVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.headless.p
    public void a(int i16, String str) {
        p21.a.f323746a.a("MicroMsg.AppBrandMonitoredBluetoothDeviceServiceCore", "startWeApp fail, deviceId: " + this.f73453a + ", errCode: " + i16 + ", errMsg: " + str);
        v0.a(this.f73454b, m1.f73497m, new f0(i16));
        Object obj = k0.f73483i;
        z zVar = this.f73455c;
        synchronized (obj) {
            ((HashSet) k0.f73484j).remove(zVar);
        }
        k0.a(k0.f73475a, this.f73455c.f73552a);
    }

    @Override // com.tencent.mm.plugin.appbrand.headless.p
    public void onSuccess(String processName) {
        Set<MonitoredBluetoothDeviceInfo> set;
        String strI;
        kotlin.jvm.internal.o.g(processName, "processName");
        p21.a.f323746a.a("MicroMsg.AppBrandMonitoredBluetoothDeviceServiceCore", "startWeApp success, deviceId: " + this.f73453a);
        Object obj = k0.f73483i;
        z zVar = this.f73455c;
        synchronized (obj) {
            ((HashSet) k0.f73486l).add(zVar);
            ((HashSet) k0.f73484j).remove(zVar);
            set = (Set) ((HashMap) k0.f73485k).remove(zVar);
        }
        if (set != null) {
            z zVar2 = this.f73455c;
            for (MonitoredBluetoothDeviceInfo deviceInfo : set) {
                zVar2.getClass();
                kotlin.jvm.internal.o.g(deviceInfo, "deviceInfo");
                com.tencent.mm.plugin.appbrand.task.s0 s0VarA = com.tencent.mm.plugin.appbrand.task.s0.f83978h.a();
                com.tencent.luggage.sdk.processes.s sVarC = s0VarA.c(zVar2.f73552a, zVar2.f73553b);
                if (sVarC != null && (strI = ((com.tencent.mm.plugin.appbrand.task.j) s0VarA.f(sVarC)).i()) != null) {
                    com.tencent.mm.ipcinvoker.f.a(strI, deviceInfo, y.f73549d, null);
                }
            }
        }
        a aVar = k0.f73476b;
        MonitoredBluetoothDeviceInfo monitoredBluetoothDeviceInfo = this.f73454b;
        synchronized (aVar) {
            ((ArraySet) aVar.f73437b).add(new Pair(monitoredBluetoothDeviceInfo, processName));
        }
        m2.j("MicroMsg.AppBrandBleKeepAlive", "registerKeepAlive: " + monitoredBluetoothDeviceInfo + " processName: " + processName, null);
        com.tencent.mm.ipcinvoker.d0.a(processName, new b(aVar, processName, monitoredBluetoothDeviceInfo));
    }
}
