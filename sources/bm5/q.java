package bm5;

import java.io.IOException;

/* loaded from: classes12.dex */
public abstract class q implements h0 {

    /* renamed from: d, reason: collision with root package name */
    public final h0 f17073d;

    public q(h0 delegate) {
        kotlin.jvm.internal.o.g(delegate, "delegate");
        this.f17073d = delegate;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f17073d.close();
    }

    @Override // bm5.h0
    public long f0(k sink, long j16) {
        kotlin.jvm.internal.o.g(sink, "sink");
        return this.f17073d.f0(sink, j16);
    }

    @Override // bm5.h0
    public j0 h() {
        return this.f17073d.h();
    }

    public String toString() {
        return getClass().getSimpleName() + '(' + this.f17073d + ')';
    }
}
