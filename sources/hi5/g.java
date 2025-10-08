package hi5;

import java.io.Serializable;

/* loaded from: classes12.dex */
public final class g extends e implements Serializable {

    /* renamed from: f, reason: collision with root package name */
    public int f262036f;

    /* renamed from: g, reason: collision with root package name */
    public int f262037g;

    /* renamed from: h, reason: collision with root package name */
    public int f262038h;

    /* renamed from: i, reason: collision with root package name */
    public int f262039i;

    /* renamed from: m, reason: collision with root package name */
    public int f262040m;

    /* renamed from: n, reason: collision with root package name */
    public int f262041n;

    public g(int i16, int i17) {
        int i18 = ~i16;
        this.f262036f = i16;
        this.f262037g = i17;
        this.f262038h = 0;
        this.f262039i = 0;
        this.f262040m = i18;
        this.f262041n = (i16 << 10) ^ (i17 >>> 4);
        if (!(((((i16 | i17) | 0) | 0) | i18) != 0)) {
            throw new IllegalArgumentException("Initial state must have at least one non-zero element.".toString());
        }
        for (int i19 = 0; i19 < 64; i19++) {
            c();
        }
    }

    @Override // hi5.e
    public int a(int i16) {
        return ((-i16) >> 31) & (c() >>> (32 - i16));
    }

    @Override // hi5.e
    public int c() {
        int i16 = this.f262036f;
        int i17 = i16 ^ (i16 >>> 2);
        this.f262036f = this.f262037g;
        this.f262037g = this.f262038h;
        this.f262038h = this.f262039i;
        int i18 = this.f262040m;
        this.f262039i = i18;
        int i19 = ((i17 ^ (i17 << 1)) ^ i18) ^ (i18 << 4);
        this.f262040m = i19;
        int i26 = this.f262041n + 362437;
        this.f262041n = i26;
        return i19 + i26;
    }
}
