package com.tencent.mm.plugin.exdevice.model;

import android.os.Looper;
import android.os.RemoteException;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import java.util.HashMap;

/* loaded from: classes10.dex */
public class d0 {

    /* renamed from: g */
    public static int f93319g;

    /* renamed from: a */
    public yv1.r f93320a;

    /* renamed from: b */
    public yv1.j1 f93321b;

    /* renamed from: c */
    public final HashMap f93322c;

    /* renamed from: d */
    public final HashMap f93323d;

    /* renamed from: e */
    public final HashMap f93324e;

    /* renamed from: f */
    public yv1.g0 f93325f = null;

    public d0() {
        yv1.h1.c().f93462b = new t(this);
        if (this.f93321b == null) {
            this.f93321b = new a0(this);
        }
        this.f93322c = new HashMap();
        this.f93323d = new HashMap();
        this.f93324e = new HashMap();
    }

    public void a(String str, long j16, int i16, boolean z16) {
        zv1.a.d("shut_down_device", j16);
        yv1.r rVar = this.f93320a;
        if (rVar == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceConnectManager", "Bind exdeviceService", null);
            yv1.r rVar2 = new yv1.r();
            this.f93320a = rVar2;
            rVar2.f439963d = new w(this, i16, str, j16, z16);
            rVar2.a(com.tencent.mm.sdk.platformtools.a3.f181960a);
            return;
        }
        if (rVar == null || rVar.f439964e) {
            c(str, j16, i16, z16);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceConnectManager", "ExdeviceService setConnected", null);
        yv1.r rVar3 = this.f93320a;
        rVar3.f439963d = new x(this, i16, str, j16, z16);
        rVar3.a(com.tencent.mm.sdk.platformtools.a3.f181960a);
    }

    public void b(long j16) {
        if (yv1.h1.c().f93461a != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceConnectManager", "now stop the devide channel : %d, result : %b", Long.valueOf(j16), Boolean.valueOf(((yv1.k1) yv1.h1.c().f93461a).e(j16)));
        }
    }

    public void c(String str, long j16, int i16, boolean z16) {
        boolean z17;
        boolean z18;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceConnectManager", "doConnect", null);
        boolean zD = false;
        if (z16) {
            synchronized (this) {
                int iO = rg0.j1.n().f345592b.o();
                if (iO != 4 && iO != 6) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceConnectManager", "now network is not avaiable, notify directly", null);
                } else if (this.f93323d.containsKey(Long.valueOf(j16))) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceConnectManager", "now the device is syncing data : %s, %d, Just leave!!!", str, Long.valueOf(j16));
                } else {
                    e4 e4Var = new e4(Looper.getMainLooper(), (d4) new y(this, j16, str, i16), false);
                    long jE = ew1.i.e();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceConnectManager", "now sync time out is : %d", Long.valueOf(jE));
                    e4Var.c(jE, jE);
                    this.f93323d.put(Long.valueOf(j16), e4Var);
                    if (yv1.h1.c().f93461a != null) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceConnectManager", "start channel now : %s, %d", str, Long.valueOf(j16));
                        zD = ((yv1.k1) yv1.h1.c().f93461a).d(j16, i16, this.f93321b);
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceConnectManager", "MMExDeviceCore.getTaskQueue().getDispatcher() == null", null);
                    }
                }
            }
        } else {
            if (rg0.j1.n().f345592b.o() != 4) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceConnectManager", "now network is not avaiable, notify directly", null);
            } else {
                HashMap map = this.f93322c;
                if (map.containsKey(Long.valueOf(j16))) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceConnectManager", "now the device is connecting, reset timer : brand name = %s, deviceid = %d, bluetooth version = %d", str, Long.valueOf(j16), Integer.valueOf(i16));
                    e4 e4Var2 = (e4) map.get(Long.valueOf(j16));
                    e4Var2.d();
                    e4Var2.c(30000L, 30000L);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceConnectManager", "the device is not connecting, brand name = %s, deviceid = %d, bluetooth version = %d", str, Long.valueOf(j16), Integer.valueOf(i16));
                    e4 e4Var3 = new e4(Looper.getMainLooper(), (d4) new z(this, j16, str, i16), false);
                    e4Var3.c(30000L, 30000L);
                    map.put(Long.valueOf(j16), e4Var3);
                }
                if (yv1.h1.c().f93461a == null) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.exdevice.ExdeviceConnectManager", "MMExDeviceCore.getTaskQueue().getDispatcher() == null, Just leave, brand name is %s, device id is %d, bluetooth version is %d", str, Long.valueOf(j16), Integer.valueOf(i16));
                } else {
                    yv1.v vVarD = yv1.h1.a().d(j16);
                    if (vVarD == null) {
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.exdevice.ExdeviceConnectManager", "Device unbond: %s", Long.valueOf(j16));
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceConnectManager", "onStateChange, connectState = %d ", Integer.valueOf(vVarD.f439990e));
                        int i17 = vVarD.f439990e;
                        if (i17 != 2) {
                            z17 = true;
                            if (i17 != 1) {
                                ((yv1.k1) yv1.h1.c().f93461a).d(j16, i16, this.f93321b);
                            }
                        } else {
                            z17 = true;
                        }
                        z18 = z17;
                        zD = z18;
                    }
                }
            }
            z18 = false;
            zD = z18;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceConnectManager", "startChannel Ret = %s", Boolean.valueOf(zD));
    }

    public void d(int i16, yv1.g0 g0Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceConnectManager", "scanLogic, bluetooth version = %d", Integer.valueOf(i16));
        if (g0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceConnectManager", "null == aCallback", null);
            return;
        }
        this.f93325f = g0Var;
        yv1.r rVar = this.f93320a;
        if (rVar == null || !rVar.f439964e) {
            if (this.f93320a == null) {
                this.f93320a = new yv1.r();
            }
            yv1.r rVar2 = this.f93320a;
            rVar2.f439963d = new c0(this, i16, i16);
            rVar2.a(com.tencent.mm.sdk.platformtools.a3.f181960a);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceConnectManager", "try start scan", null);
        if (yv1.h1.c().f93461a == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceConnectManager", "dispatcher is null.", null);
            return;
        }
        if (((yv1.k1) yv1.h1.c().f93461a).b(i16, this.f93325f)) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceConnectManager", "scan failed!!!", null);
    }

    public synchronized void e(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceConnectManager", "setConnectMode, mode = %d", Integer.valueOf(i16));
        f93319g = i16;
    }

    public boolean f(boolean z16) {
        long[] jArrH3;
        if (yv1.h1.c().f93461a == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.exdevice.ExdeviceConnectManager", "MMExDeviceCore.getTaskQueue().getDispatcher is null!", null);
            return false;
        }
        yv1.k1 k1Var = (yv1.k1) yv1.h1.c().f93461a;
        k1Var.getClass();
        try {
            jArrH3 = k1Var.f439925a.h3();
        } catch (RemoteException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.RDeviceTaskDispatcher", "getDeviceList failed!!! %s", e16.getMessage());
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.exdevice.RDeviceTaskDispatcher", e16, "", new Object[0]);
            jArrH3 = null;
        }
        if (jArrH3 == null || jArrH3.length <= 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.exdevice.ExdeviceConnectManager", "connectedDevices = null or connectedDevices.length = 0", null);
            return false;
        }
        for (long j16 : jArrH3) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceConnectManager", "deviceId = %s", Long.valueOf(j16));
            zv1.b bVarE1 = l3.ya().e1(j16);
            if (bVarE1 == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.exdevice.ExdeviceConnectManager", "Get device info failed, deviceId = %s", Long.valueOf(j16));
            } else if (z16 && (1 & bVarE1.field_closeStrategy) == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceConnectManager", "Device is not close after exit chatting, deviceId = %s", Long.valueOf(j16));
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceConnectManager", "Stop channel, deviceId = %s", Long.valueOf(j16));
                ((yv1.k1) yv1.h1.c().f93461a).e(j16);
            }
        }
        return true;
    }
}
