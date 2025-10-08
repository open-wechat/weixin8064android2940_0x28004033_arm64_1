package dw0;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes11.dex */
public class g0 {

    /* renamed from: a, reason: collision with root package name */
    public short[] f216612a;

    /* renamed from: b, reason: collision with root package name */
    public short[] f216613b;

    /* renamed from: c, reason: collision with root package name */
    public short[] f216614c;

    /* renamed from: e, reason: collision with root package name */
    public int f216616e;

    /* renamed from: f, reason: collision with root package name */
    public int f216617f;

    /* renamed from: g, reason: collision with root package name */
    public int f216618g;

    /* renamed from: h, reason: collision with root package name */
    public int f216619h;

    /* renamed from: i, reason: collision with root package name */
    public int f216620i;

    /* renamed from: j, reason: collision with root package name */
    public int f216621j;

    /* renamed from: k, reason: collision with root package name */
    public int f216622k;

    /* renamed from: l, reason: collision with root package name */
    public int f216623l;

    /* renamed from: m, reason: collision with root package name */
    public int f216624m;

    /* renamed from: n, reason: collision with root package name */
    public int f216625n;

    /* renamed from: p, reason: collision with root package name */
    public int f216627p;

    /* renamed from: q, reason: collision with root package name */
    public int f216628q;

    /* renamed from: r, reason: collision with root package name */
    public int f216629r;

    /* renamed from: o, reason: collision with root package name */
    public int f216626o = 0;

    /* renamed from: d, reason: collision with root package name */
    public float f216615d = 1.0f;

    public g0(int i16, int i17) {
        this.f216621j = i16 / 400;
        int i18 = i16 / 65;
        this.f216622k = i18;
        int i19 = i18 * 2;
        this.f216623l = i19;
        this.f216617f = i19;
        int i26 = i19 * i17;
        this.f216612a = new short[i26];
        this.f216618g = i19;
        this.f216613b = new short[i26];
        this.f216614c = new short[i19];
        this.f216625n = i16;
        this.f216616e = i17;
    }

    public final void a(short[] sArr, int i16, int i17) {
        int i18 = this.f216623l / i17;
        int i19 = this.f216616e;
        int i26 = i17 * i19;
        int i27 = i16 * i19;
        for (int i28 = 0; i28 < i18; i28++) {
            int i29 = 0;
            for (int i36 = 0; i36 < i26; i36++) {
                i29 += sArr[(i28 * i26) + i27 + i36];
            }
            this.f216614c[i28] = (short) (i29 / i26);
        }
    }

    public final void b(int i16) {
        int i17 = this.f216620i + i16;
        int i18 = this.f216618g;
        if (i17 > i18) {
            int i19 = i18 + (i18 >> 1) + i16;
            this.f216618g = i19;
            short[] sArr = this.f216613b;
            int i26 = i19 * this.f216616e;
            short[] sArr2 = new short[i26];
            System.arraycopy(sArr, 0, sArr2, 0, Math.min(sArr.length, i26));
            this.f216613b = sArr2;
        }
    }

    public final int c(short[] sArr, int i16, int i17, int i18) {
        int i19 = i16 * this.f216616e;
        int i26 = 255;
        int i27 = 1;
        int i28 = 0;
        int i29 = 0;
        while (i17 <= i18) {
            int i36 = 0;
            for (int i37 = 0; i37 < i17; i37++) {
                short s16 = sArr[i19 + i37];
                short s17 = sArr[i19 + i17 + i37];
                i36 += s16 >= s17 ? s16 - s17 : s17 - s16;
            }
            if (i36 * i28 < i27 * i17) {
                i28 = i17;
                i27 = i36;
            }
            if (i36 * i26 > i29 * i17) {
                i26 = i17;
                i29 = i36;
            }
            i17++;
        }
        this.f216628q = i27 / i28;
        this.f216629r = i29 / i26;
        return i28;
    }

