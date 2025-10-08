package qe3;

import com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature$JiffiesSnapshot;
import com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature$ProcessInfo;
import com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature$UidJiffiesSnapshot$IpcJiffies$IpcProcessJiffies;
import com.tencent.matrix.batterycanary.monitor.feature.c;
import com.tencent.mm.ipcinvoker.k0;
import com.tencent.mm.ipcinvoker.type.IPCInteger;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class b implements k0 {
    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        IPCInteger iPCInteger = (IPCInteger) obj;
        c cVar = (c) wg.a.a(c.class);
        if (cVar == null) {
            return null;
        }
        JiffiesMonitorFeature$JiffiesSnapshot jiffiesMonitorFeature$JiffiesSnapshotB = JiffiesMonitorFeature$JiffiesSnapshot.b(JiffiesMonitorFeature$ProcessInfo.a(iPCInteger.f64404d, true), cVar.f436284a.f423264d.f423226p);
        JiffiesMonitorFeature$UidJiffiesSnapshot$IpcJiffies$IpcProcessJiffies jiffiesMonitorFeature$UidJiffiesSnapshot$IpcJiffies$IpcProcessJiffies = new JiffiesMonitorFeature$UidJiffiesSnapshot$IpcJiffies$IpcProcessJiffies();
        jiffiesMonitorFeature$UidJiffiesSnapshot$IpcJiffies$IpcProcessJiffies.f33998d = jiffiesMonitorFeature$JiffiesSnapshotB.f33971d;
        jiffiesMonitorFeature$UidJiffiesSnapshot$IpcJiffies$IpcProcessJiffies.f33999e = jiffiesMonitorFeature$JiffiesSnapshotB.f33973f;
        jiffiesMonitorFeature$UidJiffiesSnapshot$IpcJiffies$IpcProcessJiffies.f34001g = ((Integer) jiffiesMonitorFeature$JiffiesSnapshotB.f33976i.f436542a).intValue();
        jiffiesMonitorFeature$UidJiffiesSnapshot$IpcJiffies$IpcProcessJiffies.f34000f = ((Long) jiffiesMonitorFeature$JiffiesSnapshotB.f33974g.f436542a).longValue();
        jiffiesMonitorFeature$UidJiffiesSnapshot$IpcJiffies$IpcProcessJiffies.f34002h = new ArrayList(jiffiesMonitorFeature$JiffiesSnapshotB.f33975h.f436550a.size());
        for (JiffiesMonitorFeature$JiffiesSnapshot.ThreadJiffiesSnapshot threadJiffiesSnapshot : jiffiesMonitorFeature$JiffiesSnapshotB.f33975h.f436550a) {
            List list = jiffiesMonitorFeature$UidJiffiesSnapshot$IpcJiffies$IpcProcessJiffies.f34002h;
            JiffiesMonitorFeature$UidJiffiesSnapshot$IpcJiffies$IpcProcessJiffies.IpcThreadJiffies ipcThreadJiffies = new JiffiesMonitorFeature$UidJiffiesSnapshot$IpcJiffies$IpcProcessJiffies.IpcThreadJiffies();
            ipcThreadJiffies.f34003d = threadJiffiesSnapshot.f33978b;
            ipcThreadJiffies.f34004e = threadJiffiesSnapshot.f33979c;
            ipcThreadJiffies.f34005f = threadJiffiesSnapshot.f33981e;
            ipcThreadJiffies.f34006g = ((Long) threadJiffiesSnapshot.f436542a).longValue();
            list.add(ipcThreadJiffies);
        }
        return jiffiesMonitorFeature$UidJiffiesSnapshot$IpcJiffies$IpcProcessJiffies;
    }
}
