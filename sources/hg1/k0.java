package hg1;

import android.os.Looper;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.z2;
import com.tencent.mm.vfs.w6;
import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: classes9.dex */
public class k0 {

    /* renamed from: c, reason: collision with root package name */
    public static long f261382c;

    /* renamed from: d, reason: collision with root package name */
    public static long f261383d;

    /* renamed from: e, reason: collision with root package name */
    public static long f261384e;

    /* renamed from: f, reason: collision with root package name */
    public static long f261385f;

    /* renamed from: a, reason: collision with root package name */
    public final SimpleDateFormat f261386a = new SimpleDateFormat("yyyyMMdd");

    /* renamed from: b, reason: collision with root package name */
    public e4 f261387b;

    public final long a(long j16) {
        String str = this.f261386a.format(new Date(j16));
        String str2 = z2.f184812b + "/MM_" + str + ".xlog";
        if (w6.k(str2)) {
            return w6.l(str2);
        }
        String str3 = vj0.b.h0() + "/MM_" + str + ".xlog";
        if (w6.k(str3)) {
            return w6.l(str3);
        }
        return 0L;
    }

    public final void b(int i16, long j16, long j17, boolean z16) {
        if (j17 == 0) {
            m2.e("MicroMsg.BackupLogManager", "reportKv logSize is 0, skip report", null);
            return;
        }
        long j18 = j17 / (j16 / 1000);
        m2.j("MicroMsg.BackupLogManager", "reportKv, backupMode[%d], time[%d ms], logSize[%d KB], aveLogSize[%d B/s]", Integer.valueOf(i16), Long.valueOf(j16), Long.valueOf(j17), Long.valueOf(j18));
        if (i16 == 11) {
            if (z16) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(400L, 83L, j17 / 1024, false);
                return;
            }
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.idkeyStat(400L, 81L, j17 / 1024, false);
            if (j16 != 0) {
                g0Var.idkeyStat(400L, 82L, j18, false);
            }
            c(i16);
            return;
        }
        if (i16 == 12) {
            if (z16) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(400L, 88L, j17 / 1024, false);
                return;
            }
            com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var2.idkeyStat(400L, 86L, j17 / 1024, false);
            if (j16 != 0) {
                g0Var2.idkeyStat(400L, 87L, j18, false);
            }
            c(i16);
            return;
        }
        if (i16 == 21) {
            if (z16) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(485L, 93L, j17 / 1024, false);
                return;
            }
            com.tencent.mm.plugin.report.service.g0 g0Var3 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var3.idkeyStat(485L, 91L, j17 / 1024, false);
            if (j16 != 0) {
                g0Var3.idkeyStat(485L, 92L, j18, false);
            }
            c(i16);
            return;
        }
        if (i16 != 22) {
            return;
        }
        if (z16) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(485L, 98L, j17 / 1024, false);
            return;
        }
        com.tencent.mm.plugin.report.service.g0 g0Var4 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var4.idkeyStat(485L, 96L, j17 / 1024, false);
        if (j16 != 0) {
            g0Var4.idkeyStat(485L, 97L, j18, false);
        }
        c(i16);
    }

    public final void c(int i16) {
        boolean z16 = x8.f182599a;
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        Long lValueOf2 = Long.valueOf(a(System.currentTimeMillis()));
        if (lValueOf.longValue() == 0 || lValueOf2.longValue() == 0) {
            m2.e("MicroMsg.BackupLogManager", "startLogAfterTimeHandler is zero, startAfterLogTime[%d], startAfterLogSize[%d], skip", lValueOf, lValueOf2);
            return;
        }
        e4 e4Var = new e4(Looper.getMainLooper(), (d4) new j0(this, lValueOf, i16, lValueOf2), false);
        this.f261387b = e4Var;
        e4Var.c(300000L, 300000L);
    }
}
