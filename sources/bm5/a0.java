package bm5;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes14.dex */
public final class a0 extends InputStream {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f17025d;

    public a0(b0 b0Var) {
        this.f17025d = b0Var;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        b0 b0Var = this.f17025d;
        if (b0Var.f17027e) {
            throw new IOException("closed");
        }
        return (int) Math.min(b0Var.f17026d.f17066e, Integer.MAX_VALUE);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f17025d.close();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        b0 b0Var = this.f17025d;
        if (b0Var.f17027e) {
            throw new IOException("closed");
        }
        k kVar = b0Var.f17026d;
        if (kVar.f17066e == 0 && b0Var.f17028f.f0(kVar, 8192) == -1) {
            return -1;
        }
        return b0Var.f17026d.readByte() & 255;
    }

    public String toString() {
        return this.f17025d + ".inputStream()";
    }

    @Override // java.io.InputStream
    public int read(byte[] data, int i16, int i17) throws IOException {
        kotlin.jvm.internal.o.g(data, "data");
        b0 b0Var = this.f17025d;
        if (!b0Var.f17027e) {
            b.b(data.length, i16, i17);
            k kVar = b0Var.f17026d;
            if (kVar.f17066e == 0 && b0Var.f17028f.f0(kVar, 8192) == -1) {
                return -1;
            }
            return b0Var.f17026d.i(data, i16, i17);
        }
        throw new IOException("closed");
    }
}
