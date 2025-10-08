package ds1;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.storage.r2;
import com.tencent.mm.vfs.w6;
import com.tencent.wcdb.database.SQLiteDatabase;
import com.tencent.wcdb.repair.RepairKit;
import com.tencent.wcdb.support.CancellationSignal;
import com.tencent.wcdb.support.OperationCanceledException;
import iw1.e0;
import java.util.concurrent.Future;
import rg0.j1;

/* loaded from: classes7.dex */
public final class b implements Runnable {

    /* renamed from: d */
    public static final b f215729d = new b();

    /* renamed from: e */
    public static CancellationSignal f215730e;

    /* renamed from: f */
    public static Future f215731f;

    /* renamed from: g */
    public static boolean f215732g;

    /* renamed from: h */
    public static volatile boolean f215733h;

    public static final void b(boolean z16) {
        if (!f215733h) {
            m2.j("MicroMsg.DBLeafBackup", "Will update backup soon.", null);
            r2 r2VarD = j1.u().d();
            r2VarD.A(94, 0L);
            r2VarD.i(false);
            f215733h = true;
            g.a(75, 0L, 2, null);
        }
        if (z16) {
            m2.j("MicroMsg.DBLeafBackup", "Drop DB leaf backup.", null);
            w6.h(j1.u().f345459f.r().getPath() + ".li");
            g.a(76, 0L, 2, null);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        CancellationSignal cancellationSignal;
        long jS;
        synchronized (this) {
            cancellationSignal = f215730e;
        }
        if (cancellationSignal == null) {
            return;
        }
        if (kotlin.jvm.internal.o.b("0", ((oy1.e) ((e0) n0.c(e0.class))).Ia("clicfg_db_backup_leaf_android", "0"))) {
            m2.j("MicroMsg.DBLeafBackup", "Leaf backup disabled.", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            jS = jCurrentTimeMillis - j1.u().d().s(94, 0L);
        } catch (OperationCanceledException unused) {
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            m2.j("MicroMsg.DBLeafBackup", "Leaf backup cancelled, time: " + jCurrentTimeMillis2 + " ms", null);
            String[] strArr = g.f215738a;
            ql3.f.INSTANCE.k(181, 181, 67, 70, (int) 1, (int) (jCurrentTimeMillis2 / ((long) 1000)), true);
        } catch (Exception e16) {
            m2.n("MicroMsg.DBLeafBackup", e16, "Leaf backup failed.", new Object[0]);
            g.a(68, 0L, 2, null);
            ql3.f.INSTANCE.c(21388, "@DBLeafBackupFailed", 0, 0, e16.getMessage(), z.f182620e);
            r2 r2VarD = j1.u().d();
            r2VarD.A(94, jCurrentTimeMillis);
            r2VarD.i(false);
        }
        if (jS < 86400000) {
            m2.j("MicroMsg.DBLeafBackup", "Backup interval not reached, skip: [" + jS + " / 86400000]", null);
            return;
        }
        g.a(65, 0L, 2, null);
        m2.j("MicroMsg.DBLeafBackup", "Start leaf backup, interval: [" + jS + " / 86400000]", null);
        SQLiteDatabase sQLiteDatabaseR = j1.u().f345459f.r();
        RepairKit.LeafInfo.scan(sQLiteDatabaseR, g.f215738a, cancellationSignal).save(sQLiteDatabaseR.getPath() + ".li.tmp");
        w6.x(sQLiteDatabaseR.getPath() + ".li.tmp", sQLiteDatabaseR.getPath() + ".li");
        r2 r2VarD2 = j1.u().d();
        r2VarD2.A(94, jCurrentTimeMillis);
        r2VarD2.i(false);
        f215733h = false;
        long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
        m2.j("MicroMsg.DBLeafBackup", "Leaf backup done, time: " + jCurrentTimeMillis3 + " ms", null);
        ql3.f.INSTANCE.k(181, 181, 66, 69, (int) 1, (int) (jCurrentTimeMillis3 / ((long) 1000)), true);
        synchronized (this) {
            f215730e = null;
            f215731f = null;
        }
    }
}
