package iy0;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;

/* loaded from: classes11.dex */
public class i extends OutputStream {

    /* renamed from: d, reason: collision with root package name */
    public final RandomAccessFile f275078d;

    public i(File file, long j16) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        this.f275078d = randomAccessFile;
        if (j16 >= 0) {
            randomAccessFile.setLength(j16);
            if (randomAccessFile.length() != j16) {
                throw new IOException("Unable to set the file size");
            }
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        flush();
        this.f275078d.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        this.f275078d.getChannel().force(true);
    }

    @Override // java.io.OutputStream
    public void write(int i16) throws IOException {
        this.f275078d.write(i16);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i16, int i17) throws IOException {
        this.f275078d.write(bArr, i16, i17);
    }
}
