package a90;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import rg0.j1;

/* loaded from: classes4.dex */
public class p implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        cd3.o0 o0Var = new cd3.o0();
        try {
            if (!j1.i().f345523k) {
                m2.e("TrustRequestManager", "MMKernel was not ready, skip requesting.", null);
                return;
            }
            xc3.r rVar = xc3.r.INSTANCE;
            if (rVar.kd()) {
                byte[] bArrVg = rVar.Vg(2);
                if (bArrVg == null || bArrVg.length == 0) {
                    return;
                }
                o0Var.a();
                if (j1.d().h(j1.a() ? new yc3.a(false, bArrVg) : new yc3.a(true, bArrVg), x8.Q(600000, 0))) {
                    return;
                }
                m2.e("TrustRequestManager", "[debug] doScene faild", null);
                o0Var.b();
                return;
            }
            byte[] bArrVg2 = rVar.Vg(1);
            if (bArrVg2 == null || bArrVg2.length == 0) {
                return;
            }
            o0Var.a();
            if (j1.d().h(j1.a() ? new yc3.b(false, bArrVg2) : new yc3.b(true, bArrVg2), 0)) {
                return;
            }
            m2.e("TrustRequestManager", "[debug] doScene faild", null);
            o0Var.b();
        } catch (Throwable th6) {
            m2.n("TrustRequestManager", th6, "MMKernel was not ready, skip requesting.", new Object[0]);
        }
    }
}
