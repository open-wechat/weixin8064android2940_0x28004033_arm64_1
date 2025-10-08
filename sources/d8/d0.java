package d8;

import java.util.Arrays;

/* loaded from: classes15.dex */
public final class d0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f208715a;

    /* renamed from: b, reason: collision with root package name */
    public final int f208716b;

    /* renamed from: c, reason: collision with root package name */
    public final int f208717c;

    /* renamed from: d, reason: collision with root package name */
    public final int f208718d;

    /* renamed from: e, reason: collision with root package name */
    public final int f208719e;

    /* renamed from: f, reason: collision with root package name */
    public final short[] f208720f;

    /* renamed from: g, reason: collision with root package name */
    public int f208721g;

    /* renamed from: h, reason: collision with root package name */
    public short[] f208722h;

    /* renamed from: i, reason: collision with root package name */
    public int f208723i;

    /* renamed from: j, reason: collision with root package name */
    public short[] f208724j;

    /* renamed from: k, reason: collision with root package name */
    public int f208725k;

    /* renamed from: l, reason: collision with root package name */
    public short[] f208726l;

    /* renamed from: q, reason: collision with root package name */
    public int f208731q;

    /* renamed from: r, reason: collision with root package name */
    public int f208732r;

    /* renamed from: s, reason: collision with root package name */
    public int f208733s;

    /* renamed from: t, reason: collision with root package name */
    public int f208734t;

    /* renamed from: v, reason: collision with root package name */
    public int f208736v;

    /* renamed from: w, reason: collision with root package name */
    public int f208737w;

    /* renamed from: x, reason: collision with root package name */
    public int f208738x;

    /* renamed from: m, reason: collision with root package name */
    public int f208727m = 0;

    /* renamed from: n, reason: collision with root package name */
    public int f208728n = 0;

    /* renamed from: u, reason: collision with root package name */
    public int f208735u = 0;

    /* renamed from: o, reason: collision with root package name */
    public float f208729o = 1.0f;

    /* renamed from: p, reason: collision with root package name */
    public float f208730p = 1.0f;

    public d0(int i16, int i17) {
        this.f208715a = i16;
        this.f208716b = i17;
        this.f208717c = i16 / 400;
        int i18 = i16 / 65;
        this.f208718d = i18;
        int i19 = i18 * 2;
        this.f208719e = i19;
        this.f208720f = new short[i19];
        this.f208721g = i19;
        this.f208722h = new short[i19 * i17];
        this.f208723i = i19;
        this.f208724j = new short[i19 * i17];
        this.f208725k = i19;
        this.f208726l = new short[i19 * i17];
    }

    public static void d(int i16, int i17, short[] sArr, int i18, short[] sArr2, int i19, short[] sArr3, int i26) {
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

    public final void a(short[] sArr, int i16, int i17) {
        int i18 = this.f208719e / i17;
        int i19 = this.f208716b;
        int i26 = i17 * i19;
        int i27 = i16 * i19;
        for (int i28 = 0; i28 < i18; i28++) {
            int i29 = 0;
            for (int i36 = 0; i36 < i26; i36++) {
                i29 += sArr[(i28 * i26) + i27 + i36];
            }
            this.f208720f[i28] = (short) (i29 / i26);
        }
    }

    public final void b(int i16) {
        int i17 = this.f208732r + i16;
        int i18 = this.f208723i;
        if (i17 > i18) {
            int i19 = i18 + (i18 / 2) + i16;
            this.f208723i = i19;
            this.f208724j = Arrays.copyOf(this.f208724j, i19 * this.f208716b);
        }
    }

    public final int c(short[] sArr, int i16, int i17, int i18) {
        int i19 = i16 * this.f208716b;
        int i26 = 255;
        int i27 = 1;
        int i28 = 0;
        int i29 = 0;
        while (i17 <= i18) {
            int iAbs = 0;
            for (int i36 = 0; i36 < i17; i36++) {
                iAbs += Math.abs(sArr[i19 + i36] - sArr[(i19 + i17) + i36]);
            }
            if (iAbs * i28 < i27 * i17) {
                i28 = i17;
                i27 = iAbs;
            }
            if (iAbs * i26 > i29 * i17) {
                i26 = i17;
                i29 = iAbs;
            }
            i17++;
        }
        this.f208737w = i27 / i28;
        this.f208738x = i29 / i26;
        return i28;
    }

    public final void e() {
        int i16;
        int i17;
        int iC;
        int i18;
        int i19;
        float f16;
        int i26;
        int i27;
        int i28;
        int i29;
        int i36;
        int i37 = this.f208732r;
        float f17 = this.f208729o / this.f208730p;
        double d16 = f17;
        int i38 = this.f208715a;
        int i39 = this.f208716b;
        if (d16 > 1.00001d || d16 < 0.99999d) {
            int i46 = this.f208731q;
            int i47 = this.f208719e;
            if (i46 >= i47) {
                int i48 = 0;
                while (true) {
                    int i49 = this.f208734t;
                    if (i49 > 0) {
                        int iMin = Math.min(i47, i49);
                        short[] sArr = this.f208722h;
                        b(iMin);
                        System.arraycopy(sArr, i48 * i39, this.f208724j, this.f208732r * i39, i39 * iMin);
                        this.f208732r += iMin;
                        this.f208734t -= iMin;
                        i48 += iMin;
                        i17 = i37;
                        i16 = i38;
                    } else {
                        short[] sArr2 = this.f208722h;
                        int i56 = i38 > 4000 ? i38 / 4000 : 1;
                        int i57 = this.f208718d;
                        int i58 = this.f208717c;
                        if (i39 == 1 && i56 == 1) {
                            iC = c(sArr2, i48, i58, i57);
                            i17 = i37;
                            i16 = i38;
                        } else {
                            a(sArr2, i48, i56);
                            i16 = i38;
                            short[] sArr3 = this.f208720f;
                            i17 = i37;
                            int iC2 = c(sArr3, 0, i58 / i56, i57 / i56);
                            if (i56 != 1) {
                                int i59 = iC2 * i56;
                                int i66 = i56 * 4;
                                int i67 = i59 - i66;
                                int i68 = i59 + i66;
                                if (i67 >= i58) {
                                    i58 = i67;
                                }
                                if (i68 <= i57) {
                                    i57 = i68;
                                }
                                if (i39 == 1) {
                                    iC = c(sArr2, i48, i58, i57);
                                } else {
                                    a(sArr2, i48, 1);
                                    iC = c(sArr3, 0, i58, i57);
                                }
                            } else {
                                iC = iC2;
                            }
                        }
                        int i69 = this.f208737w;
                        int i76 = i69 != 0 && this.f208735u != 0 && this.f208738x <= i69 * 3 && i69 * 2 > this.f208736v * 3 ? this.f208735u : iC;
                        this.f208736v = i69;
                        this.f208735u = iC;
                        if (d16 > 1.0d) {
                            short[] sArr4 = this.f208722h;
                            if (f17 >= 2.0f) {
                                i19 = (int) (i76 / (f17 - 1.0f));
                            } else {
                                this.f208734t = (int) ((i76 * (2.0f - f17)) / (f17 - 1.0f));
                                i19 = i76;
                            }
                            b(i19);
                            int i77 = i48;
                            d(i19, this.f208716b, this.f208724j, this.f208732r, sArr4, i77, sArr4, i48 + i76);
                            this.f208732r += i19;
                            i48 = i77 + i76 + i19;
                        } else {
                            int i78 = i48;
                            short[] sArr5 = this.f208722h;
                            if (f17 < 0.5f) {
                                i18 = (int) ((i76 * f17) / (1.0f - f17));
                            } else {
                                this.f208734t = (int) ((i76 * ((2.0f * f17) - 1.0f)) / (1.0f - f17));
                                i18 = i76;
                            }
                            int i79 = i76 + i18;
                            b(i79);
                            System.arraycopy(sArr5, i78 * i39, this.f208724j, this.f208732r * i39, i39 * i76);
                            d(i18, this.f208716b, this.f208724j, this.f208732r + i76, sArr5, i78 + i76, sArr5, i78);
                            this.f208732r += i79;
                            i48 = i78 + i18;
                        }
                    }
                    if (i48 + i47 > i46) {
                        break;
                    }
                    i38 = i16;
                    i37 = i17;
                }
                int i86 = this.f208731q - i48;
                short[] sArr6 = this.f208722h;
                System.arraycopy(sArr6, i48 * i39, sArr6, 0, i39 * i86);
                this.f208731q = i86;
            }
            f16 = this.f208730p;
            if (f16 != 1.0f || this.f208732r == (i26 = i17)) {
            }
            int i87 = i16;
            int i88 = (int) (i87 / f16);
            while (true) {
                if (i88 <= 16384 && i87 <= 16384) {
                    break;
                }
                i88 /= 2;
                i87 /= 2;
            }
            int i89 = this.f208732r - i26;
            int i96 = this.f208733s + i89;
            int i97 = this.f208725k;
            if (i96 > i97) {
                int i98 = i97 + (i97 / 2) + i89;
                this.f208725k = i98;
                this.f208726l = Arrays.copyOf(this.f208726l, i98 * i39);
            }
            System.arraycopy(this.f208724j, i26 * i39, this.f208726l, this.f208733s * i39, i39 * i89);
            this.f208732r = i26;
            this.f208733s += i89;
            int i99 = 0;
            while (true) {
                i27 = this.f208733s;
                i28 = i27 - 1;
                if (i99 >= i28) {
                    break;
                }
                while (true) {
                    i29 = this.f208727m + 1;
                    int i100 = i29 * i88;
                    i36 = this.f208728n;
                    if (i100 <= i36 * i87) {
                        break;
                    }
                    b(1);
                    for (int i101 = 0; i101 < i39; i101++) {
                        short[] sArr7 = this.f208724j;
                        int i102 = (this.f208732r * i39) + i101;
                        short[] sArr8 = this.f208726l;
                        int i103 = (i99 * i39) + i101;
                        short s16 = sArr8[i103];
                        short s17 = sArr8[i103 + i39];
                        int i104 = this.f208728n * i87;
                        int i105 = this.f208727m;
                        int i106 = i105 * i88;
                        int i107 = (i105 + 1) * i88;
                        int i108 = i107 - i104;
                        int i109 = i107 - i106;
                        sArr7[i102] = (short) (((s16 * i108) + ((i109 - i108) * s17)) / i109);
                    }
                    this.f208728n++;
                    this.f208732r++;
                }
                this.f208727m = i29;
                if (i29 == i87) {
                    this.f208727m = 0;
                    j9.a.d(i36 == i88);
                    this.f208728n = 0;
                }
                i99++;
            }
            if (i28 == 0) {
                return;
            }
            short[] sArr9 = this.f208726l;
            System.arraycopy(sArr9, i28 * i39, sArr9, 0, (i27 - i28) * i39);
            this.f208733s -= i28;
            return;
        }
        short[] sArr10 = this.f208722h;
        int i110 = this.f208731q;
        b(i110);
        System.arraycopy(sArr10, 0 * i39, this.f208724j, this.f208732r * i39, i39 * i110);
        this.f208732r += i110;
        this.f208731q = 0;
        i17 = i37;
        i16 = i38;
        f16 = this.f208730p;
        if (f16 != 1.0f) {
        }
    }
}
