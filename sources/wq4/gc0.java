package wq4;

/* loaded from: classes4.dex */
public class gc0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public long f399786d;

    /* renamed from: e */
    public long f399787e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gc0)) {
            return false;
        }
        gc0 gc0Var = (gc0) fVar;
        return oy0.f.a(Long.valueOf(this.f399786d), Long.valueOf(gc0Var.f399786d)) && oy0.f.a(Long.valueOf(this.f399787e), Long.valueOf(gc0Var.f399787e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f399786d);
            aVar.h(2, this.f399787e);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.h(1, this.f399786d) + 0 + gl5.a.h(2, this.f399787e);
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
        gc0 gc0Var = (gc0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            gc0Var.f399786d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        gc0Var.f399787e = aVar3.i(iIntValue);
        return 0;
    }
}
