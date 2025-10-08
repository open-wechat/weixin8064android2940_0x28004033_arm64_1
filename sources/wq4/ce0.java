package wq4;

/* loaded from: classes8.dex */
public class ce0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f396347d;

    /* renamed from: e, reason: collision with root package name */
    public long f396348e;

    /* renamed from: f, reason: collision with root package name */
    public String f396349f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ce0)) {
            return false;
        }
        ce0 ce0Var = (ce0) fVar;
        return oy0.f.a(this.f396347d, ce0Var.f396347d) && oy0.f.a(Long.valueOf(this.f396348e), Long.valueOf(ce0Var.f396348e)) && oy0.f.a(this.f396349f, ce0Var.f396349f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f396347d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f396348e);
            String str2 = this.f396349f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f396347d;
            int iJ = (str3 != null ? 0 + gl5.a.j(1, str3) : 0) + gl5.a.h(2, this.f396348e);
            String str4 = this.f396349f;
            return str4 != null ? iJ + gl5.a.j(3, str4) : iJ;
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
        ce0 ce0Var = (ce0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ce0Var.f396347d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            ce0Var.f396348e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        ce0Var.f396349f = aVar3.k(iIntValue);
        return 0;
    }
}
