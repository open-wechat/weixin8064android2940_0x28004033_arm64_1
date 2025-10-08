package rm5;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;

/* loaded from: classes11.dex */
public class a extends nm5.a {

    /* renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ int f347154v = 0;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f347155s;

    /* renamed from: t, reason: collision with root package name */
    public final int f347156t;

    /* renamed from: u, reason: collision with root package name */
    public long f347157u;

    public a(InputStream inputStream, int i16) throws IOException {
        super(inputStream, ByteOrder.LITTLE_ENDIAN);
        int iA = (int) this.f312802f.a(8);
        int iA2 = (int) this.f312802f.a(8);
        int iA3 = (int) this.f312802f.a(8);
        if (iA != 31 || iA2 != 157 || iA3 < 0) {
            throw new IOException("Input is not in .Z format");
        }
        boolean z16 = (iA3 & 128) != 0;
        this.f347155s = z16;
        int i17 = iA3 & 31;
        this.f347156t = i17;
        if (z16) {
            this.f312803g = 256;
        }
        if (i17 <= 0) {
            throw new IllegalArgumentException("maxCodeSize is " + i17 + ", must be bigger than 0");
        }
        if (i16 > -1) {
            long j16 = ((1 << i17) * 6) >> 10;
            if (j16 > i16) {
                throw new dm5.a(j16, i16);
            }
        }
        if (i17 <= 0) {
            throw new IllegalArgumentException("maxCodeSize is " + i17 + ", must be bigger than 0");
        }
        int i18 = 1 << i17;
        this.f312808o = new int[i18];
        this.f312809p = new byte[i18];
        this.f312810q = new byte[i18];
        this.f312811r = i18;
        for (int i19 = 0; i19 < 256; i19++) {
            this.f312808o[i19] = -1;
            this.f312809p[i19] = (byte) i19;
        }
        this.f312807n = (this.f347155s ? 1 : 0) + 256;
    }

    public int b(int i16, byte b16) {
        int i17 = this.f312804h;
        int i18 = 1 << i17;
        int i19 = this.f312807n;
        if (i19 < i18) {
            this.f312808o[i19] = i16;
            this.f312809p[i19] = b16;
            this.f312807n = i19 + 1;
        } else {
            i19 = -1;
        }
        if (this.f312807n == i18 && i17 < this.f347156t) {
            c();
            this.f312804h++;
        }
        return i19;
    }

    public final void c() {
        long j16;
        long j17 = 8 - (this.f347157u % 8);
        if (j17 == 8) {
            j17 = 0;
            j16 = 0;
        } else {
            j16 = 0;
        }
        while (j16 < j17) {
            f();
            j16++;
        }
        vm5.a aVar = this.f312802f;
        aVar.f384684f = 0L;
        aVar.f384685g = 0;
    }

    public int f() {
        int i16 = this.f312804h;
        if (i16 > 31) {
            throw new IllegalArgumentException("Code size must not be bigger than 31");
        }
        int iA = (int) this.f312802f.a(i16);
        if (iA >= 0) {
            this.f347157u++;
        }
        return iA;
    }
}
