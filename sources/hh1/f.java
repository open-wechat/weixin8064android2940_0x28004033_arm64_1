package hh1;

import com.tencent.mm.plugin.backup.roambackup.t1;
import com.tencent.mm.plugin.backup.roambackup.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.wcdb.support.CancellationSignal;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import vl1.x;

/* loaded from: classes7.dex */
public final class f {
    public f(kotlin.jvm.internal.i iVar) {
    }

    public final r4 a() {
        return (r4) ((oh5.n) g.f261618e).getValue();
    }

    public final void b(boolean z16) {
        AtomicLong atomicLong;
        while (true) {
            atomicLong = g.f261619f;
            if (atomicLong.get() != -1) {
                break;
            } else {
                atomicLong.compareAndSet(-1L, a().p("last_calc_time", 0L));
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!z16 && jCurrentTimeMillis - atomicLong.get() < TimeUnit.HOURS.toMillis(3L)) {
            m2.j("MicroMsg.RoamBackup.BackupConversationsCalc", "Skip frequent scan", null);
            return;
        }
        synchronized (atomicLong) {
            if (!z16) {
                if (jCurrentTimeMillis - atomicLong.get() < TimeUnit.HOURS.toMillis(3L)) {
                    m2.j("MicroMsg.RoamBackup.BackupConversationsCalc", "Skip frequent scan in synchronized range.", null);
                    return;
                }
            }
            u1 u1Var = u1.f87319a;
            x.f384279a.r(new t1(), new CancellationSignal());
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            m2.j("MicroMsg.RoamBackup.BackupConversationsCalc", "scan complete, elapsed=" + (jCurrentTimeMillis2 - jCurrentTimeMillis), null);
            g.f261617d.a().y("last_calc_time", jCurrentTimeMillis2);
            atomicLong.set(jCurrentTimeMillis2);
        }
    }
}
