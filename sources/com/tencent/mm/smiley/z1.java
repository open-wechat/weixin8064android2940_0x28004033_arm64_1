package com.tencent.mm.smiley;

/* loaded from: classes10.dex */
public class z1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f182934d;

    /* renamed from: e, reason: collision with root package name */
    public int f182935e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof z1)) {
            return false;
        }
        z1 z1Var = (z1) fVar;
        return oy0.f.a(Integer.valueOf(this.f182934d), Integer.valueOf(z1Var.f182934d)) && oy0.f.a(Integer.valueOf(this.f182935e), Integer.valueOf(z1Var.f182935e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f182934d);
            aVar.e(3, this.f182935e);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f182934d) + 0 + gl5.a.e(3, this.f182935e);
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
        z1 z1Var = (z1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            z1Var.f182934d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        z1Var.f182935e = aVar3.g(iIntValue);
        return 0;
    }
}
