package iy0;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes11.dex */
public class a extends FilterOutputStream {

    /* renamed from: d, reason: collision with root package name */
    public long f275059d;

    public a(OutputStream outputStream) {
        super(outputStream);
        this.f275059d = 0L;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i16) throws IOException {
        this.f275059d++;
        ((FilterOutputStream) this).out.write(i16);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        this.f275059d += bArr.length;
        ((FilterOutputStream) this).out.write(bArr);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i16, int i17) throws IOException {
        this.f275059d += i17;
        ((FilterOutputStream) this).out.write(bArr, i16, i17);
    }
}
