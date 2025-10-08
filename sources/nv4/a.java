package nv4;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;

/* loaded from: classes10.dex */
public class a extends InputStream {

    /* renamed from: d, reason: collision with root package name */
    public final RandomAccessFile f314831d;

    /* renamed from: e, reason: collision with root package name */
    public long f314832e;

    /* renamed from: f, reason: collision with root package name */
    public long f314833f;

    /* renamed from: g, reason: collision with root package name */
    public long f314834g;

    /* renamed from: h, reason: collision with root package name */
    public final long f314835h;

    public a(File file) throws IOException {
        long length = file.length();
        this.f314832e = -1L;
        this.f314831d = new RandomAccessFile(file, "r");
        this.f314835h = file.length();
        a(0L, length);
    }

    public void a(long j16, long j17) throws IOException {
        if (j16 < 0) {
            throw new IllegalArgumentException("rangeOffset must be >= 0");
        }
        if (j17 < 0) {
            throw new IllegalArgumentException("rangeLength must be >= 0");
        }
        long j18 = j16 + j17;
        if (j18 > this.f314835h) {
            throw new IllegalArgumentException("Read range exceeds file length");
        }
        if (j18 < 0) {
            throw new IllegalArgumentException("Insane input size not supported");
        }
        this.f314833f = j16;
        this.f314834g = j17;
        this.f314832e = j16;
        reset();
        this.f314832e = -1L;
    }

    @Override // java.io.InputStream
    public int available() {
        long filePointer = this.f314834g - (this.f314831d.getFilePointer() - this.f314833f);
        if (filePointer > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) filePointer;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f314831d.close();
    }

    @Override // java.io.InputStream
    public void mark(int i16) {
        try {
            this.f314832e = this.f314831d.getFilePointer();
        } catch (IOException e16) {
            throw new RuntimeException(e16);
        }
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public int read() {
        if (available() <= 0) {
            return -1;
        }
        return this.f314831d.read();
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        long j16 = this.f314832e;
        if (j16 < 0) {
            throw new IOException("mark not set");
        }
        this.f314831d.seek(j16);
    }

    @Override // java.io.InputStream
    public long skip(long j16) throws IOException {
        int iAvailable;
        if (j16 <= 0 || (iAvailable = available()) <= 0) {
            return 0L;
        }
        int iMin = (int) Math.min(iAvailable, j16);
        RandomAccessFile randomAccessFile = this.f314831d;
        long j17 = iMin;
        randomAccessFile.seek(randomAccessFile.getFilePointer() + j17);
        return j17;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i16, int i17) {
        if (i17 <= 0) {
            return 0;
        }
        int iAvailable = available();
        if (iAvailable <= 0) {
            return -1;
        }
        return this.f314831d.read(bArr, i16, Math.min(i17, iAvailable));
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }
}
