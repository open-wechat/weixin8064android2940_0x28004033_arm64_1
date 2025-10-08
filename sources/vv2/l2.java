package vv2;

/* loaded from: classes9.dex */
public class l2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f386580d;

    /* renamed from: e, reason: collision with root package name */
    public String f386581e;

    /* renamed from: f, reason: collision with root package name */
    public String f386582f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f386583g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f386584h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f386585i;

    /* renamed from: m, reason: collision with root package name */
    public String f386586m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f386587n;

    /* renamed from: o, reason: collision with root package name */
    public double f386588o;

    /* renamed from: p, reason: collision with root package name */
    public int f386589p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f386590q;

    /* renamed from: r, reason: collision with root package name */
    public String f386591r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f386592s;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l2)) {
            return false;
        }
        l2 l2Var = (l2) fVar;
        return oy0.f.a(this.f386580d, l2Var.f386580d) && oy0.f.a(this.f386581e, l2Var.f386581e) && oy0.f.a(this.f386582f, l2Var.f386582f) && oy0.f.a(Boolean.valueOf(this.f386583g), Boolean.valueOf(l2Var.f386583g)) && oy0.f.a(Boolean.valueOf(this.f386584h), Boolean.valueOf(l2Var.f386584h)) && oy0.f.a(Boolean.valueOf(this.f386585i), Boolean.valueOf(l2Var.f386585i)) && oy0.f.a(this.f386586m, l2Var.f386586m) && oy0.f.a(Boolean.valueOf(this.f386587n), Boolean.valueOf(l2Var.f386587n)) && oy0.f.a(Double.valueOf(this.f386588o), Double.valueOf(l2Var.f386588o)) && oy0.f.a(Integer.valueOf(this.f386589p), Integer.valueOf(l2Var.f386589p)) && oy0.f.a(Boolean.valueOf(this.f386590q), Boolean.valueOf(l2Var.f386590q)) && oy0.f.a(this.f386591r, l2Var.f386591r) && oy0.f.a(Boolean.valueOf(this.f386592s), Boolean.valueOf(l2Var.f386592s));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f386580d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f386581e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f386582f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.a(4, this.f386583g);
            aVar.a(5, this.f386584h);
            aVar.a(6, this.f386585i);
            String str4 = this.f386586m;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            aVar.a(8, this.f386587n);
            aVar.c(9, this.f386588o);
            aVar.e(10, this.f386589p);
            aVar.a(11, this.f386590q);
            String str5 = this.f386591r;
            if (str5 != null) {
                aVar.j(12, str5);
            }
            aVar.a(13, this.f386592s);
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f386580d;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            String str7 = this.f386581e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f386582f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            int iA = iJ + gl5.a.a(4, this.f386583g) + gl5.a.a(5, this.f386584h) + gl5.a.a(6, this.f386585i);
            String str9 = this.f386586m;
            if (str9 != null) {
                iA += gl5.a.j(7, str9);
            }
            int iA2 = iA + gl5.a.a(8, this.f386587n) + gl5.a.c(9, this.f386588o) + gl5.a.e(10, this.f386589p) + gl5.a.a(11, this.f386590q);
            String str10 = this.f386591r;
            if (str10 != null) {
                iA2 += gl5.a.j(12, str10);
            }
            return iA2 + gl5.a.a(13, this.f386592s);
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
        l2 l2Var = (l2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                l2Var.f386580d = aVar3.k(iIntValue);
                return 0;
            case 2:
                l2Var.f386581e = aVar3.k(iIntValue);
                return 0;
            case 3:
                l2Var.f386582f = aVar3.k(iIntValue);
                return 0;
            case 4:
                l2Var.f386583g = aVar3.c(iIntValue);
                return 0;
            case 5:
                l2Var.f386584h = aVar3.c(iIntValue);
                return 0;
            case 6:
                l2Var.f386585i = aVar3.c(iIntValue);
                return 0;
            case 7:
                l2Var.f386586m = aVar3.k(iIntValue);
                return 0;
            case 8:
                l2Var.f386587n = aVar3.c(iIntValue);
                return 0;
            case 9:
                l2Var.f386588o = aVar3.e(iIntValue);
                return 0;
            case 10:
                l2Var.f386589p = aVar3.g(iIntValue);
                return 0;
            case 11:
                l2Var.f386590q = aVar3.c(iIntValue);
                return 0;
            case 12:
                l2Var.f386591r = aVar3.k(iIntValue);
                return 0;
            case 13:
                l2Var.f386592s = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
