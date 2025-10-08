package com.tencent.mm.plugin.appbrand.device_discovery.bluetooth;

import com.tencent.mm.plugin.appbrand.utils.j4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class h1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ i1 f73463d;

    /* renamed from: e */
    public final /* synthetic */ ht4.i0 f73464e;

    public h1(i1 i1Var, ht4.i0 i0Var) {
        this.f73463d = i1Var;
        this.f73464e = i0Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Exception {
        this.f73463d.getClass();
        ht4.i0 i0Var = this.f73464e;
        if (!com.tencent.mm.plugin.appbrand.utils.k1.b(i0Var, "MonitoredBluetoothDeviceInfo")) {
            p21.a.f323746a.a("MicroMsg.AppBrand.MonitoredBluetoothDeviceInfoStorage", "migrateFromV1IfNeed, not need");
            return;
        }
        j4 j4Var = new j4(i0Var, i0Var.b(Thread.currentThread().getId()), null);
        try {
            try {
                p21.a aVar = p21.a.f323746a;
                aVar.a("MicroMsg.AppBrand.MonitoredBluetoothDeviceInfoStorage", "migrateFromV1IfNeed, v1 exists, start migrate to v2");
                if (i0Var.i("MonitoredBluetoothDeviceInfoV2", "INSERT INTO MonitoredBluetoothDeviceInfoV2 SELECT * FROM MonitoredBluetoothDeviceInfo;")) {
                    aVar.a("MicroMsg.AppBrand.MonitoredBluetoothDeviceInfoStorage", "migrateFromV1IfNeed, migrate to v2 success, delete v1");
                    if (com.tencent.mm.plugin.appbrand.utils.k1.a(i0Var, "MonitoredBluetoothDeviceInfo")) {
                        aVar.a("MicroMsg.AppBrand.MonitoredBluetoothDeviceInfoStorage", "migrateFromV1IfNeed, delete v1 success");
                    }
                }
            } catch (Exception e16) {
                p21.a.f323746a.b("MicroMsg.AppBrand.MonitoredBluetoothDeviceInfoStorage", "migrateFromV1IfNeed fail");
                m2.n("MicroMsg.AppBrand.MonitoredBluetoothDeviceInfoStorage", e16, "migrateFromV1IfNeed fail", new Object[0]);
            }
            bi5.a.a(j4Var, null);
        } catch (Throwable th6) {
            try {
                throw th6;
            } catch (Throwable th7) {
                bi5.a.a(j4Var, th6);
                throw th7;
            }
        }
    }
}
