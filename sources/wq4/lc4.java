package wq4;

/* loaded from: classes7.dex */
public class lc4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f403952d;

    /* renamed from: e, reason: collision with root package name */
    public int f403953e;

    /* renamed from: f, reason: collision with root package name */
    public int f403954f;

    /* renamed from: g, reason: collision with root package name */
    public String f403955g;

    /* renamed from: h, reason: collision with root package name */
    public String f403956h;

    /* renamed from: i, reason: collision with root package name */
    public String f403957i;

    /* renamed from: m, reason: collision with root package name */
    public int f403958m;

    /* renamed from: n, reason: collision with root package name */
    public int f403959n;

    /* renamed from: o, reason: collision with root package name */
    public String f403960o;

    /* renamed from: p, reason: collision with root package name */
    public String f403961p;

    /* renamed from: q, reason: collision with root package name */
    public String f403962q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof lc4)) {
            return false;
        }
        lc4 lc4Var = (lc4) fVar;
        return oy0.f.a(this.f403952d, lc4Var.f403952d) && oy0.f.a(Integer.valueOf(this.f403953e), Integer.valueOf(lc4Var.f403953e)) && oy0.f.a(Integer.valueOf(this.f403954f), Integer.valueOf(lc4Var.f403954f)) && oy0.f.a(this.f403955g, lc4Var.f403955g) && oy0.f.a(this.f403956h, lc4Var.f403956h) && oy0.f.a(this.f403957i, lc4Var.f403957i) && oy0.f.a(Integer.valueOf(this.f403958m), Integer.valueOf(lc4Var.f403958m)) && oy0.f.a(Integer.valueOf(this.f403959n), Integer.valueOf(lc4Var.f403959n)) && oy0.f.a(this.f403960o, lc4Var.f403960o) && oy0.f.a(this.f403961p, lc4Var.f403961p) && oy0.f.a(this.f403962q, lc4Var.f403962q);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f403952d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f403953e);
            aVar.e(3, this.f403954f);
            String str2 = this.f403955g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f403956h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f403957i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            aVar.e(7, this.f403958m);
            aVar.e(8, this.f403959n);
            String str5 = this.f403960o;
            if (str5 != null) {
                aVar.j(9, str5);
            }
            String str6 = this.f403961p;
            if (str6 != null) {
                aVar.j(10, str6);
            }
            String str7 = this.f403962q;
            if (str7 != null) {
                aVar.j(11, str7);
            }
            return 0;
        }
        if (i16 == 1) {
            String str8 = this.f403952d;
            int iJ = (str8 != null ? 0 + gl5.a.j(1, str8) : 0) + gl5.a.e(2, this.f403953e) + gl5.a.e(3, this.f403954f);
            String str9 = this.f403955g;
            if (str9 != null) {
                iJ += gl5.a.j(4, str9);
            }
            String str10 = this.f403956h;
            if (str10 != null) {
                iJ += gl5.a.j(5, str10);
            }
            String str11 = this.f403957i;
            if (str11 != null) {
                iJ += gl5.a.j(6, str11);
            }
            int iE = iJ + gl5.a.e(7, this.f403958m) + gl5.a.e(8, this.f403959n);
            String str12 = this.f403960o;
            if (str12 != null) {
                iE += gl5.a.j(9, str12);
            }
            String str13 = this.f403961p;
            if (str13 != null) {
                iE += gl5.a.j(10, str13);
            }
            String str14 = this.f403962q;
            return str14 != null ? iE + gl5.a.j(11, str14) : iE;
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
        lc4 lc4Var = (lc4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                lc4Var.f403952d = aVar3.k(iIntValue);
                return 0;
            case 2:
                lc4Var.f403953e = aVar3.g(iIntValue);
                return 0;
            case 3:
                lc4Var.f403954f = aVar3.g(iIntValue);
                return 0;
            case 4:
                lc4Var.f403955g = aVar3.k(iIntValue);
                return 0;
            case 5:
                lc4Var.f403956h = aVar3.k(iIntValue);
                return 0;
            case 6:
                lc4Var.f403957i = aVar3.k(iIntValue);
                return 0;
            case 7:
                lc4Var.f403958m = aVar3.g(iIntValue);
                return 0;
            case 8:
                lc4Var.f403959n = aVar3.g(iIntValue);
                return 0;
            case 9:
                lc4Var.f403960o = aVar3.k(iIntValue);
                return 0;
            case 10:
                lc4Var.f403961p = aVar3.k(iIntValue);
                return 0;
            case 11:
                lc4Var.f403962q = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
