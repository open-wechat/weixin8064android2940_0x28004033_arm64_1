package wq4;

/* loaded from: classes4.dex */
public class ww6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f413797d;

    /* renamed from: e, reason: collision with root package name */
    public String f413798e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f413799f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ww6)) {
            return false;
        }
        ww6 ww6Var = (ww6) fVar;
        return oy0.f.a(this.f413797d, ww6Var.f413797d) && oy0.f.a(this.f413798e, ww6Var.f413798e) && oy0.f.a(this.f413799f, ww6Var.f413799f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f413797d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f413798e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            com.tencent.mm.protobuf.g gVar = this.f413799f;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f413797d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f413798e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f413799f;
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
        ww6 ww6Var = (ww6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ww6Var.f413797d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            ww6Var.f413798e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        ww6Var.f413799f = aVar3.d(iIntValue);
        return 0;
    }
}
