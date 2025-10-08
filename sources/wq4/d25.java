package wq4;

/* loaded from: classes10.dex */
public class d25 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f396984d;

    /* renamed from: e, reason: collision with root package name */
    public String f396985e;

    /* renamed from: f, reason: collision with root package name */
    public String f396986f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d25)) {
            return false;
        }
        d25 d25Var = (d25) fVar;
        return oy0.f.a(this.f396984d, d25Var.f396984d) && oy0.f.a(this.f396985e, d25Var.f396985e) && oy0.f.a(this.f396986f, d25Var.f396986f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f396984d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f396985e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f396986f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f396984d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f396985e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f396986f;
            return str6 != null ? iJ + gl5.a.j(3, str6) : iJ;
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
        d25 d25Var = (d25) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            d25Var.f396984d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            d25Var.f396985e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        d25Var.f396986f = aVar3.k(iIntValue);
        return 0;
    }
}
