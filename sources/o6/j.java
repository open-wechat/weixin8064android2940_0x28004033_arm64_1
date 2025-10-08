package o6;

import bm5.h0;
import bm5.q;
import di5.l;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.r;
import oh5.f0;

/* loaded from: classes12.dex */
public final class j extends q implements l {

    /* renamed from: e, reason: collision with root package name */
    public final AtomicInteger f316772e;

    /* renamed from: f, reason: collision with root package name */
    public final Thread f316773f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(kotlinx.coroutines.q continuation, h0 delegate) {
        int i16;
        super(delegate);
        o.g(continuation, "continuation");
        o.g(delegate, "delegate");
        AtomicInteger atomicInteger = new AtomicInteger(1);
        this.f316772e = atomicInteger;
        this.f316773f = Thread.currentThread();
        ((r) continuation).l(this);
        do {
            i16 = atomicInteger.get();
            if (i16 != 1) {
                if (i16 == 3 || i16 == 4 || i16 == 5) {
                    return;
                }
                f(i16);
                throw null;
            }
        } while (!this.f316772e.compareAndSet(i16, 1));
    }

    public final void a() {
        AtomicInteger atomicInteger = this.f316772e;
        while (true) {
            int i16 = atomicInteger.get();
            if (i16 == 0 || i16 == 3) {
                if (atomicInteger.compareAndSet(i16, 2)) {
                    return;
                }
            } else if (i16 != 4) {
                if (i16 == 5) {
                    Thread.interrupted();
                    return;
                } else {
                    f(i16);
                    throw null;
                }
            }
        }
    }

    public final Void f(int i16) {
        throw new IllegalStateException(o.m("Illegal state: ", Integer.valueOf(i16)).toString());
    }

    @Override // bm5.q, bm5.h0
    public long f0(bm5.k sink, long j16) {
        o.g(sink, "sink");
        try {
            i(false);
            return super.f0(sink, j16);
        } finally {
            i(true);
        }
    }

    public final void i(boolean z16) {
        AtomicInteger atomicInteger = this.f316772e;
        while (true) {
            int i16 = atomicInteger.get();
            if (i16 == 0 || i16 == 1) {
                if (atomicInteger.compareAndSet(i16, 1 ^ (z16 ? 1 : 0))) {
                    return;
                }
            } else if (i16 != 3) {
                if (i16 != 4) {
                    if (i16 == 5) {
                        Thread.interrupted();
                        return;
                    } else {
                        f(i16);
                        throw null;
                    }
                }
            } else if (atomicInteger.compareAndSet(i16, 4)) {
                this.f316773f.interrupt();
                atomicInteger.set(5);
                return;
            }
        }
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        AtomicInteger atomicInteger = this.f316772e;
        while (true) {
            int i16 = atomicInteger.get();
            if (i16 != 0) {
                if (i16 != 1) {
                    if (i16 != 2 && i16 != 3 && i16 != 4 && i16 != 5) {
                        f(i16);
                        throw null;
                    }
                } else if (atomicInteger.compareAndSet(i16, 3)) {
                    break;
                }
            } else if (atomicInteger.compareAndSet(i16, 4)) {
                this.f316773f.interrupt();
                atomicInteger.set(5);
                break;
            }
        }
        return f0.f319900a;
    }
}
