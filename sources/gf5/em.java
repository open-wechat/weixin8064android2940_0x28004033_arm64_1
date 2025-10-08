package gf5;

/* loaded from: classes2.dex */
public class em extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f239686d;

    /* renamed from: e, reason: collision with root package name */
    public String f239687e;

    /* renamed from: f, reason: collision with root package name */
    public String f239688f;

    /* renamed from: g, reason: collision with root package name */
    public String f239689g;

    /* renamed from: h, reason: collision with root package name */
    public String f239690h;

    /* renamed from: i, reason: collision with root package name */
    public String f239691i;

    /* renamed from: m, reason: collision with root package name */
    public String f239692m;

    /* renamed from: n, reason: collision with root package name */
    public String f239693n;

    /* renamed from: o, reason: collision with root package name */
    public String f239694o;

    /* renamed from: p, reason: collision with root package name */
    public String f239695p;

    /* renamed from: q, reason: collision with root package name */
    public String f239696q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean[] f239697r = new boolean[25];

    static {
        new em();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public em parseFrom(byte[] bArr) {
        return (em) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof em)) {
            return false;
        }
        em emVar = (em) fVar;
        return oy0.f.a(this.f239686d, emVar.f239686d) && oy0.f.a(this.f239687e, emVar.f239687e) && oy0.f.a(this.f239688f, emVar.f239688f) && oy0.f.a(this.f239689g, emVar.f239689g) && oy0.f.a(this.f239690h, emVar.f239690h) && oy0.f.a(this.f239691i, emVar.f239691i) && oy0.f.a(this.f239692m, emVar.f239692m) && oy0.f.a(this.f239693n, emVar.f239693n) && oy0.f.a(this.f239694o, emVar.f239694o) && oy0.f.a(this.f239695p, emVar.f239695p) && oy0.f.a(this.f239696q, emVar.f239696q);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new em();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.f239697r;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f239686d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f239687e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f239688f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            String str4 = this.f239689g;
            if (str4 != null && zArr[4]) {
                aVar.j(4, str4);
            }
            String str5 = this.f239690h;
            if (str5 != null && zArr[5]) {
                aVar.j(5, str5);
            }
            String str6 = this.f239691i;
            if (str6 != null && zArr[6]) {
                aVar.j(6, str6);
            }
            String str7 = this.f239692m;
            if (str7 != null && zArr[7]) {
                aVar.j(7, str7);
            }
            String str8 = this.f239693n;
            if (str8 != null && zArr[21]) {
                aVar.j(21, str8);
            }
            String str9 = this.f239694o;
            if (str9 != null && zArr[22]) {
                aVar.j(22, str9);
            }
            String str10 = this.f239695p;
            if (str10 != null && zArr[23]) {
                aVar.j(23, str10);
            }
            String str11 = this.f239696q;
            if (str11 != null && zArr[24]) {
                aVar.j(24, str11);
            }
            return 0;
        }
        if (i16 == 1) {
            String str12 = this.f239686d;
            if (str12 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str12);
            }
            String str13 = this.f239687e;
            if (str13 != null && zArr[2]) {
                iJ += gl5.a.j(2, str13);
            }
            String str14 = this.f239688f;
            if (str14 != null && zArr[3]) {
                iJ += gl5.a.j(3, str14);
            }
            String str15 = this.f239689g;
            if (str15 != null && zArr[4]) {
                iJ += gl5.a.j(4, str15);
            }
            String str16 = this.f239690h;
            if (str16 != null && zArr[5]) {
                iJ += gl5.a.j(5, str16);
            }
            String str17 = this.f239691i;
            if (str17 != null && zArr[6]) {
                iJ += gl5.a.j(6, str17);
            }
            String str18 = this.f239692m;
            if (str18 != null && zArr[7]) {
                iJ += gl5.a.j(7, str18);
            }
            String str19 = this.f239693n;
            if (str19 != null && zArr[21]) {
                iJ += gl5.a.j(21, str19);
            }
            String str20 = this.f239694o;
            if (str20 != null && zArr[22]) {
                iJ += gl5.a.j(22, str20);
            }
            String str21 = this.f239695p;
            if (str21 != null && zArr[23]) {
                iJ += gl5.a.j(23, str21);
            }
            String str22 = this.f239696q;
            return (str22 == null || !zArr[24]) ? iJ : iJ + gl5.a.j(24, str22);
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
                this.f239686d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f239687e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f239688f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f239689g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f239690h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f239691i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f239692m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            default:
                switch (iIntValue) {
                    case 21:
                        this.f239693n = aVar3.k(iIntValue);
                        zArr[21] = true;
                        return 0;
                    case 22:
                        this.f239694o = aVar3.k(iIntValue);
                        zArr[22] = true;
                        return 0;
                    case 23:
                        this.f239695p = aVar3.k(iIntValue);
                        zArr[23] = true;
                        return 0;
                    case 24:
                        this.f239696q = aVar3.k(iIntValue);
                        zArr[24] = true;
                        return 0;
                    default:
                        return -1;
                }
        }
    }
}
