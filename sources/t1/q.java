package t1;

/* loaded from: classes12.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public int f360171a;

    /* renamed from: b, reason: collision with root package name */
    public int[] f360172b = new int[16];

    /* renamed from: c, reason: collision with root package name */
    public int[] f360173c = new int[16];

    /* renamed from: d, reason: collision with root package name */
    public int[] f360174d;

    /* renamed from: e, reason: collision with root package name */
    public int f360175e;

    public q() {
        int[] iArr = new int[16];
        int i16 = 0;
        while (i16 < 16) {
            int i17 = i16 + 1;
            iArr[i16] = i17;
            i16 = i17;
        }
        this.f360174d = iArr;
    }

    public final int a(int i16) {
        int i17 = this.f360171a + 1;
        int[] iArr = this.f360172b;
        int length = iArr.length;
        if (i17 > length) {
            int i18 = length * 2;
            int[] iArr2 = new int[i18];
            int[] iArr3 = new int[i18];
            ph5.v.m(iArr, iArr2, 0, 0, 0, 14, null);
            ph5.v.m(this.f360173c, iArr3, 0, 0, 0, 14, null);
            this.f360172b = iArr2;
            this.f360173c = iArr3;
        }
        int i19 = this.f360171a;
        this.f360171a = i19 + 1;
        int length2 = this.f360174d.length;
        if (this.f360175e >= length2) {
            int i26 = length2 * 2;
            int[] iArr4 = new int[i26];
            int i27 = 0;
            while (i27 < i26) {
                int i28 = i27 + 1;
                iArr4[i27] = i28;
                i27 = i28;
            }
            ph5.v.m(this.f360174d, iArr4, 0, 0, 0, 14, null);
            this.f360174d = iArr4;
        }
        int i29 = this.f360175e;
        int[] iArr5 = this.f360174d;
        this.f360175e = iArr5[i29];
        int[] iArr6 = this.f360172b;
        iArr6[i19] = i16;
        this.f360173c[i19] = i29;
        iArr5[i29] = i19;
        int i36 = iArr6[i19];
        while (i19 > 0) {
            int i37 = ((i19 + 1) >> 1) - 1;
            if (iArr6[i37] <= i36) {
                break;
            }
            b(i37, i19);
            i19 = i37;
        }
        return i29;
    }

    public final void b(int i16, int i17) {
        int[] iArr = this.f360172b;
        int[] iArr2 = this.f360173c;
        int[] iArr3 = this.f360174d;
        int i18 = iArr[i16];
        iArr[i16] = iArr[i17];
        iArr[i17] = i18;
        int i19 = iArr2[i16];
        iArr2[i16] = iArr2[i17];
        iArr2[i17] = i19;
        iArr3[iArr2[i16]] = i16;
        iArr3[iArr2[i17]] = i17;
    }
}
