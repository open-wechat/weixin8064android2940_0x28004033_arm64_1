package wq4;

/* loaded from: classes7.dex */
public class ou3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f406812d;

    /* renamed from: e */
    public String f406813e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ou3)) {
            return false;
        }
        ou3 ou3Var = (ou3) fVar;
        return oy0.f.a(this.f406812d, ou3Var.f406812d) && oy0.f.a(this.f406813e, ou3Var.f406813e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f406812d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f406813e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f406812d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f406813e;
            return str4 != null ? iJ + gl5.a.j(2, str4) : iJ;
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
        ou3 ou3Var = (ou3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ou3Var.f406812d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        ou3Var.f406813e = aVar3.k(iIntValue);
        return 0;
    }
}
