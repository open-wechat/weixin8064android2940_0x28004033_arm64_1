package wq4;

/* loaded from: classes4.dex */
public class n96 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f405527d;

    /* renamed from: e */
    public boolean f405528e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n96)) {
            return false;
        }
        n96 n96Var = (n96) fVar;
        return oy0.f.a(this.f405527d, n96Var.f405527d) && oy0.f.a(Boolean.valueOf(this.f405528e), Boolean.valueOf(n96Var.f405528e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f405527d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.a(2, this.f405528e);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f405527d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.a(2, this.f405528e);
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
        n96 n96Var = (n96) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            n96Var.f405527d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        n96Var.f405528e = aVar3.c(iIntValue);
        return 0;
    }
}
