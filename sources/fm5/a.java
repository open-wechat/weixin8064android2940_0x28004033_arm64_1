package fm5;

import java.io.InputStream;
import org.brotli.dec.BrotliInputStream;
import vm5.g;
import vm5.h;

/* loaded from: classes11.dex */
public class a extends em5.b {

    /* renamed from: e, reason: collision with root package name */
    public final BrotliInputStream f231894e;

    public a(InputStream inputStream) {
        this.f231894e = new BrotliInputStream(new g(inputStream));
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f231894e.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f231894e.close();
    }

    @Override // java.io.InputStream
    public synchronized void mark(int i16) {
        this.f231894e.mark(i16);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f231894e.markSupported();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return this.f231894e.read(bArr);
    }

    @Override // java.io.InputStream
    public synchronized void reset() {
        this.f231894e.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j16) {
        return h.b(this.f231894e, j16);
    }

    public String toString() {
        return this.f231894e.toString();
    }

    @Override // java.io.InputStream
    public int read() {
        int i16 = this.f231894e.read();
        a(i16 == -1 ? 0 : 1);
        return i16;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i16, int i17) {
        int i18 = this.f231894e.read(bArr, i16, i17);
        a(i18);
        return i18;
    }
}
