package wq4;

/* loaded from: classes3.dex */
public class oy3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f406885d;

    /* renamed from: e, reason: collision with root package name */
    public int f406886e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof oy3)) {
            return false;
        }
        oy3 oy3Var = (oy3) fVar;
        return oy0.f.a(Long.valueOf(this.f406885d), Long.valueOf(oy3Var.f406885d)) && oy0.f.a(Integer.valueOf(this.f406886e), Integer.valueOf(oy3Var.f406886e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f406885d);
            aVar.e(2, this.f406886e);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.h(1, this.f406885d) + 0 + gl5.a.e(2, this.f406886e);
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
        oy3 oy3Var = (oy3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            oy3Var.f406885d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        oy3Var.f406886e = aVar3.g(iIntValue);
        return 0;
    }
}
