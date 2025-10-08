package bm5;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* loaded from: classes14.dex */
public class g extends j0 {

    /* renamed from: h, reason: collision with root package name */
    public static final long f17045h;

    /* renamed from: i, reason: collision with root package name */
    public static final long f17046i;

    /* renamed from: j, reason: collision with root package name */
    public static g f17047j;

    /* renamed from: k, reason: collision with root package name */
    public static final c f17048k = new c(null);

    /* renamed from: e, reason: collision with root package name */
    public boolean f17049e;

    /* renamed from: f, reason: collision with root package name */
    public g f17050f;

    /* renamed from: g, reason: collision with root package name */
    public long f17051g;

    static {
        long millis = TimeUnit.SECONDS.toMillis(60L);
        f17045h = millis;
        f17046i = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    public final void i() {
        g gVar;
        long j16 = this.f17064c;
        boolean z16 = this.f17062a;
        if (j16 != 0 || z16) {
            synchronized (g.class) {
                if (!(!this.f17049e)) {
                    throw new IllegalStateException("Unbalanced enter/exit".toString());
                }
                this.f17049e = true;
                if (f17047j == null) {
                    f17047j = new g();
                    new d().start();
                }
                long jNanoTime = System.nanoTime();
                if (j16 != 0 && z16) {
                    this.f17051g = Math.min(j16, c() - jNanoTime) + jNanoTime;
                } else if (j16 != 0) {
                    this.f17051g = j16 + jNanoTime;
                } else {
                    if (!z16) {
                        throw new AssertionError();
                    }
                    this.f17051g = c();
                }
                long j17 = this.f17051g - jNanoTime;
                g gVar2 = f17047j;
                kotlin.jvm.internal.o.d(gVar2);
                while (true) {
                    gVar = gVar2.f17050f;
                    if (gVar == null || j17 < gVar.f17051g - jNanoTime) {
                        break;
                    }
                    kotlin.jvm.internal.o.d(gVar);
                    gVar2 = gVar;
                }
                this.f17050f = gVar;
                gVar2.f17050f = this;
                if (gVar2 == f17047j) {
                    g.class.notify();
                }
            }
        }
    }

    public final boolean j() {
        synchronized (g.class) {
            if (!this.f17049e) {
                return false;
            }
            this.f17049e = false;
            g gVar = f17047j;
            while (gVar != null) {
                g gVar2 = gVar.f17050f;
                if (gVar2 == this) {
                    gVar.f17050f = this.f17050f;
                    this.f17050f = null;
                    return false;
                }
                gVar = gVar2;
            }
            return true;
        }
    }

    public IOException k(IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    public void l() {
    }
}
