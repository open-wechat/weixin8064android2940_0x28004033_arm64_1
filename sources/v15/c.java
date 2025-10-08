package v15;

import android.os.Process;
import com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature$JiffiesSnapshot;
import com.tencent.mm.sdk.platformtools.m2;
import dh.t0;
import java.util.ArrayList;
import yg.o2;

/* loaded from: classes11.dex */
public final class c implements t0 {

    /* renamed from: a, reason: collision with root package name */
    public final t0 f377903a;

    public c(t0 t0Var) {
        this.f377903a = t0Var;
    }

    @Override // dh.t0
    public void accept(Object obj) {
        o2 o2Var = (o2) obj;
        if (o2Var != null) {
            JiffiesMonitorFeature$JiffiesSnapshot jiffiesMonitorFeature$JiffiesSnapshot = (JiffiesMonitorFeature$JiffiesSnapshot) o2Var.f436476c;
            if (jiffiesMonitorFeature$JiffiesSnapshot.f33971d != Process.myPid()) {
                int i16 = jiffiesMonitorFeature$JiffiesSnapshot.f33971d;
                ArrayList arrayList = new ArrayList();
                for (JiffiesMonitorFeature$JiffiesSnapshot.ThreadJiffiesEntry threadJiffiesEntry : jiffiesMonitorFeature$JiffiesSnapshot.f33975h.f436550a) {
                    float fK = zg.c.k(((Long) threadJiffiesEntry.f436542a).longValue(), o2Var.f436477d / 10);
                    if (fK >= 1.0f) {
                        arrayList.add(Integer.valueOf(threadJiffiesEntry.f33978b));
                    } else if (fK < 0.1f || arrayList.size() >= 3) {
                        break;
                    } else {
                        arrayList.add(Integer.valueOf(threadJiffiesEntry.f33978b));
                    }
                }
                if (!arrayList.isEmpty()) {
                    b.a(i16, arrayList);
                    return;
                } else {
                    m2.j("MicroMsg.TopThreadDumpTask", "Dump skip, no tid needs", null);
                    b.c("Skip dump: no tid needed", 0);
                    return;
                }
            }
        }
        this.f377903a.accept(o2Var);
        m2.j("MicroMsg.TopThreadDumpTask", "Dump local process finished", null);
    }
}
