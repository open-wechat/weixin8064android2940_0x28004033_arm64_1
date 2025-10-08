package c4;

import android.os.Trace;

/* loaded from: classes8.dex */
public abstract class u {
    public static void a(String str, int i16) {
    }

    public static void b(String str, int i16) {
    }

    public static boolean c() {
        return Trace.isEnabled();
    }

    public static void d(String str, long j16) {
        Trace.setCounter(str, j16);
    }
}
