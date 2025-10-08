package j9;

import com.tencent.mapsdk.internal.rv;
import java.nio.charset.Charset;

/* loaded from: classes15.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public byte[] f278621a;

    /* renamed from: b, reason: collision with root package name */
    public int f278622b;

    /* renamed from: c, reason: collision with root package name */
    public int f278623c;

    public p(int i16) {
        this.f278621a = new byte[i16];
        this.f278623c = i16;
    }

    public int a() {
        byte[] bArr = this.f278621a;
        if (bArr == null) {
            return 0;
        }
        return bArr.length;
    }

    public void b(byte[] bArr, int i16, int i17) {
        System.arraycopy(this.f278621a, this.f278622b, bArr, i16, i17);
        this.f278622b += i17;
    }

    public int c() {
        byte[] bArr = this.f278621a;
        int i16 = this.f278622b;
        int i17 = i16 + 1;
        int i18 = i17 + 1;
        int i19 = ((bArr[i16] & 255) << 24) | ((bArr[i17] & 255) << 16);
        int i26 = i18 + 1;
        int i27 = i19 | ((bArr[i18] & 255) << 8);
        this.f278622b = i26 + 1;
        return (bArr[i26] & 255) | i27;
    }

    public String d() {
        int i16 = this.f278623c;
        int i17 = this.f278622b;
        if (i16 - i17 == 0) {
            return null;
        }
        while (i17 < this.f278623c) {
            byte b16 = this.f278621a[i17];
            int i18 = d0.f278579a;
            if (b16 == 10 || b16 == 13) {
                break;
            }
            i17++;
        }
        int i19 = this.f278622b;
        if (i17 - i19 >= 3) {
            byte[] bArr = this.f278621a;
            if (bArr[i19] == -17 && bArr[i19 + 1] == -69 && bArr[i19 + 2] == -65) {
                this.f278622b = i19 + 3;
            }
        }
        byte[] bArr2 = this.f278621a;
        int i26 = this.f278622b;
        String str = new String(bArr2, i26, i17 - i26);
        this.f278622b = i17;
        int i27 = this.f278623c;
        if (i17 == i27) {
            return str;
        }
        byte[] bArr3 = this.f278621a;
        if (bArr3[i17] == 13) {
            int i28 = i17 + 1;
            this.f278622b = i28;
            if (i28 == i27) {
                return str;
            }
        }
        int i29 = this.f278622b;
        if (bArr3[i29] == 10) {
            this.f278622b = i29 + 1;
        }
        return str;
    }

    public int e() {
        byte[] bArr = this.f278621a;
        int i16 = this.f278622b;
        int i17 = i16 + 1;
        int i18 = i17 + 1;
        int i19 = (bArr[i16] & 255) | ((bArr[i17] & 255) << 8);
        int i26 = i18 + 1;
        int i27 = i19 | ((bArr[i18] & 255) << 16);
        this.f278622b = i26 + 1;
        return ((bArr[i26] & 255) << 24) | i27;
    }

    public long f() {
        byte[] bArr = this.f278621a;
        long j16 = bArr[r1] & 255;
        int i16 = this.f278622b + 1 + 1 + 1;
        long j17 = j16 | ((bArr[r2] & 255) << 8) | ((bArr[r1] & 255) << 16);
        this.f278622b = i16 + 1;
        return j17 | ((bArr[i16] & 255) << 24);
    }

    public int g() {
        byte[] bArr = this.f278621a;
        int i16 = this.f278622b;
        int i17 = i16 + 1;
        int i18 = bArr[i16] & 255;
        this.f278622b = i17 + 1;
        return ((bArr[i17] & 255) << 8) | i18;
    }

    public long h() {
        byte[] bArr = this.f278621a;
        long j16 = (bArr[r1] & 255) << 56;
        int i16 = this.f278622b + 1 + 1 + 1;
        long j17 = j16 | ((bArr[r2] & 255) << 48) | ((bArr[r1] & 255) << 40);
        long j18 = j17 | ((bArr[i16] & 255) << 32);
        long j19 = j18 | ((bArr[r3] & 255) << 24);
        long j26 = j19 | ((bArr[r4] & 255) << 16);
        long j27 = j26 | ((bArr[r3] & 255) << 8);
        this.f278622b = i16 + 1 + 1 + 1 + 1 + 1;
        return j27 | (bArr[r4] & 255);
    }

    public String i() {
        int i16 = this.f278623c;
        int i17 = this.f278622b;
        if (i16 - i17 == 0) {
            return null;
        }
        while (i17 < this.f278623c && this.f278621a[i17] != 0) {
            i17++;
        }
        byte[] bArr = this.f278621a;
        int i18 = this.f278622b;
        String str = new String(bArr, i18, i17 - i18);
        this.f278622b = i17;
        if (i17 < this.f278623c) {
            this.f278622b = i17 + 1;
        }
        return str;
    }

    public String j(int i16) {
        if (i16 == 0) {
            return "";
        }
        int i17 = this.f278622b;
        int i18 = (i17 + i16) - 1;
        String str = new String(this.f278621a, i17, (i18 >= this.f278623c || this.f278621a[i18] != 0) ? i16 : i16 - 1);
        this.f278622b += i16;
        return str;
    }

    public String k(int i16) {
        String str = new String(this.f278621a, this.f278622b, i16, Charset.forName(rv.f32703b));
        this.f278622b += i16;
        return str;
    }

    public int l() {
        return (m() << 21) | (m() << 14) | (m() << 7) | m();
    }

    public int m() {
        byte[] bArr = this.f278621a;
        int i16 = this.f278622b;
        this.f278622b = i16 + 1;
        return bArr[i16] & 255;
    }

    public long n() {
        byte[] bArr = this.f278621a;
        long j16 = (bArr[r1] & 255) << 24;
        int i16 = this.f278622b + 1 + 1 + 1;
        long j17 = j16 | ((bArr[r2] & 255) << 16) | ((bArr[r1] & 255) << 8);
        this.f278622b = i16 + 1;
        return j17 | (bArr[i16] & 255);
    }

    public int o() {
        byte[] bArr = this.f278621a;
        int i16 = this.f278622b;
        int i17 = i16 + 1;
        int i18 = i17 + 1;
        int i19 = ((bArr[i16] & 255) << 16) | ((bArr[i17] & 255) << 8);
        this.f278622b = i18 + 1;
        return (bArr[i18] & 255) | i19;
    }

    public int p() {
        int iC = c();
        if (iC >= 0) {
            return iC;
        }
        throw new IllegalStateException("Top bit not zero: " + iC);
    }

    public long q() {
        long jH = h();
        if (jH >= 0) {
            return jH;
        }
        throw new IllegalStateException("Top bit not zero: " + jH);
    }

    public int r() {
        byte[] bArr = this.f278621a;
        int i16 = this.f278622b;
        int i17 = i16 + 1;
        int i18 = (bArr[i16] & 255) << 8;
        this.f278622b = i17 + 1;
        return (bArr[i17] & 255) | i18;
    }

    public void s() {
        this.f278622b = 0;
        this.f278623c = 0;
    }

    public void t(int i16) {
        u(a() < i16 ? new byte[i16] : this.f278621a, i16);
    }

    public void u(byte[] bArr, int i16) {
        this.f278621a = bArr;
        this.f278623c = i16;
        this.f278622b = 0;
    }

    public void v(int i16) {
        a.a(i16 >= 0 && i16 <= this.f278621a.length);
        this.f278623c = i16;
    }

    public void w(int i16) {
        if (i16 >= 0) {
            int i17 = this.f278623c;
        }
        a.a(i16 >= 0 && i16 <= this.f278623c);
        this.f278622b = i16;
    }

    public void x(int i16) {
        w(this.f278622b + i16);
    }

    public p(byte[] bArr) {
        this.f278621a = bArr;
        this.f278623c = bArr.length;
    }

    public p(byte[] bArr, int i16) {
        this.f278621a = bArr;
        this.f278623c = i16;
    }
}
