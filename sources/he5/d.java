package he5;

/* loaded from: classes15.dex */
public class d extends m0 {

    /* renamed from: e, reason: collision with root package name */
    public final int f260951e;

    /* renamed from: f, reason: collision with root package name */
    public final int[][] f260952f;

    /* renamed from: g, reason: collision with root package name */
    public final int[][] f260953g;

    /* renamed from: h, reason: collision with root package name */
    public final int[][] f260954h;

    public d(int i16, int i17, int[][] iArr, int[][] iArr2, int[][] iArr3) {
        super(i16);
        this.f260951e = i17;
        this.f260952f = iArr;
        this.f260953g = iArr2;
        this.f260954h = iArr3;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(d dVar) {
        int i16 = dVar.f260951e;
        int i17 = this.f260951e;
        if (i17 != i16) {
            return je5.c.f(i17, i16);
        }
        int[][] iArr = this.f260952f;
        int length = iArr.length;
        int[][] iArr2 = this.f260953g;
        int length2 = iArr2.length;
        int[][] iArr3 = this.f260954h;
        int length3 = iArr3.length;
        int[][] iArr4 = dVar.f260952f;
        int length4 = iArr4.length;
        int[][] iArr5 = dVar.f260953g;
        int length5 = iArr5.length;
        int[][] iArr6 = dVar.f260954h;
        int length6 = iArr6.length;
        if (length != length4) {
            return je5.c.c(length, length4);
        }
        if (length2 != length5) {
            return je5.c.c(length2, length5);
        }
        if (length3 != length6) {
            return je5.c.c(length3, length6);
        }
        for (int i18 = 0; i18 < length; i18++) {
            int[] iArr7 = iArr[i18];
            int i19 = iArr7[0];
            int i26 = iArr7[1];
            int[] iArr8 = iArr4[i18];
            int i27 = iArr8[0];
            int i28 = iArr8[1];
            if (i19 != i27) {
                return je5.c.f(i19, i27);
            }
            if (i26 != i28) {
                return je5.c.c(i26, i28);
            }
        }
        for (int i29 = 0; i29 < length2; i29++) {
            int[] iArr9 = iArr2[i29];
            int i36 = iArr9[0];
            int i37 = iArr9[1];
            int[] iArr10 = iArr5[i29];
            int i38 = iArr10[0];
            int i39 = iArr10[1];
            if (i36 != i38) {
                return je5.c.f(i36, i38);
            }
            if (i37 != i39) {
                return je5.c.c(i37, i39);
            }
        }
        for (int i46 = 0; i46 < length3; i46++) {
            int[] iArr11 = iArr3[i46];
            int i47 = iArr11[0];
            int i48 = iArr11[1];
            int[] iArr12 = iArr6[i46];
            int i49 = iArr12[0];
            int i56 = iArr12[1];
            if (i47 != i49) {
                return je5.c.f(i47, i49);
            }
            if (i48 != i56) {
                return je5.c.c(i48, i56);
            }
        }
        return 0;
    }

    @Override // he5.m0
    public boolean equals(Object obj) {
        return (obj instanceof d) && compareTo((d) obj) == 0;
    }

    @Override // he5.m0
    public int hashCode() {
        return je5.e.a(Integer.valueOf(this.f260951e), this.f260952f, this.f260953g, this.f260954h);
    }
}
