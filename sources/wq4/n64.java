package wq4;

/* loaded from: classes9.dex */
public class n64 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f405418d;

    /* renamed from: e, reason: collision with root package name */
    public int f405419e;

    /* renamed from: f, reason: collision with root package name */
    public String f405420f;

    /* renamed from: g, reason: collision with root package name */
    public String f405421g;

    /* renamed from: h, reason: collision with root package name */
    public String f405422h;

    /* renamed from: i, reason: collision with root package name */
    public String f405423i;

    /* renamed from: m, reason: collision with root package name */
    public String f405424m;

    /* renamed from: n, reason: collision with root package name */
    public String f405425n;

    /* renamed from: o, reason: collision with root package name */
    public String f405426o;

    /* renamed from: p, reason: collision with root package name */
    public int f405427p;

    /* renamed from: q, reason: collision with root package name */
    public String f405428q;

    /* renamed from: r, reason: collision with root package name */
    public String f405429r;

    /* renamed from: s, reason: collision with root package name */
    public String f405430s;

    /* renamed from: t, reason: collision with root package name */
    public String f405431t;

    /* renamed from: u, reason: collision with root package name */
    public String f405432u;

    /* renamed from: v, reason: collision with root package name */
    public String f405433v;

    /* renamed from: w, reason: collision with root package name */
    public int f405434w;

    /* renamed from: x, reason: collision with root package name */
    public int f405435x;

    /* renamed from: y, reason: collision with root package name */
    public int f405436y;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n64)) {
            return false;
        }
        n64 n64Var = (n64) fVar;
        return oy0.f.a(Integer.valueOf(this.f405418d), Integer.valueOf(n64Var.f405418d)) && oy0.f.a(Integer.valueOf(this.f405419e), Integer.valueOf(n64Var.f405419e)) && oy0.f.a(this.f405420f, n64Var.f405420f) && oy0.f.a(this.f405421g, n64Var.f405421g) && oy0.f.a(this.f405422h, n64Var.f405422h) && oy0.f.a(this.f405423i, n64Var.f405423i) && oy0.f.a(this.f405424m, n64Var.f405424m) && oy0.f.a(this.f405425n, n64Var.f405425n) && oy0.f.a(this.f405426o, n64Var.f405426o) && oy0.f.a(Integer.valueOf(this.f405427p), Integer.valueOf(n64Var.f405427p)) && oy0.f.a(this.f405428q, n64Var.f405428q) && oy0.f.a(this.f405429r, n64Var.f405429r) && oy0.f.a(this.f405430s, n64Var.f405430s) && oy0.f.a(this.f405431t, n64Var.f405431t) && oy0.f.a(this.f405432u, n64Var.f405432u) && oy0.f.a(this.f405433v, n64Var.f405433v) && oy0.f.a(Integer.valueOf(this.f405434w), Integer.valueOf(n64Var.f405434w)) && oy0.f.a(Integer.valueOf(this.f405435x), Integer.valueOf(n64Var.f405435x)) && oy0.f.a(Integer.valueOf(this.f405436y), Integer.valueOf(n64Var.f405436y));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f405418d);
            aVar.e(2, this.f405419e);
            String str = this.f405420f;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f405421g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f405422h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f405423i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f405424m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            String str6 = this.f405425n;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            String str7 = this.f405426o;
            if (str7 != null) {
                aVar.j(9, str7);
            }
            aVar.e(10, this.f405427p);
            String str8 = this.f405428q;
            if (str8 != null) {
                aVar.j(11, str8);
            }
            String str9 = this.f405429r;
            if (str9 != null) {
                aVar.j(12, str9);
            }
            String str10 = this.f405430s;
            if (str10 != null) {
                aVar.j(13, str10);
            }
            String str11 = this.f405431t;
            if (str11 != null) {
                aVar.j(14, str11);
            }
            String str12 = this.f405432u;
            if (str12 != null) {
                aVar.j(15, str12);
            }
            String str13 = this.f405433v;
            if (str13 != null) {
                aVar.j(16, str13);
            }
            aVar.e(17, this.f405434w);
            aVar.e(18, this.f405435x);
            aVar.e(19, this.f405436y);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f405418d) + 0 + gl5.a.e(2, this.f405419e);
            String str14 = this.f405420f;
            if (str14 != null) {
                iE += gl5.a.j(3, str14);
            }
            String str15 = this.f405421g;
            if (str15 != null) {
                iE += gl5.a.j(4, str15);
            }
            String str16 = this.f405422h;
            if (str16 != null) {
                iE += gl5.a.j(5, str16);
            }
            String str17 = this.f405423i;
            if (str17 != null) {
                iE += gl5.a.j(6, str17);
            }
            String str18 = this.f405424m;
            if (str18 != null) {
                iE += gl5.a.j(7, str18);
            }
            String str19 = this.f405425n;
            if (str19 != null) {
                iE += gl5.a.j(8, str19);
            }
            String str20 = this.f405426o;
            if (str20 != null) {
                iE += gl5.a.j(9, str20);
            }
            int iE2 = iE + gl5.a.e(10, this.f405427p);
            String str21 = this.f405428q;
            if (str21 != null) {
                iE2 += gl5.a.j(11, str21);
            }
            String str22 = this.f405429r;
            if (str22 != null) {
                iE2 += gl5.a.j(12, str22);
            }
            String str23 = this.f405430s;
            if (str23 != null) {
                iE2 += gl5.a.j(13, str23);
            }
            String str24 = this.f405431t;
            if (str24 != null) {
                iE2 += gl5.a.j(14, str24);
            }
            String str25 = this.f405432u;
            if (str25 != null) {
                iE2 += gl5.a.j(15, str25);
            }
            String str26 = this.f405433v;
            if (str26 != null) {
                iE2 += gl5.a.j(16, str26);
            }
            return iE2 + gl5.a.e(17, this.f405434w) + gl5.a.e(18, this.f405435x) + gl5.a.e(19, this.f405436y);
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
        n64 n64Var = (n64) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                n64Var.f405418d = aVar3.g(iIntValue);
                return 0;
            case 2:
                n64Var.f405419e = aVar3.g(iIntValue);
                return 0;
            case 3:
                n64Var.f405420f = aVar3.k(iIntValue);
                return 0;
            case 4:
                n64Var.f405421g = aVar3.k(iIntValue);
                return 0;
            case 5:
                n64Var.f405422h = aVar3.k(iIntValue);
                return 0;
            case 6:
                n64Var.f405423i = aVar3.k(iIntValue);
                return 0;
            case 7:
                n64Var.f405424m = aVar3.k(iIntValue);
                return 0;
            case 8:
                n64Var.f405425n = aVar3.k(iIntValue);
                return 0;
            case 9:
                n64Var.f405426o = aVar3.k(iIntValue);
                return 0;
            case 10:
                n64Var.f405427p = aVar3.g(iIntValue);
                return 0;
            case 11:
                n64Var.f405428q = aVar3.k(iIntValue);
                return 0;
            case 12:
                n64Var.f405429r = aVar3.k(iIntValue);
                return 0;
            case 13:
                n64Var.f405430s = aVar3.k(iIntValue);
                return 0;
            case 14:
                n64Var.f405431t = aVar3.k(iIntValue);
                return 0;
            case 15:
                n64Var.f405432u = aVar3.k(iIntValue);
                return 0;
            case 16:
                n64Var.f405433v = aVar3.k(iIntValue);
                return 0;
            case 17:
                n64Var.f405434w = aVar3.g(iIntValue);
                return 0;
            case 18:
                n64Var.f405435x = aVar3.g(iIntValue);
                return 0;
            case 19:
                n64Var.f405436y = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
