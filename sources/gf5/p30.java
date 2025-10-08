package gf5;

/* loaded from: classes2.dex */
public class p30 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public float f243227d;

    /* renamed from: e, reason: collision with root package name */
    public float f243228e;

    /* renamed from: f, reason: collision with root package name */
    public String f243229f;

    /* renamed from: g, reason: collision with root package name */
    public String f243230g;

    /* renamed from: h, reason: collision with root package name */
    public String f243231h;

    /* renamed from: i, reason: collision with root package name */
    public String f243232i;

    /* renamed from: m, reason: collision with root package name */
    public int f243233m;

    /* renamed from: n, reason: collision with root package name */
    public String f243234n;

    /* renamed from: o, reason: collision with root package name */
    public String f243235o;

    /* renamed from: p, reason: collision with root package name */
    public String f243236p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean[] f243237q = new boolean[11];

    static {
        new p30();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public p30 parseFrom(byte[] bArr) {
        return (p30) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p30)) {
            return false;
        }
        p30 p30Var = (p30) fVar;
        return oy0.f.a(Float.valueOf(this.f243227d), Float.valueOf(p30Var.f243227d)) && oy0.f.a(Float.valueOf(this.f243228e), Float.valueOf(p30Var.f243228e)) && oy0.f.a(this.f243229f, p30Var.f243229f) && oy0.f.a(this.f243230g, p30Var.f243230g) && oy0.f.a(this.f243231h, p30Var.f243231h) && oy0.f.a(this.f243232i, p30Var.f243232i) && oy0.f.a(Integer.valueOf(this.f243233m), Integer.valueOf(p30Var.f243233m)) && oy0.f.a(this.f243234n, p30Var.f243234n) && oy0.f.a(this.f243235o, p30Var.f243235o) && oy0.f.a(this.f243236p, p30Var.f243236p);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new p30();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f243237q;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.d(1, this.f243227d);
            }
            if (zArr[2]) {
                aVar.d(2, this.f243228e);
            }
            String str = this.f243229f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            String str2 = this.f243230g;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            String str3 = this.f243231h;
            if (str3 != null && zArr[5]) {
                aVar.j(5, str3);
            }
            String str4 = this.f243232i;
            if (str4 != null && zArr[6]) {
                aVar.j(6, str4);
            }
            if (zArr[7]) {
                aVar.e(7, this.f243233m);
            }
            String str5 = this.f243234n;
            if (str5 != null && zArr[8]) {
                aVar.j(8, str5);
            }
            String str6 = this.f243235o;
            if (str6 != null && zArr[9]) {
                aVar.j(9, str6);
            }
            String str7 = this.f243236p;
            if (str7 != null && zArr[10]) {
                aVar.j(10, str7);
            }
            return 0;
        }
        if (i16 == 1) {
            int iD = zArr[1] ? 0 + gl5.a.d(1, this.f243227d) : 0;
            if (zArr[2]) {
                iD += gl5.a.d(2, this.f243228e);
            }
            String str8 = this.f243229f;
            if (str8 != null && zArr[3]) {
                iD += gl5.a.j(3, str8);
            }
            String str9 = this.f243230g;
            if (str9 != null && zArr[4]) {
                iD += gl5.a.j(4, str9);
            }
            String str10 = this.f243231h;
            if (str10 != null && zArr[5]) {
                iD += gl5.a.j(5, str10);
            }
            String str11 = this.f243232i;
            if (str11 != null && zArr[6]) {
                iD += gl5.a.j(6, str11);
            }
            if (zArr[7]) {
                iD += gl5.a.e(7, this.f243233m);
            }
            String str12 = this.f243234n;
            if (str12 != null && zArr[8]) {
                iD += gl5.a.j(8, str12);
            }
            String str13 = this.f243235o;
            if (str13 != null && zArr[9]) {
                iD += gl5.a.j(9, str13);
            }
            String str14 = this.f243236p;
            return (str14 == null || !zArr[10]) ? iD : iD + gl5.a.j(10, str14);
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
                this.f243227d = aVar3.f(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f243228e = aVar3.f(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f243229f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f243230g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f243231h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f243232i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f243233m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f243234n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f243235o = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f243236p = aVar3.k(iIntValue);
                zArr[10] = true;
                return 0;
            default:
                return -1;
        }
    }
}
