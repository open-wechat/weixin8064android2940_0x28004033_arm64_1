package wq4;

/* loaded from: classes8.dex */
public class i17 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f401255d;

    /* renamed from: e, reason: collision with root package name */
    public String f401256e;

    /* renamed from: f, reason: collision with root package name */
    public String f401257f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i17)) {
            return false;
        }
        i17 i17Var = (i17) fVar;
        return oy0.f.a(this.f401255d, i17Var.f401255d) && oy0.f.a(this.f401256e, i17Var.f401256e) && oy0.f.a(this.f401257f, i17Var.f401257f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f401255d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f401256e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f401257f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f401255d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f401256e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f401257f;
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
        i17 i17Var = (i17) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            i17Var.f401255d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            i17Var.f401256e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        i17Var.f401257f = aVar3.k(iIntValue);
        return 0;
    }
}
