package wq4;

/* loaded from: classes4.dex */
public class hk3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f400853d;

    /* renamed from: e, reason: collision with root package name */
    public int f400854e;

    /* renamed from: f, reason: collision with root package name */
    public String f400855f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hk3)) {
            return false;
        }
        hk3 hk3Var = (hk3) fVar;
        return oy0.f.a(this.f400853d, hk3Var.f400853d) && oy0.f.a(Integer.valueOf(this.f400854e), Integer.valueOf(hk3Var.f400854e)) && oy0.f.a(this.f400855f, hk3Var.f400855f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f400853d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f400854e);
            String str2 = this.f400855f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f400853d;
            int iJ = (str3 != null ? 0 + gl5.a.j(1, str3) : 0) + gl5.a.e(2, this.f400854e);
            String str4 = this.f400855f;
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
        hk3 hk3Var = (hk3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            hk3Var.f400853d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            hk3Var.f400854e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        hk3Var.f400855f = aVar3.k(iIntValue);
        return 0;
    }
}
