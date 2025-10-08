package i13;

import android.os.SystemClock;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public abstract class i {

    /* renamed from: a */
    public static String f266219a;

    /* renamed from: b */
    public static long f266220b;

    /* renamed from: c */
    public static String f266221c;

    /* renamed from: d */
    public static boolean f266222d;

    public static void a(int i16) {
        if (x8.K0(f266219a)) {
            return;
        }
        if (f266222d || !(i16 == 9 || i16 == 10 || i16 == 11)) {
            if (i16 == 9 || i16 == 10 || i16 == 11) {
                f266222d = false;
            }
            g0.INSTANCE.c(18889, Integer.valueOf(i16), f266219a, Long.valueOf((SystemClock.elapsedRealtime() / 1000) - f266220b), f266221c);
        }
    }
}
