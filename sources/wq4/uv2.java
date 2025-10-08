package wq4;

/* loaded from: classes4.dex */
public class uv2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f412001d;

    /* renamed from: e, reason: collision with root package name */
    public int f412002e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f412003f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof uv2)) {
            return false;
        }
        uv2 uv2Var = (uv2) fVar;
        return oy0.f.a(this.f412001d, uv2Var.f412001d) && oy0.f.a(Integer.valueOf(this.f412002e), Integer.valueOf(uv2Var.f412002e)) && oy0.f.a(this.f412003f, uv2Var.f412003f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f412001d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f412002e);
            com.tencent.mm.protobuf.g gVar = this.f412003f;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f412001d;
            int iJ = (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f412002e);
            com.tencent.mm.protobuf.g gVar2 = this.f412003f;
            return gVar2 != null ? iJ + gl5.a.b(3, gVar2) : iJ;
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
        uv2 uv2Var = (uv2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            uv2Var.f412001d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            uv2Var.f412002e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        uv2Var.f412003f = aVar3.d(iIntValue);
        return 0;
    }
}
