package e64;

/* loaded from: classes7.dex */
public class j0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f219189d;

    /* renamed from: e */
    public String f219190e;

    /* renamed from: f */
    public String f219191f;

    /* renamed from: g */
    public String f219192g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) fVar;
        return oy0.f.a(this.f219189d, j0Var.f219189d) && oy0.f.a(this.f219190e, j0Var.f219190e) && oy0.f.a(this.f219191f, j0Var.f219191f) && oy0.f.a(this.f219192g, j0Var.f219192g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f219189d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f219190e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f219191f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f219192g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f219189d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f219190e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f219191f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f219192g;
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
        j0 j0Var = (j0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            j0Var.f219189d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            j0Var.f219190e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            j0Var.f219191f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        j0Var.f219192g = aVar3.k(iIntValue);
        return 0;
    }
}
