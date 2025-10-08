package bm5;

import java.io.InputStream;

/* loaded from: classes14.dex */
public final class j extends InputStream {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f17060d;

    public j(k kVar) {
        this.f17060d = kVar;
    }

    @Override // java.io.InputStream
    public int available() {
        return (int) Math.min(this.f17060d.f17066e, Integer.MAX_VALUE);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.io.InputStream
    public int read() {
        k kVar = this.f17060d;
        if (kVar.f17066e > 0) {
            return kVar.readByte() & 255;
        }
        return -1;
    }

    public String toString() {
        return this.f17060d + ".inputStream()";
    }

    @Override // java.io.InputStream
    public int read(byte[] sink, int i16, int i17) {
        kotlin.jvm.internal.o.g(sink, "sink");
        return this.f17060d.i(sink, i16, i17);
    }
}
