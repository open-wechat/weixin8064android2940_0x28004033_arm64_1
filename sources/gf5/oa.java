package gf5;

/* loaded from: classes8.dex */
public class oa extends com.tencent.mm.protobuf.f {
    public long A;
    public long B;
    public long C;
    public long D;
    public final boolean[] E = new boolean[25];

    /* renamed from: d, reason: collision with root package name */
    public la f242971d;

    /* renamed from: e, reason: collision with root package name */
    public ka f242972e;

    /* renamed from: f, reason: collision with root package name */
    public na f242973f;

    /* renamed from: g, reason: collision with root package name */
    public ma f242974g;

    /* renamed from: h, reason: collision with root package name */
    public int f242975h;

    /* renamed from: i, reason: collision with root package name */
    public int f242976i;

    /* renamed from: m, reason: collision with root package name */
    public int f242977m;

    /* renamed from: n, reason: collision with root package name */
    public int f242978n;

    /* renamed from: o, reason: collision with root package name */
    public int f242979o;

    /* renamed from: p, reason: collision with root package name */
    public int f242980p;

    /* renamed from: q, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f242981q;

    /* renamed from: r, reason: collision with root package name */
    public int f242982r;

    /* renamed from: s, reason: collision with root package name */
    public int f242983s;

    /* renamed from: t, reason: collision with root package name */
    public int f242984t;

    /* renamed from: u, reason: collision with root package name */
    public int f242985u;

    /* renamed from: v, reason: collision with root package name */
    public int f242986v;

    /* renamed from: w, reason: collision with root package name */
    public long f242987w;

    /* renamed from: x, reason: collision with root package name */
    public long f242988x;

    /* renamed from: y, reason: collision with root package name */
    public long f242989y;

    /* renamed from: z, reason: collision with root package name */
    public long f242990z;

