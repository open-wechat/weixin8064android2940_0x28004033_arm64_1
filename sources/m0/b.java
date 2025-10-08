package m0;

import android.os.Looper;
import java.util.concurrent.Executor;

/* loaded from: classes8.dex */
public class b extends e {

    /* renamed from: b, reason: collision with root package name */
    public static volatile b f301582b;

    /* renamed from: c, reason: collision with root package name */
    public static final Executor f301583c = new a();

    /* renamed from: a, reason: collision with root package name */
    public final e f301584a = new d();

    public static b a() {
        if (f301582b != null) {
            return f301582b;
        }
        synchronized (b.class) {
            if (f301582b == null) {
                f301582b = new b();
            }
        }
        return f301582b;
    }

    public void b(Runnable runnable) {
        d dVar = (d) this.f301584a;
        if (dVar.f301588c == null) {
            synchronized (dVar.f301586a) {
                if (dVar.f301588c == null) {
                    dVar.f301588c = d.a(Looper.getMainLooper());
                }
            }
        }
        dVar.f301588c.post(runnable);
    }
}
