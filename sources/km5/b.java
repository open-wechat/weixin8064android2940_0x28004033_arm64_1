package km5;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes11.dex */
public class b extends lm5.a {

    /* renamed from: q, reason: collision with root package name */
    public int f291567q;

    /* renamed from: r, reason: collision with root package name */
    public a f291568r;

    public b(InputStream inputStream) {
        super(inputStream, 65536);
        this.f291568r = a.NO_BLOCK;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i16, int i17) throws IOException {
        int i18;
        boolean z16;
        int iB;
        long j16;
        int i19;
        if (i17 == 0) {
            return 0;
        }
        int iOrdinal = this.f291568r.ordinal();
        if (iOrdinal == 0) {
            int i26 = i();
            if (i26 == -1) {
                throw new IOException("Premature end of stream while looking for next block");
            }
            this.f291567q = i26 & 15;
            long j17 = (i26 & 240) >> 4;
            if (j17 == 15) {
                long j18 = 0;
                do {
                    i18 = i();
                    if (i18 == -1) {
                        throw new IOException("Premature end of stream while parsing length");
                    }
                    j18 += i18;
                } while (i18 == 255);
                j17 += j18;
            }
            if (j17 < 0) {
                throw new IOException("Illegal block with a negative literal size found");
            }
            if (j17 < 0) {
                throw new IllegalArgumentException("length must not be negative");
            }
            this.f298801m = j17;
            this.f291568r = a.IN_LITERAL;
        } else if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                try {
                    iB = (int) vm5.d.b(this.f298804p, 2);
                    int i27 = this.f291567q;
                    j16 = i27;
                    if (i27 == 15) {
                        long j19 = 0;
                        do {
                            i19 = i();
                            if (i19 == -1) {
                                throw new IOException("Premature end of stream while parsing length");
                            }
                            j19 += i19;
                        } while (i19 == 255);
                        j16 += j19;
                    }
                } catch (IOException e16) {
                    if (this.f291567q != 0) {
                        throw e16;
                    }
                    z16 = false;
                }
                if (j16 < 0) {
                    throw new IOException("Illegal block with a negative match length found");
                }
                try {
                    j(iB, j16 + 4);
                    this.f291568r = a.IN_BACK_REFERENCE;
                    z16 = true;
                    if (!z16) {
                        this.f291568r = a.EOF;
                        return -1;
                    }
                } catch (IllegalArgumentException e17) {
                    throw new IOException("Illegal block with bad offset found", e17);
                }
            } else if (iOrdinal != 3) {
                if (iOrdinal == 4) {
                    return -1;
                }
                throw new IOException("Unknown stream state " + this.f291568r);
            }
            int iB2 = b(bArr, i16, i17);
            if (!(this.f298801m > 0)) {
                this.f291568r = a.NO_BLOCK;
            }
            return iB2 > 0 ? iB2 : read(bArr, i16, i17);
        }
        int iF = f(bArr, i16, i17);
        if (!(this.f298801m > 0)) {
            this.f291568r = a.LOOKING_FOR_BACK_REFERENCE;
        }
        return iF > 0 ? iF : read(bArr, i16, i17);
    }
}
