package vv2;

/* loaded from: classes8.dex */
public class i5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f386508d;

    /* renamed from: e, reason: collision with root package name */
    public String f386509e;

    /* renamed from: f, reason: collision with root package name */
    public String f386510f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i5)) {
            return false;
        }
        i5 i5Var = (i5) fVar;
        return oy0.f.a(this.f386508d, i5Var.f386508d) && oy0.f.a(this.f386509e, i5Var.f386509e) && oy0.f.a(this.f386510f, i5Var.f386510f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f386508d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f386509e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f386510f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f386508d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f386509e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f386510f;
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
        i5 i5Var = (i5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            i5Var.f386508d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            i5Var.f386509e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        i5Var.f386510f = aVar3.k(iIntValue);
        return 0;
    }
}
