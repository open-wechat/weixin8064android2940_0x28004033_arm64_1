package bv3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import nt0.kc;

/* loaded from: classes4.dex */
public abstract class f0 {
    public static String a(int i16) {
        SnsMethodCalculate.markStartTimeMs("fillDigital", "com.tencent.mm.plugin.sns.ad.utils.DateTimeUtil");
        if (i16 > 9 || i16 < 0) {
            String strValueOf = String.valueOf(i16);
            SnsMethodCalculate.markEndTimeMs("fillDigital", "com.tencent.mm.plugin.sns.ad.utils.DateTimeUtil");
            return strValueOf;
        }
        String str = "0" + i16;
        SnsMethodCalculate.markEndTimeMs("fillDigital", "com.tencent.mm.plugin.sns.ad.utils.DateTimeUtil");
        return str;
    }

    public static long b() {
        SnsMethodCalculate.markStartTimeMs("getServerTime", "com.tencent.mm.plugin.sns.ad.utils.DateTimeUtil");
        long jC = kc.c();
        SnsMethodCalculate.markEndTimeMs("getServerTime", "com.tencent.mm.plugin.sns.ad.utils.DateTimeUtil");
        return jC;
    }

    public static boolean c(long j16, long j17) {
        SnsMethodCalculate.markStartTimeMs("isCountDownTimeValid", "com.tencent.mm.plugin.sns.ad.utils.DateTimeUtil");
        long jB = b();
        if (j16 == 0) {
            j16 = jB;
        }
        if (j16 < 0 || j16 > jB || j17 < jB) {
            SnsMethodCalculate.markEndTimeMs("isCountDownTimeValid", "com.tencent.mm.plugin.sns.ad.utils.DateTimeUtil");
            return false;
        }
        boolean z16 = ((int) ((j17 - jB) / 86400000)) < 100;
        SnsMethodCalculate.markEndTimeMs("isCountDownTimeValid", "com.tencent.mm.plugin.sns.ad.utils.DateTimeUtil");
        return z16;
    }

    public static e0 d(long j16, e0 e0Var) {
        SnsMethodCalculate.markStartTimeMs("toDateTime", "com.tencent.mm.plugin.sns.ad.utils.DateTimeUtil");
        if (e0Var == null) {
            e0Var = new e0();
        }
        int i16 = (int) (j16 / 86400000);
        e0Var.f18254a = i16;
        int i17 = (int) ((j16 - (i16 * 86400000)) / 3600000);
        e0Var.f18255b = i17;
        int i18 = (int) (((j16 - (i16 * 86400000)) - (i17 * 3600000)) / 60000);
        e0Var.f18256c = i18;
        e0Var.f18257d = (int) ((((j16 - (i16 * 86400000)) - (i17 * 3600000)) - (i18 * 60000)) / 1000);
        SnsMethodCalculate.markEndTimeMs("toDateTime", "com.tencent.mm.plugin.sns.ad.utils.DateTimeUtil");
        return e0Var;
    }
}
