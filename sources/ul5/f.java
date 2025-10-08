package ul5;

import bm5.k;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;

/* loaded from: classes14.dex */
public class f extends b {

    /* renamed from: h, reason: collision with root package name */
    public long f374145h;

    public f(h hVar, long j16) throws IOException {
        super(hVar, null);
        this.f374145h = j16;
        if (j16 == 0) {
            a(true, null);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        boolean zQ;
        if (this.f374131e) {
            return;
        }
        if (this.f374145h != 0) {
            try {
                zQ = ql5.e.q(this, 100, TimeUnit.MILLISECONDS);
            } catch (IOException unused) {
                zQ = false;
            }
            if (!zQ) {
                a(false, null);
            }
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
        long j17 = this.f374145h;
        if (j17 == 0) {
            return -1L;
        }
        long jF0 = super.f0(kVar, Math.min(j17, j16));
        if (jF0 == -1) {
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            a(false, protocolException);
            throw protocolException;
        }
        long j18 = this.f374145h - jF0;
        this.f374145h = j18;
        if (j18 == 0) {
            a(true, null);
        }
        return jF0;
    }
}
