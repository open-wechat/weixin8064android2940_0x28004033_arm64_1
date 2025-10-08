package wq4;

/* loaded from: classes4.dex */
public class iq extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f401805d;

    /* renamed from: e */
    public int f401806e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof iq)) {
            return false;
        }
        iq iqVar = (iq) fVar;
        return oy0.f.a(this.f401805d, iqVar.f401805d) && oy0.f.a(Integer.valueOf(this.f401806e), Integer.valueOf(iqVar.f401806e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f401805d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f401806e);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f401805d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f401806e);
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
        iq iqVar = (iq) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            iqVar.f401805d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        iqVar.f401806e = aVar3.g(iIntValue);
        return 0;
    }
}
