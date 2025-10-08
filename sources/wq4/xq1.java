package wq4;

/* loaded from: classes9.dex */
public class xq1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f414548d;

    /* renamed from: e, reason: collision with root package name */
    public int f414549e;

    /* renamed from: f, reason: collision with root package name */
    public String f414550f;

    /* renamed from: g, reason: collision with root package name */
    public int f414551g;

    /* renamed from: h, reason: collision with root package name */
    public String f414552h;

    /* renamed from: i, reason: collision with root package name */
    public String f414553i;

    /* renamed from: m, reason: collision with root package name */
    public int f414554m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xq1)) {
            return false;
        }
        xq1 xq1Var = (xq1) fVar;
        return oy0.f.a(Integer.valueOf(this.f414548d), Integer.valueOf(xq1Var.f414548d)) && oy0.f.a(Integer.valueOf(this.f414549e), Integer.valueOf(xq1Var.f414549e)) && oy0.f.a(this.f414550f, xq1Var.f414550f) && oy0.f.a(Integer.valueOf(this.f414551g), Integer.valueOf(xq1Var.f414551g)) && oy0.f.a(this.f414552h, xq1Var.f414552h) && oy0.f.a(this.f414553i, xq1Var.f414553i) && oy0.f.a(Integer.valueOf(this.f414554m), Integer.valueOf(xq1Var.f414554m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f414548d);
            aVar.e(2, this.f414549e);
            String str = this.f414550f;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f414551g);
            String str2 = this.f414552h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f414553i;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            aVar.e(7, this.f414554m);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f414548d) + 0 + gl5.a.e(2, this.f414549e);
            String str4 = this.f414550f;
            if (str4 != null) {
                iE += gl5.a.j(3, str4);
            }
            int iE2 = iE + gl5.a.e(4, this.f414551g);
            String str5 = this.f414552h;
            if (str5 != null) {
                iE2 += gl5.a.j(5, str5);
            }
            String str6 = this.f414553i;
            if (str6 != null) {
                iE2 += gl5.a.j(6, str6);
            }
            return iE2 + gl5.a.e(7, this.f414554m);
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
        xq1 xq1Var = (xq1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                xq1Var.f414548d = aVar3.g(iIntValue);
                return 0;
            case 2:
                xq1Var.f414549e = aVar3.g(iIntValue);
                return 0;
            case 3:
                xq1Var.f414550f = aVar3.k(iIntValue);
                return 0;
            case 4:
                xq1Var.f414551g = aVar3.g(iIntValue);
                return 0;
            case 5:
                xq1Var.f414552h = aVar3.k(iIntValue);
                return 0;
            case 6:
                xq1Var.f414553i = aVar3.k(iIntValue);
                return 0;
            case 7:
                xq1Var.f414554m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
