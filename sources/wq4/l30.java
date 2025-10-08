package wq4;

/* loaded from: classes8.dex */
public class l30 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f403705d;

    /* renamed from: e, reason: collision with root package name */
    public String f403706e;

    /* renamed from: f, reason: collision with root package name */
    public int f403707f;

    /* renamed from: g, reason: collision with root package name */
    public int f403708g;

    /* renamed from: h, reason: collision with root package name */
    public int f403709h;

    /* renamed from: i, reason: collision with root package name */
    public int f403710i;

    /* renamed from: m, reason: collision with root package name */
    public int f403711m;

    /* renamed from: n, reason: collision with root package name */
    public int f403712n;

    /* renamed from: o, reason: collision with root package name */
    public int f403713o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l30)) {
            return false;
        }
        l30 l30Var = (l30) fVar;
        return oy0.f.a(this.f403705d, l30Var.f403705d) && oy0.f.a(this.f403706e, l30Var.f403706e) && oy0.f.a(Integer.valueOf(this.f403707f), Integer.valueOf(l30Var.f403707f)) && oy0.f.a(Integer.valueOf(this.f403708g), Integer.valueOf(l30Var.f403708g)) && oy0.f.a(Integer.valueOf(this.f403709h), Integer.valueOf(l30Var.f403709h)) && oy0.f.a(Integer.valueOf(this.f403710i), Integer.valueOf(l30Var.f403710i)) && oy0.f.a(Integer.valueOf(this.f403711m), Integer.valueOf(l30Var.f403711m)) && oy0.f.a(Integer.valueOf(this.f403712n), Integer.valueOf(l30Var.f403712n)) && oy0.f.a(Integer.valueOf(this.f403713o), Integer.valueOf(l30Var.f403713o));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f403705d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f403706e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f403707f);
            aVar.e(5, this.f403708g);
            aVar.e(6, this.f403709h);
            aVar.e(8, this.f403710i);
            aVar.e(9, this.f403711m);
            aVar.e(10, this.f403712n);
            aVar.e(11, this.f403713o);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f403705d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f403706e;
            if (str4 != null) {
                iJ += gl5.a.j(3, str4);
            }
            return iJ + gl5.a.e(4, this.f403707f) + gl5.a.e(5, this.f403708g) + gl5.a.e(6, this.f403709h) + gl5.a.e(8, this.f403710i) + gl5.a.e(9, this.f403711m) + gl5.a.e(10, this.f403712n) + gl5.a.e(11, this.f403713o);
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
        l30 l30Var = (l30) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                l30Var.f403705d = aVar3.k(iIntValue);
                return 0;
            case 2:
            case 7:
            default:
                return -1;
            case 3:
                l30Var.f403706e = aVar3.k(iIntValue);
                return 0;
            case 4:
                l30Var.f403707f = aVar3.g(iIntValue);
                return 0;
            case 5:
                l30Var.f403708g = aVar3.g(iIntValue);
                return 0;
            case 6:
                l30Var.f403709h = aVar3.g(iIntValue);
                return 0;
            case 8:
                l30Var.f403710i = aVar3.g(iIntValue);
                return 0;
            case 9:
                l30Var.f403711m = aVar3.g(iIntValue);
                return 0;
            case 10:
                l30Var.f403712n = aVar3.g(iIntValue);
                return 0;
            case 11:
                l30Var.f403713o = aVar3.g(iIntValue);
                return 0;
        }
    }
}
