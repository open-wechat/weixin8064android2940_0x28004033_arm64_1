package com.google.protobuf;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes14.dex */
public final class d extends FilterInputStream {

    /* renamed from: d, reason: collision with root package name */
    public int f26606d;

    public d(InputStream inputStream, int i16) {
        super(inputStream);
        this.f26606d = i16;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() {
        return Math.min(super.available(), this.f26606d);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        if (this.f26606d <= 0) {
            return -1;
        }
        int i16 = super.read();
        if (i16 >= 0) {
            this.f26606d--;
        }
        return i16;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j16) throws IOException {
        long jSkip = super.skip(Math.min(j16, this.f26606d));
        if (jSkip >= 0) {
            this.f26606d = (int) (this.f26606d - jSkip);
        }
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i16, int i17) throws IOException {
        int i18 = this.f26606d;
        if (i18 <= 0) {
            return -1;
        }
        int i19 = super.read(bArr, i16, Math.min(i17, i18));
        if (i19 >= 0) {
            this.f26606d -= i19;
        }
        return i19;
    }
}
