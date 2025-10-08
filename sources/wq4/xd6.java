package wq4;

/* loaded from: classes2.dex */
public class xd6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f414229d;

    /* renamed from: e, reason: collision with root package name */
    public int f414230e;

    /* renamed from: f, reason: collision with root package name */
    public String f414231f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f414232g;

    /* renamed from: h, reason: collision with root package name */
    public int f414233h;

    /* renamed from: i, reason: collision with root package name */
    public int f414234i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xd6)) {
            return false;
        }
        xd6 xd6Var = (xd6) fVar;
        return oy0.f.a(Integer.valueOf(this.f414229d), Integer.valueOf(xd6Var.f414229d)) && oy0.f.a(Integer.valueOf(this.f414230e), Integer.valueOf(xd6Var.f414230e)) && oy0.f.a(this.f414231f, xd6Var.f414231f) && oy0.f.a(this.f414232g, xd6Var.f414232g) && oy0.f.a(Integer.valueOf(this.f414233h), Integer.valueOf(xd6Var.f414233h)) && oy0.f.a(Integer.valueOf(this.f414234i), Integer.valueOf(xd6Var.f414234i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f414229d);
            aVar.e(2, this.f414230e);
            String str = this.f414231f;
            if (str != null) {
                aVar.j(3, str);
            }
            com.tencent.mm.protobuf.g gVar = this.f414232g;
            if (gVar != null) {
                aVar.b(4, gVar);
            }
            aVar.e(5, this.f414233h);
            aVar.e(6, this.f414234i);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f414229d) + 0 + gl5.a.e(2, this.f414230e);
            String str2 = this.f414231f;
            if (str2 != null) {
                iE += gl5.a.j(3, str2);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f414232g;
            if (gVar2 != null) {
                iE += gl5.a.b(4, gVar2);
            }
            return iE + gl5.a.e(5, this.f414233h) + gl5.a.e(6, this.f414234i);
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
        xd6 xd6Var = (xd6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                xd6Var.f414229d = aVar3.g(iIntValue);
                return 0;
            case 2:
                xd6Var.f414230e = aVar3.g(iIntValue);
                return 0;
            case 3:
                xd6Var.f414231f = aVar3.k(iIntValue);
                return 0;
            case 4:
                xd6Var.f414232g = aVar3.d(iIntValue);
                return 0;
            case 5:
                xd6Var.f414233h = aVar3.g(iIntValue);
                return 0;
            case 6:
                xd6Var.f414234i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
