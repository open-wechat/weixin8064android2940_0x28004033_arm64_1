package mm5;

import java.io.IOException;
import java.io.InputStream;
import org.tukaani.xz.LZMAInputStream;
import org.tukaani.xz.MemoryLimitException;
import vm5.g;
import vm5.h;

/* loaded from: classes11.dex */
public class a extends em5.b {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f305913f = 0;

    /* renamed from: e, reason: collision with root package name */
    public final InputStream f305914e;

    public a(InputStream inputStream, int i16) throws dm5.a {
        try {
            this.f305914e = new LZMAInputStream(new g(inputStream), i16);
        } catch (MemoryLimitException e16) {
            throw new dm5.a(e16.getMemoryNeeded(), e16.getMemoryLimit(), e16);
        }
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f305914e.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f305914e.close();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        int i16 = this.f305914e.read();
        a(i16 == -1 ? 0 : 1);
        return i16;
    }

    @Override // java.io.InputStream
    public long skip(long j16) {
        return h.b(this.f305914e, j16);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i16, int i17) throws IOException {
        int i18 = this.f305914e.read(bArr, i16, i17);
        a(i18);
        return i18;
    }
}