    static {
        new oa();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public oa parseFrom(byte[] bArr) {
        return (oa) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof oa)) {
            return false;
        }
        oa oaVar = (oa) fVar;
        return oy0.f.a(this.f242971d, oaVar.f242971d) && oy0.f.a(this.f242972e, oaVar.f242972e) && oy0.f.a(this.f242973f, oaVar.f242973f) && oy0.f.a(this.f242974g, oaVar.f242974g) && oy0.f.a(Integer.valueOf(this.f242975h), Integer.valueOf(oaVar.f242975h)) && oy0.f.a(Integer.valueOf(this.f242976i), Integer.valueOf(oaVar.f242976i)) && oy0.f.a(Integer.valueOf(this.f242977m), Integer.valueOf(oaVar.f242977m)) && oy0.f.a(Integer.valueOf(this.f242978n), Integer.valueOf(oaVar.f242978n)) && oy0.f.a(Integer.valueOf(this.f242979o), Integer.valueOf(oaVar.f242979o)) && oy0.f.a(Integer.valueOf(this.f242980p), Integer.valueOf(oaVar.f242980p)) && oy0.f.a(this.f242981q, oaVar.f242981q) && oy0.f.a(Integer.valueOf(this.f242982r), Integer.valueOf(oaVar.f242982r)) && oy0.f.a(Integer.valueOf(this.f242983s), Integer.valueOf(oaVar.f242983s)) && oy0.f.a(Integer.valueOf(this.f242984t), Integer.valueOf(oaVar.f242984t)) && oy0.f.a(Integer.valueOf(this.f242985u), Integer.valueOf(oaVar.f242985u)) && oy0.f.a(Integer.valueOf(this.f242986v), Integer.valueOf(oaVar.f242986v)) && oy0.f.a(Long.valueOf(this.f242987w), Long.valueOf(oaVar.f242987w)) && oy0.f.a(Long.valueOf(this.f242988x), Long.valueOf(oaVar.f242988x)) && oy0.f.a(Long.valueOf(this.f242989y), Long.valueOf(oaVar.f242989y)) && oy0.f.a(Long.valueOf(this.f242990z), Long.valueOf(oaVar.f242990z)) && oy0.f.a(Long.valueOf(this.A), Long.valueOf(oaVar.A)) && oy0.f.a(Long.valueOf(this.B), Long.valueOf(oaVar.B)) && oy0.f.a(Long.valueOf(this.C), Long.valueOf(oaVar.C)) && oy0.f.a(Long.valueOf(this.D), Long.valueOf(oaVar.D));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new oa();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iH = 0;
        boolean[] zArr = this.E;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            la laVar = this.f242971d;
            if (laVar != null && zArr[1]) {
                aVar.e(1, laVar.f241943d);
            }
            ka kaVar = this.f242972e;
            if (kaVar != null && zArr[2]) {
                aVar.e(2, kaVar.f241589d);
            }
            na naVar = this.f242973f;
            if (naVar != null && zArr[3]) {
                aVar.e(3, naVar.f242711d);
            }
            ma maVar = this.f242974g;
            if (maVar != null && zArr[4]) {
                aVar.e(4, maVar.f242269d);
            }
            if (zArr[5]) {
                aVar.e(5, this.f242975h);
            }
            if (zArr[6]) {
                aVar.e(6, this.f242976i);
            }
            if (zArr[7]) {
                aVar.e(7, this.f242977m);
            }
            if (zArr[8]) {
                aVar.e(8, this.f242978n);
            }
            if (zArr[9]) {
                aVar.e(9, this.f242979o);
            }
            if (zArr[10]) {
                aVar.e(10, this.f242980p);
            }
            com.tencent.mm.protobuf.g gVar = this.f242981q;
            if (gVar != null && zArr[11]) {
                aVar.b(11, gVar);
            }
            if (zArr[12]) {
                aVar.e(12, this.f242982r);
            }
            if (zArr[13]) {
                aVar.e(13, this.f242983s);
            }
            if (zArr[14]) {
                aVar.e(14, this.f242984t);
            }
            if (zArr[15]) {
                aVar.e(15, this.f242985u);
            }
            if (zArr[16]) {
                aVar.e(16, this.f242986v);
            }
            if (zArr[17]) {
                aVar.h(17, this.f242987w);
            }
            if (zArr[18]) {
                aVar.h(18, this.f242988x);
            }
            if (zArr[19]) {
                aVar.h(19, this.f242989y);
            }
            if (zArr[20]) {
                aVar.h(20, this.f242990z);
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
            return 0;
        }
        if (i16 == 1) {
            la laVar2 = this.f242971d;
            if (laVar2 != null && zArr[1]) {
                iH = gl5.a.e(1, laVar2.f241943d) + 0;
            }
            ka kaVar2 = this.f242972e;
            if (kaVar2 != null && zArr[2]) {
                iH += gl5.a.e(2, kaVar2.f241589d);
            }
            na naVar2 = this.f242973f;
            if (naVar2 != null && zArr[3]) {
                iH += gl5.a.e(3, naVar2.f242711d);
            }
            ma maVar2 = this.f242974g;
            if (maVar2 != null && zArr[4]) {
                iH += gl5.a.e(4, maVar2.f242269d);
            }
            if (zArr[5]) {
                iH += gl5.a.e(5, this.f242975h);
            }
            if (zArr[6]) {
                iH += gl5.a.e(6, this.f242976i);
            }
            if (zArr[7]) {
                iH += gl5.a.e(7, this.f242977m);
            }
            if (zArr[8]) {
                iH += gl5.a.e(8, this.f242978n);
            }
            if (zArr[9]) {
                iH += gl5.a.e(9, this.f242979o);
            }
            if (zArr[10]) {
                iH += gl5.a.e(10, this.f242980p);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f242981q;
            if (gVar2 != null && zArr[11]) {
                iH += gl5.a.b(11, gVar2);
            }
            if (zArr[12]) {
                iH += gl5.a.e(12, this.f242982r);
            }
            if (zArr[13]) {
                iH += gl5.a.e(13, this.f242983s);
            }
            if (zArr[14]) {
                iH += gl5.a.e(14, this.f242984t);
            }
            if (zArr[15]) {
                iH += gl5.a.e(15, this.f242985u);
            }
            if (zArr[16]) {
                iH += gl5.a.e(16, this.f242986v);
            }
            if (zArr[17]) {
                iH += gl5.a.h(17, this.f242987w);
            }
            if (zArr[18]) {
                iH += gl5.a.h(18, this.f242988x);
            }
            if (zArr[19]) {
                iH += gl5.a.h(19, this.f242989y);
            }
            if (zArr[20]) {
                iH += gl5.a.h(20, this.f242990z);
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
            return zArr[24] ? iH + gl5.a.h(24, this.D) : iH;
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
                int iG = aVar3.g(iIntValue);
                this.f242971d = iG != 1 ? iG != 2 ? iG != 3 ? iG != 4 ? iG != 5 ? null : la.FRESH_AFTER_CACHE : la.NAV_LIVE : la.LIVE : la.FRESH : la.HOT;
                zArr[1] = true;
                return 0;
            case 2:
                int iG2 = aVar3.g(iIntValue);
                this.f242972e = iG2 != 1 ? iG2 != 2 ? null : ka.SLIDE : ka.TAG;
                zArr[2] = true;
                return 0;
            case 3:
                int iG3 = aVar3.g(iIntValue);
                this.f242973f = iG3 != 0 ? iG3 != 1 ? iG3 != 2 ? null : na.PULL_TYPE_BOTTOM : na.PULL_TYPE_TOP : na.PULL_TYPE_ENTER;
                zArr[3] = true;
                return 0;
            case 4:
                int iG4 = aVar3.g(iIntValue);
                this.f242974g = iG4 != 1 ? iG4 != 2 ? iG4 != 3 ? iG4 != 4 ? null : ma.JumpOther : ma.ChangeTag : ma.ReturnFinder : ma.Normal;
                zArr[4] = true;
                return 0;
            case 5:
                this.f242975h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f242976i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f242977m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f242978n = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f242979o = aVar3.g(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f242980p = aVar3.g(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f242981q = aVar3.d(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f242982r = aVar3.g(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f242983s = aVar3.g(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f242984t = aVar3.g(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f242985u = aVar3.g(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                this.f242986v = aVar3.g(iIntValue);
                zArr[16] = true;
                return 0;
            case 17:
                this.f242987w = aVar3.i(iIntValue);
                zArr[17] = true;
                return 0;
            case 18:
                this.f242988x = aVar3.i(iIntValue);
                zArr[18] = true;
                return 0;
            case 19:
                this.f242989y = aVar3.i(iIntValue);
                zArr[19] = true;
                return 0;
            case 20:
                this.f242990z = aVar3.i(iIntValue);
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
            default:
                return -1;
        }
    }
}
