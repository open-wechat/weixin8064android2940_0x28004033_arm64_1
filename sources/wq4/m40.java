package wq4;

/* loaded from: classes4.dex */
public class m40 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f404641d;

    /* renamed from: e, reason: collision with root package name */
    public int f404642e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m40)) {
            return false;
        }
        m40 m40Var = (m40) fVar;
        return oy0.f.a(this.f404641d, m40Var.f404641d) && oy0.f.a(Integer.valueOf(this.f404642e), Integer.valueOf(m40Var.f404642e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            com.tencent.mm.protobuf.g gVar = this.f404641d;
            if (gVar != null) {
                aVar.b(1, gVar);
            }
            aVar.e(2, this.f404642e);
            return 0;
        }
        if (i16 == 1) {
            com.tencent.mm.protobuf.g gVar2 = this.f404641d;
            return (gVar2 != null ? 0 + gl5.a.b(1, gVar2) : 0) + gl5.a.e(2, this.f404642e);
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
        m40 m40Var = (m40) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            m40Var.f404641d = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        m40Var.f404642e = aVar3.g(iIntValue);
        return 0;
    }
}
