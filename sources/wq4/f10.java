package wq4;

/* loaded from: classes9.dex */
public class f10 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f398690d;

    /* renamed from: e, reason: collision with root package name */
    public int f398691e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f398692f;

    /* renamed from: g, reason: collision with root package name */
    public long f398693g;

    /* renamed from: h, reason: collision with root package name */
    public int f398694h;

    /* renamed from: i, reason: collision with root package name */
    public int f398695i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f10)) {
            return false;
        }
        f10 f10Var = (f10) fVar;
        return oy0.f.a(this.f398690d, f10Var.f398690d) && oy0.f.a(Integer.valueOf(this.f398691e), Integer.valueOf(f10Var.f398691e)) && oy0.f.a(this.f398692f, f10Var.f398692f) && oy0.f.a(Long.valueOf(this.f398693g), Long.valueOf(f10Var.f398693g)) && oy0.f.a(Integer.valueOf(this.f398694h), Integer.valueOf(f10Var.f398694h)) && oy0.f.a(Integer.valueOf(this.f398695i), Integer.valueOf(f10Var.f398695i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            com.tencent.mm.protobuf.g gVar = this.f398690d;
            if (gVar != null) {
                aVar.b(1, gVar);
            }
            aVar.e(2, this.f398691e);
            com.tencent.mm.protobuf.g gVar2 = this.f398692f;
            if (gVar2 != null) {
                aVar.b(3, gVar2);
            }
            aVar.h(4, this.f398693g);
            aVar.e(5, this.f398694h);
            aVar.e(6, this.f398695i);
            return 0;
        }
        if (i16 == 1) {
            com.tencent.mm.protobuf.g gVar3 = this.f398690d;
            int iB = (gVar3 != null ? 0 + gl5.a.b(1, gVar3) : 0) + gl5.a.e(2, this.f398691e);
            com.tencent.mm.protobuf.g gVar4 = this.f398692f;
            if (gVar4 != null) {
                iB += gl5.a.b(3, gVar4);
            }
            return iB + gl5.a.h(4, this.f398693g) + gl5.a.e(5, this.f398694h) + gl5.a.e(6, this.f398695i);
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
        f10 f10Var = (f10) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                f10Var.f398690d = aVar3.d(iIntValue);
                return 0;
            case 2:
                f10Var.f398691e = aVar3.g(iIntValue);
                return 0;
            case 3:
                f10Var.f398692f = aVar3.d(iIntValue);
                return 0;
            case 4:
                f10Var.f398693g = aVar3.i(iIntValue);
                return 0;
            case 5:
                f10Var.f398694h = aVar3.g(iIntValue);
                return 0;
            case 6:
                f10Var.f398695i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
