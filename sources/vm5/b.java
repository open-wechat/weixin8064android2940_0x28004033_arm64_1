package vm5;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes10.dex */
public class b extends InputStream {

    /* renamed from: d, reason: collision with root package name */
    public final InputStream f384686d;

    /* renamed from: e, reason: collision with root package name */
    public long f384687e;

    public b(InputStream inputStream, long j16) {
        this.f384686d = inputStream;
        this.f384687e = j16;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.io.InputStream
    public int read() {
        long j16 = this.f384687e;
        if (j16 <= 0) {
            return -1;
        }
        this.f384687e = j16 - 1;
        return this.f384686d.read();
    }

    @Override // java.io.InputStream
    public long skip(long j16) throws IOException {
        long jSkip = this.f384686d.skip(Math.min(this.f384687e, j16));
        this.f384687e -= jSkip;
        return jSkip;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i16, int i17) throws IOException {
        if (i17 == 0) {
            return 0;
        }
        long j16 = this.f384687e;
        if (j16 == 0) {
            return -1;
        }
        if (i17 > j16) {
            i17 = (int) j16;
        }
        int i18 = this.f384686d.read(bArr, i16, i17);
        if (i18 >= 0) {
            this.f384687e -= i18;
        }
        return i18;
    }
}
