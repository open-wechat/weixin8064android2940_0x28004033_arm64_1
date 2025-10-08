package wq4;

/* loaded from: classes4.dex */
public class xe6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f414244d;

    /* renamed from: e, reason: collision with root package name */
    public int f414245e;

    /* renamed from: f, reason: collision with root package name */
    public String f414246f;

    /* renamed from: g, reason: collision with root package name */
    public String f414247g;

    /* renamed from: h, reason: collision with root package name */
    public int f414248h;

    /* renamed from: i, reason: collision with root package name */
    public int f414249i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xe6)) {
            return false;
        }
        xe6 xe6Var = (xe6) fVar;
        return oy0.f.a(this.f414244d, xe6Var.f414244d) && oy0.f.a(Integer.valueOf(this.f414245e), Integer.valueOf(xe6Var.f414245e)) && oy0.f.a(this.f414246f, xe6Var.f414246f) && oy0.f.a(this.f414247g, xe6Var.f414247g) && oy0.f.a(Integer.valueOf(this.f414248h), Integer.valueOf(xe6Var.f414248h)) && oy0.f.a(Integer.valueOf(this.f414249i), Integer.valueOf(xe6Var.f414249i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f414244d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f414245e);
            String str2 = this.f414246f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f414247g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.e(5, this.f414248h);
            aVar.e(6, this.f414249i);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f414244d;
            int iJ = (str4 != null ? 0 + gl5.a.j(1, str4) : 0) + gl5.a.e(2, this.f414245e);
            String str5 = this.f414246f;
            if (str5 != null) {
                iJ += gl5.a.j(3, str5);
            }
            String str6 = this.f414247g;
            if (str6 != null) {
                iJ += gl5.a.j(4, str6);
            }
            return iJ + gl5.a.e(5, this.f414248h) + gl5.a.e(6, this.f414249i);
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
        xe6 xe6Var = (xe6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                xe6Var.f414244d = aVar3.k(iIntValue);
                return 0;
            case 2:
                xe6Var.f414245e = aVar3.g(iIntValue);
                return 0;
            case 3:
                xe6Var.f414246f = aVar3.k(iIntValue);
                return 0;
            case 4:
                xe6Var.f414247g = aVar3.k(iIntValue);
                return 0;
            case 5:
                xe6Var.f414248h = aVar3.g(iIntValue);
                return 0;
            case 6:
                xe6Var.f414249i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
