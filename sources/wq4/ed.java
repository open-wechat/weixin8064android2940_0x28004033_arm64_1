package wq4;

/* loaded from: classes13.dex */
public class ed extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f398107d;

    /* renamed from: e */
    public String f398108e;

    /* renamed from: f */
    public String f398109f;

    /* renamed from: g */
    public String f398110g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ed)) {
            return false;
        }
        ed edVar = (ed) fVar;
        return oy0.f.a(this.f398107d, edVar.f398107d) && oy0.f.a(this.f398108e, edVar.f398108e) && oy0.f.a(this.f398109f, edVar.f398109f) && oy0.f.a(this.f398110g, edVar.f398110g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f398107d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f398108e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f398109f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f398110g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f398107d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f398108e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f398109f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f398110g;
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
        ed edVar = (ed) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            edVar.f398107d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            edVar.f398108e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            edVar.f398109f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        edVar.f398110g = aVar3.k(iIntValue);
        return 0;
    }
}
