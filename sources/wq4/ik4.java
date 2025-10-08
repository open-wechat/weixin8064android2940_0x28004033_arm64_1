package wq4;

/* loaded from: classes4.dex */
public class ik4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f401679d;

    /* renamed from: e, reason: collision with root package name */
    public long f401680e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ik4)) {
            return false;
        }
        ik4 ik4Var = (ik4) fVar;
        return oy0.f.a(this.f401679d, ik4Var.f401679d) && oy0.f.a(Long.valueOf(this.f401680e), Long.valueOf(ik4Var.f401680e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f401679d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f401680e);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f401679d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.h(2, this.f401680e);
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
        ik4 ik4Var = (ik4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ik4Var.f401679d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        ik4Var.f401680e = aVar3.i(iIntValue);
        return 0;
    }
}
