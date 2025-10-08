package nm5;

import em5.b;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;

/* loaded from: classes11.dex */
public abstract class a extends b {

    /* renamed from: f */
    public final vm5.a f312802f;

    /* renamed from: i */
    public byte f312805i;

    /* renamed from: n */
    public int f312807n;

    /* renamed from: o */
    public int[] f312808o;

    /* renamed from: p */
    public byte[] f312809p;

    /* renamed from: q */
    public byte[] f312810q;

    /* renamed from: r */
    public int f312811r;

    /* renamed from: e */
    public final byte[] f312801e = new byte[1];

    /* renamed from: g */
    public int f312803g = -1;

    /* renamed from: h */
    public int f312804h = 9;

    /* renamed from: m */
    public int f312806m = -1;

    public a(InputStream inputStream, ByteOrder byteOrder) {
        this.f312802f = new vm5.a(inputStream, byteOrder);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f312802f.close();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        byte[] bArr = this.f312801e;
        int i16 = read(bArr);
        return i16 < 0 ? i16 : bArr[0] & 255;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i16, int i17) throws IOException {
        int iMin;
        int iMin2;
        boolean z16;
        if (i17 == 0) {
            return 0;
        }
        int length = this.f312810q.length - this.f312811r;
        if (length > 0) {
            iMin = Math.min(length, i17);
            System.arraycopy(this.f312810q, this.f312811r, bArr, i16, iMin);
            this.f312811r += iMin;
        } else {
            iMin = 0;
        }
        while (true) {
            int i18 = i17 - iMin;
            if (i18 > 0) {
                rm5.a aVar = (rm5.a) this;
                int iF = aVar.f();
                int i19 = -1;
                if (iF >= 0) {
                    boolean z17 = aVar.f347155s;
                    if (z17 && iF == aVar.f312803g) {
                        aVar.f312807n = (z17 ? 1 : 0) + 256;
                        aVar.c();
                        aVar.f312804h = 9;
                        aVar.f312806m = -1;
                        i19 = 0;
                    } else {
                        int i26 = aVar.f312807n;
                        if (iF == i26) {
                            int i27 = aVar.f312806m;
                            if (i27 != -1) {
                                aVar.b(i27, aVar.f312805i);
                                z16 = true;
                            } else {
                                throw new IOException("The first code can't be a reference to its preceding code");
                            }
                        } else {
                            if (iF > i26) {
                                throw new IOException(String.format("Invalid %d bit code 0x%x", Integer.valueOf(aVar.f312804h), Integer.valueOf(iF)));
                            }
                            z16 = false;
                        }
                        for (int i28 = iF; i28 >= 0; i28 = aVar.f312808o[i28]) {
                            byte[] bArr2 = aVar.f312810q;
                            int i29 = aVar.f312811r - 1;
                            aVar.f312811r = i29;
                            bArr2[i29] = aVar.f312809p[i28];
                        }
                        int i36 = aVar.f312806m;
                        if (i36 != -1 && !z16) {
                            aVar.b(i36, aVar.f312810q[aVar.f312811r]);
                        }
                        aVar.f312806m = iF;
                        byte[] bArr3 = aVar.f312810q;
                        i19 = aVar.f312811r;
                        aVar.f312805i = bArr3[i19];
                    }
                }
                if (i19 < 0) {
                    if (iMin <= 0) {
                        return i19;
                    }
                    a(iMin);
                    return iMin;
                }
                int i37 = i16 + iMin;
                int length2 = this.f312810q.length - this.f312811r;
                if (length2 > 0) {
                    iMin2 = Math.min(length2, i18);
                    System.arraycopy(this.f312810q, this.f312811r, bArr, i37, iMin2);
                    this.f312811r += iMin2;
                } else {
                    iMin2 = 0;
                }
                iMin += iMin2;
            } else {
                a(iMin);
                return iMin;
            }
        }
    }
}
