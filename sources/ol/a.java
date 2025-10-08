package ol;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public abstract class a {

    /* renamed from: a */
    public static final int[] f320369a = {0, 1, 2};

    /* renamed from: b */
    public static final int[] f320370b = {3, 13, 23};

    /* renamed from: c */
    public static final int[] f320371c = {4, 14, 24};

    /* renamed from: d */
    public static final int[] f320372d = {5, 15, 25};

    /* renamed from: e */
    public static final int[] f320373e = {6, 16, 26};

    /* renamed from: f */
    public static final int[] f320374f = {7, 17, 27};

    /* renamed from: g */
    public static final int[] f320375g = {8, 18, 28};

    /* renamed from: h */
    public static final int[] f320376h = {9, 19, 29};

    /* renamed from: i */
    public static final int[] f320377i = {63, 69, 75};

    /* renamed from: j */
    public static final int[] f320378j = {64, 70, 76};

    /* renamed from: k */
    public static final int[] f320379k = {65, 71, 77};

    /* renamed from: l */
    public static final int[] f320380l = {66, 72, 78};

    /* renamed from: m */
    public static final int[] f320381m = {0};

    /* renamed from: n */
    public static final int[] f320382n = {3};

    /* renamed from: o */
    public static final int[] f320383o = {9};

    /* renamed from: p */
    public static final int[] f320384p = {10};

    /* renamed from: q */
    public static final int[] f320385q = {11};

    /* renamed from: r */
    public static final int[] f320386r = {12};

    /* renamed from: s */
    public static final int[] f320387s = {13};

    /* renamed from: t */
    public static final int[] f320388t = {14};

    /* renamed from: u */
    public static final ArrayList f320389u = new ArrayList();

    /* renamed from: v */
    public static final ArrayList f320390v = new ArrayList();

    /* renamed from: w */
    public static boolean f320391w = false;

    /* renamed from: x */
    public static long f320392x = 0;

    /* renamed from: y */
    public static long f320393y = 0;

    /* renamed from: z */
    public static long f320394z = 0;
    public static byte A = 0;

    public static boolean a(int i16) {
        byte b16 = A;
        if ((b16 & i16) != 0) {
            return false;
        }
        A = (byte) (b16 | i16);
        m2.j("MicroMsg.BlinkStartup", "checkAndMark bit 0x%x", Integer.valueOf(i16));
        return true;
    }

    public static void b(long j16, long j17) {
        f320389u.add(new long[]{709, j16, j17});
    }

    public static void c(int[] iArr, long j16) {
        m2.j("MicroMsg.BlinkStartup", "%s %s", Integer.valueOf(iArr[0]), Long.valueOf(j16));
        b(iArr[0], j16);
        b(iArr[1], j16);
    }

    public static void d(int[] iArr, long j16) {
        m2.j("MicroMsg.BlinkStartup", "%s %s", Integer.valueOf(iArr[0]), Long.valueOf(j16));
        f320389u.add(new long[]{910, iArr[0], j16});
    }

    public static void e(int i16) {
        if (f320394z == 0) {
            m2.e("MicroMsg.BlinkStartup", "sLastPhaseTimestamp is 0", null);
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - f320394z;
        switch (i16) {
            case 1:
                if (a(1)) {
                    c(f320370b, jCurrentTimeMillis);
                    f320394z = System.currentTimeMillis();
                    break;
                }
                break;
            case 2:
                if (a(2)) {
                    c(f320371c, jCurrentTimeMillis);
                    f320394z = System.currentTimeMillis();
                    break;
                }
                break;
            case 3:
                if (a(4)) {
                    c(f320372d, jCurrentTimeMillis);
                    f320394z = System.currentTimeMillis();
                    break;
                }
                break;
            case 4:
                if (a(8)) {
                    c(f320373e, jCurrentTimeMillis);
                    f320394z = System.currentTimeMillis();
                    break;
                }
                break;
            case 5:
                if (a(16)) {
                    if (jCurrentTimeMillis > 10000) {
                        a(512);
                        f320391w = false;
                    }
                    c(f320374f, jCurrentTimeMillis);
                    f320394z = System.currentTimeMillis();
                    break;
                }
                break;
            case 6:
                if (a(32)) {
                    if (jCurrentTimeMillis > 10000) {
                        a(512);
                        f320391w = false;
                    }
                    c(f320375g, jCurrentTimeMillis);
                    f320394z = System.currentTimeMillis();
                    break;
                }
                break;
        }
    }
}
