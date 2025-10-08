package wq4;

/* loaded from: classes4.dex */
public class l7 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f403809d;

    /* renamed from: e, reason: collision with root package name */
    public int f403810e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l7)) {
            return false;
        }
        l7 l7Var = (l7) fVar;
        return oy0.f.a(Integer.valueOf(this.f403809d), Integer.valueOf(l7Var.f403809d)) && oy0.f.a(Integer.valueOf(this.f403810e), Integer.valueOf(l7Var.f403810e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f403809d);
            aVar.e(2, this.f403810e);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f403809d) + 0 + gl5.a.e(2, this.f403810e);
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
        l7 l7Var = (l7) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            l7Var.f403809d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        l7Var.f403810e = aVar3.g(iIntValue);
        return 0;
    }
}
