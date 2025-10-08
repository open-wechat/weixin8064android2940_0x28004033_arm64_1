package gf5;

/* loaded from: classes2.dex */
public class xb0 extends com.tencent.mm.protobuf.f {
    public long A;
    public long B;
    public long C;
    public long D;
    public long E;
    public final boolean[] F = new boolean[26];

    /* renamed from: d, reason: collision with root package name */
    public long f246078d;

    /* renamed from: e, reason: collision with root package name */
    public int f246079e;

    /* renamed from: f, reason: collision with root package name */
    public int f246080f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f246081g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f246082h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f246083i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f246084m;

    /* renamed from: n, reason: collision with root package name */
    public int f246085n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f246086o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f246087p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f246088q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f246089r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f246090s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f246091t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f246092u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f246093v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f246094w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f246095x;

    /* renamed from: y, reason: collision with root package name */
    public String f246096y;

    /* renamed from: z, reason: collision with root package name */
    public long f246097z;

    static {
        new xb0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public xb0 parseFrom(byte[] bArr) {
        return (xb0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xb0)) {
            return false;
        }
        xb0 xb0Var = (xb0) fVar;
        return oy0.f.a(Long.valueOf(this.f246078d), Long.valueOf(xb0Var.f246078d)) && oy0.f.a(Integer.valueOf(this.f246079e), Integer.valueOf(xb0Var.f246079e)) && oy0.f.a(Integer.valueOf(this.f246080f), Integer.valueOf(xb0Var.f246080f)) && oy0.f.a(Boolean.valueOf(this.f246081g), Boolean.valueOf(xb0Var.f246081g)) && oy0.f.a(Boolean.valueOf(this.f246082h), Boolean.valueOf(xb0Var.f246082h)) && oy0.f.a(Boolean.valueOf(this.f246083i), Boolean.valueOf(xb0Var.f246083i)) && oy0.f.a(Boolean.valueOf(this.f246084m), Boolean.valueOf(xb0Var.f246084m)) && oy0.f.a(Integer.valueOf(this.f246085n), Integer.valueOf(xb0Var.f246085n)) && oy0.f.a(Boolean.valueOf(this.f246086o), Boolean.valueOf(xb0Var.f246086o)) && oy0.f.a(Boolean.valueOf(this.f246087p), Boolean.valueOf(xb0Var.f246087p)) && oy0.f.a(Boolean.valueOf(this.f246088q), Boolean.valueOf(xb0Var.f246088q)) && oy0.f.a(Boolean.valueOf(this.f246089r), Boolean.valueOf(xb0Var.f246089r)) && oy0.f.a(Boolean.valueOf(this.f246090s), Boolean.valueOf(xb0Var.f246090s)) && oy0.f.a(Boolean.valueOf(this.f246091t), Boolean.valueOf(xb0Var.f246091t)) && oy0.f.a(Boolean.valueOf(this.f246092u), Boolean.valueOf(xb0Var.f246092u)) && oy0.f.a(Boolean.valueOf(this.f246093v), Boolean.valueOf(xb0Var.f246093v)) && oy0.f.a(Boolean.valueOf(this.f246094w), Boolean.valueOf(xb0Var.f246094w)) && oy0.f.a(Boolean.valueOf(this.f246095x), Boolean.valueOf(xb0Var.f246095x)) && oy0.f.a(this.f246096y, xb0Var.f246096y) && oy0.f.a(Long.valueOf(this.f246097z), Long.valueOf(xb0Var.f246097z)) && oy0.f.a(Long.valueOf(this.A), Long.valueOf(xb0Var.A)) && oy0.f.a(Long.valueOf(this.B), Long.valueOf(xb0Var.B)) && oy0.f.a(Long.valueOf(this.C), Long.valueOf(xb0Var.C)) && oy0.f.a(Long.valueOf(this.D), Long.valueOf(xb0Var.D)) && oy0.f.a(Long.valueOf(this.E), Long.valueOf(xb0Var.E));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new xb0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.F;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f246078d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f246079e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f246080f);
            }
            if (zArr[4]) {
                aVar.a(4, this.f246081g);
            }
            if (zArr[5]) {
                aVar.a(5, this.f246082h);
            }
            if (zArr[6]) {
                aVar.a(6, this.f246083i);
            }
            if (zArr[7]) {
                aVar.a(7, this.f246084m);
            }
            if (zArr[8]) {
                aVar.e(8, this.f246085n);
            }
            if (zArr[9]) {
                aVar.a(9, this.f246086o);
            }
            if (zArr[10]) {
                aVar.a(10, this.f246087p);
            }
            if (zArr[11]) {
                aVar.a(11, this.f246088q);
            }
            if (zArr[12]) {
                aVar.a(12, this.f246089r);
            }
            if (zArr[13]) {
                aVar.a(13, this.f246090s);
            }
            if (zArr[14]) {
                aVar.a(14, this.f246091t);
            }
            if (zArr[15]) {
                aVar.a(15, this.f246092u);
            }
            if (zArr[16]) {
                aVar.a(16, this.f246093v);
            }
            if (zArr[17]) {
                aVar.a(17, this.f246094w);
            }
            if (zArr[18]) {
                aVar.a(18, this.f246095x);
            }
            String str = this.f246096y;
            if (str != null && zArr[19]) {
                aVar.j(19, str);
            }
            if (zArr[20]) {
                aVar.h(20, this.f246097z);
            }
            if (zArr[21]) {
                aVar.h(21, this.A);
            }
            if (zArr[22]) {
                aVar.h(22, this.B);
            }
            if (zArr[23]) {
                aVar.h(23, this.C);
            }
            if (zArr[24]) {
                aVar.h(24, this.D);
            }
            if (zArr[25]) {
                aVar.h(25, this.E);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? gl5.a.h(1, this.f246078d) + 0 : 0;
            if (zArr[2]) {
                iH += gl5.a.e(2, this.f246079e);
            }
            if (zArr[3]) {
                iH += gl5.a.e(3, this.f246080f);
            }
            if (zArr[4]) {
                iH += gl5.a.a(4, this.f246081g);
            }
            if (zArr[5]) {
                iH += gl5.a.a(5, this.f246082h);
            }
            if (zArr[6]) {
                iH += gl5.a.a(6, this.f246083i);
            }
            if (zArr[7]) {
                iH += gl5.a.a(7, this.f246084m);
            }
            if (zArr[8]) {
                iH += gl5.a.e(8, this.f246085n);
            }
            if (zArr[9]) {
                iH += gl5.a.a(9, this.f246086o);
            }
            if (zArr[10]) {
                iH += gl5.a.a(10, this.f246087p);
            }
            if (zArr[11]) {
                iH += gl5.a.a(11, this.f246088q);
            }
            if (zArr[12]) {
                iH += gl5.a.a(12, this.f246089r);
            }
            if (zArr[13]) {
                iH += gl5.a.a(13, this.f246090s);
            }
            if (zArr[14]) {
                iH += gl5.a.a(14, this.f246091t);
            }
            if (zArr[15]) {
                iH += gl5.a.a(15, this.f246092u);
            }
            if (zArr[16]) {
                iH += gl5.a.a(16, this.f246093v);
            }
            if (zArr[17]) {
                iH += gl5.a.a(17, this.f246094w);
            }
            if (zArr[18]) {
                iH += gl5.a.a(18, this.f246095x);
            }
            String str2 = this.f246096y;
            if (str2 != null && zArr[19]) {
                iH += gl5.a.j(19, str2);
            }
            if (zArr[20]) {
                iH += gl5.a.h(20, this.f246097z);
            }
            if (zArr[21]) {
                iH += gl5.a.h(21, this.A);
            }
            if (zArr[22]) {
                iH += gl5.a.h(22, this.B);
            }
            if (zArr[23]) {
                iH += gl5.a.h(23, this.C);
            }
            if (zArr[24]) {
                iH += gl5.a.h(24, this.D);
            }
            return zArr[25] ? iH + gl5.a.h(25, this.E) : iH;
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2)) {
                if (!super.populateBuilderWithField(aVar2, this, nextFieldNumber)) {
                    aVar2.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar3 = (hl5.a) objArr[0];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                this.f246078d = aVar3.i(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f246079e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f246080f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f246081g = aVar3.c(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f246082h = aVar3.c(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f246083i = aVar3.c(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f246084m = aVar3.c(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f246085n = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f246086o = aVar3.c(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f246087p = aVar3.c(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f246088q = aVar3.c(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f246089r = aVar3.c(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f246090s = aVar3.c(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f246091t = aVar3.c(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f246092u = aVar3.c(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                this.f246093v = aVar3.c(iIntValue);
                zArr[16] = true;
                return 0;
            case 17:
                this.f246094w = aVar3.c(iIntValue);
                zArr[17] = true;
                return 0;
            case 18:
                this.f246095x = aVar3.c(iIntValue);
                zArr[18] = true;
                return 0;
            case 19:
                this.f246096y = aVar3.k(iIntValue);
                zArr[19] = true;
                return 0;
            case 20:
                this.f246097z = aVar3.i(iIntValue);
                zArr[20] = true;
                return 0;
            case 21:
                this.A = aVar3.i(iIntValue);
                zArr[21] = true;
                return 0;
            case 22:
                this.B = aVar3.i(iIntValue);
                zArr[22] = true;
                return 0;
            case 23:
                this.C = aVar3.i(iIntValue);
                zArr[23] = true;
                return 0;
            case 24:
                this.D = aVar3.i(iIntValue);
                zArr[24] = true;
                return 0;
            case 25:
                this.E = aVar3.i(iIntValue);
                zArr[25] = true;
                return 0;
            default:
                return -1;
        }
    }
}
