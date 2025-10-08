package xg;

import com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature$JiffiesSnapshot;
import dh.t0;
import yg.o2;

/* loaded from: classes11.dex */
public class c implements t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ JiffiesMonitorFeature$JiffiesSnapshot.ThreadJiffiesEntry f423252a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f423253b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f423254c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f423255d;

    public c(d dVar, JiffiesMonitorFeature$JiffiesSnapshot.ThreadJiffiesEntry threadJiffiesEntry, long j16, b bVar) {
        this.f423255d = dVar;
        this.f423252a = threadJiffiesEntry;
        this.f423253b = j16;
        this.f423254c = bVar;
    }

    @Override // dh.t0
    public void accept(Object obj) {
        com.tencent.matrix.batterycanary.monitor.feature.c cVar = (com.tencent.matrix.batterycanary.monitor.feature.c) obj;
        JiffiesMonitorFeature$JiffiesSnapshot.ThreadJiffiesEntry threadJiffiesEntry = this.f423252a;
        long jLongValue = ((Long) threadJiffiesEntry.f436542a).longValue();
        long j16 = this.f423253b;
        long j17 = jLongValue / j16;
        boolean zH = this.f423254c.h();
        d dVar = this.f423255d;
        if (zH) {
            if (j16 <= 10 || j17 <= dVar.f423259b.f423263b.f423317d.f423264d.f423220j) {
                return;
            }
            StringBuilder sb6 = new StringBuilder("threadWatchDog fg set, name = ");
            o2 o2Var = dVar.f423258a;
            sb6.append(((JiffiesMonitorFeature$JiffiesSnapshot) o2Var.f436476c).f33973f);
            sb6.append(", pid = ");
            sb6.append(((JiffiesMonitorFeature$JiffiesSnapshot) o2Var.f436476c).f33971d);
            sb6.append(", tid = ");
            sb6.append(threadJiffiesEntry.f33978b);
            vi.j.c("Matrix.battery.BatteryPrinter", sb6.toString(), new Object[0]);
            cVar.m(true, ((JiffiesMonitorFeature$JiffiesSnapshot) o2Var.f436476c).f33971d, threadJiffiesEntry.f33978b);
            return;
        }
        if (j16 <= 10 || j17 <= dVar.f423259b.f423263b.f423317d.f423264d.f423221k) {
            return;
        }
        StringBuilder sb7 = new StringBuilder("threadWatchDog bg set, name = ");
        o2 o2Var2 = dVar.f423258a;
        sb7.append(((JiffiesMonitorFeature$JiffiesSnapshot) o2Var2.f436476c).f33973f);
        sb7.append(", pid = ");
        sb7.append(((JiffiesMonitorFeature$JiffiesSnapshot) o2Var2.f436476c).f33971d);
        sb7.append(", tid = ");
        sb7.append(threadJiffiesEntry.f33978b);
        vi.j.c("Matrix.battery.BatteryPrinter", sb7.toString(), new Object[0]);
        cVar.m(false, ((JiffiesMonitorFeature$JiffiesSnapshot) o2Var2.f436476c).f33971d, threadJiffiesEntry.f33978b);
    }
}
