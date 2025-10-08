package hy2;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public abstract class q {

    /* renamed from: a */
    public static long f265667a;

    public static void a(String str, String str2, String str3, int i16, int i17) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15974, str, str2, str3, Integer.valueOf(i16), Integer.valueOf(i17), Boolean.FALSE);
        m2.j("Tinker.HotPatchReportHelper", "CodeVersion:%s PatchVersion:%s TinkerId:%s Scene:%d Result:%d", str, str2, str3, Integer.valueOf(i16), Integer.valueOf(i17));
    }

    public static void b(int i16) {
        m2.j("Tinker.HotPatchReportHelper", "hp_report download failed", null);
        if (i16 == 0) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(338L, 41L, 1L, false);
        } else if (i16 == 1) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(338L, 42L, 1L, false);
        } else {
            if (i16 != 2) {
                return;
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(614L, 3L, 1L, false);
        }
    }

    public static void c(int i16) {
        long j16 = f265667a;
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j16;
        m2.j("Tinker.HotPatchReportHelper", "hp_report report download cost = %d", Long.valueOf(jElapsedRealtime));
        if (i16 == 1) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(338L, 40L, 1L, false);
        }
        if (jElapsedRealtime < 0) {
            m2.e("Tinker.HotPatchReportHelper", "hp_report report download cost failed, invalid cost", null);
            return;
        }
        if (jElapsedRealtime <= 5000) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.x(338, 1, 43, false);
            return;
        }
        if (jElapsedRealtime <= 60000) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.x(338, 1, 44, false);
        } else if (jElapsedRealtime <= 180000) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.x(338, 1, 45, false);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.x(338, 1, 46, false);
        }
    }

    public static void d(int i16) {
        m2.j("Tinker.HotPatchReportHelper", "hp_report new hotpatch requested", null);
        if (i16 == 0) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(338L, 0L, 1L, false);
        } else if (i16 == 1) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(338L, 20L, 1L, false);
        } else if (i16 == 2) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(614L, 0L, 1L, false);
        }
        boolean z16 = x8.f182599a;
        f265667a = SystemClock.elapsedRealtime();
    }

    public static String e(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr == null) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder();
        int length = stackTraceElementArr.length;
        for (int i16 = 0; i16 < length; i16++) {
            if (i16 != 0) {
                sb6.append(" ");
            }
            sb6.append(stackTraceElementArr[i16].toString());
        }
        return sb6.toString();
    }
}
