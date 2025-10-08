package bg0;

/* loaded from: classes9.dex */
public class s1 extends uf0.c {

    /* renamed from: e, reason: collision with root package name */
    public static final s1 f15375e = new s1();

    public int b(int i16, int i17, long j16, long j17) {
        return ((Integer) a("getCnt_1_" + i16 + "_" + i17, new j1(this, i16, i17, j16, j17))).intValue();
    }

    public int c(String str, int i16, int i17, long j16, long j17) {
        return ((Integer) a("getCnt_2_" + str + "_" + i16 + "_" + i17, new k1(this, str, i16, i17, j16, j17))).intValue();
    }

    public int d(int i16, int i17, long j16, long j17, int i18, int i19) {
        return ((Integer) a("getDayOfWeeAndHourOfDayCnt_" + i16 + "_" + i17 + "_" + i19 + "_" + i18, new n1(this, i16, i17, j16, j17, i18, i19))).intValue();
    }

    public int e(String str, int i16, int i17, long j16, long j17, int i18, int i19) {
        return ((Integer) a("getDayOfWeeAndHourOfDayCnt_" + str + "_" + i16 + "_" + i17 + "_" + i19 + "_" + i18, new q1(this, str, i16, i17, j16, j17, i18, i19))).intValue();
    }

    public int f(int i16, int i17, long j16, long j17, int i18) {
        return ((Integer) a("getDayOfWeekCnt_" + i16 + "_" + i17 + "_" + i18, new l1(this, i16, i17, j16, j17, i18))).intValue();
    }

    public int g(String str, int i16, int i17, long j16, long j17, int i18) {
        return ((Integer) a("getDayOfWeekCnt_" + str + "_" + i16 + "_" + i17 + "_" + i18, new o1(this, str, i16, i17, j16, j17, i18))).intValue();
    }

    public int h(int i16, int i17, long j16, long j17, int i18) {
        return ((Integer) a("getHourOfDayCnt_" + i16 + "_" + i17 + "_" + i18, new m1(this, i16, i17, j16, j17, i18))).intValue();
    }

    public int i(String str, int i16, int i17, long j16, long j17, int i18) {
        return ((Integer) a("getHourOfDayCnt_" + str + "_" + i16 + "_" + i17 + "_" + i18, new p1(this, str, i16, i17, j16, j17, i18))).intValue();
    }

    public int j(int i16, int i17, long j16, long j17, String str) {
        return ((Integer) a("getSameCityCnt_" + i16 + "_" + i17 + "_" + str, new f1(this, i16, i17, j16, j17, str))).intValue();
    }

    public int k(int i16, int i17, long j16, long j17, int i18, int i19, String str) {
        return ((Integer) a("getSameCityDayOfWeeAndHourOfDayCnt_" + i16 + "_" + i17 + "_" + str + "_" + i19 + "_" + i18, new i1(this, i16, i17, j16, j17, i18, i19, str))).intValue();
    }

    public int l(int i16, int i17, long j16, long j17, int i18, String str) {
        return ((Integer) a("getSameCityDayOfWeekCnt_" + i16 + "_" + i17 + "_" + str + "_" + i18, new g1(this, i16, i17, j16, j17, i18, str))).intValue();
    }

    public int m(int i16, int i17, long j16, long j17, int i18, String str) {
        return ((Integer) a("getSameCityHourOfDayCnt_" + i16 + "_" + i17 + "_" + str + "_" + i18, new h1(this, i16, i17, j16, j17, i18, str))).intValue();
    }

    public int n(int i16, int i17, long j16, long j17) {
        return ((Integer) a("getWeishangCnt_" + i16 + "_" + i17, new r1(this, i16, i17, j16, j17))).intValue();
    }

    public int o(int i16, int i17, long j16, long j17, int i18, int i19) {
        return ((Integer) a("getWeishangDayOfWeeAndHourOfDayCnt_" + i16 + "_" + i17 + "_" + i18 + "_" + i19, new e1(this, i16, i17, j16, j17, i18, i19))).intValue();
    }

    public int p(int i16, int i17, long j16, long j17, int i18) {
        return ((Integer) a("getWeishangDayOfWeekCnt_" + i16 + "_" + i17 + "_" + i18, new c1(this, i16, i17, j16, j17, i18))).intValue();
    }

    public int q(int i16, int i17, long j16, long j17, int i18) {
        return ((Integer) a("getWeishangHourOfDayCnt_" + i16 + "_" + i17, new d1(this, i16, i17, j16, j17, i18))).intValue();
    }
}
