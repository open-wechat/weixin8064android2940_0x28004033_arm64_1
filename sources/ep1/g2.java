package ep1;

/* loaded from: classes10.dex */
public class g2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f222753d;

    /* renamed from: e, reason: collision with root package name */
    public String f222754e;

    /* renamed from: f, reason: collision with root package name */
    public double f222755f;

    /* renamed from: g, reason: collision with root package name */
    public String f222756g;

    /* renamed from: h, reason: collision with root package name */
    public int f222757h;

    /* renamed from: i, reason: collision with root package name */
    public int f222758i;

    /* renamed from: m, reason: collision with root package name */
    public int f222759m;

    /* renamed from: n, reason: collision with root package name */
    public String f222760n;

    /* renamed from: o, reason: collision with root package name */
    public String f222761o;

    /* renamed from: p, reason: collision with root package name */
    public int f222762p;

    /* renamed from: q, reason: collision with root package name */
    public String f222763q;

    /* renamed from: r, reason: collision with root package name */
    public String f222764r;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g2)) {
            return false;
        }
        g2 g2Var = (g2) fVar;
        return oy0.f.a(this.f222753d, g2Var.f222753d) && oy0.f.a(this.f222754e, g2Var.f222754e) && oy0.f.a(Double.valueOf(this.f222755f), Double.valueOf(g2Var.f222755f)) && oy0.f.a(this.f222756g, g2Var.f222756g) && oy0.f.a(Integer.valueOf(this.f222757h), Integer.valueOf(g2Var.f222757h)) && oy0.f.a(Integer.valueOf(this.f222758i), Integer.valueOf(g2Var.f222758i)) && oy0.f.a(Integer.valueOf(this.f222759m), Integer.valueOf(g2Var.f222759m)) && oy0.f.a(this.f222760n, g2Var.f222760n) && oy0.f.a(this.f222761o, g2Var.f222761o) && oy0.f.a(Integer.valueOf(this.f222762p), Integer.valueOf(g2Var.f222762p)) && oy0.f.a(this.f222763q, g2Var.f222763q) && oy0.f.a(this.f222764r, g2Var.f222764r);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f222753d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f222754e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.c(3, this.f222755f);
            String str3 = this.f222756g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.e(5, this.f222757h);
            aVar.e(6, this.f222758i);
            aVar.e(7, this.f222759m);
            String str4 = this.f222760n;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            String str5 = this.f222761o;
            if (str5 != null) {
                aVar.j(9, str5);
            }
            aVar.e(10, this.f222762p);
            String str6 = this.f222763q;
            if (str6 != null) {
                aVar.j(11, str6);
            }
            String str7 = this.f222764r;
            if (str7 != null) {
                aVar.j(12, str7);
            }
            return 0;
        }
        if (i16 == 1) {
            String str8 = this.f222753d;
            int iJ = str8 != null ? 0 + gl5.a.j(1, str8) : 0;
            String str9 = this.f222754e;
            if (str9 != null) {
                iJ += gl5.a.j(2, str9);
            }
            int iC = iJ + gl5.a.c(3, this.f222755f);
            String str10 = this.f222756g;
            if (str10 != null) {
                iC += gl5.a.j(4, str10);
            }
            int iE = iC + gl5.a.e(5, this.f222757h) + gl5.a.e(6, this.f222758i) + gl5.a.e(7, this.f222759m);
            String str11 = this.f222760n;
            if (str11 != null) {
                iE += gl5.a.j(8, str11);
            }
            String str12 = this.f222761o;
            if (str12 != null) {
                iE += gl5.a.j(9, str12);
            }
            int iE2 = iE + gl5.a.e(10, this.f222762p);
            String str13 = this.f222763q;
            if (str13 != null) {
                iE2 += gl5.a.j(11, str13);
            }
            String str14 = this.f222764r;
            return str14 != null ? iE2 + gl5.a.j(12, str14) : iE2;
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2)) {
                if (!populateBuilderWithField(aVar2, this, nextFieldNumber)) {
                    aVar2.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar3 = (hl5.a) objArr[0];
        g2 g2Var = (g2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                g2Var.f222753d = aVar3.k(iIntValue);
                return 0;
            case 2:
                g2Var.f222754e = aVar3.k(iIntValue);
                return 0;
            case 3:
                g2Var.f222755f = aVar3.e(iIntValue);
                return 0;
            case 4:
                g2Var.f222756g = aVar3.k(iIntValue);
                return 0;
            case 5:
                g2Var.f222757h = aVar3.g(iIntValue);
                return 0;
            case 6:
                g2Var.f222758i = aVar3.g(iIntValue);
                return 0;
            case 7:
                g2Var.f222759m = aVar3.g(iIntValue);
                return 0;
            case 8:
                g2Var.f222760n = aVar3.k(iIntValue);
                return 0;
            case 9:
                g2Var.f222761o = aVar3.k(iIntValue);
                return 0;
            case 10:
                g2Var.f222762p = aVar3.g(iIntValue);
                return 0;
            case 11:
                g2Var.f222763q = aVar3.k(iIntValue);
                return 0;
            case 12:
                g2Var.f222764r = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
