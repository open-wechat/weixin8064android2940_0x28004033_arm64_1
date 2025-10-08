package qv1;

import com.tencent.mm.autogen.events.WearHardDeviceEvent;
import com.tencent.mm.plugin.exdevice.model.a2;
import com.tencent.mm.plugin.exdevice.model.k2;
import com.tencent.mm.plugin.exdevice.model.l3;
import com.tencent.mm.plugin.exdevice.model.p2;
import com.tencent.mm.plugin.exdevice.model.p3;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.j20;
import rg0.j1;

/* loaded from: classes10.dex */
public class j0 extends com.tencent.mm.sdk.event.n {
    public j0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        WearHardDeviceEvent wearHardDeviceEvent = (WearHardDeviceEvent) iEvent;
        if (wearHardDeviceEvent instanceof WearHardDeviceEvent) {
            j20 j20Var = wearHardDeviceEvent.f52324g;
            int i16 = j20Var.f213227a;
            if (i16 != 1) {
                p3 p3Var = p3.f93500d;
                if (i16 == 7) {
                    j1.n().f345592b.a(541, p3Var);
                    j1.n().f345592b.g(new k2("AndroidWear", j20Var.f213230d, j20Var.f213229c, 1, new byte[0]));
                } else if (i16 == 11) {
                    if (!x8.R0(a3.f181960a, a3.f181961b + ":exdevice")) {
                        yv1.s.a(a3.f181960a);
                    }
                } else if (i16 == 3) {
                    j20Var.f213228b = l3.ya().d1(j20Var.f213229c) != null;
                } else if (i16 == 4) {
                    m2.j("WearHardDeviceListener", "receive send deviceId=%s", j20Var.f213229c);
                    j1.n().f345592b.a(538, p3Var);
                    String str = j20Var.f213230d;
                    String str2 = j20Var.f213229c;
                    long jA = mv1.r.a();
                    boolean z16 = x8.f182599a;
                    j1.n().f345592b.g(new p2(0L, str, str2, jA, System.currentTimeMillis(), j20Var.f213231e, 1));
                }
            } else {
                m2.j("WearHardDeviceListener", "receive register deviceId=%s", j20Var.f213229c);
                a2.INSTANCE.e(a3.f181960a, new i0(this, wearHardDeviceEvent));
            }
        }
        return false;
    }
}
