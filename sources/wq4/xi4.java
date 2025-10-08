package wq4;

/* loaded from: classes8.dex */
public class xi4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f414357d;

    /* renamed from: e, reason: collision with root package name */
    public String f414358e;

    /* renamed from: f, reason: collision with root package name */
    public String f414359f;

    /* renamed from: g, reason: collision with root package name */
    public String f414360g;

    /* renamed from: h, reason: collision with root package name */
    public String f414361h;

    /* renamed from: i, reason: collision with root package name */
    public int f414362i;

    /* renamed from: m, reason: collision with root package name */
    public int f414363m;

    /* renamed from: n, reason: collision with root package name */
    public String f414364n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xi4)) {
            return false;
        }
        xi4 xi4Var = (xi4) fVar;
        return oy0.f.a(Integer.valueOf(this.f414357d), Integer.valueOf(xi4Var.f414357d)) && oy0.f.a(this.f414358e, xi4Var.f414358e) && oy0.f.a(this.f414359f, xi4Var.f414359f) && oy0.f.a(this.f414360g, xi4Var.f414360g) && oy0.f.a(this.f414361h, xi4Var.f414361h) && oy0.f.a(Integer.valueOf(this.f414362i), Integer.valueOf(xi4Var.f414362i)) && oy0.f.a(Integer.valueOf(this.f414363m), Integer.valueOf(xi4Var.f414363m)) && oy0.f.a(this.f414364n, xi4Var.f414364n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f414357d);
            String str = this.f414358e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f414359f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f414360g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f414361h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            aVar.e(6, this.f414362i);
            aVar.e(7, this.f414363m);
            String str5 = this.f414364n;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f414357d) + 0;
            String str6 = this.f414358e;
            if (str6 != null) {
                iE += gl5.a.j(2, str6);
            }
            String str7 = this.f414359f;
            if (str7 != null) {
                iE += gl5.a.j(3, str7);
            }
            String str8 = this.f414360g;
            if (str8 != null) {
                iE += gl5.a.j(4, str8);
            }
            String str9 = this.f414361h;
            if (str9 != null) {
                iE += gl5.a.j(5, str9);
            }
            int iE2 = iE + gl5.a.e(6, this.f414362i) + gl5.a.e(7, this.f414363m);
            String str10 = this.f414364n;
            return str10 != null ? iE2 + gl5.a.j(8, str10) : iE2;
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
        xi4 xi4Var = (xi4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                xi4Var.f414357d = aVar3.g(iIntValue);
                return 0;
            case 2:
                xi4Var.f414358e = aVar3.k(iIntValue);
                return 0;
            case 3:
                xi4Var.f414359f = aVar3.k(iIntValue);
                return 0;
            case 4:
                xi4Var.f414360g = aVar3.k(iIntValue);
                return 0;
            case 5:
                xi4Var.f414361h = aVar3.k(iIntValue);
                return 0;
            case 6:
                xi4Var.f414362i = aVar3.g(iIntValue);
                return 0;
            case 7:
                xi4Var.f414363m = aVar3.g(iIntValue);
                return 0;
            case 8:
                xi4Var.f414364n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
