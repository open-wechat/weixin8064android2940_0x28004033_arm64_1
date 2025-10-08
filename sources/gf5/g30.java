package gf5;

/* loaded from: classes2.dex */
public class g30 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f240208d;

    /* renamed from: e, reason: collision with root package name */
    public int f240209e;

    /* renamed from: f, reason: collision with root package name */
    public int f240210f;

    /* renamed from: g, reason: collision with root package name */
    public int f240211g;

    /* renamed from: h, reason: collision with root package name */
    public String f240212h;

    /* renamed from: i, reason: collision with root package name */
    public int f240213i;

    /* renamed from: m, reason: collision with root package name */
    public int f240214m;

    /* renamed from: n, reason: collision with root package name */
    public int f240215n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f240216o;

    /* renamed from: p, reason: collision with root package name */
    public long f240217p;

    /* renamed from: q, reason: collision with root package name */
    public int f240218q;

    /* renamed from: r, reason: collision with root package name */
    public int f240219r;

    /* renamed from: s, reason: collision with root package name */
    public int f240220s;

    /* renamed from: t, reason: collision with root package name */
    public long f240221t;

    /* renamed from: u, reason: collision with root package name */
    public long f240222u;

    /* renamed from: v, reason: collision with root package name */
    public final boolean[] f240223v = new boolean[16];

    static {
        new g30();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public g30 parseFrom(byte[] bArr) {
        return (g30) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g30)) {
            return false;
        }
        g30 g30Var = (g30) fVar;
        return oy0.f.a(Long.valueOf(this.f240208d), Long.valueOf(g30Var.f240208d)) && oy0.f.a(Integer.valueOf(this.f240209e), Integer.valueOf(g30Var.f240209e)) && oy0.f.a(Integer.valueOf(this.f240210f), Integer.valueOf(g30Var.f240210f)) && oy0.f.a(Integer.valueOf(this.f240211g), Integer.valueOf(g30Var.f240211g)) && oy0.f.a(this.f240212h, g30Var.f240212h) && oy0.f.a(Integer.valueOf(this.f240213i), Integer.valueOf(g30Var.f240213i)) && oy0.f.a(Integer.valueOf(this.f240214m), Integer.valueOf(g30Var.f240214m)) && oy0.f.a(Integer.valueOf(this.f240215n), Integer.valueOf(g30Var.f240215n)) && oy0.f.a(Boolean.valueOf(this.f240216o), Boolean.valueOf(g30Var.f240216o)) && oy0.f.a(Long.valueOf(this.f240217p), Long.valueOf(g30Var.f240217p)) && oy0.f.a(Integer.valueOf(this.f240218q), Integer.valueOf(g30Var.f240218q)) && oy0.f.a(Integer.valueOf(this.f240219r), Integer.valueOf(g30Var.f240219r)) && oy0.f.a(Integer.valueOf(this.f240220s), Integer.valueOf(g30Var.f240220s)) && oy0.f.a(Long.valueOf(this.f240221t), Long.valueOf(g30Var.f240221t)) && oy0.f.a(Long.valueOf(this.f240222u), Long.valueOf(g30Var.f240222u));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new g30();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f240223v;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f240208d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f240209e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f240210f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f240211g);
            }
            String str = this.f240212h;
            if (str != null && zArr[5]) {
                aVar.j(5, str);
            }
            if (zArr[6]) {
                aVar.e(6, this.f240213i);
            }
            if (zArr[7]) {
                aVar.e(7, this.f240214m);
            }
            if (zArr[8]) {
                aVar.e(8, this.f240215n);
            }
            if (zArr[9]) {
                aVar.a(9, this.f240216o);
            }
            if (zArr[10]) {
                aVar.h(10, this.f240217p);
            }
            if (zArr[11]) {
                aVar.e(11, this.f240218q);
            }
            if (zArr[12]) {
                aVar.e(12, this.f240219r);
            }
            if (zArr[13]) {
                aVar.e(13, this.f240220s);
            }
            if (zArr[14]) {
                aVar.h(14, this.f240221t);
            }
            if (zArr[15]) {
                aVar.h(15, this.f240222u);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? gl5.a.h(1, this.f240208d) + 0 : 0;
            if (zArr[2]) {
                iH += gl5.a.e(2, this.f240209e);
            }
            if (zArr[3]) {
                iH += gl5.a.e(3, this.f240210f);
            }
            if (zArr[4]) {
                iH += gl5.a.e(4, this.f240211g);
            }
            String str2 = this.f240212h;
            if (str2 != null && zArr[5]) {
                iH += gl5.a.j(5, str2);
            }
            if (zArr[6]) {
                iH += gl5.a.e(6, this.f240213i);
            }
            if (zArr[7]) {
                iH += gl5.a.e(7, this.f240214m);
            }
            if (zArr[8]) {
                iH += gl5.a.e(8, this.f240215n);
            }
            if (zArr[9]) {
                iH += gl5.a.a(9, this.f240216o);
            }
            if (zArr[10]) {
                iH += gl5.a.h(10, this.f240217p);
            }
            if (zArr[11]) {
                iH += gl5.a.e(11, this.f240218q);
            }
            if (zArr[12]) {
                iH += gl5.a.e(12, this.f240219r);
            }
            if (zArr[13]) {
                iH += gl5.a.e(13, this.f240220s);
            }
            if (zArr[14]) {
                iH += gl5.a.h(14, this.f240221t);
            }
            return zArr[15] ? iH + gl5.a.h(15, this.f240222u) : iH;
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
                this.f240208d = aVar3.i(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f240209e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f240210f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f240211g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f240212h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f240213i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f240214m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f240215n = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f240216o = aVar3.c(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f240217p = aVar3.i(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f240218q = aVar3.g(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f240219r = aVar3.g(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f240220s = aVar3.g(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f240221t = aVar3.i(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f240222u = aVar3.i(iIntValue);
                zArr[15] = true;
                return 0;
            default:
                return -1;
        }
    }
}
