package d24;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public final class c {

    /* renamed from: a */
    public static final c f207616a = new c();

    /* renamed from: b */
    public static long f207617b;

    /* renamed from: c */
    public static long f207618c;

    /* renamed from: d */
    public static long f207619d;

    /* renamed from: e */
    public static int f207620e;

    /* renamed from: f */
    public static int f207621f;

    /* renamed from: g */
    public static boolean f207622g;

    /* renamed from: h */
    public static long f207623h;

    /* renamed from: i */
    public static long f207624i;

    /* renamed from: j */
    public static boolean f207625j;

    /* renamed from: k */
    public static boolean f207626k;

    public final void a() {
        long j16 = f207623h;
        boolean z16 = f207625j;
        long j17 = f207618c;
        if (j16 == 0 && z16) {
            if (j17 == 0) {
                long j18 = f207617b;
                boolean z17 = x8.f182599a;
                f207623h = System.currentTimeMillis() - j18;
                g0 g0Var = g0.INSTANCE;
                g0Var.B(988L, 63L, 1L);
                g0Var.B(988L, 62L, f207623h);
                return;
            }
            long j19 = f207624i;
            boolean z18 = x8.f182599a;
            f207623h = System.currentTimeMillis() - j19;
            g0 g0Var2 = g0.INSTANCE;
            g0Var2.B(988L, 61L, 1L);
            g0Var2.B(988L, 60L, f207623h);
        }
    }
}
