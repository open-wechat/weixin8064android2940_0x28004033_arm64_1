package vf1;

import android.app.UiModeManager;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbManager;
import bv4.n0;
import com.tencent.mm.autogen.events.AutoNewMessageEvent;
import com.tencent.mm.pluginsdk.model.app.k1;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import dl.i0;
import iw1.d0;
import iw1.e0;
import java.util.Iterator;

/* loaded from: classes7.dex */
public class a extends n {
    public a() {
        super(0);
    }

    public static boolean f() {
        String strD = k1.d(a3.f181960a, "com.google.android.projection.gearhead");
        boolean zEquals = "eeb557fc154afc0d8eec621bdc7ea950".equals(strD);
        m2.j("MicroMsg.auto.AutoLogic", "isInstallAutoApp result:%b md5:%s", Boolean.valueOf(zEquals), strD);
        return zEquals;
    }

    public static boolean l() {
        return ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_android_auto, 1) == 1;
    }

    public static boolean n() {
        boolean z16;
        boolean z17 = ((UiModeManager) a3.f181960a.getSystemService("uimode")).getCurrentModeType() == 3;
        if (z17) {
            Iterator<UsbDevice> it = ((UsbManager) a3.f181960a.getSystemService("usb")).getDeviceList().values().iterator();
            while (it.hasNext()) {
                if (it.next().getInterface(0).getInterfaceClass() == 1) {
                    z16 = true;
                    break;
                }
            }
            z16 = false;
        } else {
            z16 = false;
        }
        m2.j("MicroMsg.auto.AutoLogic", "isOpenCarMode carMode:%b isAoapMode:%b", Boolean.valueOf(z17), Boolean.valueOf(z16));
        return z17 && z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:177:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x042d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final s3.q0 b(java.lang.String r19, java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 1148
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vf1.a.b(java.lang.String, java.lang.String):s3.q0");
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        AutoNewMessageEvent autoNewMessageEvent = (AutoNewMessageEvent) iEvent;
        if (autoNewMessageEvent instanceof AutoNewMessageEvent) {
            try {
                i0 i0Var = autoNewMessageEvent.f51338g;
                i0Var.f213112c = b(i0Var.f213110a, i0Var.f213111b);
            } catch (Throwable th6) {
                m2.n("MicroMsg.auto.AutoLogic", th6, "", new Object[0]);
            }
        }
        return false;
    }
}
