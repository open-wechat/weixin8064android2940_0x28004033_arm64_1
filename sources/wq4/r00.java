package wq4;

/* loaded from: classes3.dex */
public class r00 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f408606d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f408607e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f408608f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r00)) {
            return false;
        }
        r00 r00Var = (r00) fVar;
        return oy0.f.a(this.f408606d, r00Var.f408606d) && oy0.f.a(this.f408607e, r00Var.f408607e) && oy0.f.a(this.f408608f, r00Var.f408608f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f408606d;
            if (str != null) {
                aVar.j(1, str);
            }
            com.tencent.mm.protobuf.g gVar = this.f408607e;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f408608f;
            if (gVar2 != null) {
                aVar.b(3, gVar2);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f408606d;
            int iJ = str2 != null ? 0 + gl5.a.j(1, str2) : 0;
            com.tencent.mm.protobuf.g gVar3 = this.f408607e;
            if (gVar3 != null) {
                iJ += gl5.a.b(2, gVar3);
            }
            com.tencent.mm.protobuf.g gVar4 = this.f408608f;
            return gVar4 != null ? iJ + gl5.a.b(3, gVar4) : iJ;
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
        r00 r00Var = (r00) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            r00Var.f408606d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            r00Var.f408607e = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        r00Var.f408608f = aVar3.d(iIntValue);
        return 0;
    }
}
