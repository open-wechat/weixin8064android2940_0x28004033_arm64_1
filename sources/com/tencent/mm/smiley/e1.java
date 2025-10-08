package com.tencent.mm.smiley;

/* loaded from: classes10.dex */
public class e1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f182760d;

    /* renamed from: e */
    public int f182761e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e1)) {
            return false;
        }
        e1 e1Var = (e1) fVar;
        return oy0.f.a(Integer.valueOf(this.f182760d), Integer.valueOf(e1Var.f182760d)) && oy0.f.a(Integer.valueOf(this.f182761e), Integer.valueOf(e1Var.f182761e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f182760d);
            aVar.e(3, this.f182761e);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f182760d) + 0 + gl5.a.e(3, this.f182761e);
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
        e1 e1Var = (e1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            e1Var.f182760d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        e1Var.f182761e = aVar3.g(iIntValue);
        return 0;
    }
}
