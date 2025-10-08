package j9;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes8.dex */
public final class b extends OutputStream {

    /* renamed from: d, reason: collision with root package name */
    public final FileOutputStream f278573d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f278574e = false;

    public b(File file) {
        this.f278573d = new FileOutputStream(file);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        FileOutputStream fileOutputStream = this.f278573d;
        if (this.f278574e) {
            return;
        }
        this.f278574e = true;
        flush();
        try {
            fileOutputStream.getFD().sync();
        } catch (IOException unused) {
        }
        fileOutputStream.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        this.f278573d.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i16) throws IOException {
        this.f278573d.write(i16);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        this.f278573d.write(bArr);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i16, int i17) throws IOException {
        this.f278573d.write(bArr, i16, i17);
    }
}
