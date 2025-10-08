package wq4;

/* loaded from: classes9.dex */
public class j10 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f402028d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f402029e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f402030f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f402031g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j10)) {
            return false;
        }
        j10 j10Var = (j10) fVar;
        return oy0.f.a(this.f402028d, j10Var.f402028d) && oy0.f.a(this.f402029e, j10Var.f402029e) && oy0.f.a(this.f402030f, j10Var.f402030f) && oy0.f.a(this.f402031g, j10Var.f402031g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            com.tencent.mm.protobuf.g gVar = this.f402028d;
            if (gVar != null) {
                aVar.b(1, gVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f402029e;
            if (gVar2 != null) {
                aVar.b(2, gVar2);
            }
            com.tencent.mm.protobuf.g gVar3 = this.f402030f;
            if (gVar3 != null) {
                aVar.b(3, gVar3);
            }
            com.tencent.mm.protobuf.g gVar4 = this.f402031g;
            if (gVar4 != null) {
                aVar.b(4, gVar4);
            }
            return 0;
        }
        if (i16 == 1) {
            com.tencent.mm.protobuf.g gVar5 = this.f402028d;
            int iB = gVar5 != null ? 0 + gl5.a.b(1, gVar5) : 0;
            com.tencent.mm.protobuf.g gVar6 = this.f402029e;
            if (gVar6 != null) {
                iB += gl5.a.b(2, gVar6);
            }
            com.tencent.mm.protobuf.g gVar7 = this.f402030f;
            if (gVar7 != null) {
                iB += gl5.a.b(3, gVar7);
            }
            com.tencent.mm.protobuf.g gVar8 = this.f402031g;
            return gVar8 != null ? iB + gl5.a.b(4, gVar8) : iB;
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
        j10 j10Var = (j10) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            j10Var.f402028d = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            j10Var.f402029e = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            j10Var.f402030f = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        j10Var.f402031g = aVar3.d(iIntValue);
        return 0;
    }
}
