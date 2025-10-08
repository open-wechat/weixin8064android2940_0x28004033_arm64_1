package lm5;

import em5.b;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import vm5.c;
import vm5.g;
import vm5.h;

/* loaded from: classes11.dex */
public abstract class a extends b {

    /* renamed from: e, reason: collision with root package name */
    public final int f298796e;

    /* renamed from: f, reason: collision with root package name */
    public final byte[] f298797f;

    /* renamed from: g, reason: collision with root package name */
    public int f298798g;

    /* renamed from: h, reason: collision with root package name */
    public int f298799h;

    /* renamed from: i, reason: collision with root package name */
    public final g f298800i;

    /* renamed from: m, reason: collision with root package name */
    public long f298801m;

    /* renamed from: n, reason: collision with root package name */
    public int f298802n;

    /* renamed from: o, reason: collision with root package name */
    public final byte[] f298803o = new byte[1];

    /* renamed from: p, reason: collision with root package name */
    public final c f298804p = new c() { // from class: lm5.a$$a
        @Override // vm5.c
        public final int a() {
            return this.f298805a.i();
        }
    };

    public a(InputStream inputStream, int i16) {
        this.f298800i = new g(inputStream);
        if (i16 <= 0) {
            throw new IllegalArgumentException("windowSize must be bigger than 0");
        }
        this.f298796e = i16;
        this.f298797f = new byte[i16 * 3];
        this.f298799h = 0;
        this.f298798g = 0;
        this.f298801m = 0L;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f298798g - this.f298799h;
    }

    public final int b(byte[] bArr, int i16, int i17) {
        if (i17 > this.f298798g - this.f298799h) {
            int iMin = (int) Math.min(i17 - r0, this.f298801m);
            byte[] bArr2 = this.f298797f;
            int iMin2 = Math.min(iMin, bArr2.length - this.f298798g);
            if (iMin2 != 0) {
                int i18 = this.f298802n;
                if (i18 == 1) {
                    int i19 = this.f298798g;
                    Arrays.fill(bArr2, i19, i19 + iMin2, bArr2[i19 - 1]);
                    this.f298798g += iMin2;
                } else if (iMin2 < i18) {
                    int i26 = this.f298798g;
                    System.arraycopy(bArr2, i26 - i18, bArr2, i26, iMin2);
                    this.f298798g += iMin2;
                } else {
                    int i27 = iMin2 / i18;
                    for (int i28 = 0; i28 < i27; i28++) {
                        int i29 = this.f298798g;
                        int i36 = this.f298802n;
                        System.arraycopy(bArr2, i29 - i36, bArr2, i29, i36);
                        this.f298798g += this.f298802n;
                    }
                    int i37 = this.f298802n;
                    int i38 = iMin2 - (i27 * i37);
                    if (i38 > 0) {
                        int i39 = this.f298798g;
                        System.arraycopy(bArr2, i39 - i37, bArr2, i39, i38);
                        this.f298798g += i38;
                    }
                }
            }
            this.f298801m -= iMin2;
        }
        return c(bArr, i16, i17);
    }

    public final int c(byte[] bArr, int i16, int i17) {
        int iMin = Math.min(i17, this.f298798g - this.f298799h);
        if (iMin > 0) {
            int i18 = this.f298799h;
            byte[] bArr2 = this.f298797f;
            System.arraycopy(bArr2, i18, bArr, i16, iMin);
            int i19 = this.f298799h + iMin;
            this.f298799h = i19;
            int i26 = this.f298796e;
            int i27 = i26 * 2;
            if (i19 > i27) {
                System.arraycopy(bArr2, i26, bArr2, 0, i27);
                this.f298798g -= i26;
                this.f298799h -= i26;
            }
        }
        return iMin;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f298800i.close();
    }

    public final int f(byte[] bArr, int i16, int i17) throws IOException {
        if (i17 > this.f298798g - this.f298799h) {
            int iMin = (int) Math.min(i17 - r0, this.f298801m);
            byte[] bArr2 = this.f298797f;
            int iMin2 = Math.min(iMin, bArr2.length - this.f298798g);
            int iA = iMin2 > 0 ? h.a(this.f298800i, bArr2, this.f298798g, iMin2) : 0;
            a(iA);
            if (iMin2 != iA) {
                throw new IOException("Premature end of stream reading literal");
            }
            this.f298798g += iMin2;
            this.f298801m -= iMin2;
        }
        return c(bArr, i16, i17);
    }

    public final int i() throws IOException {
        int i16 = this.f298800i.read();
        if (i16 == -1) {
            return -1;
        }
        a(1);
        return i16 & 255;
    }

    public final void j(int i16, long j16) {
        if (i16 <= 0 || i16 > this.f298798g) {
            throw new IllegalArgumentException("offset must be bigger than 0 but not bigger than the number of bytes available for back-references");
        }
        if (j16 < 0) {
            throw new IllegalArgumentException("length must not be negative");
        }
        this.f298802n = i16;
        this.f298801m = j16;
    }

    @Override // java.io.InputStream
    public int read() {
        byte[] bArr = this.f298803o;
        if (read(bArr, 0, 1) == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }
}
