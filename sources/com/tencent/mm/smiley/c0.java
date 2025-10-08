package com.tencent.mm.smiley;

/* loaded from: classes2.dex */
public class c0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f182744d;

    /* renamed from: e, reason: collision with root package name */
    public int f182745e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) fVar;
        return oy0.f.a(Integer.valueOf(this.f182744d), Integer.valueOf(c0Var.f182744d)) && oy0.f.a(Integer.valueOf(this.f182745e), Integer.valueOf(c0Var.f182745e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f182744d);
            aVar.e(2, this.f182745e);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f182744d) + 0 + gl5.a.e(2, this.f182745e);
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
        c0 c0Var = (c0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            c0Var.f182744d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        c0Var.f182745e = aVar3.g(iIntValue);
        return 0;
    }
}
