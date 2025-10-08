package ni;

import java.util.Arrays;
import java.util.HashSet;

/* loaded from: classes8.dex */
public class o implements Runnable {

    /* renamed from: n, reason: collision with root package name */
    public static final o f311543n = new o();

    /* renamed from: d, reason: collision with root package name */
    public volatile boolean f311544d = false;

    /* renamed from: e, reason: collision with root package name */
    public final HashSet f311545e = new HashSet();

    /* renamed from: f, reason: collision with root package name */
    public long f311546f = 16666666;

    /* renamed from: g, reason: collision with root package name */
    public int[] f311547g = new int[3];

    /* renamed from: h, reason: collision with root package name */
    public boolean[] f311548h = new boolean[3];

    /* renamed from: i, reason: collision with root package name */
    public long[] f311549i = new long[3];

    /* renamed from: m, reason: collision with root package name */
    public boolean f311550m = false;

    public final synchronized void a(int i16, Runnable runnable, boolean z16) {
        if (this.f311548h[i16]) {
            vi.j.f("Matrix.UIThreadMonitor", "[addFrameCallback] this type %s callback has exist! isAddHeader:%s", Integer.valueOf(i16), Boolean.valueOf(z16));
            return;
        }
        if (!this.f311544d && i16 == 0) {
            vi.j.f("Matrix.UIThreadMonitor", "[addFrameCallback] UIThreadMonitor is not alive!", new Object[0]);
            return;
        }
        try {
            throw null;
        } catch (Exception e16) {
            vi.j.b("Matrix.UIThreadMonitor", e16.toString(), new Object[0]);
        }
    }

    public void b(qi.f fVar) {
        if (!this.f311544d) {
            e();
        }
        synchronized (this.f311545e) {
            this.f311545e.add(fVar);
        }
    }

    public final void c(int i16) {
        this.f311547g[i16] = 1;
        this.f311549i[i16] = System.nanoTime();
    }

    public final void d(int i16) {
        this.f311547g[i16] = 2;
        this.f311549i[i16] = System.nanoTime() - this.f311549i[i16];
        synchronized (this) {
            this.f311548h[i16] = false;
        }
    }

    public synchronized void e() {
        if (!this.f311550m) {
            vi.j.b("Matrix.UIThreadMonitor", "[onStart] is never init.", new Object[0]);
            return;
        }
        if (!this.f311544d) {
            this.f311544d = true;
            synchronized (this) {
                vi.j.c("Matrix.UIThreadMonitor", "[onStart] callbackExist:%s %s", Arrays.toString(this.f311548h), si.f.c());
                this.f311548h = new boolean[3];
                this.f311547g = new int[3];
                this.f311549i = new long[3];
                a(0, this, true);
            }
        }
    }

    public synchronized void f() {
        if (!this.f311550m) {
            vi.j.b("Matrix.UIThreadMonitor", "[onStart] is never init.", new Object[0]);
            return;
        }
        if (this.f311544d) {
            this.f311544d = false;
            vi.j.c("Matrix.UIThreadMonitor", "[onStop] callbackExist:%s %s", Arrays.toString(this.f311548h), si.f.c());
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        System.nanoTime();
        c(0);
        a(1, new m(this), true);
        a(2, new n(this), true);
        throw null;
    }
}
