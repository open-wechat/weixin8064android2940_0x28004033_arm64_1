package wq4;

/* loaded from: classes10.dex */
public class rv4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f409333d;

    /* renamed from: e, reason: collision with root package name */
    public int f409334e;

    /* renamed from: f, reason: collision with root package name */
    public String f409335f;

    /* renamed from: g, reason: collision with root package name */
    public int f409336g;

    /* renamed from: h, reason: collision with root package name */
    public String f409337h;

    /* renamed from: i, reason: collision with root package name */
    public int f409338i;

    /* renamed from: m, reason: collision with root package name */
    public String f409339m;

    /* renamed from: n, reason: collision with root package name */
    public int f409340n;

    /* renamed from: o, reason: collision with root package name */
    public int f409341o;

    /* renamed from: p, reason: collision with root package name */
    public String f409342p;

    /* renamed from: q, reason: collision with root package name */
    public String f409343q;

    /* renamed from: r, reason: collision with root package name */
    public String f409344r;

    /* renamed from: s, reason: collision with root package name */
    public String f409345s;

    /* renamed from: t, reason: collision with root package name */
    public String f409346t;

    /* renamed from: u, reason: collision with root package name */
    public String f409347u;

    /* renamed from: v, reason: collision with root package name */
    public String f409348v;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rv4)) {
            return false;
        }
        rv4 rv4Var = (rv4) fVar;
        return oy0.f.a(this.f409333d, rv4Var.f409333d) && oy0.f.a(Integer.valueOf(this.f409334e), Integer.valueOf(rv4Var.f409334e)) && oy0.f.a(this.f409335f, rv4Var.f409335f) && oy0.f.a(Integer.valueOf(this.f409336g), Integer.valueOf(rv4Var.f409336g)) && oy0.f.a(this.f409337h, rv4Var.f409337h) && oy0.f.a(Integer.valueOf(this.f409338i), Integer.valueOf(rv4Var.f409338i)) && oy0.f.a(this.f409339m, rv4Var.f409339m) && oy0.f.a(Integer.valueOf(this.f409340n), Integer.valueOf(rv4Var.f409340n)) && oy0.f.a(Integer.valueOf(this.f409341o), Integer.valueOf(rv4Var.f409341o)) && oy0.f.a(this.f409342p, rv4Var.f409342p) && oy0.f.a(this.f409343q, rv4Var.f409343q) && oy0.f.a(this.f409344r, rv4Var.f409344r) && oy0.f.a(this.f409345s, rv4Var.f409345s) && oy0.f.a(this.f409346t, rv4Var.f409346t) && oy0.f.a(this.f409347u, rv4Var.f409347u) && oy0.f.a(this.f409348v, rv4Var.f409348v);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f409333d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f409334e);
            String str2 = this.f409335f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f409336g);
            String str3 = this.f409337h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.e(6, this.f409338i);
            String str4 = this.f409339m;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            aVar.e(8, this.f409340n);
            aVar.e(9, this.f409341o);
            String str5 = this.f409342p;
            if (str5 != null) {
                aVar.j(11, str5);
            }
            String str6 = this.f409343q;
            if (str6 != null) {
                aVar.j(12, str6);
            }
            String str7 = this.f409344r;
            if (str7 != null) {
                aVar.j(13, str7);
            }
            String str8 = this.f409345s;
            if (str8 != null) {
                aVar.j(14, str8);
            }
            String str9 = this.f409346t;
            if (str9 != null) {
                aVar.j(15, str9);
            }
            String str10 = this.f409347u;
            if (str10 != null) {
                aVar.j(18, str10);
            }
            String str11 = this.f409348v;
            if (str11 != null) {
                aVar.j(19, str11);
            }
            return 0;
        }
        if (i16 == 1) {
            String str12 = this.f409333d;
            int iJ = (str12 != null ? gl5.a.j(1, str12) + 0 : 0) + gl5.a.e(2, this.f409334e);
            String str13 = this.f409335f;
            if (str13 != null) {
                iJ += gl5.a.j(3, str13);
            }
            int iE = iJ + gl5.a.e(4, this.f409336g);
            String str14 = this.f409337h;
            if (str14 != null) {
                iE += gl5.a.j(5, str14);
            }
            int iE2 = iE + gl5.a.e(6, this.f409338i);
            String str15 = this.f409339m;
            if (str15 != null) {
                iE2 += gl5.a.j(7, str15);
            }
            int iE3 = iE2 + gl5.a.e(8, this.f409340n) + gl5.a.e(9, this.f409341o);
            String str16 = this.f409342p;
            if (str16 != null) {
                iE3 += gl5.a.j(11, str16);
            }
            String str17 = this.f409343q;
            if (str17 != null) {
                iE3 += gl5.a.j(12, str17);
            }
            String str18 = this.f409344r;
            if (str18 != null) {
                iE3 += gl5.a.j(13, str18);
            }
            String str19 = this.f409345s;
            if (str19 != null) {
                iE3 += gl5.a.j(14, str19);
            }
            String str20 = this.f409346t;
            if (str20 != null) {
                iE3 += gl5.a.j(15, str20);
            }
            String str21 = this.f409347u;
            if (str21 != null) {
                iE3 += gl5.a.j(18, str21);
            }
            String str22 = this.f409348v;
            return str22 != null ? iE3 + gl5.a.j(19, str22) : iE3;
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
        rv4 rv4Var = (rv4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                rv4Var.f409333d = aVar3.k(iIntValue);
                return 0;
            case 2:
                rv4Var.f409334e = aVar3.g(iIntValue);
                return 0;
            case 3:
                rv4Var.f409335f = aVar3.k(iIntValue);
                return 0;
            case 4:
                rv4Var.f409336g = aVar3.g(iIntValue);
                return 0;
            case 5:
                rv4Var.f409337h = aVar3.k(iIntValue);
                return 0;
            case 6:
                rv4Var.f409338i = aVar3.g(iIntValue);
                return 0;
            case 7:
                rv4Var.f409339m = aVar3.k(iIntValue);
                return 0;
            case 8:
                rv4Var.f409340n = aVar3.g(iIntValue);
                return 0;
            case 9:
                rv4Var.f409341o = aVar3.g(iIntValue);
                return 0;
            case 10:
            case 16:
            case 17:
            default:
                return -1;
            case 11:
                rv4Var.f409342p = aVar3.k(iIntValue);
                return 0;
            case 12:
                rv4Var.f409343q = aVar3.k(iIntValue);
                return 0;
            case 13:
                rv4Var.f409344r = aVar3.k(iIntValue);
                return 0;
            case 14:
                rv4Var.f409345s = aVar3.k(iIntValue);
                return 0;
            case 15:
                rv4Var.f409346t = aVar3.k(iIntValue);
                return 0;
            case 18:
                rv4Var.f409347u = aVar3.k(iIntValue);
                return 0;
            case 19:
                rv4Var.f409348v = aVar3.k(iIntValue);
                return 0;
        }
    }
}
