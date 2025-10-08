package fl0;

import com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature$JiffiesSnapshot;
import java.util.List;

/* loaded from: classes11.dex */
public final class t4 implements nh.l0 {
    @Override // nh.l0
    public void a(yg.y2 threadJiffiesList) {
        xg.b bVar;
        kotlin.jvm.internal.o.g(threadJiffiesList, "threadJiffiesList");
        wg.u uVarE = nh.d.e();
        if (uVarE != null) {
            xg.w wVar = uVarE.f391888h.f423264d.f423212b;
            yh.k kVar = wVar instanceof yh.k ? (yh.k) wVar : null;
            if (kVar != null) {
                yg.c1 c1VarM = kVar.f423318e.m();
                kotlin.jvm.internal.o.f(c1VarM, "fork(...)");
                if (c1VarM.E()) {
                    c1VarM.l();
                }
                List list = threadJiffiesList.f436550a;
                kotlin.jvm.internal.o.f(list, "getList(...)");
                boolean z16 = true;
                if (!list.isEmpty()) {
                    synchronized (c1VarM) {
                        if (c1VarM.E() || c1VarM.f436320l == null) {
                            z16 = false;
                        }
                    }
                    if (!z16 || (bVar = c1VarM.f436320l) == null || bVar.g()) {
                        return;
                    }
                    c1VarM.u(JiffiesMonitorFeature$JiffiesSnapshot.class, new u4(c1VarM, list, bVar));
                }
            }
        }
    }
}
