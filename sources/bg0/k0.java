package bg0;

/* loaded from: classes9.dex */
public final class k0 extends uf0.c {

    /* renamed from: e, reason: collision with root package name */
    public static final k0 f15321e = new k0();

    public final int b(String str, int i16, boolean z16, long j16, long j17) {
        StringBuilder sb6 = new StringBuilder("live_getCnt_1_");
        sb6.append(i16);
        sb6.append('_');
        sb6.append(str == null ? "null" : str);
        sb6.append('_');
        sb6.append(z16);
        Object objA = a(sb6.toString(), new g0(str, i16, z16, j16, j17));
        kotlin.jvm.internal.o.e(objA, "null cannot be cast to non-null type kotlin.Int");
        return ((Integer) objA).intValue();
    }

    public final int c(String str, int i16, boolean z16, long j16, long j17, int i17, int i18) {
        StringBuilder sb6 = new StringBuilder("live_getDayOfWeeAndHourOfDayCnt_");
        sb6.append(i16);
        sb6.append('_');
        sb6.append(str == null ? "null" : str);
        sb6.append('_');
        sb6.append(z16);
        sb6.append('_');
        sb6.append(i18);
        sb6.append('_');
        sb6.append(i17);
        Object objA = a(sb6.toString(), new h0(str, i16, z16, j16, j17, i17, i18));
        kotlin.jvm.internal.o.e(objA, "null cannot be cast to non-null type kotlin.Int");
        return ((Integer) objA).intValue();
    }

    public final int d(String str, int i16, boolean z16, long j16, long j17, int i17) {
        StringBuilder sb6 = new StringBuilder("live_getDayOfWeekCnt_");
        sb6.append(i16);
        sb6.append('_');
        sb6.append(str == null ? "null" : str);
        sb6.append('_');
        sb6.append(z16);
        sb6.append('_');
        sb6.append(i17);
        Object objA = a(sb6.toString(), new i0(str, i16, z16, j16, j17, i17));
        kotlin.jvm.internal.o.e(objA, "null cannot be cast to non-null type kotlin.Int");
        return ((Integer) objA).intValue();
    }

    public final int e(String str, int i16, boolean z16, long j16, long j17, int i17) {
        StringBuilder sb6 = new StringBuilder("live_getHourOfDayCnt_");
        sb6.append(i16);
        sb6.append('_');
        sb6.append(str == null ? "null" : str);
        sb6.append('_');
        sb6.append(z16);
        sb6.append('_');
        sb6.append(i17);
        Object objA = a(sb6.toString(), new j0(str, i16, z16, j16, j17, i17));
        kotlin.jvm.internal.o.e(objA, "null cannot be cast to non-null type kotlin.Int");
        return ((Integer) objA).intValue();
    }
}
