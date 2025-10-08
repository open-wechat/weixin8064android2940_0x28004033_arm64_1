package pm3;

/* loaded from: classes10.dex */
public class g extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f328901d;

    /* renamed from: e, reason: collision with root package name */
    public String f328902e;

    /* renamed from: f, reason: collision with root package name */
    public String f328903f;

    /* renamed from: g, reason: collision with root package name */
    public String f328904g;

    /* renamed from: h, reason: collision with root package name */
    public String f328905h;

    /* renamed from: i, reason: collision with root package name */
    public String f328906i;

    /* renamed from: m, reason: collision with root package name */
    public String f328907m;

    /* renamed from: n, reason: collision with root package name */
    public int f328908n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f328909o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f328910p;

    /* renamed from: q, reason: collision with root package name */
    public String f328911q;

    /* renamed from: r, reason: collision with root package name */
    public String f328912r;

    /* renamed from: s, reason: collision with root package name */
    public String f328913s;

    /* renamed from: t, reason: collision with root package name */
    public String f328914t;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g)) {
            return false;
        }
        g gVar = (g) fVar;
        return oy0.f.a(this.f328901d, gVar.f328901d) && oy0.f.a(this.f328902e, gVar.f328902e) && oy0.f.a(this.f328903f, gVar.f328903f) && oy0.f.a(this.f328904g, gVar.f328904g) && oy0.f.a(this.f328905h, gVar.f328905h) && oy0.f.a(this.f328906i, gVar.f328906i) && oy0.f.a(this.f328907m, gVar.f328907m) && oy0.f.a(Integer.valueOf(this.f328908n), Integer.valueOf(gVar.f328908n)) && oy0.f.a(Boolean.valueOf(this.f328909o), Boolean.valueOf(gVar.f328909o)) && oy0.f.a(Boolean.valueOf(this.f328910p), Boolean.valueOf(gVar.f328910p)) && oy0.f.a(this.f328911q, gVar.f328911q) && oy0.f.a(this.f328912r, gVar.f328912r) && oy0.f.a(this.f328913s, gVar.f328913s) && oy0.f.a(this.f328914t, gVar.f328914t);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f328901d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f328902e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f328903f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f328904g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f328905h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f328906i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            String str7 = this.f328907m;
            if (str7 != null) {
                aVar.j(7, str7);
            }
            aVar.e(8, this.f328908n);
            aVar.a(9, this.f328909o);
            aVar.a(10, this.f328910p);
            String str8 = this.f328911q;
            if (str8 != null) {
                aVar.j(11, str8);
            }
            String str9 = this.f328912r;
            if (str9 != null) {
                aVar.j(12, str9);
            }
            String str10 = this.f328913s;
            if (str10 != null) {
                aVar.j(13, str10);
            }
            String str11 = this.f328914t;
            if (str11 != null) {
                aVar.j(14, str11);
            }
            return 0;
        }
        if (i16 == 1) {
            String str12 = this.f328901d;
            int iJ = str12 != null ? gl5.a.j(1, str12) + 0 : 0;
            String str13 = this.f328902e;
            if (str13 != null) {
                iJ += gl5.a.j(2, str13);
            }
            String str14 = this.f328903f;
            if (str14 != null) {
                iJ += gl5.a.j(3, str14);
            }
            String str15 = this.f328904g;
            if (str15 != null) {
                iJ += gl5.a.j(4, str15);
            }
            String str16 = this.f328905h;
            if (str16 != null) {
                iJ += gl5.a.j(5, str16);
            }
            String str17 = this.f328906i;
            if (str17 != null) {
                iJ += gl5.a.j(6, str17);
            }
            String str18 = this.f328907m;
            if (str18 != null) {
                iJ += gl5.a.j(7, str18);
            }
            int iE = iJ + gl5.a.e(8, this.f328908n) + gl5.a.a(9, this.f328909o) + gl5.a.a(10, this.f328910p);
            String str19 = this.f328911q;
            if (str19 != null) {
                iE += gl5.a.j(11, str19);
            }
            String str20 = this.f328912r;
            if (str20 != null) {
                iE += gl5.a.j(12, str20);
            }
            String str21 = this.f328913s;
            if (str21 != null) {
                iE += gl5.a.j(13, str21);
            }
            String str22 = this.f328914t;
            return str22 != null ? iE + gl5.a.j(14, str22) : iE;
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
        g gVar = (g) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                gVar.f328901d = aVar3.k(iIntValue);
                return 0;
            case 2:
                gVar.f328902e = aVar3.k(iIntValue);
                return 0;
            case 3:
                gVar.f328903f = aVar3.k(iIntValue);
                return 0;
            case 4:
                gVar.f328904g = aVar3.k(iIntValue);
                return 0;
            case 5:
                gVar.f328905h = aVar3.k(iIntValue);
                return 0;
            case 6:
                gVar.f328906i = aVar3.k(iIntValue);
                return 0;
            case 7:
                gVar.f328907m = aVar3.k(iIntValue);
                return 0;
            case 8:
                gVar.f328908n = aVar3.g(iIntValue);
                return 0;
            case 9:
                gVar.f328909o = aVar3.c(iIntValue);
                return 0;
            case 10:
                gVar.f328910p = aVar3.c(iIntValue);
                return 0;
            case 11:
                gVar.f328911q = aVar3.k(iIntValue);
                return 0;
            case 12:
                gVar.f328912r = aVar3.k(iIntValue);
                return 0;
            case 13:
                gVar.f328913s = aVar3.k(iIntValue);
                return 0;
            case 14:
                gVar.f328914t = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
