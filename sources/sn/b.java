package sn;

/* loaded from: classes13.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public int f357559a = 0;

    /* renamed from: b, reason: collision with root package name */
    public int f357560b = 0;

    /* renamed from: c, reason: collision with root package name */
    public byte[] f357561c = null;

    /* renamed from: d, reason: collision with root package name */
    public int f357562d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f357563e = 0;

    public int a() {
        int i16 = this.f357562d;
        int i17 = this.f357563e;
        if (i16 == i17) {
            return 0;
        }
        if (i16 < i17) {
            this.f357560b = i17 - i16;
        } else if (i16 > i17) {
            this.f357560b = (i17 + this.f357559a) - i16;
        }
        return this.f357560b;
    }

    public int b(byte[] bArr, int i16) {
        int i17 = -1;
        if (i16 > 0 && i16 <= a() && bArr != null) {
            int i18 = this.f357562d;
            int i19 = this.f357563e;
            if (i18 == i19) {
                return -1;
            }
            i17 = 0;
            if (i18 < i19) {
                System.arraycopy(this.f357561c, i18, bArr, 0, i16);
                this.f357562d += i16;
            } else {
                int i26 = this.f357559a;
                if (i16 <= i26 - i18) {
                    System.arraycopy(this.f357561c, i18, bArr, 0, i16);
                    this.f357562d += i16;
                } else {
                    System.arraycopy(this.f357561c, i18, bArr, 0, i26 - i18);
                    byte[] bArr2 = this.f357561c;
                    int i27 = this.f357559a;
                    int i28 = this.f357562d;
                    System.arraycopy(bArr2, 0, bArr, i27 - i28, i16 - (i27 - i28));
                    this.f357562d = i16 - (this.f357559a - this.f357562d);
                }
            }
        }
        return i17;
    }
}
