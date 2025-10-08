package uj5;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes14.dex */
public final class a extends FilterInputStream {

    /* renamed from: d, reason: collision with root package name */
    public int f373437d;

    public a(InputStream inputStream, int i16) {
        super(inputStream);
        this.f373437d = i16;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() {
        return Math.min(super.available(), this.f373437d);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        if (this.f373437d <= 0) {
            return -1;
        }
        int i16 = super.read();
        if (i16 >= 0) {
            this.f373437d--;
        }
        return i16;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j16) throws IOException {
        long jSkip = super.skip(Math.min(j16, this.f373437d));
        if (jSkip >= 0) {
            this.f373437d = (int) (this.f373437d - jSkip);
        }
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i16, int i17) throws IOException {
        int i18 = this.f373437d;
        if (i18 <= 0) {
            return -1;
        }
        int i19 = super.read(bArr, i16, Math.min(i17, i18));
        if (i19 >= 0) {
            this.f373437d -= i19;
        }
        return i19;
    }
}
