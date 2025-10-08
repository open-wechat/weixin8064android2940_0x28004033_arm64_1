package nh;

import android.os.Looper;
import android.os.Process;
import java.util.concurrent.Callable;
import yg.g2;
import yg.h2;
import yg.x2;

/* loaded from: classes11.dex */
public final /* synthetic */ class p$$d implements dh.t0 {
    @Override // dh.t0
    public final void accept(Object obj) {
        h2 h2Var = (h2) obj;
        h2Var.getClass();
        if (Looper.myLooper() == Looper.getMainLooper() || Looper.myLooper() == h2Var.f436284a.f423266f.getLooper()) {
            throw new IllegalStateException("'#configureMonitorConsuming' should work within worker thread except matrix thread!");
        }
        if (h2Var.f436398b > 0) {
            vi.j.c("Matrix.battery.InternalMonitorFeature", "#configureMonitorConsuming, tid = " + h2Var.f436398b, new Object[0]);
            int i16 = h2Var.f436398b;
            g2 g2Var = new g2();
            g2Var.f436364d = i16;
            g2Var.f436368h = dh.m.d(h2Var.f436284a.d(), h2Var.f436284a.f423272o);
            g2Var.f436369i = dh.m.r(h2Var.f436284a.d());
            try {
                Callable callable = h2Var.f436284a.f423264d.f423213c;
                g2Var.f436370j = callable == null ? "" : (String) callable.call();
            } catch (Exception unused) {
                g2Var.f436370j = "";
            }
            dh.t1 t1VarE = dh.u1.e(Process.myPid(), i16);
            if (t1VarE == null) {
                g2Var = null;
            } else {
                g2Var.f436367g = x2.b(Long.valueOf(t1VarE.a()));
                g2Var.f436365e = t1VarE.f211446a;
            }
            if (g2Var != null) {
                yg.f fVar = h2Var.f436399c;
                if (fVar != null) {
                    h2Var.f436284a.f423264d.f423212b.b(new yg.e(g2Var, fVar, g2Var));
                }
                h2Var.f436399c = g2Var;
            }
        }
    }
}
