package vv2;

/* loaded from: classes4.dex */
public class i0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f386487d;

    /* renamed from: e, reason: collision with root package name */
    public long f386488e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) fVar;
        return oy0.f.a(Long.valueOf(this.f386487d), Long.valueOf(i0Var.f386487d)) && oy0.f.a(Long.valueOf(this.f386488e), Long.valueOf(i0Var.f386488e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f386487d);
            aVar.h(2, this.f386488e);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.h(1, this.f386487d) + 0 + gl5.a.h(2, this.f386488e);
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
        i0 i0Var = (i0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            i0Var.f386487d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        i0Var.f386488e = aVar3.i(iIntValue);
        return 0;
    }
}