    public void d() {
        int i16;
        int i17 = this.f216619h;
        int i18 = this.f216620i + ((int) ((i17 / this.f216615d) + 0 + 0.5f));
        int i19 = (this.f216623l * 2) + i17;
        int i26 = i17 + i19;
        int i27 = this.f216617f;
        if (i26 > i27) {
            int i28 = i27 + (i27 >> 1) + i19;
            this.f216617f = i28;
            short[] sArr = this.f216612a;
            int i29 = i28 * this.f216616e;
            short[] sArr2 = new short[i29];
            System.arraycopy(sArr, 0, sArr2, 0, Math.min(sArr.length, i29));
            this.f216612a = sArr2;
        }
        int i36 = 0;
        while (true) {
            i16 = this.f216623l * 2;
            int i37 = this.f216616e;
            if (i36 >= i16 * i37) {
                break;
            }
            this.f216612a[(i37 * i17) + i36] = 0;
            i36++;
        }
        this.f216619h += i16;
        f();
        if (this.f216620i > i18) {
            this.f216620i = i18;
        }
        this.f216619h = 0;
        this.f216624m = 0;
    }

    public final void e(int i16, int i17, short[] sArr, int i18, short[] sArr2, int i19, short[] sArr3, int i26) {
        for (int i27 = 0; i27 < i17; i27++) {
            int i28 = (i18 * i17) + i27;
            int i29 = (i26 * i17) + i27;
            int i36 = (i19 * i17) + i27;
            for (int i37 = 0; i37 < i16; i37++) {
                sArr[i28] = (short) (((sArr2[i36] * (i16 - i37)) + (sArr3[i29] * i37)) / i16);
                i28 += i17;
                i36 += i17;
                i29 += i17;
            }
        }
    }

