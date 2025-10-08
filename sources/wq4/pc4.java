package wq4;

/* loaded from: classes4.dex */
public class pc4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f407282d;

    /* renamed from: e, reason: collision with root package name */
    public String f407283e;

    /* renamed from: f, reason: collision with root package name */
    public String f407284f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pc4)) {
            return false;
        }
        pc4 pc4Var = (pc4) fVar;
        return oy0.f.a(this.f407282d, pc4Var.f407282d) && oy0.f.a(this.f407283e, pc4Var.f407283e) && oy0.f.a(this.f407284f, pc4Var.f407284f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f407282d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f407283e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f407284f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f407282d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f407283e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f407284f;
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
        pc4 pc4Var = (pc4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            pc4Var.f407282d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            pc4Var.f407283e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        pc4Var.f407284f = aVar3.k(iIntValue);
        return 0;
    }
}
