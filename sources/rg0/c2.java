package rg0;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public abstract class c2 {

    /* renamed from: a, reason: collision with root package name */
    public static long f345476a;

    /* renamed from: b, reason: collision with root package name */
    public static volatile b2 f345477b;

    public static void a(String str, String str2, Object... objArr) {
        if (f345477b != null) {
            ((l1) f345477b).getClass();
            m2.j(str, str2, objArr);
        }
    }

    public static long b(String str) {
        long jElapsedRealtime = SystemClock.elapsedRealtime() - f345476a;
        m2.j("Blink-LOG", "since startup %s : %s", str, Long.valueOf(jElapsedRealtime));
        String.format("since startup %s : %s", str, Long.valueOf(jElapsedRealtime));
        return jElapsedRealtime;
    }
}
