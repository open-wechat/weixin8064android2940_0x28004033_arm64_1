package xg;

import com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature$JiffiesSnapshot;
import dh.t0;
import yg.o2;

/* loaded from: classes11.dex */
public class d implements t0 {

    /* renamed from: a */
    public final /* synthetic */ o2 f423258a;

    /* renamed from: b */
    public final /* synthetic */ e f423259b;

    public d(e eVar, o2 o2Var) {
        this.f423259b = eVar;
        this.f423258a = o2Var;
    }

    @Override // dh.t0
    public void accept(Object obj) {
        b bVar = (b) obj;
        long jE = bVar.e();
        for (JiffiesMonitorFeature$JiffiesSnapshot.ThreadJiffiesEntry threadJiffiesEntry : ((JiffiesMonitorFeature$JiffiesSnapshot) this.f423258a.f436476c).f33975h.f436550a) {
            if (threadJiffiesEntry.f33981e.toUpperCase().contains("R")) {
                this.f423259b.f423262a.x(com.tencent.matrix.batterycanary.monitor.feature.c.class, new c(this, threadJiffiesEntry, jE, bVar));
            }
        }
    }
}
