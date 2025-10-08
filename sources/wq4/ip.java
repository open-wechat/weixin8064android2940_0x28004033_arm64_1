package wq4;

/* loaded from: classes4.dex */
public class ip extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f401792d;

    /* renamed from: e, reason: collision with root package name */
    public long f401793e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ip)) {
            return false;
        }
        ip ipVar = (ip) fVar;
        return oy0.f.a(Integer.valueOf(this.f401792d), Integer.valueOf(ipVar.f401792d)) && oy0.f.a(Long.valueOf(this.f401793e), Long.valueOf(ipVar.f401793e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f401792d);
            aVar.h(2, this.f401793e);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f401792d) + 0 + gl5.a.h(2, this.f401793e);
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
        ip ipVar = (ip) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ipVar.f401792d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        ipVar.f401793e = aVar3.i(iIntValue);
        return 0;
    }
}