    public final void f() {
        int iC;
        int i16;
        int i17;
        float f16 = this.f216615d;
        double d16 = f16;
        int i18 = 0;
        if (d16 <= 1.00001d && d16 >= 0.99999d) {
            short[] sArr = this.f216612a;
            int i19 = this.f216619h;
            b(i19);
            short[] sArr2 = this.f216613b;
            int i26 = this.f216620i;
            int i27 = this.f216616e;
            System.arraycopy(sArr, 0 * i27, sArr2, i26 * i27, i27 * i19);
            this.f216620i += i19;
            this.f216619h = 0;
            return;
        }
        int i28 = this.f216619h;
        if (i28 < this.f216623l) {
            return;
        }
        int i29 = 0;
        while (true) {
            int i36 = this.f216624m;
            if (i36 > 0) {
                int i37 = this.f216623l;
                if (i36 > i37) {
                    i36 = i37;
                }
                short[] sArr3 = this.f216612a;
                b(i36);
                short[] sArr4 = this.f216613b;
                int i38 = this.f216620i;
                int i39 = this.f216616e;
                System.arraycopy(sArr3, i29 * i39, sArr4, i38 * i39, i39 * i36);
                this.f216620i += i36;
                this.f216624m -= i36;
                i29 += i36;
            } else {
                short[] sArr5 = this.f216612a;
                int i46 = this.f216625n;
                int i47 = i46 > 4000 ? i46 / 4000 : 1;
                if (this.f216616e == 1 && i47 == 1) {
                    iC = c(sArr5, i29, this.f216621j, this.f216622k);
                } else {
                    a(sArr5, i29, i47);
                    int iC2 = c(this.f216614c, i18, this.f216621j / i47, this.f216622k / i47);
                    if (i47 != 1) {
                        int i48 = iC2 * i47;
                        int i49 = i47 << 2;
                        int i56 = i48 - i49;
                        int i57 = i48 + i49;
                        int i58 = this.f216621j;
                        if (i56 < i58) {
                            i56 = i58;
                        }
                        int i59 = this.f216622k;
                        if (i57 > i59) {
                            i57 = i59;
                        }
                        if (this.f216616e == 1) {
                            iC = c(sArr5, i29, i56, i57);
                        } else {
                            a(sArr5, i29, 1);
                            iC = c(this.f216614c, i18, i56, i57);
                        }
                    } else {
                        iC = iC2;
                    }
                }
                int i66 = this.f216628q;
                int i67 = ((i66 == 0 || this.f216626o == 0 || this.f216629r > i66 * 3 || i66 * 2 <= this.f216627p * 3) ? i18 : 1) != 0 ? this.f216626o : iC;
                this.f216627p = i66;
                this.f216626o = iC;
                if (d16 > 1.0d) {
                    short[] sArr6 = this.f216612a;
                    if (f16 >= 2.0f) {
                        i17 = (int) (i67 / (f16 - 1.0f));
                    } else {
                        this.f216624m = (int) ((i67 * (2.0f - f16)) / (f16 - 1.0f));
                        i17 = i67;
                    }
                    b(i17);
                    int i68 = i17;
                    e(i17, this.f216616e, this.f216613b, this.f216620i, sArr6, i29, sArr6, i29 + i67);
                    this.f216620i += i68;
                    i29 += i67 + i68;
                } else {
                    int i69 = i67;
                    short[] sArr7 = this.f216612a;
                    if (f16 < 0.5f) {
                        i16 = (int) ((i69 * f16) / (1.0f - f16));
                    } else {
                        this.f216624m = (int) ((i69 * ((2.0f * f16) - 1.0f)) / (1.0f - f16));
                        i16 = i69;
                    }
                    int i76 = i69 + i16;
                    b(i76);
                    short[] sArr8 = this.f216613b;
                    int i77 = this.f216620i;
                    int i78 = this.f216616e;
                    System.arraycopy(sArr7, i29 * i78, sArr8, i77 * i78, i78 * i69);
                    e(i16, this.f216616e, this.f216613b, this.f216620i + i69, sArr7, i29 + i69, sArr7, i29);
                    this.f216620i += i76;
                    i29 += i16;
                }
            }
            if (this.f216623l + i29 > i28) {
                int i79 = this.f216619h - i29;
                short[] sArr9 = this.f216612a;
                int i86 = this.f216616e;
                System.arraycopy(sArr9, i29 * i86, sArr9, 0 * i86, i86 * i79);
                this.f216619h = i79;
                return;
            }
            i18 = 0;
        }
    }

    public int g(short[] sArr, int i16) {
        int i17;
        int i18 = this.f216620i;
        if (i18 == 0) {
            return 0;
        }
        if (i18 > i16) {
            i17 = i18 - i16;
        } else {
            i16 = i18;
            i17 = 0;
        }
        short[] sArr2 = this.f216613b;
        int i19 = this.f216616e;
        int i26 = 0 * i19;
        System.arraycopy(sArr2, i26, sArr, i26, i19 * i16);
        short[] sArr3 = this.f216613b;
        int i27 = this.f216616e;
        System.arraycopy(sArr3, i16 * i27, sArr3, 0 * i27, i27 * i17);
        this.f216620i = i17;
        return i16;
    }

    public int h() {
        return this.f216620i;
    }

    public void i(byte[] bArr, int i16) {
        int i17 = this.f216616e;
        int i18 = i16 / (i17 * 2);
        int i19 = this.f216619h + i18;
        int i26 = this.f216617f;
        if (i19 > i26) {
            int i27 = i26 + (i26 >> 1) + i18;
            this.f216617f = i27;
            short[] sArr = this.f216612a;
            int i28 = i27 * i17;
            short[] sArr2 = new short[i28];
            System.arraycopy(sArr, 0, sArr2, 0, Math.min(sArr.length, i28));
            this.f216612a = sArr2;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.nativeOrder());
        byteBufferWrap.asShortBuffer().get(this.f216612a, this.f216619h * this.f216616e, i16 / 2);
        this.f216619h += i18;
        f();
    }
}
