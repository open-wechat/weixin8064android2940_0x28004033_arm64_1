package bm5;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* loaded from: classes14.dex */
public class j0 {

    /* renamed from: d, reason: collision with root package name */
    public static final j0 f17061d = new i0();

    /* renamed from: a, reason: collision with root package name */
    public boolean f17062a;

    /* renamed from: b, reason: collision with root package name */
    public long f17063b;

    /* renamed from: c, reason: collision with root package name */
    public long f17064c;

    public j0 a() {
        this.f17062a = false;
        return this;
    }

    public j0 b() {
        this.f17064c = 0L;
        return this;
    }

    public long c() {
        if (this.f17062a) {
            return this.f17063b;
        }
        throw new IllegalStateException("No deadline".toString());
    }

    public j0 d(long j16) {
        this.f17062a = true;
        this.f17063b = j16;
        return this;
    }

    public boolean e() {
        return this.f17062a;
    }

    public void f() throws InterruptedIOException {
        Thread threadCurrentThread = Thread.currentThread();
        kotlin.jvm.internal.o.f(threadCurrentThread, "Thread.currentThread()");
        if (threadCurrentThread.isInterrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        if (this.f17062a && this.f17063b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    public j0 g(long j16, TimeUnit unit) {
        kotlin.jvm.internal.o.g(unit, "unit");
        if (j16 >= 0) {
            this.f17064c = unit.toNanos(j16);
            return this;
        }
        throw new IllegalArgumentException(("timeout < 0: " + j16).toString());
    }

    public long h() {
        return this.f17064c;
    }
}
