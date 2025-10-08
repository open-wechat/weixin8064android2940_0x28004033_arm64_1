package ag1;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.storage.y2;
import com.tencent.wcdb.core.Database;
import java.util.Iterator;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import nt0.n8;
import rd5.t0;

/* loaded from: classes7.dex */
public class u implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ x f3102d;

    public u(x xVar, boolean z16) {
        this.f3102d = xVar;
    }

    @Override // java.lang.Runnable
    public void run() throws InterruptedException {
        x xVar = this.f3102d;
        xVar.getClass();
        while (dg1.c.f211099a) {
            try {
                m2.j("MicroMsg.BackupRecoverMerger", "waitWildCleaning...", null);
                Thread.sleep(500L);
                ql3.f.INSTANCE.c(21019, 0, 0, -6666);
            } catch (Throwable th6) {
                m2.e("MicroMsg.BackupRecoverMerger", "waitWildCleaning failed : " + th6.getMessage(), null);
            }
        }
        xVar.f3126u.clear();
        xVar.f3127v.clear();
        xVar.f3128w.clear();
        xVar.f3129x.clear();
        xVar.f3119n = 1;
        int i16 = xVar.f3116k;
        if (i16 == 1) {
            n8.b().q().x(y2.USERINFO_BACKUP_PC_MERGERING_BOOLEAN, Boolean.TRUE);
        } else if (i16 == 2) {
            n8.b().q().x(y2.USERINFO_BACKUP_MOVE_MERGERING_BOOLEAN, Boolean.TRUE);
        }
        r4 r4Var = xVar.f3120o;
        r4Var.x("MMKV_BACKUP_TRY_TIME", r4Var.getInt("MMKV_BACKUP_TRY_TIME", 0) + 1);
        xVar.f3120o.C("MMKV_BACKUP_NEED_REPORT", true);
        m2.j("MicroMsg.BackupRecoverMerger", "startMergeImpl start, mergeState[%d], totalMsgList[%d], msgListDataIdHashMap[%d]", Integer.valueOf(xVar.f3119n), Long.valueOf(xVar.f3112g), Integer.valueOf(xVar.f3109d.size()));
        if (xVar.f3125t == null) {
            xVar.f3125t = Executors.newFixedThreadPool(x.C);
        }
        String str = (String) ig1.f.f().e().b().l(2, null);
        ((t0) t0.f344539d).q(yg1.i.f436607d, "RoamBackup.MediaPullObserver");
        Iterator it = xVar.f3109d.keySet().iterator();
        while (it.hasNext()) {
            xVar.f3125t.execute(new v(xVar, (String) it.next(), str));
        }
        xVar.f3125t.shutdown();
        try {
            m2.j("MicroMsg.BackupRecoverMerger", "awaitTermination awaitRet = " + xVar.f3125t.awaitTermination(Database.DictDefaultMatchValue, TimeUnit.MICROSECONDS), null);
        } catch (InterruptedException e16) {
            m2.e("MicroMsg.BackupRecoverMerger", "awaitTermination error = " + e16.getMessage(), null);
        }
        synchronized (xVar.f3114i) {
            if (!xVar.f3106a) {
                xVar.h();
                m2.j("MicroMsg.BackupRecoverMerger", "Merge completed, build message FTS search index", null);
                ((o10.u) ((q10.q) n0.c(q10.q.class))).fa(2);
            }
        }
    }
}
