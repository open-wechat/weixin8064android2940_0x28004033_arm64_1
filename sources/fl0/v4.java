package fl0;

import com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature$JiffiesSnapshot;
import java.util.List;

/* loaded from: classes11.dex */
public final class v4 {

    /* renamed from: a, reason: collision with root package name */
    public static final v4 f231215a = new v4();

    public static final void a(v4 v4Var, JiffiesMonitorFeature$JiffiesSnapshot jiffiesMonitorFeature$JiffiesSnapshot) {
        v4Var.getClass();
        List list = jiffiesMonitorFeature$JiffiesSnapshot.f33975h.f436550a;
        kotlin.jvm.internal.o.d(list);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ThreadProfiler", "dumpCurrThreadSizing: " + list.size() + ", " + ph5.n0.e0(ph5.t0.a(new r4(list)).entrySet(), ", ", null, null, 0, null, s4.f231180d, 30, null), null);
    }
}
