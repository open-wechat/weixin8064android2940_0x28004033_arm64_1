package com.tencent.mm.plugin.luckymoney.model;

/* loaded from: classes10.dex */
public class b4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f136516d;

    /* renamed from: e, reason: collision with root package name */
    public String f136517e;

    /* renamed from: f, reason: collision with root package name */
    public long f136518f;

    /* renamed from: g, reason: collision with root package name */
    public String f136519g;

    /* renamed from: h, reason: collision with root package name */
    public int f136520h;

    /* renamed from: i, reason: collision with root package name */
    public String f136521i;

    /* renamed from: m, reason: collision with root package name */
    public String f136522m;

    /* renamed from: n, reason: collision with root package name */
    public long f136523n;

    /* renamed from: o, reason: collision with root package name */
    public long f136524o;

    /* renamed from: p, reason: collision with root package name */
    public long f136525p;

    /* renamed from: q, reason: collision with root package name */
    public int f136526q;

    /* renamed from: r, reason: collision with root package name */
    public int f136527r;

    /* renamed from: s, reason: collision with root package name */
    public String f136528s;

    /* renamed from: t, reason: collision with root package name */
    public String f136529t;

    /* renamed from: u, reason: collision with root package name */
    public int f136530u;

    /* renamed from: v, reason: collision with root package name */
    public String f136531v;

    /* renamed from: w, reason: collision with root package name */
    public String f136532w;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b4)) {
            return false;
        }
        b4 b4Var = (b4) fVar;
        return oy0.f.a(this.f136516d, b4Var.f136516d) && oy0.f.a(this.f136517e, b4Var.f136517e) && oy0.f.a(Long.valueOf(this.f136518f), Long.valueOf(b4Var.f136518f)) && oy0.f.a(this.f136519g, b4Var.f136519g) && oy0.f.a(Integer.valueOf(this.f136520h), Integer.valueOf(b4Var.f136520h)) && oy0.f.a(this.f136521i, b4Var.f136521i) && oy0.f.a(this.f136522m, b4Var.f136522m) && oy0.f.a(Long.valueOf(this.f136523n), Long.valueOf(b4Var.f136523n)) && oy0.f.a(Long.valueOf(this.f136524o), Long.valueOf(b4Var.f136524o)) && oy0.f.a(Long.valueOf(this.f136525p), Long.valueOf(b4Var.f136525p)) && oy0.f.a(Integer.valueOf(this.f136526q), Integer.valueOf(b4Var.f136526q)) && oy0.f.a(Integer.valueOf(this.f136527r), Integer.valueOf(b4Var.f136527r)) && oy0.f.a(this.f136528s, b4Var.f136528s) && oy0.f.a(this.f136529t, b4Var.f136529t) && oy0.f.a(Integer.valueOf(this.f136530u), Integer.valueOf(b4Var.f136530u)) && oy0.f.a(this.f136531v, b4Var.f136531v) && oy0.f.a(this.f136532w, b4Var.f136532w);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f136516d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f136517e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.h(3, this.f136518f);
            String str3 = this.f136519g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.e(5, this.f136520h);
            String str4 = this.f136521i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f136522m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            aVar.h(8, this.f136523n);
            aVar.h(9, this.f136524o);
            aVar.h(10, this.f136525p);
            aVar.e(11, this.f136526q);
            aVar.e(12, this.f136527r);
            String str6 = this.f136528s;
            if (str6 != null) {
                aVar.j(13, str6);
            }
            String str7 = this.f136529t;
            if (str7 != null) {
                aVar.j(14, str7);
            }
            aVar.e(15, this.f136530u);
            String str8 = this.f136531v;
            if (str8 != null) {
                aVar.j(16, str8);
            }
            String str9 = this.f136532w;
            if (str9 != null) {
                aVar.j(17, str9);
            }
            return 0;
        }
        if (i16 == 1) {
            String str10 = this.f136516d;
            int iJ = str10 != null ? gl5.a.j(1, str10) + 0 : 0;
            String str11 = this.f136517e;
            if (str11 != null) {
                iJ += gl5.a.j(2, str11);
            }
            int iH = iJ + gl5.a.h(3, this.f136518f);
            String str12 = this.f136519g;
            if (str12 != null) {
                iH += gl5.a.j(4, str12);
            }
            int iE = iH + gl5.a.e(5, this.f136520h);
            String str13 = this.f136521i;
            if (str13 != null) {
                iE += gl5.a.j(6, str13);
            }
            String str14 = this.f136522m;
            if (str14 != null) {
                iE += gl5.a.j(7, str14);
            }
            int iH2 = iE + gl5.a.h(8, this.f136523n) + gl5.a.h(9, this.f136524o) + gl5.a.h(10, this.f136525p) + gl5.a.e(11, this.f136526q) + gl5.a.e(12, this.f136527r);
            String str15 = this.f136528s;
            if (str15 != null) {
                iH2 += gl5.a.j(13, str15);
            }
            String str16 = this.f136529t;
            if (str16 != null) {
                iH2 += gl5.a.j(14, str16);
            }
            int iE2 = iH2 + gl5.a.e(15, this.f136530u);
            String str17 = this.f136531v;
            if (str17 != null) {
                iE2 += gl5.a.j(16, str17);
            }
            String str18 = this.f136532w;
            return str18 != null ? iE2 + gl5.a.j(17, str18) : iE2;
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
        b4 b4Var = (b4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                b4Var.f136516d = aVar3.k(iIntValue);
                return 0;
            case 2:
                b4Var.f136517e = aVar3.k(iIntValue);
                return 0;
            case 3:
                b4Var.f136518f = aVar3.i(iIntValue);
                return 0;
            case 4:
                b4Var.f136519g = aVar3.k(iIntValue);
                return 0;
            case 5:
                b4Var.f136520h = aVar3.g(iIntValue);
                return 0;
            case 6:
                b4Var.f136521i = aVar3.k(iIntValue);
                return 0;
            case 7:
                b4Var.f136522m = aVar3.k(iIntValue);
                return 0;
            case 8:
                b4Var.f136523n = aVar3.i(iIntValue);
                return 0;
            case 9:
                b4Var.f136524o = aVar3.i(iIntValue);
                return 0;
            case 10:
                b4Var.f136525p = aVar3.i(iIntValue);
                return 0;
            case 11:
                b4Var.f136526q = aVar3.g(iIntValue);
                return 0;
            case 12:
                b4Var.f136527r = aVar3.g(iIntValue);
                return 0;
            case 13:
                b4Var.f136528s = aVar3.k(iIntValue);
                return 0;
            case 14:
                b4Var.f136529t = aVar3.k(iIntValue);
                return 0;
            case 15:
                b4Var.f136530u = aVar3.g(iIntValue);
                return 0;
            case 16:
                b4Var.f136531v = aVar3.k(iIntValue);
                return 0;
            case 17:
                b4Var.f136532w = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
