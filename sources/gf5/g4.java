package gf5;

/* loaded from: classes9.dex */
public class g4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f240224d;

    /* renamed from: e, reason: collision with root package name */
    public String f240225e;

    /* renamed from: f, reason: collision with root package name */
    public int f240226f;

    /* renamed from: g, reason: collision with root package name */
    public int f240227g;

    /* renamed from: h, reason: collision with root package name */
    public String f240228h;

    /* renamed from: i, reason: collision with root package name */
    public String f240229i;

    /* renamed from: m, reason: collision with root package name */
    public String f240230m;

    /* renamed from: n, reason: collision with root package name */
    public String f240231n;

    /* renamed from: o, reason: collision with root package name */
    public String f240232o;

    /* renamed from: p, reason: collision with root package name */
    public String f240233p;

    /* renamed from: q, reason: collision with root package name */
    public String f240234q;

    /* renamed from: r, reason: collision with root package name */
    public String f240235r;

    /* renamed from: s, reason: collision with root package name */
    public String f240236s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean[] f240237t = new boolean[14];

    static {
        new g4();
    }

    public String b() {
        return this.f240237t[1] ? this.f240224d : "";
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public g4 parseFrom(byte[] bArr) {
        return (g4) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g4)) {
            return false;
        }
        g4 g4Var = (g4) fVar;
        return oy0.f.a(this.f240224d, g4Var.f240224d) && oy0.f.a(this.f240225e, g4Var.f240225e) && oy0.f.a(Integer.valueOf(this.f240226f), Integer.valueOf(g4Var.f240226f)) && oy0.f.a(Integer.valueOf(this.f240227g), Integer.valueOf(g4Var.f240227g)) && oy0.f.a(this.f240228h, g4Var.f240228h) && oy0.f.a(this.f240229i, g4Var.f240229i) && oy0.f.a(this.f240230m, g4Var.f240230m) && oy0.f.a(this.f240231n, g4Var.f240231n) && oy0.f.a(this.f240232o, g4Var.f240232o) && oy0.f.a(this.f240233p, g4Var.f240233p) && oy0.f.a(this.f240234q, g4Var.f240234q) && oy0.f.a(this.f240235r, g4Var.f240235r) && oy0.f.a(this.f240236s, g4Var.f240236s);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new g4();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f240237t;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f240224d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f240225e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            if (zArr[3]) {
                aVar.e(3, this.f240226f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f240227g);
            }
            String str3 = this.f240228h;
            if (str3 != null && zArr[5]) {
                aVar.j(5, str3);
            }
            String str4 = this.f240229i;
            if (str4 != null && zArr[6]) {
                aVar.j(6, str4);
            }
            String str5 = this.f240230m;
            if (str5 != null && zArr[7]) {
                aVar.j(7, str5);
            }
            String str6 = this.f240231n;
            if (str6 != null && zArr[8]) {
                aVar.j(8, str6);
            }
            String str7 = this.f240232o;
            if (str7 != null && zArr[9]) {
                aVar.j(9, str7);
            }
            String str8 = this.f240233p;
            if (str8 != null && zArr[10]) {
                aVar.j(10, str8);
            }
            String str9 = this.f240234q;
            if (str9 != null && zArr[11]) {
                aVar.j(11, str9);
            }
            String str10 = this.f240235r;
            if (str10 != null && zArr[12]) {
                aVar.j(12, str10);
            }
            String str11 = this.f240236s;
            if (str11 == null || !zArr[13]) {
                return 0;
            }
            aVar.j(13, str11);
            return 0;
        }
        if (i16 == 1) {
            String str12 = this.f240224d;
            int iJ = (str12 == null || !zArr[1]) ? 0 : 0 + gl5.a.j(1, str12);
            String str13 = this.f240225e;
            if (str13 != null && zArr[2]) {
                iJ += gl5.a.j(2, str13);
            }
            if (zArr[3]) {
                iJ += gl5.a.e(3, this.f240226f);
            }
            if (zArr[4]) {
                iJ += gl5.a.e(4, this.f240227g);
            }
            String str14 = this.f240228h;
            if (str14 != null && zArr[5]) {
                iJ += gl5.a.j(5, str14);
            }
            String str15 = this.f240229i;
            if (str15 != null && zArr[6]) {
                iJ += gl5.a.j(6, str15);
            }
            String str16 = this.f240230m;
            if (str16 != null && zArr[7]) {
                iJ += gl5.a.j(7, str16);
            }
            String str17 = this.f240231n;
            if (str17 != null && zArr[8]) {
                iJ += gl5.a.j(8, str17);
            }
            String str18 = this.f240232o;
            if (str18 != null && zArr[9]) {
                iJ += gl5.a.j(9, str18);
            }
            String str19 = this.f240233p;
            if (str19 != null && zArr[10]) {
                iJ += gl5.a.j(10, str19);
            }
            String str20 = this.f240234q;
            if (str20 != null && zArr[11]) {
                iJ += gl5.a.j(11, str20);
            }
            String str21 = this.f240235r;
            if (str21 != null && zArr[12]) {
                iJ += gl5.a.j(12, str21);
            }
            String str22 = this.f240236s;
            return (str22 == null || !zArr[13]) ? iJ : iJ + gl5.a.j(13, str22);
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
                this.f240224d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f240225e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f240226f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f240227g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f240228h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f240229i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f240230m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f240231n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f240232o = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f240233p = aVar3.k(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f240234q = aVar3.k(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f240235r = aVar3.k(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f240236s = aVar3.k(iIntValue);
                zArr[13] = true;
                return 0;
            default:
                return -1;
        }
    }
}
