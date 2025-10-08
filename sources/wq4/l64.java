package wq4;

/* loaded from: classes4.dex */
public class l64 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f403802d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f403803e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l64)) {
            return false;
        }
        l64 l64Var = (l64) fVar;
        return oy0.f.a(this.f403802d, l64Var.f403802d) && oy0.f.a(this.f403803e, l64Var.f403803e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f403802d;
            if (str != null) {
                aVar.j(1, str);
            }
            com.tencent.mm.protobuf.g gVar = this.f403803e;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f403802d;
            int iJ = str2 != null ? 0 + gl5.a.j(1, str2) : 0;
            com.tencent.mm.protobuf.g gVar2 = this.f403803e;
            return gVar2 != null ? iJ + gl5.a.b(2, gVar2) : iJ;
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
        l64 l64Var = (l64) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            l64Var.f403802d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        l64Var.f403803e = aVar3.d(iIntValue);
        return 0;
    }
}
