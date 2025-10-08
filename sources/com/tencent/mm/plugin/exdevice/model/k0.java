package com.tencent.mm.plugin.exdevice.model;

import android.os.Build;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class k0 implements at4.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f93413d;

    public k0(o0 o0Var) {
        this.f93413d = o0Var;
    }

    @Override // at4.a
    public void onChanged(Object obj) {
        boolean z16;
        o0 o0Var = this.f93413d;
        o0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceEventManager", "receive SyncExdeviceDataEvent", null);
        int iO = rg0.j1.n().f345592b.o();
        if (iO != 4 && iO != 6) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceEventManager", "net work state is not connected, now state is %d", Integer.valueOf(iO));
            return;
        }
        String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("DeviceAutoSyncClose");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.Util", "handleSyncExdeviceDataEvent, auto sync has close : %s", strD);
        if (x8.K0(strD) || !strD.equalsIgnoreCase("1")) {
            z16 = true;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.Util", "auto sync has closed, ignore this sync request", null);
            z16 = false;
        }
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceEventManager", "not allowed to sync exdevice data", null);
            return;
        }
        a2 a2Var = a2.INSTANCE;
        if (a2Var.d(false)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceEventManager", "now need to get bound iot harddevices", null);
            a2Var.h();
        }
        if (!ej1.a.d(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceEventManager", "now sdk version not support ble device : %d", Integer.valueOf(Build.VERSION.SDK_INT));
            return;
        }
        if (!ej1.a.e()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceEventManager", "Bluetooth is not open, Just leave", null);
            return;
        }
        l3.fa().getClass();
        if (d0.f93319g == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceEventManager", "it is in brand", null);
        } else if (a2Var.c(false)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceEventManager", "now need to get bound harddevices", null);
            a2Var.e(null, new g0(o0Var));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceEventManager", "now do not need to get bound device, do sync directly", null);
            o0Var.b();
        }
    }
}
