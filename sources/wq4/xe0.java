package wq4;

/* loaded from: classes4.dex */
public class xe0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f414237d;

    /* renamed from: e, reason: collision with root package name */
    public long f414238e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xe0)) {
            return false;
        }
        xe0 xe0Var = (xe0) fVar;
        return oy0.f.a(Long.valueOf(this.f414237d), Long.valueOf(xe0Var.f414237d)) && oy0.f.a(Long.valueOf(this.f414238e), Long.valueOf(xe0Var.f414238e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f414237d);
            aVar.h(2, this.f414238e);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.h(1, this.f414237d) + 0 + gl5.a.h(2, this.f414238e);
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
        xe0 xe0Var = (xe0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            xe0Var.f414237d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        xe0Var.f414238e = aVar3.i(iIntValue);
        return 0;
    }
}
