package gf5;

/* loaded from: classes2.dex */
public class yg extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f246386d;

    /* renamed from: e, reason: collision with root package name */
    public String f246387e;

    /* renamed from: f, reason: collision with root package name */
    public String f246388f;

    /* renamed from: g, reason: collision with root package name */
    public String f246389g;

    /* renamed from: h, reason: collision with root package name */
    public String f246390h;

    /* renamed from: i, reason: collision with root package name */
    public String f246391i;

    /* renamed from: m, reason: collision with root package name */
    public String f246392m;

    /* renamed from: n, reason: collision with root package name */
    public String f246393n;

    /* renamed from: o, reason: collision with root package name */
    public String f246394o;

    /* renamed from: p, reason: collision with root package name */
    public String f246395p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean[] f246396q = new boolean[11];

    static {
        new yg();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public yg parseFrom(byte[] bArr) {
        return (yg) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yg)) {
            return false;
        }
        yg ygVar = (yg) fVar;
        return oy0.f.a(this.f246386d, ygVar.f246386d) && oy0.f.a(this.f246387e, ygVar.f246387e) && oy0.f.a(this.f246388f, ygVar.f246388f) && oy0.f.a(this.f246389g, ygVar.f246389g) && oy0.f.a(this.f246390h, ygVar.f246390h) && oy0.f.a(this.f246391i, ygVar.f246391i) && oy0.f.a(this.f246392m, ygVar.f246392m) && oy0.f.a(this.f246393n, ygVar.f246393n) && oy0.f.a(this.f246394o, ygVar.f246394o) && oy0.f.a(this.f246395p, ygVar.f246395p);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new yg();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.f246396q;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f246386d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f246387e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f246388f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            String str4 = this.f246389g;
            if (str4 != null && zArr[4]) {
                aVar.j(4, str4);
            }
            String str5 = this.f246390h;
            if (str5 != null && zArr[5]) {
                aVar.j(5, str5);
            }
            String str6 = this.f246391i;
            if (str6 != null && zArr[6]) {
                aVar.j(6, str6);
            }
            String str7 = this.f246392m;
            if (str7 != null && zArr[7]) {
                aVar.j(7, str7);
            }
            String str8 = this.f246393n;
            if (str8 != null && zArr[8]) {
                aVar.j(8, str8);
            }
            String str9 = this.f246394o;
            if (str9 != null && zArr[9]) {
                aVar.j(9, str9);
            }
            String str10 = this.f246395p;
            if (str10 != null && zArr[10]) {
                aVar.j(10, str10);
            }
            return 0;
        }
        if (i16 == 1) {
            String str11 = this.f246386d;
            if (str11 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str11);
            }
            String str12 = this.f246387e;
            if (str12 != null && zArr[2]) {
                iJ += gl5.a.j(2, str12);
            }
            String str13 = this.f246388f;
            if (str13 != null && zArr[3]) {
                iJ += gl5.a.j(3, str13);
            }
            String str14 = this.f246389g;
            if (str14 != null && zArr[4]) {
                iJ += gl5.a.j(4, str14);
            }
            String str15 = this.f246390h;
            if (str15 != null && zArr[5]) {
                iJ += gl5.a.j(5, str15);
            }
            String str16 = this.f246391i;
            if (str16 != null && zArr[6]) {
                iJ += gl5.a.j(6, str16);
            }
            String str17 = this.f246392m;
            if (str17 != null && zArr[7]) {
                iJ += gl5.a.j(7, str17);
            }
            String str18 = this.f246393n;
            if (str18 != null && zArr[8]) {
                iJ += gl5.a.j(8, str18);
            }
            String str19 = this.f246394o;
            if (str19 != null && zArr[9]) {
                iJ += gl5.a.j(9, str19);
            }
            String str20 = this.f246395p;
            return (str20 == null || !zArr[10]) ? iJ : iJ + gl5.a.j(10, str20);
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
                this.f246386d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f246387e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f246388f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f246389g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f246390h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f246391i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f246392m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f246393n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f246394o = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f246395p = aVar3.k(iIntValue);
                zArr[10] = true;
                return 0;
            default:
                return -1;
        }
    }
}
