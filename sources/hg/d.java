package hg;

import android.os.SystemClock;

/* loaded from: classes8.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f261297a;

    /* renamed from: b, reason: collision with root package name */
    public static c f261298b = new a();

    public static void a() {
        if (f261297a) {
            i.b("MagicBrush", "library already loaded", new Object[0]);
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        i.b("MagicBrush", "start loadLibraries", new Object[0]);
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        f261298b.loadLibrary("mmv8");
        long jElapsedRealtime3 = SystemClock.elapsedRealtime();
        f261298b.loadLibrary("magicbrush");
        f261297a = true;
        i.b("MagicBrush", "total[%d]ms load mmv8 cost [%d]ms, load magicbrush cost [%d]ms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), Long.valueOf(jElapsedRealtime3 - jElapsedRealtime2), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime3));
    }

    public static void b(String str) {
        f261298b.loadLibrary(str);
    }
}
