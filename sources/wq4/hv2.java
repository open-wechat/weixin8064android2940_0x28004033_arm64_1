package wq4;

/* loaded from: classes4.dex */
public class hv2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f401087d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f401088e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hv2)) {
            return false;
        }
        hv2 hv2Var = (hv2) fVar;
        return oy0.f.a(this.f401087d, hv2Var.f401087d) && oy0.f.a(Boolean.valueOf(this.f401088e), Boolean.valueOf(hv2Var.f401088e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f401087d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.a(2, this.f401088e);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f401087d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.a(2, this.f401088e);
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
        hv2 hv2Var = (hv2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            hv2Var.f401087d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        hv2Var.f401088e = aVar3.c(iIntValue);
        return 0;
    }
}
