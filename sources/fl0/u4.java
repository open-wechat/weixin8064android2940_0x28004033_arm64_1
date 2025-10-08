package fl0;

import com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature$JiffiesSnapshot;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes11.dex */
public final class u4 implements dh.t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ yg.c1 f231202a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f231203b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ xg.b f231204c;

    public u4(yg.c1 c1Var, List list, xg.b bVar) {
        this.f231202a = c1Var;
        this.f231203b = list;
        this.f231204c = bVar;
    }

    @Override // dh.t0
    public void accept(Object obj) {
        Object next;
        int iB;
        String strA;
        yg.o2 o2Var = (yg.o2) obj;
        v4 v4Var = v4.f231215a;
        yg.d3 end = o2Var.f436475b;
        kotlin.jvm.internal.o.f(end, "end");
        v4.a(v4Var, (JiffiesMonitorFeature$JiffiesSnapshot) end);
        StringBuilder sb6 = new StringBuilder("dumpThreadSizing, fork=");
        yg.c1 c1Var = this.f231202a;
        sb6.append(c1Var.f436327s);
        sb6.append('-');
        sb6.append(c1Var.z());
        sb6.append(", isRunning=");
        sb6.append(c1Var.E());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ThreadProfiler", sb6.toString(), null);
        int i16 = com.tencent.mm.feature.performance.api.a.f63578o0;
        for (JiffiesMonitorFeature$JiffiesSnapshot.ThreadJiffiesEntry threadJiffiesEntry : this.f231203b) {
            List list = ((JiffiesMonitorFeature$JiffiesSnapshot) o2Var.f436476c).f33975h.f436550a;
            kotlin.jvm.internal.o.f(list, "getList(...)");
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((JiffiesMonitorFeature$JiffiesSnapshot.ThreadJiffiesSnapshot) next).f33978b == threadJiffiesEntry.f33978b) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            JiffiesMonitorFeature$JiffiesSnapshot.ThreadJiffiesSnapshot threadJiffiesSnapshot = (JiffiesMonitorFeature$JiffiesSnapshot.ThreadJiffiesSnapshot) next;
            if (threadJiffiesSnapshot != null) {
                String stat = threadJiffiesSnapshot.f33981e;
                kotlin.jvm.internal.o.f(stat, "stat");
                String upperCase = stat.toUpperCase(Locale.ROOT);
                kotlin.jvm.internal.o.f(upperCase, "toUpperCase(...)");
                if (kotlin.jvm.internal.o.b(upperCase, "R") && (iB = fi5.d.b(((threadJiffiesSnapshot.f436542a.longValue() * 10) * 100.0f) / o2Var.f436477d)) >= 50) {
                    StringBuilder sb7 = new StringBuilder("Thread WatchDog Alert: ");
                    sb7.append(threadJiffiesSnapshot.f33979c);
                    sb7.append(", tid=");
                    sb7.append(threadJiffiesSnapshot.f33978b);
                    sb7.append(", cpuLoad=");
                    sb7.append(iB);
                    sb7.append("%, chargeLoad=");
                    xg.b bVar = this.f231204c;
                    sb7.append(bVar.f423241e);
                    sb7.append('%');
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ThreadProfiler", sb7.toString(), null);
                    wg.u uVarE = nh.d.e();
                    if (uVarE == null || (strA = uVarE.f391888h.f423264d.A.a(threadJiffiesSnapshot.f33978b)) == null) {
                        strA = "";
                    }
                    zn.a.b(10002, "ThreadProfiler", wk5.i0.r(wk5.i0.r(strA, "\n", ";", false), "\t", "", false), null, "WatchDogAlert", threadJiffiesSnapshot.f33979c, String.valueOf(iB), String.valueOf(bVar.f423241e));
                    int i17 = com.tencent.mm.feature.performance.api.a.f63578o0;
                }
            }
        }
    }
}
