package com.tencent.mm.pluginsdk.ui.tools;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes6.dex */
public final class a5 extends InputStream {

    /* renamed from: d, reason: collision with root package name */
    public final InputStream f181065d;

    /* renamed from: e, reason: collision with root package name */
    public final InputStream f181066e;

    public a5(InputStream first, InputStream second) {
        kotlin.jvm.internal.o.g(first, "first");
        kotlin.jvm.internal.o.g(second, "second");
        this.f181065d = first;
        this.f181066e = second;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f181065d.available() + this.f181066e.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f181065d.close();
        this.f181066e.close();
    }

    @Override // java.io.InputStream
    public synchronized void mark(int i16) {
        this.f181065d.mark(i16);
        this.f181066e.mark(i16 - this.f181065d.available());
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        int i16 = this.f181065d.read();
        return i16 != -1 ? i16 : this.f181066e.read();
    }

    @Override // java.io.InputStream
    public synchronized void reset() {
        this.f181065d.reset();
        this.f181066e.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j16) throws IOException {
        long jSkip = this.f181065d.skip(j16);
        return jSkip < j16 ? jSkip + this.f181066e.skip(j16 - jSkip) : jSkip;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        if (bArr != null) {
            return read(bArr, 0, bArr.length);
        }
        return 0;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i16, int i17) throws IOException {
        if (bArr == null) {
            return 0;
        }
        int i18 = this.f181065d.read(bArr, i16, i17);
        int i19 = i18 != -1 ? i18 : 0;
        if (i19 >= i17) {
            return i19;
        }
        int i26 = this.f181066e.read(bArr, i16 + i19, i17 - i19);
        if (i26 == -1) {
            return -1;
        }
        return i19 + i26;
    }
}
