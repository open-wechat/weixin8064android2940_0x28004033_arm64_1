package ju4;

import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class b extends InputStream {

    /* renamed from: d, reason: collision with root package name */
    public final InputStream f284319d;

    /* renamed from: e, reason: collision with root package name */
    public volatile int f284320e;

    public b(InputStream delegate) {
        o.g(delegate, "delegate");
        this.f284319d = delegate;
        this.f284320e = 1073741824;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f284320e;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f284319d.close();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        int i16 = this.f284319d.read();
        if (i16 == -1) {
            this.f284320e = 0;
        }
        return i16;
    }

    @Override // java.io.InputStream
    public long skip(long j16) {
        return this.f284319d.skip(j16);
    }

    @Override // java.io.InputStream
    public int read(byte[] b16) throws IOException {
        o.g(b16, "b");
        int i16 = this.f284319d.read(b16);
        if (i16 == -1) {
            this.f284320e = 0;
        }
        return i16;
    }

    @Override // java.io.InputStream
    public int read(byte[] b16, int i16, int i17) throws IOException {
        o.g(b16, "b");
        int i18 = this.f284319d.read(b16, i16, i17);
        if (i18 == -1) {
            this.f284320e = 0;
        }
        return i18;
    }
}
