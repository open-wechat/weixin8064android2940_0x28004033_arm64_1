package bm5;

import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes14.dex */
public final class x implements f0 {

    /* renamed from: d, reason: collision with root package name */
    public final OutputStream f17087d;

    /* renamed from: e, reason: collision with root package name */
    public final j0 f17088e;

    public x(OutputStream out, j0 timeout) {
        kotlin.jvm.internal.o.g(out, "out");
        kotlin.jvm.internal.o.g(timeout, "timeout");
        this.f17087d = out;
        this.f17088e = timeout;
    }

    @Override // bm5.f0
    public void C1(k source, long j16) throws IOException {
        kotlin.jvm.internal.o.g(source, "source");
        b.b(source.f17066e, 0L, j16);
        while (j16 > 0) {
            this.f17088e.f();
            c0 c0Var = source.f17065d;
            kotlin.jvm.internal.o.d(c0Var);
            int iMin = (int) Math.min(j16, c0Var.f17031c - c0Var.f17030b);
            this.f17087d.write(c0Var.f17029a, c0Var.f17030b, iMin);
            int i16 = c0Var.f17030b + iMin;
            c0Var.f17030b = i16;
            long j17 = iMin;
            j16 -= j17;
            source.f17066e -= j17;
            if (i16 == c0Var.f17031c) {
                source.f17065d = c0Var.a();
                d0.a(c0Var);
            }
        }
    }

    @Override // bm5.f0, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f17087d.close();
    }

    @Override // bm5.f0, java.io.Flushable
    public void flush() throws IOException {
        this.f17087d.flush();
    }

    @Override // bm5.f0
    public j0 h() {
        return this.f17088e;
    }

    public String toString() {
        return "sink(" + this.f17087d + ')';
    }
}
