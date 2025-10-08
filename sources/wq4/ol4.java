package wq4;

/* loaded from: classes2.dex */
public class ol4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f406640d;

    /* renamed from: e, reason: collision with root package name */
    public int f406641e;

    /* renamed from: f, reason: collision with root package name */
    public String f406642f;

    /* renamed from: g, reason: collision with root package name */
    public String f406643g;

    /* renamed from: h, reason: collision with root package name */
    public String f406644h;

    /* renamed from: i, reason: collision with root package name */
    public String f406645i;

    /* renamed from: m, reason: collision with root package name */
    public int f406646m;

    /* renamed from: n, reason: collision with root package name */
    public int f406647n;

    /* renamed from: o, reason: collision with root package name */
    public int f406648o;

    /* renamed from: p, reason: collision with root package name */
    public String f406649p;

    /* renamed from: q, reason: collision with root package name */
    public String f406650q;

    /* renamed from: r, reason: collision with root package name */
    public String f406651r;

    /* renamed from: s, reason: collision with root package name */
    public int f406652s;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ol4)) {
            return false;
        }
        ol4 ol4Var = (ol4) fVar;
        return oy0.f.a(this.f406640d, ol4Var.f406640d) && oy0.f.a(Integer.valueOf(this.f406641e), Integer.valueOf(ol4Var.f406641e)) && oy0.f.a(this.f406642f, ol4Var.f406642f) && oy0.f.a(this.f406643g, ol4Var.f406643g) && oy0.f.a(this.f406644h, ol4Var.f406644h) && oy0.f.a(this.f406645i, ol4Var.f406645i) && oy0.f.a(Integer.valueOf(this.f406646m), Integer.valueOf(ol4Var.f406646m)) && oy0.f.a(Integer.valueOf(this.f406647n), Integer.valueOf(ol4Var.f406647n)) && oy0.f.a(Integer.valueOf(this.f406648o), Integer.valueOf(ol4Var.f406648o)) && oy0.f.a(this.f406649p, ol4Var.f406649p) && oy0.f.a(this.f406650q, ol4Var.f406650q) && oy0.f.a(this.f406651r, ol4Var.f406651r) && oy0.f.a(Integer.valueOf(this.f406652s), Integer.valueOf(ol4Var.f406652s));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f406640d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f406641e);
            String str2 = this.f406642f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f406643g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f406644h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f406645i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            aVar.e(7, this.f406646m);
            aVar.e(8, this.f406647n);
            aVar.e(9, this.f406648o);
            String str6 = this.f406649p;
            if (str6 != null) {
                aVar.j(10, str6);
            }
            String str7 = this.f406650q;
            if (str7 != null) {
                aVar.j(11, str7);
            }
            String str8 = this.f406651r;
            if (str8 != null) {
                aVar.j(12, str8);
            }
            aVar.e(13, this.f406652s);
            return 0;
        }
        if (i16 == 1) {
            String str9 = this.f406640d;
            int iJ = (str9 != null ? 0 + gl5.a.j(1, str9) : 0) + gl5.a.e(2, this.f406641e);
            String str10 = this.f406642f;
            if (str10 != null) {
                iJ += gl5.a.j(3, str10);
            }
            String str11 = this.f406643g;
            if (str11 != null) {
                iJ += gl5.a.j(4, str11);
            }
            String str12 = this.f406644h;
            if (str12 != null) {
                iJ += gl5.a.j(5, str12);
            }
            String str13 = this.f406645i;
            if (str13 != null) {
                iJ += gl5.a.j(6, str13);
            }
            int iE = iJ + gl5.a.e(7, this.f406646m) + gl5.a.e(8, this.f406647n) + gl5.a.e(9, this.f406648o);
            String str14 = this.f406649p;
            if (str14 != null) {
                iE += gl5.a.j(10, str14);
            }
            String str15 = this.f406650q;
            if (str15 != null) {
                iE += gl5.a.j(11, str15);
            }
            String str16 = this.f406651r;
            if (str16 != null) {
                iE += gl5.a.j(12, str16);
            }
            return iE + gl5.a.e(13, this.f406652s);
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
        ol4 ol4Var = (ol4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ol4Var.f406640d = aVar3.k(iIntValue);
                return 0;
            case 2:
                ol4Var.f406641e = aVar3.g(iIntValue);
                return 0;
            case 3:
                ol4Var.f406642f = aVar3.k(iIntValue);
                return 0;
            case 4:
                ol4Var.f406643g = aVar3.k(iIntValue);
                return 0;
            case 5:
                ol4Var.f406644h = aVar3.k(iIntValue);
                return 0;
            case 6:
                ol4Var.f406645i = aVar3.k(iIntValue);
                return 0;
            case 7:
                ol4Var.f406646m = aVar3.g(iIntValue);
                return 0;
            case 8:
                ol4Var.f406647n = aVar3.g(iIntValue);
                return 0;
            case 9:
                ol4Var.f406648o = aVar3.g(iIntValue);
                return 0;
            case 10:
                ol4Var.f406649p = aVar3.k(iIntValue);
                return 0;
            case 11:
                ol4Var.f406650q = aVar3.k(iIntValue);
                return 0;
            case 12:
                ol4Var.f406651r = aVar3.k(iIntValue);
                return 0;
            case 13:
                ol4Var.f406652s = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
