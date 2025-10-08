package wq4;

/* loaded from: classes4.dex */
public class x50 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public double f414019d;

    /* renamed from: e, reason: collision with root package name */
    public double f414020e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x50)) {
            return false;
        }
        x50 x50Var = (x50) fVar;
        return oy0.f.a(Double.valueOf(this.f414019d), Double.valueOf(x50Var.f414019d)) && oy0.f.a(Double.valueOf(this.f414020e), Double.valueOf(x50Var.f414020e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.c(1, this.f414019d);
            aVar.c(2, this.f414020e);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.c(1, this.f414019d) + 0 + gl5.a.c(2, this.f414020e);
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
        x50 x50Var = (x50) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            x50Var.f414019d = aVar3.e(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        x50Var.f414020e = aVar3.e(iIntValue);
        return 0;
    }
}
