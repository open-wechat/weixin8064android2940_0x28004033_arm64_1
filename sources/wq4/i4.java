package wq4;

/* loaded from: classes4.dex */
public class i4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f401314d;

    /* renamed from: e, reason: collision with root package name */
    public String f401315e;

    /* renamed from: f, reason: collision with root package name */
    public long f401316f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f401317g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i4)) {
            return false;
        }
        i4 i4Var = (i4) fVar;
        return oy0.f.a(this.f401314d, i4Var.f401314d) && oy0.f.a(this.f401315e, i4Var.f401315e) && oy0.f.a(Long.valueOf(this.f401316f), Long.valueOf(i4Var.f401316f)) && oy0.f.a(this.f401317g, i4Var.f401317g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f401314d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f401315e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.h(3, this.f401316f);
            com.tencent.mm.protobuf.g gVar = this.f401317g;
            if (gVar != null) {
                aVar.b(4, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f401314d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f401315e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            int iH = iJ + gl5.a.h(3, this.f401316f);
            com.tencent.mm.protobuf.g gVar2 = this.f401317g;
            return gVar2 != null ? iH + gl5.a.b(4, gVar2) : iH;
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
        i4 i4Var = (i4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            i4Var.f401314d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            i4Var.f401315e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            i4Var.f401316f = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        i4Var.f401317g = aVar3.d(iIntValue);
        return 0;
    }
}
