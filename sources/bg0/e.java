package bg0;

/* loaded from: classes9.dex */
public class e extends uf0.c {

    /* renamed from: e, reason: collision with root package name */
    public static final e f15251e = new e();

    public int b(String str, int i16, int i17, long j16, long j17) {
        return ((Integer) a("getCnt_" + str + "_" + i16 + "_" + i17, new a(this, i16, str, i17, j16, j17))).intValue();
    }

    public int c(String str, int i16, int i17, long j16, long j17, int i18, int i19) {
        return ((Integer) a("getDayOfWeekAndHourOfDayCnt_" + str + "_" + i16 + "_" + i17 + "_" + i18, new d(this, i16, str, i17, j16, j17, i18, i19))).intValue();
    }

    public int d(String str, int i16, int i17, long j16, long j17, int i18) {
        return ((Integer) a("getDayOfWeekCnt_" + str + "_" + i16 + "_" + i17 + "_" + i18, new b(this, i16, str, i17, j16, j17, i18))).intValue();
    }

    public int e(String str, int i16, int i17, long j16, long j17, int i18) {
        return ((Integer) a("getHourOfDayCnt_" + str + "_" + i16 + "_" + i17, new c(this, i16, str, i17, j16, j17, i18))).intValue();
    }
}
