package com.tencent.matrix.batterycanary.monitor.feature;

import com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature$JiffiesSnapshot;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import yg.d3;
import yg.o2;
import yg.p2;
import yg.x2;
import yg.y2;

/* loaded from: classes11.dex */
public class JiffiesMonitorFeature$UidJiffiesSnapshot extends d3 {

    /* renamed from: d, reason: collision with root package name */
    public x2 f33995d = x2.b(0L);

    /* renamed from: e, reason: collision with root package name */
    public List f33996e = Collections.emptyList();

    /* renamed from: f, reason: collision with root package name */
    public List f33997f = Collections.emptyList();

    /* renamed from: com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature$UidJiffiesSnapshot$1, reason: invalid class name */
    class AnonymousClass1 extends o2 {
        public AnonymousClass1(JiffiesMonitorFeature$UidJiffiesSnapshot jiffiesMonitorFeature$UidJiffiesSnapshot, JiffiesMonitorFeature$UidJiffiesSnapshot jiffiesMonitorFeature$UidJiffiesSnapshot2, JiffiesMonitorFeature$UidJiffiesSnapshot jiffiesMonitorFeature$UidJiffiesSnapshot3) {
            super(jiffiesMonitorFeature$UidJiffiesSnapshot2, jiffiesMonitorFeature$UidJiffiesSnapshot3);
        }

        @Override // yg.o2
        public d3 a() {
            JiffiesMonitorFeature$JiffiesSnapshot jiffiesMonitorFeature$JiffiesSnapshot;
            JiffiesMonitorFeature$UidJiffiesSnapshot jiffiesMonitorFeature$UidJiffiesSnapshot = new JiffiesMonitorFeature$UidJiffiesSnapshot();
            JiffiesMonitorFeature$UidJiffiesSnapshot jiffiesMonitorFeature$UidJiffiesSnapshot2 = (JiffiesMonitorFeature$UidJiffiesSnapshot) this.f436474a;
            x2 x2Var = jiffiesMonitorFeature$UidJiffiesSnapshot2.f33995d;
            JiffiesMonitorFeature$UidJiffiesSnapshot jiffiesMonitorFeature$UidJiffiesSnapshot3 = (JiffiesMonitorFeature$UidJiffiesSnapshot) this.f436475b;
            jiffiesMonitorFeature$UidJiffiesSnapshot.f33995d = p2.a(x2Var, jiffiesMonitorFeature$UidJiffiesSnapshot3.f33995d);
            if (jiffiesMonitorFeature$UidJiffiesSnapshot3.f33996e.size() > 0) {
                jiffiesMonitorFeature$UidJiffiesSnapshot.f33997f = new ArrayList();
                for (JiffiesMonitorFeature$JiffiesSnapshot jiffiesMonitorFeature$JiffiesSnapshot2 : jiffiesMonitorFeature$UidJiffiesSnapshot3.f33996e) {
                    Iterator it = jiffiesMonitorFeature$UidJiffiesSnapshot2.f33996e.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            jiffiesMonitorFeature$JiffiesSnapshot = null;
                            break;
                        }
                        jiffiesMonitorFeature$JiffiesSnapshot = (JiffiesMonitorFeature$JiffiesSnapshot) it.next();
                        if (jiffiesMonitorFeature$JiffiesSnapshot.f33971d == jiffiesMonitorFeature$JiffiesSnapshot2.f33971d) {
                            break;
                        }
                    }
                    if (jiffiesMonitorFeature$JiffiesSnapshot == null) {
                        jiffiesMonitorFeature$JiffiesSnapshot2.f33972e = true;
                        jiffiesMonitorFeature$JiffiesSnapshot = new JiffiesMonitorFeature$JiffiesSnapshot(null);
                        jiffiesMonitorFeature$JiffiesSnapshot.f33971d = jiffiesMonitorFeature$JiffiesSnapshot2.f33971d;
                        jiffiesMonitorFeature$JiffiesSnapshot.f33973f = jiffiesMonitorFeature$JiffiesSnapshot2.f33973f;
                        jiffiesMonitorFeature$JiffiesSnapshot.f33974g = x2.b(0L);
                        jiffiesMonitorFeature$JiffiesSnapshot.f33975h = y2.b();
                        jiffiesMonitorFeature$JiffiesSnapshot.f33976i = x2.b(0);
                    }
                    boolean z16 = jiffiesMonitorFeature$JiffiesSnapshot2.f33972e;
                    jiffiesMonitorFeature$UidJiffiesSnapshot.f33997f.add(new JiffiesMonitorFeature$JiffiesSnapshot.AnonymousClass1(jiffiesMonitorFeature$JiffiesSnapshot2, jiffiesMonitorFeature$JiffiesSnapshot, jiffiesMonitorFeature$JiffiesSnapshot2));
                }
                Collections.sort(jiffiesMonitorFeature$UidJiffiesSnapshot.f33997f, new Comparator<o2>(this) { // from class: com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature.UidJiffiesSnapshot.1.1
                    @Override // java.util.Comparator
                    public int compare(o2 o2Var, o2 o2Var2) {
                        long jLongValue = ((Long) ((JiffiesMonitorFeature$JiffiesSnapshot) o2Var.f436476c).f33974g.f436542a).longValue() - ((Long) ((JiffiesMonitorFeature$JiffiesSnapshot) o2Var2.f436476c).f33974g.f436542a).longValue();
                        if (jLongValue == 0) {
                            return 0;
                        }
                        return jLongValue > 0 ? -1 : 1;
                    }
                });
            }
            return jiffiesMonitorFeature$UidJiffiesSnapshot;
        }
    }

    @Override // yg.d3
    public o2 a(d3 d3Var) {
        return new AnonymousClass1(this, (JiffiesMonitorFeature$UidJiffiesSnapshot) d3Var, this);
    }
}
