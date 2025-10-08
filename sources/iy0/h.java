package iy0;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;

/* loaded from: classes10.dex */
public class h extends InputStream {

    /* renamed from: d, reason: collision with root package name */
    public final RandomAccessFile f275073d;

    /* renamed from: e, reason: collision with root package name */
    public long f275074e;

    /* renamed from: f, reason: collision with root package name */
    public long f275075f;

    /* renamed from: g, reason: collision with root package name */
    public long f275076g;

    /* renamed from: h, reason: collision with root package name */
    public final long f275077h;

    public h(File file) throws IOException {
        long length = file.length();
        this.f275074e = -1L;
        this.f275073d = new RandomAccessFile(file, "r");
        this.f275077h = file.length();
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
        if (j18 > this.f275077h) {
            throw new IllegalArgumentException("Read range exceeds file length");
        }
        if (j18 < 0) {
            throw new IllegalArgumentException("Insane input size not supported");
        }
        this.f275075f = j16;
        this.f275076g = j17;
        this.f275074e = j16;
        reset();
        this.f275074e = -1L;
    }

    @Override // java.io.InputStream
    public int available() {
        long filePointer = this.f275076g - (this.f275073d.getFilePointer() - this.f275075f);
        if (filePointer > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) filePointer;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f275073d.close();
    }

    @Override // java.io.InputStream
    public void mark(int i16) {
        try {
            this.f275074e = this.f275073d.getFilePointer();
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
        return this.f275073d.read();
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        long j16 = this.f275074e;
        if (j16 < 0) {
            throw new IOException("mark not set");
        }
        this.f275073d.seek(j16);
    }

    @Override // java.io.InputStream
    public long skip(long j16) throws IOException {
        int iAvailable;
        if (j16 <= 0 || (iAvailable = available()) <= 0) {
            return 0L;
        }
        int iMin = (int) Math.min(iAvailable, j16);
        RandomAccessFile randomAccessFile = this.f275073d;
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
        return this.f275073d.read(bArr, i16, Math.min(i17, iAvailable));
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }
}
