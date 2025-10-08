package hm4;

/* loaded from: classes6.dex */
public class a extends c {

    /* renamed from: d, reason: collision with root package name */
    public int f263374d;

    @Override // hm4.c, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) {
        int i16 = super.read(bArr);
        this.f263374d += i16 >= 0 ? i16 : 0;
        return i16;
    }

    @Override // hm4.c, java.io.FilterInputStream, java.io.InputStream
    public long skip(long j16) {
        long jSkip = super.skip(j16);
        this.f263374d = (int) (this.f263374d + jSkip);
        return jSkip;
    }

    @Override // hm4.c, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i16, int i17) {
        int i18 = super.read(bArr, i16, i17);
        this.f263374d += i18 >= 0 ? i18 : 0;
        return i18;
    }

    @Override // hm4.c, java.io.FilterInputStream, java.io.InputStream
    public int read() {
        int i16 = super.read();
        this.f263374d += i16 >= 0 ? 1 : 0;
        return i16;
    }
}
