package j9;

/* loaded from: classes15.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public byte[] f278624a;

    /* renamed from: b, reason: collision with root package name */
    public int f278625b;

    /* renamed from: c, reason: collision with root package name */
    public int f278626c;

    /* renamed from: d, reason: collision with root package name */
    public int f278627d = 0;

    public q(byte[] bArr, int i16, int i17) {
        this.f278624a = bArr;
        this.f278626c = i16;
        this.f278625b = i17;
        a();
    }

    public final void a() {
        int i16;
        int i17 = this.f278626c;
        a.d(i17 >= 0 && (i17 < (i16 = this.f278625b) || (i17 == i16 && this.f278627d == 0)));
    }

    public boolean b(int i16) {
        int i17 = this.f278626c;
        int i18 = i16 / 8;
        int i19 = i17 + i18;
        int i26 = (this.f278627d + i16) - (i18 * 8);
        if (i26 > 7) {
            i19++;
            i26 -= 8;
        }
        while (true) {
            i17++;
            if (i17 > i19 || i19 >= this.f278625b) {
                break;
            }
            if (h(i17)) {
                i19++;
                i17 += 2;
            }
        }
        int i27 = this.f278625b;
        if (i19 >= i27) {
            return i19 == i27 && i26 == 0;
        }
        return true;
    }

    public boolean c() {
        int i16 = this.f278626c;
        int i17 = this.f278627d;
        int i18 = 0;
        while (this.f278626c < this.f278625b && !d()) {
            i18++;
        }
        boolean z16 = this.f278626c == this.f278625b;
        this.f278626c = i16;
        this.f278627d = i17;
        return !z16 && b((i18 * 2) + 1);
    }

    public boolean d() {
        boolean z16 = (this.f278624a[this.f278626c] & (128 >> this.f278627d)) != 0;
        i();
        return z16;
    }

    public int e(int i16) {
        int i17;
        this.f278627d += i16;
        int i18 = 0;
        while (true) {
            i17 = this.f278627d;
            if (i17 <= 8) {
                break;
            }
            int i19 = i17 - 8;
            this.f278627d = i19;
            byte[] bArr = this.f278624a;
            int i26 = this.f278626c;
            i18 |= (bArr[i26] & 255) << i19;
            if (!h(i26 + 1)) {
                i = 1;
            }
            this.f278626c = i26 + i;
        }
        byte[] bArr2 = this.f278624a;
        int i27 = this.f278626c;
        int i28 = ((-1) >>> (32 - i16)) & (i18 | ((bArr2[i27] & 255) >> (8 - i17)));
        if (i17 == 8) {
            this.f278627d = 0;
            this.f278626c = i27 + (h(i27 + 1) ? 2 : 1);
        }
        a();
        return i28;
    }

    public final int f() {
        int i16 = 0;
        while (!d()) {
            i16++;
        }
        return ((1 << i16) - 1) + (i16 > 0 ? e(i16) : 0);
    }

    public int g() {
        int iF = f();
        return (iF % 2 == 0 ? -1 : 1) * ((iF + 1) / 2);
    }

    public final boolean h(int i16) {
        if (2 <= i16 && i16 < this.f278625b) {
            byte[] bArr = this.f278624a;
            if (bArr[i16] == 3 && bArr[i16 - 2] == 0 && bArr[i16 - 1] == 0) {
                return true;
            }
        }
        return false;
    }

    public void i() {
        int i16 = this.f278627d + 1;
        this.f278627d = i16;
        if (i16 == 8) {
            this.f278627d = 0;
            int i17 = this.f278626c;
            this.f278626c = i17 + (h(i17 + 1) ? 2 : 1);
        }
        a();
    }

    public void j(int i16) {
        int i17 = this.f278626c;
        int i18 = i16 / 8;
        int i19 = i17 + i18;
        this.f278626c = i19;
        int i26 = this.f278627d + (i16 - (i18 * 8));
        this.f278627d = i26;
        if (i26 > 7) {
            this.f278626c = i19 + 1;
            this.f278627d = i26 - 8;
        }
        while (true) {
            i17++;
            if (i17 > this.f278626c) {
                a();
                return;
            } else if (h(i17)) {
                this.f278626c++;
                i17 += 2;
            }
        }
    }
}
