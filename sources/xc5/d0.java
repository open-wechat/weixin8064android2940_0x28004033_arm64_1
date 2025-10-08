package xc5;

import android.os.Handler;
import android.os.Looper;

/* loaded from: classes11.dex */
public class d0 {

    /* renamed from: c, reason: collision with root package name */
    public static d0 f422490c;

    /* renamed from: a, reason: collision with root package name */
    public final yc5.a f422491a;

    /* renamed from: b, reason: collision with root package name */
    public final Handler f422492b;

    public d0() {
        yc5.a aVar = yc5.c.f434790a;
        this.f422491a = aVar == null ? new yc5.b() : aVar;
        this.f422492b = new Handler(Looper.getMainLooper());
    }

    public static d0 a() {
        if (f422490c == null) {
            synchronized (d0.class) {
                if (f422490c == null) {
                    f422490c = new d0();
                }
            }
        }
        return f422490c;
    }
}
