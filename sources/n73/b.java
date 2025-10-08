package n73;

import com.tencent.mm.plugin.report.service.g0;

/* loaded from: classes13.dex */
public abstract class b {

    /* renamed from: a */
    public static int f309243a = 0;

    /* renamed from: b */
    public static int f309244b = 1644429312;

    /* renamed from: c */
    public static int f309245c = 302122240;

    /* renamed from: d */
    public static int f309246d = 50;

    /* renamed from: e */
    public static int f309247e = 20;

    /* renamed from: f */
    public static int f309248f = 100;

    /* renamed from: g */
    public static int f309249g = 3;

    /* renamed from: h */
    public static int f309250h = 1;

    /* renamed from: i */
    public static int f309251i = 1;

    /* renamed from: j */
    public static int f309252j = 1000;

    public static void a(long j16, long j17, long j18, long j19, int i16, int i17, int i18) {
        g0.INSTANCE.c(14108, Long.valueOf(j16), Long.valueOf(j17), Long.valueOf(j18), Long.valueOf(j19), Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18));
    }

    public static void b(long j16, long j17, long j18, long j19, int i16, int i17, String str) {
        g0.INSTANCE.c(14108, Long.valueOf(j16), Long.valueOf(j17), Long.valueOf(j18), Long.valueOf(j19), Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(str.equals("afterLogin") ? 1 : str.equals("afterSleep") ? 2 : str.equals("getMore") ? 3 : 0));
    }
}
