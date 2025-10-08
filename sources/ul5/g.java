package ul5;

import bm5.k;
import java.io.IOException;

/* loaded from: classes14.dex */
public class g extends b {

    /* renamed from: h, reason: collision with root package name */
    public boolean f374146h;

    public g(h hVar) {
        super(hVar, null);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f374131e) {
            return;
        }
        if (!this.f374146h) {
            a(false, null);
        }
        this.f374131e = true;
    }

    @Override // ul5.b, bm5.h0
    public long f0(k kVar, long j16) throws IOException {
        if (j16 < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j16);
        }
        if (this.f374131e) {
            throw new IllegalStateException("closed");
        }
        if (this.f374146h) {
            return -1L;
        }
        long jF0 = super.f0(kVar, j16);
        if (jF0 != -1) {
            return jF0;
        }
        this.f374146h = true;
        a(true, null);
        return -1L;
    }
}
