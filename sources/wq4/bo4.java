package wq4;

/* loaded from: classes7.dex */
public class bo4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f395780d;

    /* renamed from: e, reason: collision with root package name */
    public String f395781e;

    /* renamed from: f, reason: collision with root package name */
    public String f395782f;

    /* renamed from: g, reason: collision with root package name */
    public int f395783g;

    /* renamed from: h, reason: collision with root package name */
    public String f395784h;

    /* renamed from: i, reason: collision with root package name */
    public String f395785i;

    /* renamed from: m, reason: collision with root package name */
    public String f395786m;

    /* renamed from: n, reason: collision with root package name */
    public String f395787n;

    /* renamed from: o, reason: collision with root package name */
    public String f395788o;

    /* renamed from: p, reason: collision with root package name */
    public int f395789p;

    /* renamed from: q, reason: collision with root package name */
    public int f395790q;

    /* renamed from: r, reason: collision with root package name */
    public int f395791r;

    /* renamed from: s, reason: collision with root package name */
    public long f395792s;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bo4)) {
            return false;
        }
        bo4 bo4Var = (bo4) fVar;
        return oy0.f.a(this.f395780d, bo4Var.f395780d) && oy0.f.a(this.f395781e, bo4Var.f395781e) && oy0.f.a(this.f395782f, bo4Var.f395782f) && oy0.f.a(Integer.valueOf(this.f395783g), Integer.valueOf(bo4Var.f395783g)) && oy0.f.a(this.f395784h, bo4Var.f395784h) && oy0.f.a(this.f395785i, bo4Var.f395785i) && oy0.f.a(this.f395786m, bo4Var.f395786m) && oy0.f.a(this.f395787n, bo4Var.f395787n) && oy0.f.a(this.f395788o, bo4Var.f395788o) && oy0.f.a(Integer.valueOf(this.f395789p), Integer.valueOf(bo4Var.f395789p)) && oy0.f.a(Integer.valueOf(this.f395790q), Integer.valueOf(bo4Var.f395790q)) && oy0.f.a(Integer.valueOf(this.f395791r), Integer.valueOf(bo4Var.f395791r)) && oy0.f.a(Long.valueOf(this.f395792s), Long.valueOf(bo4Var.f395792s));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f395780d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f395781e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f395782f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.e(4, this.f395783g);
            String str4 = this.f395784h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f395785i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f395786m;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            String str7 = this.f395787n;
            if (str7 != null) {
                aVar.j(8, str7);
            }
            String str8 = this.f395788o;
            if (str8 != null) {
                aVar.j(9, str8);
            }
            aVar.e(10, this.f395789p);
            aVar.e(11, this.f395790q);
            aVar.e(12, this.f395791r);
            aVar.h(13, this.f395792s);
            return 0;
        }
        if (i16 == 1) {
            String str9 = this.f395780d;
            int iJ = str9 != null ? 0 + gl5.a.j(1, str9) : 0;
            String str10 = this.f395781e;
            if (str10 != null) {
                iJ += gl5.a.j(2, str10);
            }
            String str11 = this.f395782f;
            if (str11 != null) {
                iJ += gl5.a.j(3, str11);
            }
            int iE = iJ + gl5.a.e(4, this.f395783g);
            String str12 = this.f395784h;
            if (str12 != null) {
                iE += gl5.a.j(5, str12);
            }
            String str13 = this.f395785i;
            if (str13 != null) {
                iE += gl5.a.j(6, str13);
            }
            String str14 = this.f395786m;
            if (str14 != null) {
                iE += gl5.a.j(7, str14);
            }
            String str15 = this.f395787n;
            if (str15 != null) {
                iE += gl5.a.j(8, str15);
            }
            String str16 = this.f395788o;
            if (str16 != null) {
                iE += gl5.a.j(9, str16);
            }
            return iE + gl5.a.e(10, this.f395789p) + gl5.a.e(11, this.f395790q) + gl5.a.e(12, this.f395791r) + gl5.a.h(13, this.f395792s);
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
        bo4 bo4Var = (bo4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                bo4Var.f395780d = aVar3.k(iIntValue);
                return 0;
            case 2:
                bo4Var.f395781e = aVar3.k(iIntValue);
                return 0;
            case 3:
                bo4Var.f395782f = aVar3.k(iIntValue);
                return 0;
            case 4:
                bo4Var.f395783g = aVar3.g(iIntValue);
                return 0;
            case 5:
                bo4Var.f395784h = aVar3.k(iIntValue);
                return 0;
            case 6:
                bo4Var.f395785i = aVar3.k(iIntValue);
                return 0;
            case 7:
                bo4Var.f395786m = aVar3.k(iIntValue);
                return 0;
            case 8:
                bo4Var.f395787n = aVar3.k(iIntValue);
                return 0;
            case 9:
                bo4Var.f395788o = aVar3.k(iIntValue);
                return 0;
            case 10:
                bo4Var.f395789p = aVar3.g(iIntValue);
                return 0;
            case 11:
                bo4Var.f395790q = aVar3.g(iIntValue);
                return 0;
            case 12:
                bo4Var.f395791r = aVar3.g(iIntValue);
                return 0;
            case 13:
                bo4Var.f395792s = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
