package bj1;

import aj1.n0;

/* loaded from: classes10.dex */
public class e extends a {

    /* renamed from: i */
    public static final String f16432i;

    /* renamed from: m */
    public static final String f16433m;

    /* renamed from: n */
    public static final String f16434n;

    /* renamed from: g */
    public c f16435g;

    /* renamed from: h */
    public b f16436h;

    static {
        int i16 = n0.f3946a;
        f16432i = "00002a35-0000-1000-8000-00805f9b34fb";
        f16433m = "00002a36-0000-1000-8000-00805f9b34fb";
        f16434n = "00002a49-0000-1000-8000-00805f9b34fb";
    }

    public e() {
        this.f16426e = null;
        this.f16427f = 2;
        this.f16425d = 8L;
        this.f16435g = null;
    }

    public static double d(byte[] bArr, int i16) {
        int i17 = (bArr[i16 + 1] << 8) & 65280;
        return ((bArr[i16] & 255) + (i17 & 3840 & 65280)) * Math.pow(10.0d, (i17 >> 12) - 16);
    }

    @Override // bj1.a
    public byte[] a() {
        return null;
    }
}
