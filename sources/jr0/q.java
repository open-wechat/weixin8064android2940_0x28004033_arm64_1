package jr0;

import com.tencent.maas.model.time.MJTime;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public final class q implements com.tencent.maas.camstudio.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f282832a;

    public q(z7 corePlugin) {
        kotlin.jvm.internal.o.g(corePlugin, "corePlugin");
        this.f282832a = new WeakReference(corePlugin);
    }

    public void a(MJTime mJTime, MJTime mJTime2) {
        z7 z7Var;
        if (mJTime == null || mJTime2 == null || (z7Var = (z7) this.f282832a.get()) == null) {
            return;
        }
        if (z7Var.f283110r1 == 1) {
            mJTime2 = z7Var.f283094d.getNormalMaxRecordingDuration();
        } else if (!mJTime2.isNumeric()) {
            mJTime2 = z7Var.K1;
        }
        di5.p pVar = z7Var.J1;
        if (pVar != null) {
            pVar.invoke(mJTime, mJTime2);
        }
        boolean zIsNumeric = mJTime2.isNumeric();
        if (mJTime.isNumeric() && zIsNumeric) {
            double seconds = (mJTime.toSeconds() / mJTime2.toSeconds()) * 100;
            di5.l lVar = z7Var.I1;
            if (lVar != null) {
                lVar.invoke(Integer.valueOf((int) seconds));
            }
        }
        mJTime.toSeconds();
        mJTime2.toSeconds();
        if (zIsNumeric && z7Var.f283111s == v.f282954s && !z7Var.f283118v1 && !mJTime.smallThan(mJTime2)) {
            z7Var.f283118v1 = true;
            kotlinx.coroutines.x0 x0Var = z7Var.I;
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.l.d(x0Var, kotlinx.coroutines.internal.b0.f293133a, null, new p(mJTime, mJTime2, z7Var, null), 2, null);
        }
    }
}
