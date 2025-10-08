package wq4;

/* loaded from: classes4.dex */
public class cq4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f396672d;

    /* renamed from: e */
    public String f396673e;

    /* renamed from: f */
    public String f396674f;

    /* renamed from: g */
    public String f396675g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cq4)) {
            return false;
        }
        cq4 cq4Var = (cq4) fVar;
        return oy0.f.a(this.f396672d, cq4Var.f396672d) && oy0.f.a(this.f396673e, cq4Var.f396673e) && oy0.f.a(this.f396674f, cq4Var.f396674f) && oy0.f.a(this.f396675g, cq4Var.f396675g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f396672d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f396673e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f396674f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f396675g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f396672d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f396673e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f396674f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f396675g;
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
        cq4 cq4Var = (cq4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            cq4Var.f396672d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            cq4Var.f396673e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            cq4Var.f396674f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        cq4Var.f396675g = aVar3.k(iIntValue);
        return 0;
    }
}
