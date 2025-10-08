package wq4;

/* loaded from: classes4.dex */
public class ec extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public long f398098d;

    /* renamed from: e */
    public long f398099e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ec)) {
            return false;
        }
        ec ecVar = (ec) fVar;
        return oy0.f.a(Long.valueOf(this.f398098d), Long.valueOf(ecVar.f398098d)) && oy0.f.a(Long.valueOf(this.f398099e), Long.valueOf(ecVar.f398099e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f398098d);
            aVar.h(2, this.f398099e);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.h(1, this.f398098d) + 0 + gl5.a.h(2, this.f398099e);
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
        ec ecVar = (ec) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ecVar.f398098d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        ecVar.f398099e = aVar3.i(iIntValue);
        return 0;
    }
}
