package sm5;

import com.github.luben.zstd.ZstdInputStream;
import java.io.InputStream;
import vm5.g;
import vm5.h;

/* loaded from: classes11.dex */
public class a extends em5.b {

    /* renamed from: e, reason: collision with root package name */
    public final ZstdInputStream f357551e;

    public a(InputStream inputStream) {
        this.f357551e = new ZstdInputStream(new g(inputStream));
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f357551e.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f357551e.close();
    }

    @Override // java.io.InputStream
    public synchronized void mark(int i16) {
        this.f357551e.mark(i16);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f357551e.markSupported();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public synchronized void reset() {
        this.f357551e.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j16) {
        return h.b(this.f357551e, j16);
    }

    public String toString() {
        return this.f357551e.toString();
    }

    @Override // java.io.InputStream
    public int read() {
        int i16 = this.f357551e.read();
        a(i16 == -1 ? 0 : 1);
        return i16;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i16, int i17) {
        if (i17 == 0) {
            return 0;
        }
        int i18 = this.f357551e.read(bArr, i16, i17);
        a(i18);
        return i18;
    }
}
