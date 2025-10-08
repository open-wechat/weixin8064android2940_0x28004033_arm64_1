package gf5;

/* loaded from: classes4.dex */
public class u4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f244873d;

    /* renamed from: e, reason: collision with root package name */
    public String f244874e;

    /* renamed from: f, reason: collision with root package name */
    public String f244875f;

    /* renamed from: g, reason: collision with root package name */
    public String f244876g;

    /* renamed from: h, reason: collision with root package name */
    public String f244877h;

    /* renamed from: i, reason: collision with root package name */
    public String f244878i;

    /* renamed from: m, reason: collision with root package name */
    public String f244879m;

    /* renamed from: n, reason: collision with root package name */
    public String f244880n;

    /* renamed from: o, reason: collision with root package name */
    public String f244881o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean[] f244882p = new boolean[10];

    static {
        new u4();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public u4 parseFrom(byte[] bArr) {
        return (u4) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u4)) {
            return false;
        }
        u4 u4Var = (u4) fVar;
        return oy0.f.a(this.f244873d, u4Var.f244873d) && oy0.f.a(this.f244874e, u4Var.f244874e) && oy0.f.a(this.f244875f, u4Var.f244875f) && oy0.f.a(this.f244876g, u4Var.f244876g) && oy0.f.a(this.f244877h, u4Var.f244877h) && oy0.f.a(this.f244878i, u4Var.f244878i) && oy0.f.a(this.f244879m, u4Var.f244879m) && oy0.f.a(this.f244880n, u4Var.f244880n) && oy0.f.a(this.f244881o, u4Var.f244881o);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new u4();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.f244882p;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f244873d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f244874e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f244875f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            String str4 = this.f244876g;
            if (str4 != null && zArr[4]) {
                aVar.j(4, str4);
            }
            String str5 = this.f244877h;
            if (str5 != null && zArr[5]) {
                aVar.j(5, str5);
            }
            String str6 = this.f244878i;
            if (str6 != null && zArr[6]) {
                aVar.j(6, str6);
            }
            String str7 = this.f244879m;
            if (str7 != null && zArr[7]) {
                aVar.j(7, str7);
            }
            String str8 = this.f244880n;
            if (str8 != null && zArr[8]) {
                aVar.j(8, str8);
            }
            String str9 = this.f244881o;
            if (str9 != null && zArr[9]) {
                aVar.j(9, str9);
            }
            return 0;
        }
        if (i16 == 1) {
            String str10 = this.f244873d;
            if (str10 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str10);
            }
            String str11 = this.f244874e;
            if (str11 != null && zArr[2]) {
                iJ += gl5.a.j(2, str11);
            }
            String str12 = this.f244875f;
            if (str12 != null && zArr[3]) {
                iJ += gl5.a.j(3, str12);
            }
            String str13 = this.f244876g;
            if (str13 != null && zArr[4]) {
                iJ += gl5.a.j(4, str13);
            }
            String str14 = this.f244877h;
            if (str14 != null && zArr[5]) {
                iJ += gl5.a.j(5, str14);
            }
            String str15 = this.f244878i;
            if (str15 != null && zArr[6]) {
                iJ += gl5.a.j(6, str15);
            }
            String str16 = this.f244879m;
            if (str16 != null && zArr[7]) {
                iJ += gl5.a.j(7, str16);
            }
            String str17 = this.f244880n;
            if (str17 != null && zArr[8]) {
                iJ += gl5.a.j(8, str17);
            }
            String str18 = this.f244881o;
            return (str18 == null || !zArr[9]) ? iJ : iJ + gl5.a.j(9, str18);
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
                this.f244873d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f244874e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f244875f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f244876g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f244877h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f244878i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f244879m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f244880n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f244881o = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            default:
                return -1;
        }
    }
}
