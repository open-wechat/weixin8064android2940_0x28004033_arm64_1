package bm5;

import java.io.EOFException;

/* loaded from: classes14.dex */
public final class h implements f0 {
    @Override // bm5.f0
    public void C1(k source, long j16) throws EOFException {
        kotlin.jvm.internal.o.g(source, "source");
        source.skip(j16);
    }

    @Override // bm5.f0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // bm5.f0, java.io.Flushable
    public void flush() {
    }

    @Override // bm5.f0
    public j0 h() {
        return j0.f17061d;
    }
}
