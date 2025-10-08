package wq4;

/* loaded from: classes4.dex */
public class vn5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f412680d;

    /* renamed from: e, reason: collision with root package name */
    public String f412681e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f412682f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f412683g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vn5)) {
            return false;
        }
        vn5 vn5Var = (vn5) fVar;
        return oy0.f.a(this.f412680d, vn5Var.f412680d) && oy0.f.a(this.f412681e, vn5Var.f412681e) && oy0.f.a(this.f412682f, vn5Var.f412682f) && oy0.f.a(this.f412683g, vn5Var.f412683g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            com.tencent.mm.protobuf.g gVar = this.f412680d;
            if (gVar != null) {
                aVar.b(1, gVar);
            }
            String str = this.f412681e;
            if (str != null) {
                aVar.j(2, str);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f412682f;
            if (gVar2 != null) {
                aVar.b(3, gVar2);
            }
            com.tencent.mm.protobuf.g gVar3 = this.f412683g;
            if (gVar3 != null) {
                aVar.b(4, gVar3);
            }
            return 0;
        }
        if (i16 == 1) {
            com.tencent.mm.protobuf.g gVar4 = this.f412680d;
            int iB = gVar4 != null ? 0 + gl5.a.b(1, gVar4) : 0;
            String str2 = this.f412681e;
            if (str2 != null) {
                iB += gl5.a.j(2, str2);
            }
            com.tencent.mm.protobuf.g gVar5 = this.f412682f;
            if (gVar5 != null) {
                iB += gl5.a.b(3, gVar5);
            }
            com.tencent.mm.protobuf.g gVar6 = this.f412683g;
            return gVar6 != null ? iB + gl5.a.b(4, gVar6) : iB;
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
        vn5 vn5Var = (vn5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            vn5Var.f412680d = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            vn5Var.f412681e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            vn5Var.f412682f = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        vn5Var.f412683g = aVar3.d(iIntValue);
        return 0;
    }
}
