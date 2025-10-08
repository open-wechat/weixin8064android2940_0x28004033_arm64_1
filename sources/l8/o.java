package l8;

/* loaded from: classes15.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f296531a;

    /* renamed from: b, reason: collision with root package name */
    public final int f296532b;

    /* renamed from: c, reason: collision with root package name */
    public int f296533c;

    /* renamed from: d, reason: collision with root package name */
    public int f296534d;

    public o(byte[] bArr) {
        this.f296531a = bArr;
        this.f296532b = bArr.length;
    }

    public boolean a() {
        boolean z16 = (((this.f296531a[this.f296533c] & 255) >> this.f296534d) & 1) == 1;
        c(1);
        return z16;
    }

    public int b(int i16) {
        int i17 = this.f296533c;
        int iMin = Math.min(i16, 8 - this.f296534d);
        int i18 = i17 + 1;
        byte[] bArr = this.f296531a;
        int i19 = ((bArr[i17] & 255) >> this.f296534d) & (255 >> (8 - iMin));
        while (iMin < i16) {
            i19 |= (bArr[i18] & 255) << iMin;
            iMin += 8;
            i18++;
        }
        int i26 = i19 & ((-1) >>> (32 - i16));
        c(i16);
        return i26;
    }

    public void c(int i16) {
        int i17;
        int i18 = i16 / 8;
        int i19 = this.f296533c + i18;
        this.f296533c = i19;
        int i26 = this.f296534d + (i16 - (i18 * 8));
        this.f296534d = i26;
        boolean z16 = true;
        if (i26 > 7) {
            this.f296533c = i19 + 1;
            this.f296534d = i26 - 8;
        }
        int i27 = this.f296533c;
        if (i27 < 0 || (i27 >= (i17 = this.f296532b) && (i27 != i17 || this.f296534d != 0))) {
            z16 = false;
        }
        j9.a.d(z16);
    }
}
