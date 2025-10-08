package com.tencent.mm.plugin.exdevice.model;

import com.tencent.mm.autogen.events.ExDeviceChattingUIStateEvent;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class a0 extends yv1.j1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f93298d;

    public a0(d0 d0Var) {
        this.f93298d = d0Var;
    }

    @Override // yv1.j0
    public void u6(long j16, int i16, int i17, int i18, long j17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceConnectManager", "onStateChange, deviceId = %s, oldSate = %d, newState = %d, errCode = %d", ew1.i.f(j16), Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18));
        if (com.tencent.mm.sdk.platformtools.a3.f181960a == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceConnectManager", "MMApplicationContext is null", null);
            return;
        }
        if (4 == i17) {
            yv1.h1.a().a(j16);
            long[] jArrB = zv1.a.b("shut_down_device");
            d0 d0Var = this.f93298d;
            if (jArrB != null && jArrB.length != 0) {
                for (long j18 : jArrB) {
                    if (j18 == j16) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceConnectManager", "Stop channel in the shut down device list, deviceId = %d", Long.valueOf(j18));
                        d0Var.b(j18);
                        if (!zv1.a.d("shut_down_device", j18)) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceConnectManager", "removeFromSharedPreferences failed!!!", null);
                        }
                    }
                }
            }
            if (d0Var.f93324e.get(Long.valueOf(j16)) != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceConnectManager", "Device connect strategy(%d)", d0Var.f93324e.get(Long.valueOf(j16)));
                ExDeviceChattingUIStateEvent exDeviceChattingUIStateEvent = new ExDeviceChattingUIStateEvent();
                exDeviceChattingUIStateEvent.e();
                if (!exDeviceChattingUIStateEvent.f51464g.f212684a || (((Integer) d0Var.f93324e.get(Long.valueOf(j16))).intValue() & 1) != 1) {
                    d0Var.b(j16);
                }
            } else {
                d0Var.b(j16);
            }
        }
        if (i16 != i17) {
            zv1.b bVarG1 = l3.ya().g1(j16 + "");
            if (bVarG1 == null || x8.K0(bVarG1.field_brandName)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceConnectManager", "get hdinfo by mac failed : %d", Long.valueOf(j16));
                return;
            }
            yv1.v vVarD = yv1.h1.a().d(j16);
            if (vVarD != null) {
                vVarD.f439990e = i17;
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceConnectManager", "get connect state faild : %d", Long.valueOf(j16));
            }
            if (i17 == 2) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.exdevice.ExdeviceConnectManager", "newState = EMMACCS_connected", null);
            } else {
                l3.ga();
                o0.n(bVarG1.field_brandName, bVarG1.field_url, i17, bVarG1.field_deviceID);
            }
        }
    }
}
