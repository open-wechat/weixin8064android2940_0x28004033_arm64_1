package i14;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import nt0.w1;
import rg0.j1;

/* loaded from: classes10.dex */
public class m implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        String strC = w1.c();
        if (x8.K0(g0.f266252a) || g0.f266252a.equals(strC)) {
            return;
        }
        j1.i();
        boolean zBooleanValue = ((Boolean) j1.u().d().m(y2.USERINFO_FINGER_PRINT_IS_OPEN_BOOLEAN_SYNC, Boolean.FALSE)).booleanValue();
        String strD = g0.d(1);
        String strE = g0.e(1);
        boolean zI = dd5.a.i(strD);
        boolean zI2 = dd5.a.i(strE);
        if (zBooleanValue && !zI && zI2) {
            boolean zI3 = dd5.a.i(g0.a());
            m2.j("MicroMsg.FingerpirntReporter", "report key valid before pay: %s", Boolean.valueOf(zI3));
            if (zI3) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1104, 50);
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1104, 49);
            }
        }
    }
}
