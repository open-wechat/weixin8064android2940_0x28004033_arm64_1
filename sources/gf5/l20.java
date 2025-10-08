package gf5;

/* loaded from: classes9.dex */
public class l20 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f241835d;

    /* renamed from: e, reason: collision with root package name */
    public int f241836e;

    /* renamed from: f, reason: collision with root package name */
    public String f241837f;

    /* renamed from: g, reason: collision with root package name */
    public String f241838g;

    /* renamed from: h, reason: collision with root package name */
    public String f241839h;

    /* renamed from: i, reason: collision with root package name */
    public int f241840i;

    /* renamed from: m, reason: collision with root package name */
    public String f241841m;

    /* renamed from: n, reason: collision with root package name */
    public String f241842n;

    /* renamed from: o, reason: collision with root package name */
    public String f241843o;

    /* renamed from: p, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f241844p;

    /* renamed from: q, reason: collision with root package name */
    public int f241845q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean[] f241846r = new boolean[12];

    static {
        new l20();
    }

    public String b() {
        return this.f241846r[5] ? this.f241839h : "";
    }

    public String c() {
        return this.f241846r[7] ? this.f241841m : "";
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l20)) {
            return false;
        }
        l20 l20Var = (l20) fVar;
        return oy0.f.a(this.f241835d, l20Var.f241835d) && oy0.f.a(Integer.valueOf(this.f241836e), Integer.valueOf(l20Var.f241836e)) && oy0.f.a(this.f241837f, l20Var.f241837f) && oy0.f.a(this.f241838g, l20Var.f241838g) && oy0.f.a(this.f241839h, l20Var.f241839h) && oy0.f.a(Integer.valueOf(this.f241840i), Integer.valueOf(l20Var.f241840i)) && oy0.f.a(this.f241841m, l20Var.f241841m) && oy0.f.a(this.f241842n, l20Var.f241842n) && oy0.f.a(this.f241843o, l20Var.f241843o) && oy0.f.a(this.f241844p, l20Var.f241844p) && oy0.f.a(Integer.valueOf(this.f241845q), Integer.valueOf(l20Var.f241845q));
    }

    public String d() {
        return this.f241846r[8] ? this.f241842n : "";
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public l20 parseFrom(byte[] bArr) {
        return (l20) super.parseFrom(bArr);
    }

    public String getListenId() {
        return this.f241846r[1] ? this.f241835d : "";
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new l20();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iB = 0;
        boolean[] zArr = this.f241846r;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f241835d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.e(2, this.f241836e);
            }
            String str2 = this.f241837f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            String str3 = this.f241838g;
            if (str3 != null && zArr[4]) {
                aVar.j(4, str3);
            }
            String str4 = this.f241839h;
            if (str4 != null && zArr[5]) {
                aVar.j(5, str4);
            }
            if (zArr[6]) {
                aVar.e(6, this.f241840i);
            }
            String str5 = this.f241841m;
            if (str5 != null && zArr[7]) {
                aVar.j(7, str5);
            }
            String str6 = this.f241842n;
            if (str6 != null && zArr[8]) {
                aVar.j(8, str6);
            }
            String str7 = this.f241843o;
            if (str7 != null && zArr[9]) {
                aVar.j(9, str7);
            }
            com.tencent.mm.protobuf.g gVar = this.f241844p;
            if (gVar != null && zArr[10]) {
                aVar.b(10, gVar);
            }
            if (zArr[11]) {
                aVar.e(11, this.f241845q);
            }
            return 0;
        }
        if (i16 == 1) {
            String str8 = this.f241835d;
            if (str8 != null && zArr[1]) {
                iB = 0 + gl5.a.j(1, str8);
            }
            if (zArr[2]) {
                iB += gl5.a.e(2, this.f241836e);
            }
            String str9 = this.f241837f;
            if (str9 != null && zArr[3]) {
                iB += gl5.a.j(3, str9);
            }
            String str10 = this.f241838g;
            if (str10 != null && zArr[4]) {
                iB += gl5.a.j(4, str10);
            }
            String str11 = this.f241839h;
            if (str11 != null && zArr[5]) {
                iB += gl5.a.j(5, str11);
            }
            if (zArr[6]) {
                iB += gl5.a.e(6, this.f241840i);
            }
            String str12 = this.f241841m;
            if (str12 != null && zArr[7]) {
                iB += gl5.a.j(7, str12);
            }
            String str13 = this.f241842n;
            if (str13 != null && zArr[8]) {
                iB += gl5.a.j(8, str13);
            }
            String str14 = this.f241843o;
            if (str14 != null && zArr[9]) {
                iB += gl5.a.j(9, str14);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f241844p;
            if (gVar2 != null && zArr[10]) {
                iB += gl5.a.b(10, gVar2);
            }
            return zArr[11] ? iB + gl5.a.e(11, this.f241845q) : iB;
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
                this.f241835d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f241836e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f241837f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f241838g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f241839h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f241840i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f241841m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f241842n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f241843o = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f241844p = aVar3.d(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f241845q = aVar3.g(iIntValue);
                zArr[11] = true;
                return 0;
            default:
                return -1;
        }
    }
}
