package wq4;

/* loaded from: classes9.dex */
public class er2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f398435d;

    /* renamed from: e */
    public String f398436e;

    /* renamed from: f */
    public String f398437f;

    /* renamed from: g */
    public String f398438g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof er2)) {
            return false;
        }
        er2 er2Var = (er2) fVar;
        return oy0.f.a(this.f398435d, er2Var.f398435d) && oy0.f.a(this.f398436e, er2Var.f398436e) && oy0.f.a(this.f398437f, er2Var.f398437f) && oy0.f.a(this.f398438g, er2Var.f398438g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f398435d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f398436e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f398437f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f398438g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f398435d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f398436e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f398437f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f398438g;
            return str8 != null ? iJ + gl5.a.j(4, str8) : iJ;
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
        er2 er2Var = (er2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            er2Var.f398435d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            er2Var.f398436e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            er2Var.f398437f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        er2Var.f398438g = aVar3.k(iIntValue);
        return 0;
    }
}
