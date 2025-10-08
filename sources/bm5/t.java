package bm5;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* loaded from: classes14.dex */
public final class t implements h0 {

    /* renamed from: d, reason: collision with root package name */
    public int f17080d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f17081e;

    /* renamed from: f, reason: collision with root package name */
    public final m f17082f;

    /* renamed from: g, reason: collision with root package name */
    public final Inflater f17083g;

    public t(m source, Inflater inflater) {
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(inflater, "inflater");
        this.f17082f = source;
        this.f17083g = inflater;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f17081e) {
            return;
        }
        this.f17083g.end();
        this.f17081e = true;
        this.f17082f.close();
    }

    @Override // bm5.h0
    public long f0(k sink, long j16) throws DataFormatException, IOException {
        m mVar;
        long j17;
        kotlin.jvm.internal.o.g(sink, "sink");
        do {
            if (!(j16 >= 0)) {
                throw new IllegalArgumentException(("byteCount < 0: " + j16).toString());
            }
            if (!(!this.f17081e)) {
                throw new IllegalStateException("closed".toString());
            }
            mVar = this.f17082f;
            Inflater inflater = this.f17083g;
            if (j16 == 0) {
                j17 = 0;
            } else {
                try {
                    c0 c0VarZ = sink.z(1);
                    int iMin = (int) Math.min(j16, 8192 - c0VarZ.f17031c);
                    if (inflater.needsInput() && !mVar.u1()) {
                        c0 c0Var = mVar.getBuffer().f17065d;
                        kotlin.jvm.internal.o.d(c0Var);
                        int i16 = c0Var.f17031c;
                        int i17 = c0Var.f17030b;
                        int i18 = i16 - i17;
                        this.f17080d = i18;
                        inflater.setInput(c0Var.f17029a, i17, i18);
                    }
                    int iInflate = inflater.inflate(c0VarZ.f17029a, c0VarZ.f17031c, iMin);
                    int i19 = this.f17080d;
                    if (i19 != 0) {
                        int remaining = i19 - inflater.getRemaining();
                        this.f17080d -= remaining;
                        mVar.skip(remaining);
                    }
                    if (iInflate > 0) {
                        c0VarZ.f17031c += iInflate;
                        j17 = iInflate;
                        sink.f17066e += j17;
                    } else {
                        if (c0VarZ.f17030b == c0VarZ.f17031c) {
                            sink.f17065d = c0VarZ.a();
                            d0.a(c0VarZ);
                        }
                        j17 = 0;
                    }
                } catch (DataFormatException e16) {
                    throw new IOException(e16);
                }
            }
            if (j17 > 0) {
                return j17;
            }
            if (inflater.finished() || inflater.needsDictionary()) {
                return -1L;
            }
        } while (!mVar.u1());
        throw new EOFException("source exhausted prematurely");
    }

    @Override // bm5.h0
    public j0 h() {
        return this.f17082f.h();
    }
}
