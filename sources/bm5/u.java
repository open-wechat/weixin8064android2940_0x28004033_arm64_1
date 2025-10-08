package bm5;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes14.dex */
public final class u implements h0 {

    /* renamed from: d, reason: collision with root package name */
    public final InputStream f17084d;

    /* renamed from: e, reason: collision with root package name */
    public final j0 f17085e;

    public u(InputStream input, j0 timeout) {
        kotlin.jvm.internal.o.g(input, "input");
        kotlin.jvm.internal.o.g(timeout, "timeout");
        this.f17084d = input;
        this.f17085e = timeout;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f17084d.close();
    }

    @Override // bm5.h0
    public long f0(k sink, long j16) throws IOException {
        kotlin.jvm.internal.o.g(sink, "sink");
        if (j16 == 0) {
            return 0L;
        }
        if (!(j16 >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j16).toString());
        }
        try {
            this.f17085e.f();
            c0 c0VarZ = sink.z(1);
            int i16 = this.f17084d.read(c0VarZ.f17029a, c0VarZ.f17031c, (int) Math.min(j16, 8192 - c0VarZ.f17031c));
            if (i16 != -1) {
                c0VarZ.f17031c += i16;
                long j17 = i16;
                sink.f17066e += j17;
                return j17;
            }
            if (c0VarZ.f17030b != c0VarZ.f17031c) {
                return -1L;
            }
            sink.f17065d = c0VarZ.a();
            d0.a(c0VarZ);
            return -1L;
        } catch (AssertionError e16) {
            if (v.c(e16)) {
                throw new IOException(e16);
            }
            throw e16;
        }
    }

    @Override // bm5.h0
    public j0 h() {
        return this.f17085e;
    }

    public String toString() {
        return "source(" + this.f17084d + ')';
    }
}
