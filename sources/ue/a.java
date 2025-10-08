package ue;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public class a extends InputStream {

    /* renamed from: d, reason: collision with root package name */
    public final ByteBuffer f372511d;

    /* renamed from: e, reason: collision with root package name */
    public int f372512e;

    public a(ByteBuffer byteBuffer) {
        this.f372511d = byteBuffer;
    }

    public static void a(ByteBuffer byteBuffer) {
        if (byteBuffer.getClass().getName().equals("java.nio.DirectByteBuffer")) {
            try {
                hn5.b.h(hn5.b.h(byteBuffer).b("cleaner", new Object[0]).f263458b).b("clean", new Object[0]);
            } catch (Exception unused) {
            }
        }
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f372511d.remaining();
    }

    public synchronized void b(int i16) {
        this.f372511d.position(i16);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        super.close();
        a(this.f372511d);
    }

    @Override // java.io.InputStream
    public synchronized void mark(int i16) {
        this.f372512e = this.f372511d.position();
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public int read() {
        ByteBuffer byteBuffer = this.f372511d;
        if (byteBuffer.hasRemaining()) {
            return byteBuffer.get() & 255;
        }
        return -1;
    }

    @Override // java.io.InputStream
    public synchronized void reset() {
        this.f372511d.position(this.f372512e);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i16, int i17) {
        ByteBuffer byteBuffer = this.f372511d;
        if (!byteBuffer.hasRemaining()) {
            return -1;
        }
        int iMin = Math.min(i17, byteBuffer.remaining());
        byteBuffer.get(bArr, i16, iMin);
        return iMin;
    }
}
