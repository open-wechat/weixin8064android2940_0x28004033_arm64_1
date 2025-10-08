package wq4;

/* loaded from: classes13.dex */
public class xk0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f414406d;

    /* renamed from: e, reason: collision with root package name */
    public String f414407e;

    /* renamed from: f, reason: collision with root package name */
    public String f414408f;

    /* renamed from: g, reason: collision with root package name */
    public int f414409g;

    /* renamed from: h, reason: collision with root package name */
    public String f414410h;

    /* renamed from: i, reason: collision with root package name */
    public String f414411i;

    /* renamed from: m, reason: collision with root package name */
    public int f414412m;

    /* renamed from: n, reason: collision with root package name */
    public String f414413n;

    /* renamed from: o, reason: collision with root package name */
    public int f414414o;

    /* renamed from: p, reason: collision with root package name */
    public int f414415p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xk0)) {
            return false;
        }
        xk0 xk0Var = (xk0) fVar;
        return oy0.f.a(this.f414406d, xk0Var.f414406d) && oy0.f.a(this.f414407e, xk0Var.f414407e) && oy0.f.a(this.f414408f, xk0Var.f414408f) && oy0.f.a(Integer.valueOf(this.f414409g), Integer.valueOf(xk0Var.f414409g)) && oy0.f.a(this.f414410h, xk0Var.f414410h) && oy0.f.a(this.f414411i, xk0Var.f414411i) && oy0.f.a(Integer.valueOf(this.f414412m), Integer.valueOf(xk0Var.f414412m)) && oy0.f.a(this.f414413n, xk0Var.f414413n) && oy0.f.a(Integer.valueOf(this.f414414o), Integer.valueOf(xk0Var.f414414o)) && oy0.f.a(Integer.valueOf(this.f414415p), Integer.valueOf(xk0Var.f414415p));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f414406d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f414407e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f414408f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.e(4, this.f414409g);
            String str4 = this.f414410h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f414411i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            aVar.e(7, this.f414412m);
            String str6 = this.f414413n;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            aVar.e(9, this.f414414o);
            aVar.e(10, this.f414415p);
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f414406d;
            int iJ = str7 != null ? 0 + gl5.a.j(1, str7) : 0;
            String str8 = this.f414407e;
            if (str8 != null) {
                iJ += gl5.a.j(2, str8);
            }
            String str9 = this.f414408f;
            if (str9 != null) {
                iJ += gl5.a.j(3, str9);
            }
            int iE = iJ + gl5.a.e(4, this.f414409g);
            String str10 = this.f414410h;
            if (str10 != null) {
                iE += gl5.a.j(5, str10);
            }
            String str11 = this.f414411i;
            if (str11 != null) {
                iE += gl5.a.j(6, str11);
            }
            int iE2 = iE + gl5.a.e(7, this.f414412m);
            String str12 = this.f414413n;
            if (str12 != null) {
                iE2 += gl5.a.j(8, str12);
            }
            return iE2 + gl5.a.e(9, this.f414414o) + gl5.a.e(10, this.f414415p);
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
        xk0 xk0Var = (xk0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                xk0Var.f414406d = aVar3.k(iIntValue);
                return 0;
            case 2:
                xk0Var.f414407e = aVar3.k(iIntValue);
                return 0;
            case 3:
                xk0Var.f414408f = aVar3.k(iIntValue);
                return 0;
            case 4:
                xk0Var.f414409g = aVar3.g(iIntValue);
                return 0;
            case 5:
                xk0Var.f414410h = aVar3.k(iIntValue);
                return 0;
            case 6:
                xk0Var.f414411i = aVar3.k(iIntValue);
                return 0;
            case 7:
                xk0Var.f414412m = aVar3.g(iIntValue);
                return 0;
            case 8:
                xk0Var.f414413n = aVar3.k(iIntValue);
                return 0;
            case 9:
                xk0Var.f414414o = aVar3.g(iIntValue);
                return 0;
            case 10:
                xk0Var.f414415p = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
