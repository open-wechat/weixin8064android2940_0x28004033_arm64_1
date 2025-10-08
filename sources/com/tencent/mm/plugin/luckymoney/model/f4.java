package com.tencent.mm.plugin.luckymoney.model;

/* loaded from: classes9.dex */
public class f4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f136618d;

    /* renamed from: e, reason: collision with root package name */
    public String f136619e;

    /* renamed from: f, reason: collision with root package name */
    public String f136620f;

    /* renamed from: g, reason: collision with root package name */
    public String f136621g;

    /* renamed from: h, reason: collision with root package name */
    public String f136622h;

    /* renamed from: i, reason: collision with root package name */
    public String f136623i;

    /* renamed from: m, reason: collision with root package name */
    public int f136624m;

    /* renamed from: n, reason: collision with root package name */
    public int f136625n;

    /* renamed from: o, reason: collision with root package name */
    public String f136626o;

    /* renamed from: p, reason: collision with root package name */
    public String f136627p;

    /* renamed from: q, reason: collision with root package name */
    public String f136628q;

    /* renamed from: r, reason: collision with root package name */
    public String f136629r;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f4)) {
            return false;
        }
        f4 f4Var = (f4) fVar;
        return oy0.f.a(this.f136618d, f4Var.f136618d) && oy0.f.a(this.f136619e, f4Var.f136619e) && oy0.f.a(this.f136620f, f4Var.f136620f) && oy0.f.a(this.f136621g, f4Var.f136621g) && oy0.f.a(this.f136622h, f4Var.f136622h) && oy0.f.a(this.f136623i, f4Var.f136623i) && oy0.f.a(Integer.valueOf(this.f136624m), Integer.valueOf(f4Var.f136624m)) && oy0.f.a(Integer.valueOf(this.f136625n), Integer.valueOf(f4Var.f136625n)) && oy0.f.a(this.f136626o, f4Var.f136626o) && oy0.f.a(this.f136627p, f4Var.f136627p) && oy0.f.a(this.f136628q, f4Var.f136628q) && oy0.f.a(this.f136629r, f4Var.f136629r);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f136618d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f136619e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f136620f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f136621g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f136622h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f136623i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            aVar.e(7, this.f136624m);
            aVar.e(8, this.f136625n);
            String str7 = this.f136626o;
            if (str7 != null) {
                aVar.j(9, str7);
            }
            String str8 = this.f136627p;
            if (str8 != null) {
                aVar.j(10, str8);
            }
            String str9 = this.f136628q;
            if (str9 != null) {
                aVar.j(11, str9);
            }
            String str10 = this.f136629r;
            if (str10 != null) {
                aVar.j(12, str10);
            }
            return 0;
        }
        if (i16 == 1) {
            String str11 = this.f136618d;
            int iJ = str11 != null ? 0 + gl5.a.j(1, str11) : 0;
            String str12 = this.f136619e;
            if (str12 != null) {
                iJ += gl5.a.j(2, str12);
            }
            String str13 = this.f136620f;
            if (str13 != null) {
                iJ += gl5.a.j(3, str13);
            }
            String str14 = this.f136621g;
            if (str14 != null) {
                iJ += gl5.a.j(4, str14);
            }
            String str15 = this.f136622h;
            if (str15 != null) {
                iJ += gl5.a.j(5, str15);
            }
            String str16 = this.f136623i;
            if (str16 != null) {
                iJ += gl5.a.j(6, str16);
            }
            int iE = iJ + gl5.a.e(7, this.f136624m) + gl5.a.e(8, this.f136625n);
            String str17 = this.f136626o;
            if (str17 != null) {
                iE += gl5.a.j(9, str17);
            }
            String str18 = this.f136627p;
            if (str18 != null) {
                iE += gl5.a.j(10, str18);
            }
            String str19 = this.f136628q;
            if (str19 != null) {
                iE += gl5.a.j(11, str19);
            }
            String str20 = this.f136629r;
            return str20 != null ? iE + gl5.a.j(12, str20) : iE;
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
        f4 f4Var = (f4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                f4Var.f136618d = aVar3.k(iIntValue);
                return 0;
            case 2:
                f4Var.f136619e = aVar3.k(iIntValue);
                return 0;
            case 3:
                f4Var.f136620f = aVar3.k(iIntValue);
                return 0;
            case 4:
                f4Var.f136621g = aVar3.k(iIntValue);
                return 0;
            case 5:
                f4Var.f136622h = aVar3.k(iIntValue);
                return 0;
            case 6:
                f4Var.f136623i = aVar3.k(iIntValue);
                return 0;
            case 7:
                f4Var.f136624m = aVar3.g(iIntValue);
                return 0;
            case 8:
                f4Var.f136625n = aVar3.g(iIntValue);
                return 0;
            case 9:
                f4Var.f136626o = aVar3.k(iIntValue);
                return 0;
            case 10:
                f4Var.f136627p = aVar3.k(iIntValue);
                return 0;
            case 11:
                f4Var.f136628q = aVar3.k(iIntValue);
                return 0;
            case 12:
                f4Var.f136629r = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
