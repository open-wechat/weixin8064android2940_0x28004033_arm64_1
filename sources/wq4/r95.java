package wq4;

/* loaded from: classes4.dex */
public class r95 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public float f408895d;

    /* renamed from: e */
    public float f408896e;

    /* renamed from: f */
    public String f408897f;

    /* renamed from: g */
    public String f408898g;

    /* renamed from: h */
    public String f408899h;

    /* renamed from: i */
    public String f408900i;

    /* renamed from: m */
    public int f408901m;

    /* renamed from: n */
    public String f408902n;

    /* renamed from: o */
    public int f408903o;

    /* renamed from: p */
    public int f408904p;

    /* renamed from: q */
    public int f408905q;

    /* renamed from: r */
    public float f408906r;

    /* renamed from: s */
    public com.tencent.mm.protobuf.g f408907s;

    /* renamed from: t */
    public int f408908t;

    /* renamed from: u */
    public String f408909u;

    /* renamed from: v */
    public String f408910v;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r95)) {
            return false;
        }
        r95 r95Var = (r95) fVar;
        return oy0.f.a(Float.valueOf(this.f408895d), Float.valueOf(r95Var.f408895d)) && oy0.f.a(Float.valueOf(this.f408896e), Float.valueOf(r95Var.f408896e)) && oy0.f.a(this.f408897f, r95Var.f408897f) && oy0.f.a(this.f408898g, r95Var.f408898g) && oy0.f.a(this.f408899h, r95Var.f408899h) && oy0.f.a(this.f408900i, r95Var.f408900i) && oy0.f.a(Integer.valueOf(this.f408901m), Integer.valueOf(r95Var.f408901m)) && oy0.f.a(this.f408902n, r95Var.f408902n) && oy0.f.a(Integer.valueOf(this.f408903o), Integer.valueOf(r95Var.f408903o)) && oy0.f.a(Integer.valueOf(this.f408904p), Integer.valueOf(r95Var.f408904p)) && oy0.f.a(Integer.valueOf(this.f408905q), Integer.valueOf(r95Var.f408905q)) && oy0.f.a(Float.valueOf(this.f408906r), Float.valueOf(r95Var.f408906r)) && oy0.f.a(this.f408907s, r95Var.f408907s) && oy0.f.a(Integer.valueOf(this.f408908t), Integer.valueOf(r95Var.f408908t)) && oy0.f.a(this.f408909u, r95Var.f408909u) && oy0.f.a(this.f408910v, r95Var.f408910v);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.d(1, this.f408895d);
            aVar.d(2, this.f408896e);
            String str = this.f408897f;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f408898g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f408899h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f408900i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            aVar.e(7, this.f408901m);
            String str5 = this.f408902n;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            aVar.e(9, this.f408903o);
            aVar.e(10, this.f408904p);
            aVar.e(11, this.f408905q);
            aVar.d(12, this.f408906r);
            com.tencent.mm.protobuf.g gVar = this.f408907s;
            if (gVar != null) {
                aVar.b(13, gVar);
            }
            aVar.e(14, this.f408908t);
            String str6 = this.f408909u;
            if (str6 != null) {
                aVar.j(15, str6);
            }
            String str7 = this.f408910v;
            if (str7 != null) {
                aVar.j(16, str7);
            }
            return 0;
        }
        if (i16 == 1) {
            int iD = gl5.a.d(1, this.f408895d) + 0 + gl5.a.d(2, this.f408896e);
            String str8 = this.f408897f;
            if (str8 != null) {
                iD += gl5.a.j(3, str8);
            }
            String str9 = this.f408898g;
            if (str9 != null) {
                iD += gl5.a.j(4, str9);
            }
            String str10 = this.f408899h;
            if (str10 != null) {
                iD += gl5.a.j(5, str10);
            }
            String str11 = this.f408900i;
            if (str11 != null) {
                iD += gl5.a.j(6, str11);
            }
            int iE = iD + gl5.a.e(7, this.f408901m);
            String str12 = this.f408902n;
            if (str12 != null) {
                iE += gl5.a.j(8, str12);
            }
            int iE2 = iE + gl5.a.e(9, this.f408903o) + gl5.a.e(10, this.f408904p) + gl5.a.e(11, this.f408905q) + gl5.a.d(12, this.f408906r);
            com.tencent.mm.protobuf.g gVar2 = this.f408907s;
            if (gVar2 != null) {
                iE2 += gl5.a.b(13, gVar2);
            }
            int iE3 = iE2 + gl5.a.e(14, this.f408908t);
            String str13 = this.f408909u;
            if (str13 != null) {
                iE3 += gl5.a.j(15, str13);
            }
            String str14 = this.f408910v;
            return str14 != null ? iE3 + gl5.a.j(16, str14) : iE3;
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
        r95 r95Var = (r95) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                r95Var.f408895d = aVar3.f(iIntValue);
                return 0;
            case 2:
                r95Var.f408896e = aVar3.f(iIntValue);
                return 0;
            case 3:
                r95Var.f408897f = aVar3.k(iIntValue);
                return 0;
            case 4:
                r95Var.f408898g = aVar3.k(iIntValue);
                return 0;
            case 5:
                r95Var.f408899h = aVar3.k(iIntValue);
                return 0;
            case 6:
                r95Var.f408900i = aVar3.k(iIntValue);
                return 0;
            case 7:
                r95Var.f408901m = aVar3.g(iIntValue);
                return 0;
            case 8:
                r95Var.f408902n = aVar3.k(iIntValue);
                return 0;
            case 9:
                r95Var.f408903o = aVar3.g(iIntValue);
                return 0;
            case 10:
                r95Var.f408904p = aVar3.g(iIntValue);
                return 0;
            case 11:
                r95Var.f408905q = aVar3.g(iIntValue);
                return 0;
            case 12:
                r95Var.f408906r = aVar3.f(iIntValue);
                return 0;
            case 13:
                r95Var.f408907s = aVar3.d(iIntValue);
                return 0;
            case 14:
                r95Var.f408908t = aVar3.g(iIntValue);
                return 0;
            case 15:
                r95Var.f408909u = aVar3.k(iIntValue);
                return 0;
            case 16:
                r95Var.f408910v = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
