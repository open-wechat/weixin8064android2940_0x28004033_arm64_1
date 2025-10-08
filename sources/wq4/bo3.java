package wq4;

/* loaded from: classes8.dex */
public class bo3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public double f395778d;

    /* renamed from: e, reason: collision with root package name */
    public double f395779e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bo3)) {
            return false;
        }
        bo3 bo3Var = (bo3) fVar;
        return oy0.f.a(Double.valueOf(this.f395778d), Double.valueOf(bo3Var.f395778d)) && oy0.f.a(Double.valueOf(this.f395779e), Double.valueOf(bo3Var.f395779e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.c(1, this.f395778d);
            aVar.c(2, this.f395779e);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.c(1, this.f395778d) + 0 + gl5.a.c(2, this.f395779e);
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
        bo3 bo3Var = (bo3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            bo3Var.f395778d = aVar3.e(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        bo3Var.f395779e = aVar3.e(iIntValue);
        return 0;
    }
}
