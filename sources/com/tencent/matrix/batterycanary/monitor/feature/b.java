package com.tencent.matrix.batterycanary.monitor.feature;

import com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature$UidJiffiesSnapshot;
import dh.u0;
import java.util.Iterator;
import vi.j;
import yg.c1;
import yg.c3;
import yg.o2;

/* loaded from: classes11.dex */
public class b implements u0 {

    /* renamed from: a, reason: collision with root package name */
    public JiffiesMonitorFeature$UidJiffiesSnapshot f34008a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f34009b;

    public b(c1 c1Var, c cVar) {
        this.f34009b = cVar;
    }

    @Override // dh.u0
    public Object apply(Object obj) {
        c3 c3Var = (c3) obj;
        JiffiesMonitorFeature$UidJiffiesSnapshot jiffiesMonitorFeature$UidJiffiesSnapshotL = this.f34009b.l();
        JiffiesMonitorFeature$UidJiffiesSnapshot jiffiesMonitorFeature$UidJiffiesSnapshot = this.f34008a;
        if (jiffiesMonitorFeature$UidJiffiesSnapshot == null) {
            this.f34008a = jiffiesMonitorFeature$UidJiffiesSnapshotL;
            return 0;
        }
        JiffiesMonitorFeature$UidJiffiesSnapshot.AnonymousClass1 anonymousClass1 = new JiffiesMonitorFeature$UidJiffiesSnapshot.AnonymousClass1(jiffiesMonitorFeature$UidJiffiesSnapshotL, jiffiesMonitorFeature$UidJiffiesSnapshot, jiffiesMonitorFeature$UidJiffiesSnapshotL);
        long j16 = anonymousClass1.f436477d;
        long jMax = Math.max(1L, j16 / 60000);
        JiffiesMonitorFeature$UidJiffiesSnapshot jiffiesMonitorFeature$UidJiffiesSnapshot2 = (JiffiesMonitorFeature$UidJiffiesSnapshot) anonymousClass1.f436476c;
        long jF = c1.f(((Long) jiffiesMonitorFeature$UidJiffiesSnapshot2.f33995d.f436542a).longValue(), j16);
        StringBuilder sb6 = new StringBuilder("onSampling ");
        sb6.append(c3Var.f436336g);
        sb6.append(" ");
        String str = c3Var.f436330a;
        sb6.append(str);
        sb6.append(" avgUidJiffies, val = ");
        sb6.append(jF);
        sb6.append(", minute = ");
        sb6.append(jMax);
        j.c("Matrix.battery.CompositeMonitors", sb6.toString(), new Object[0]);
        for (Iterator it = jiffiesMonitorFeature$UidJiffiesSnapshot2.f33997f.iterator(); it.hasNext(); it = it) {
            o2 o2Var = (o2) it.next();
            j.c("Matrix.battery.CompositeMonitors", "onSampling " + c3Var.f436336g + " " + str + " avgPidJiffies, val = " + c1.f(((Long) ((JiffiesMonitorFeature$JiffiesSnapshot) o2Var.f436476c).f33974g.f436542a).longValue(), j16) + ", minute = " + jMax + ", name = " + ((JiffiesMonitorFeature$JiffiesSnapshot) o2Var.f436476c).f33973f, new Object[0]);
        }
        this.f34008a = jiffiesMonitorFeature$UidJiffiesSnapshotL;
        return Long.valueOf(jF);
    }
}
