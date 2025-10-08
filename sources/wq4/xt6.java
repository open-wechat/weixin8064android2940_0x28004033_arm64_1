package wq4;

/* loaded from: classes8.dex */
public class xt6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f414636d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f414637e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xt6)) {
            return false;
        }
        xt6 xt6Var = (xt6) fVar;
        return oy0.f.a(this.f414636d, xt6Var.f414636d) && oy0.f.a(this.f414637e, xt6Var.f414637e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            com.tencent.mm.protobuf.g gVar = this.f414636d;
            if (gVar != null) {
                aVar.b(1, gVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f414637e;
            if (gVar2 != null) {
                aVar.b(2, gVar2);
            }
            return 0;
        }
        if (i16 == 1) {
            com.tencent.mm.protobuf.g gVar3 = this.f414636d;
            int iB = gVar3 != null ? 0 + gl5.a.b(1, gVar3) : 0;
            com.tencent.mm.protobuf.g gVar4 = this.f414637e;
            return gVar4 != null ? iB + gl5.a.b(2, gVar4) : iB;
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
        xt6 xt6Var = (xt6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            xt6Var.f414636d = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        xt6Var.f414637e = aVar3.d(iIntValue);
        return 0;
    }
}
