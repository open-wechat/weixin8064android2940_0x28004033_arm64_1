package wq4;

/* loaded from: classes7.dex */
public class gt4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f400269d;

    /* renamed from: e, reason: collision with root package name */
    public int f400270e;

    /* renamed from: f, reason: collision with root package name */
    public int f400271f;

    /* renamed from: g, reason: collision with root package name */
    public String f400272g;

    /* renamed from: h, reason: collision with root package name */
    public int f400273h;

    /* renamed from: i, reason: collision with root package name */
    public String f400274i;

    /* renamed from: m, reason: collision with root package name */
    public String f400275m;

    /* renamed from: n, reason: collision with root package name */
    public String f400276n;

    /* renamed from: o, reason: collision with root package name */
    public String f400277o;

    /* renamed from: p, reason: collision with root package name */
    public String f400278p;

    /* renamed from: q, reason: collision with root package name */
    public int f400279q;

    /* renamed from: r, reason: collision with root package name */
    public String f400280r;

    /* renamed from: s, reason: collision with root package name */
    public String f400281s;

    /* renamed from: t, reason: collision with root package name */
    public String f400282t;

    /* renamed from: u, reason: collision with root package name */
    public String f400283u;

    /* renamed from: v, reason: collision with root package name */
    public int f400284v;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gt4)) {
            return false;
        }
        gt4 gt4Var = (gt4) fVar;
        return oy0.f.a(Integer.valueOf(this.f400269d), Integer.valueOf(gt4Var.f400269d)) && oy0.f.a(Integer.valueOf(this.f400270e), Integer.valueOf(gt4Var.f400270e)) && oy0.f.a(Integer.valueOf(this.f400271f), Integer.valueOf(gt4Var.f400271f)) && oy0.f.a(this.f400272g, gt4Var.f400272g) && oy0.f.a(Integer.valueOf(this.f400273h), Integer.valueOf(gt4Var.f400273h)) && oy0.f.a(this.f400274i, gt4Var.f400274i) && oy0.f.a(this.f400275m, gt4Var.f400275m) && oy0.f.a(this.f400276n, gt4Var.f400276n) && oy0.f.a(this.f400277o, gt4Var.f400277o) && oy0.f.a(this.f400278p, gt4Var.f400278p) && oy0.f.a(Integer.valueOf(this.f400279q), Integer.valueOf(gt4Var.f400279q)) && oy0.f.a(this.f400280r, gt4Var.f400280r) && oy0.f.a(this.f400281s, gt4Var.f400281s) && oy0.f.a(this.f400282t, gt4Var.f400282t) && oy0.f.a(this.f400283u, gt4Var.f400283u) && oy0.f.a(Integer.valueOf(this.f400284v), Integer.valueOf(gt4Var.f400284v));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f400269d);
            aVar.e(2, this.f400270e);
            aVar.e(3, this.f400271f);
            String str = this.f400272g;
            if (str != null) {
                aVar.j(4, str);
            }
            aVar.e(5, this.f400273h);
            String str2 = this.f400274i;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            String str3 = this.f400275m;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            String str4 = this.f400276n;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            String str5 = this.f400277o;
            if (str5 != null) {
                aVar.j(10, str5);
            }
            String str6 = this.f400278p;
            if (str6 != null) {
                aVar.j(11, str6);
            }
            aVar.e(12, this.f400279q);
            String str7 = this.f400280r;
            if (str7 != null) {
                aVar.j(13, str7);
            }
            String str8 = this.f400281s;
            if (str8 != null) {
                aVar.j(14, str8);
            }
            String str9 = this.f400282t;
            if (str9 != null) {
                aVar.j(15, str9);
            }
            String str10 = this.f400283u;
            if (str10 != null) {
                aVar.j(18, str10);
            }
            aVar.e(19, this.f400284v);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f400269d) + 0 + gl5.a.e(2, this.f400270e) + gl5.a.e(3, this.f400271f);
            String str11 = this.f400272g;
            if (str11 != null) {
                iE += gl5.a.j(4, str11);
            }
            int iE2 = iE + gl5.a.e(5, this.f400273h);
            String str12 = this.f400274i;
            if (str12 != null) {
                iE2 += gl5.a.j(6, str12);
            }
            String str13 = this.f400275m;
            if (str13 != null) {
                iE2 += gl5.a.j(7, str13);
            }
            String str14 = this.f400276n;
            if (str14 != null) {
                iE2 += gl5.a.j(8, str14);
            }
            String str15 = this.f400277o;
            if (str15 != null) {
                iE2 += gl5.a.j(10, str15);
            }
            String str16 = this.f400278p;
            if (str16 != null) {
                iE2 += gl5.a.j(11, str16);
            }
            int iE3 = iE2 + gl5.a.e(12, this.f400279q);
            String str17 = this.f400280r;
            if (str17 != null) {
                iE3 += gl5.a.j(13, str17);
            }
            String str18 = this.f400281s;
            if (str18 != null) {
                iE3 += gl5.a.j(14, str18);
            }
            String str19 = this.f400282t;
            if (str19 != null) {
                iE3 += gl5.a.j(15, str19);
            }
            String str20 = this.f400283u;
            if (str20 != null) {
                iE3 += gl5.a.j(18, str20);
            }
            return iE3 + gl5.a.e(19, this.f400284v);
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
        gt4 gt4Var = (gt4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                gt4Var.f400269d = aVar3.g(iIntValue);
                return 0;
            case 2:
                gt4Var.f400270e = aVar3.g(iIntValue);
                return 0;
            case 3:
                gt4Var.f400271f = aVar3.g(iIntValue);
                return 0;
            case 4:
                gt4Var.f400272g = aVar3.k(iIntValue);
                return 0;
            case 5:
                gt4Var.f400273h = aVar3.g(iIntValue);
                return 0;
            case 6:
                gt4Var.f400274i = aVar3.k(iIntValue);
                return 0;
            case 7:
                gt4Var.f400275m = aVar3.k(iIntValue);
                return 0;
            case 8:
                gt4Var.f400276n = aVar3.k(iIntValue);
                return 0;
            case 9:
            case 16:
            case 17:
            default:
                return -1;
            case 10:
                gt4Var.f400277o = aVar3.k(iIntValue);
                return 0;
            case 11:
                gt4Var.f400278p = aVar3.k(iIntValue);
                return 0;
            case 12:
                gt4Var.f400279q = aVar3.g(iIntValue);
                return 0;
            case 13:
                gt4Var.f400280r = aVar3.k(iIntValue);
                return 0;
            case 14:
                gt4Var.f400281s = aVar3.k(iIntValue);
                return 0;
            case 15:
                gt4Var.f400282t = aVar3.k(iIntValue);
                return 0;
            case 18:
                gt4Var.f400283u = aVar3.k(iIntValue);
                return 0;
            case 19:
                gt4Var.f400284v = aVar3.g(iIntValue);
                return 0;
        }
    }
}
