package j9;

/* loaded from: classes15.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public byte[] f278617a;

    /* renamed from: b, reason: collision with root package name */
    public int f278618b;

    /* renamed from: c, reason: collision with root package name */
    public int f278619c;

    /* renamed from: d, reason: collision with root package name */
    public int f278620d;

    public o(byte[] bArr, int i16) {
        this.f278617a = bArr;
        this.f278620d = i16;
    }

    public final void a() {
        int i16;
        int i17 = this.f278618b;
        a.d(i17 >= 0 && (i17 < (i16 = this.f278620d) || (i17 == i16 && this.f278619c == 0)));
    }

    public int b() {
        return ((this.f278620d - this.f278618b) * 8) - this.f278619c;
    }

    public boolean c() {
        byte[] bArr = this.f278617a;
        int i16 = this.f278618b;
        byte b16 = bArr[i16];
        int i17 = this.f278619c;
        boolean z16 = (b16 & (128 >> i17)) != 0;
        int i18 = i17 + 1;
        this.f278619c = i18;
        if (i18 == 8) {
            this.f278619c = 0;
            this.f278618b = i16 + 1;
        }
        a();
        return z16;
    }

    public int d(int i16) {
        int i17;
        if (i16 == 0) {
            return 0;
        }
        this.f278619c += i16;
        int i18 = 0;
        while (true) {
            i17 = this.f278619c;
            if (i17 <= 8) {
                break;
            }
            int i19 = i17 - 8;
            this.f278619c = i19;
            byte[] bArr = this.f278617a;
            int i26 = this.f278618b;
            this.f278618b = i26 + 1;
            i18 |= (bArr[i26] & 255) << i19;
        }
        byte[] bArr2 = this.f278617a;
        int i27 = this.f278618b;
        int i28 = ((-1) >>> (32 - i16)) & (i18 | ((bArr2[i27] & 255) >> (8 - i17)));
        if (i17 == 8) {
            this.f278619c = 0;
            this.f278618b = i27 + 1;
        }
        a();
        return i28;
    }

    public void e(int i16) {
        int i17 = i16 / 8;
        this.f278618b = i17;
        this.f278619c = i16 - (i17 * 8);
        a();
    }

    public void f(int i16) {
        int i17 = i16 / 8;
        int i18 = this.f278618b + i17;
        this.f278618b = i18;
        int i19 = this.f278619c + (i16 - (i17 * 8));
        this.f278619c = i19;
        if (i19 > 7) {
            this.f278618b = i18 + 1;
            this.f278619c = i19 - 8;
        }
        a();
    }
}
