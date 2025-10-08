package wq4;

/* loaded from: classes8.dex */
public class uw6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f412045d;

    /* renamed from: e, reason: collision with root package name */
    public int f412046e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f412047f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f412048g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f412049h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof uw6)) {
            return false;
        }
        uw6 uw6Var = (uw6) fVar;
        return oy0.f.a(this.f412045d, uw6Var.f412045d) && oy0.f.a(Integer.valueOf(this.f412046e), Integer.valueOf(uw6Var.f412046e)) && oy0.f.a(this.f412047f, uw6Var.f412047f) && oy0.f.a(Boolean.valueOf(this.f412048g), Boolean.valueOf(uw6Var.f412048g)) && oy0.f.a(Boolean.valueOf(this.f412049h), Boolean.valueOf(uw6Var.f412049h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f412045d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f412046e);
            com.tencent.mm.protobuf.g gVar = this.f412047f;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            aVar.a(4, this.f412048g);
            aVar.a(5, this.f412049h);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f412045d;
            int iJ = (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f412046e);
            com.tencent.mm.protobuf.g gVar2 = this.f412047f;
            if (gVar2 != null) {
                iJ += gl5.a.b(3, gVar2);
            }
            return iJ + gl5.a.a(4, this.f412048g) + gl5.a.a(5, this.f412049h);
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
        uw6 uw6Var = (uw6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            uw6Var.f412045d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            uw6Var.f412046e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            uw6Var.f412047f = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            uw6Var.f412048g = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        uw6Var.f412049h = aVar3.c(iIntValue);
        return 0;
    }
}
