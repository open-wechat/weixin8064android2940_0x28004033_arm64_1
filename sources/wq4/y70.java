package wq4;

/* loaded from: classes4.dex */
public class y70 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f414967d;

    /* renamed from: e, reason: collision with root package name */
    public int f414968e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f414969f;

    /* renamed from: g, reason: collision with root package name */
    public int f414970g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof y70)) {
            return false;
        }
        y70 y70Var = (y70) fVar;
        return oy0.f.a(this.f414967d, y70Var.f414967d) && oy0.f.a(Integer.valueOf(this.f414968e), Integer.valueOf(y70Var.f414968e)) && oy0.f.a(this.f414969f, y70Var.f414969f) && oy0.f.a(Integer.valueOf(this.f414970g), Integer.valueOf(y70Var.f414970g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f414967d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f414968e);
            com.tencent.mm.protobuf.g gVar = this.f414969f;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            aVar.e(4, this.f414970g);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f414967d;
            int iJ = (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f414968e);
            com.tencent.mm.protobuf.g gVar2 = this.f414969f;
            if (gVar2 != null) {
                iJ += gl5.a.b(3, gVar2);
            }
            return iJ + gl5.a.e(4, this.f414970g);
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
        y70 y70Var = (y70) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            y70Var.f414967d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            y70Var.f414968e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            y70Var.f414969f = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        y70Var.f414970g = aVar3.g(iIntValue);
        return 0;
    }
}
