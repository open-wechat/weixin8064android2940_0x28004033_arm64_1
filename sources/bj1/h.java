package bj1;

import aj1.n0;

/* loaded from: classes10.dex */
public class h extends a {

    /* renamed from: r, reason: collision with root package name */
    public static final String f16442r;

    /* renamed from: s, reason: collision with root package name */
    public static final String f16443s;

    /* renamed from: t, reason: collision with root package name */
    public static final String f16444t;

    /* renamed from: u, reason: collision with root package name */
    public static final String f16445u;

    /* renamed from: g, reason: collision with root package name */
    public byte f16446g;

    /* renamed from: h, reason: collision with root package name */
    public byte f16447h;

    /* renamed from: i, reason: collision with root package name */
    public byte f16448i;

    /* renamed from: m, reason: collision with root package name */
    public byte f16449m;

    /* renamed from: n, reason: collision with root package name */
    public final byte[] f16450n;

    /* renamed from: o, reason: collision with root package name */
    public int f16451o;

    /* renamed from: p, reason: collision with root package name */
    public byte f16452p;

    /* renamed from: q, reason: collision with root package name */
    public byte[] f16453q;

    static {
        int i16 = n0.f3946a;
        f16442r = "0000feb1-0000-1000-8000-00805f9b34fb";
        f16443s = "0000feb2-0000-1000-8000-00805f9b34fb";
        f16444t = "0000feb3-0000-1000-8000-00805f9b34fb";
        f16445u = "0000feb4-0000-1000-8000-00805f9b34fb";
    }

    public h() {
        this.f16426e = null;
        this.f16427f = 8;
        this.f16425d = 16L;
        this.f16446g = (byte) 0;
        this.f16447h = (byte) 0;
        this.f16448i = (byte) 0;
        this.f16449m = (byte) 0;
        this.f16450n = new byte[]{0, 0};
        this.f16451o = -1;
        this.f16452p = (byte) 0;
        this.f16453q = null;
    }

    @Override // bj1.a
    public byte[] a() {
        if (this.f16426e.equalsIgnoreCase(f16442r)) {
            byte[] bArr = new byte[3];
            System.arraycopy(Byte.valueOf(this.f16446g), 0, bArr, 0, 1);
            System.arraycopy(Byte.valueOf(this.f16447h), 0, bArr, 1, 1);
            System.arraycopy(Byte.valueOf(this.f16448i), 0, bArr, 2, 1);
            return bArr;
        }
        if (this.f16426e.equalsIgnoreCase(f16443s)) {
            byte[] bArr2 = new byte[1];
            System.arraycopy(Byte.valueOf(this.f16449m), 0, bArr2, 0, 1);
            return bArr2;
        }
        if (!this.f16426e.equalsIgnoreCase(f16445u)) {
            return null;
        }
        int i16 = this.f16451o;
        byte[] bArr3 = new byte[i16];
        System.arraycopy(Byte.valueOf((byte) (i16 & 255)), 0, bArr3, 0, 1);
        System.arraycopy(Byte.valueOf((byte) ((i16 >> 8) & 255)), 0, bArr3, 1, 1);
        System.arraycopy(Byte.valueOf(this.f16452p), 0, bArr3, 2, 1);
        int i17 = this.f16451o;
        if (i17 > 3) {
            System.arraycopy(this.f16453q, 0, bArr3, 3, i17 - 3);
        }
        return bArr3;
    }
}
