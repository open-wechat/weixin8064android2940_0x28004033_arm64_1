package wq4;

/* loaded from: classes3.dex */
public class hf4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f400762d;

    /* renamed from: e, reason: collision with root package name */
    public int f400763e;

    /* renamed from: f, reason: collision with root package name */
    public String f400764f;

    /* renamed from: g, reason: collision with root package name */
    public int f400765g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hf4)) {
            return false;
        }
        hf4 hf4Var = (hf4) fVar;
        return oy0.f.a(this.f400762d, hf4Var.f400762d) && oy0.f.a(Integer.valueOf(this.f400763e), Integer.valueOf(hf4Var.f400763e)) && oy0.f.a(this.f400764f, hf4Var.f400764f) && oy0.f.a(Integer.valueOf(this.f400765g), Integer.valueOf(hf4Var.f400765g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f400762d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f400763e);
            String str2 = this.f400764f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f400765g);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f400762d;
            int iJ = (str3 != null ? 0 + gl5.a.j(1, str3) : 0) + gl5.a.e(2, this.f400763e);
            String str4 = this.f400764f;
            if (str4 != null) {
                iJ += gl5.a.j(3, str4);
            }
            return iJ + gl5.a.e(4, this.f400765g);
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
        hf4 hf4Var = (hf4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            hf4Var.f400762d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            hf4Var.f400763e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            hf4Var.f400764f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        hf4Var.f400765g = aVar3.g(iIntValue);
        return 0;
    }
}
