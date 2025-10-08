package wq4;

/* loaded from: classes4.dex */
public class ah4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f394792d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f394793e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f394794f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ah4)) {
            return false;
        }
        ah4 ah4Var = (ah4) fVar;
        return oy0.f.a(this.f394792d, ah4Var.f394792d) && oy0.f.a(this.f394793e, ah4Var.f394793e) && oy0.f.a(Boolean.valueOf(this.f394794f), Boolean.valueOf(ah4Var.f394794f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f394792d;
            if (str != null) {
                aVar.j(1, str);
            }
            com.tencent.mm.protobuf.g gVar = this.f394793e;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            aVar.a(3, this.f394794f);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f394792d;
            int iJ = str2 != null ? 0 + gl5.a.j(1, str2) : 0;
            com.tencent.mm.protobuf.g gVar2 = this.f394793e;
            if (gVar2 != null) {
                iJ += gl5.a.b(2, gVar2);
            }
            return iJ + gl5.a.a(3, this.f394794f);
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
        ah4 ah4Var = (ah4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ah4Var.f394792d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            ah4Var.f394793e = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        ah4Var.f394794f = aVar3.c(iIntValue);
        return 0;
    }
}
