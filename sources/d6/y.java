package d6;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import t5.a0;

/* loaded from: classes11.dex */
public class y {

    /* renamed from: e, reason: collision with root package name */
    public static final String f208284e = a0.e("WorkTimer");

    /* renamed from: a, reason: collision with root package name */
    public final ScheduledExecutorService f208285a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f208286b;

    /* renamed from: c, reason: collision with root package name */
    public final Map f208287c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f208288d;

    public y() {
        v vVar = new v(this);
        this.f208286b = new HashMap();
        this.f208287c = new HashMap();
        this.f208288d = new Object();
        this.f208285a = Executors.newSingleThreadScheduledExecutor(vVar);
    }

    public void a(String str, long j16, w wVar) {
        synchronized (this.f208288d) {
            a0.c().a(f208284e, String.format("Starting timer for %s", str), new Throwable[0]);
            b(str);
            x xVar = new x(this, str);
            ((HashMap) this.f208286b).put(str, xVar);
            ((HashMap) this.f208287c).put(str, wVar);
            this.f208285a.schedule(xVar, j16, TimeUnit.MILLISECONDS);
        }
    }

    public void b(String str) {
        synchronized (this.f208288d) {
            if (((x) ((HashMap) this.f208286b).remove(str)) != null) {
                a0.c().a(f208284e, String.format("Stopping timer for %s", str), new Throwable[0]);
                ((HashMap) this.f208287c).remove(str);
            }
        }
    }
}
