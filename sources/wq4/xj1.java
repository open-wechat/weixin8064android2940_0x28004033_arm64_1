package wq4;

/* loaded from: classes2.dex */
public class xj1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f414383d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f414384e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xj1)) {
            return false;
        }
        xj1 xj1Var = (xj1) fVar;
        return oy0.f.a(Integer.valueOf(this.f414383d), Integer.valueOf(xj1Var.f414383d)) && oy0.f.a(Boolean.valueOf(this.f414384e), Boolean.valueOf(xj1Var.f414384e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f414383d);
            aVar.a(2, this.f414384e);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f414383d) + 0 + gl5.a.a(2, this.f414384e);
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
        xj1 xj1Var = (xj1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            xj1Var.f414383d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        xj1Var.f414384e = aVar3.c(iIntValue);
        return 0;
    }
}
