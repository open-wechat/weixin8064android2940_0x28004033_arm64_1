package i13;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public abstract class h {

    /* renamed from: a */
    public static String f266208a;

    /* renamed from: b */
    public static String f266209b;

    /* renamed from: c */
    public static String f266210c;

    /* renamed from: d */
    public static int f266211d;

    /* renamed from: e */
    public static int f266212e;

    /* renamed from: f */
    public static String f266213f;

    /* renamed from: g */
    public static int f266214g;

    /* renamed from: h */
    public static int f266215h;

    /* renamed from: i */
    public static String f266216i;

    /* renamed from: j */
    public static String f266217j;

    /* renamed from: k */
    public static int f266218k;

    public static void a(int i16, String str) {
        if (x8.K0(f266208a) || x8.K0(f266210c)) {
            return;
        }
        if (f266214g <= 0 || x8.K0(f266216i)) {
            g0.INSTANCE.c(16598, Integer.valueOf(i16), f266213f, str, f266209b, f266210c, 0, f266208a, Integer.valueOf(f266211d), Integer.valueOf(f266212e), Integer.valueOf(f266214g), Integer.valueOf(f266215h), "", 0, f266217j, Integer.valueOf(f266218k));
        } else {
            g0.INSTANCE.c(16598, Integer.valueOf(i16), f266213f, str, f266209b, f266210c, 0, f266208a, Integer.valueOf(f266211d), Integer.valueOf(f266212e), Integer.valueOf(f266214g), Integer.valueOf(f266215h), f266216i, 0, f266217j, Integer.valueOf(f266218k));
            f266216i = "";
        }
        m2.j("MicroMsg.LuckyMoneyEnvelopeExposureReport", "reportData\uff1aopenId %s, coverId: %s  bizName:%s url:%s actionType :%s clickJumpType\uff1a%s , coverSourceJumpType:%s ", f266208a, f266210c, f266213f, str, Integer.valueOf(i16), Integer.valueOf(f266214g), Integer.valueOf(f266218k));
    }

    public static void b() {
        m2.j("MicroMsg.LuckyMoneyEnvelopeExposureReport", "resetData\uff1aopenId %s, coverId: %s bizName\uff1a%s clickJumpType\uff1a%s", f266208a, f266210c, f266213f, Integer.valueOf(f266214g));
        f266208a = null;
        f266209b = null;
        f266210c = null;
        f266213f = null;
        f266212e = 0;
        f266211d = 0;
        f266214g = 0;
        f266218k = 0;
        f266215h = 0;
        f266216i = null;
        f266217j = null;
    }
}
