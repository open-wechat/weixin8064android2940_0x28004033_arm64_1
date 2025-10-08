package qe3;

import com.tencent.matrix.batterycanary.monitor.feature.CpuStatFeature$UidCpuStateSnapshot$IpcCpuStat$RemoteStat;
import com.tencent.mm.ipcinvoker.k0;
import java.util.ArrayList;
import yg.f1;
import yg.k1;
import yg.x2;
import yg.y2;

/* loaded from: classes11.dex */
public class a implements k0 {
    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        k1 k1Var = (k1) wg.a.a(k1.class);
        if (k1Var == null || !k1Var.y()) {
            return null;
        }
        f1 f1VarW = k1Var.w();
        CpuStatFeature$UidCpuStateSnapshot$IpcCpuStat$RemoteStat cpuStatFeature$UidCpuStateSnapshot$IpcCpuStat$RemoteStat = new CpuStatFeature$UidCpuStateSnapshot$IpcCpuStat$RemoteStat();
        cpuStatFeature$UidCpuStateSnapshot$IpcCpuStat$RemoteStat.f33970d = new ArrayList(f1VarW.f436376e.size());
        for (y2 y2Var : f1VarW.f436376e) {
            int size = y2Var.f436550a.size();
            long[] jArr = new long[size];
            for (int i16 = 0; i16 < size; i16++) {
                jArr[i16] = ((Long) ((x2) y2Var.f436550a.get(i16)).f436542a).longValue();
            }
            cpuStatFeature$UidCpuStateSnapshot$IpcCpuStat$RemoteStat.f33970d.add(jArr);
        }
        return cpuStatFeature$UidCpuStateSnapshot$IpcCpuStat$RemoteStat;
    }
}
