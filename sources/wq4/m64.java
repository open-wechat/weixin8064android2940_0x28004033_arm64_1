package wq4;

/* loaded from: classes4.dex */
public class m64 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f404699d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f404700e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m64)) {
            return false;
        }
        m64 m64Var = (m64) fVar;
        return oy0.f.a(this.f404699d, m64Var.f404699d) && oy0.f.a(this.f404700e, m64Var.f404700e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f404699d;
            if (str != null) {
                aVar.j(1, str);
            }
            com.tencent.mm.protobuf.g gVar = this.f404700e;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f404699d;
            int iJ = str2 != null ? 0 + gl5.a.j(1, str2) : 0;
            com.tencent.mm.protobuf.g gVar2 = this.f404700e;
            return gVar2 != null ? iJ + gl5.a.b(2, gVar2) : iJ;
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
        m64 m64Var = (m64) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            m64Var.f404699d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        m64Var.f404700e = aVar3.d(iIntValue);
        return 0;
    }
}
