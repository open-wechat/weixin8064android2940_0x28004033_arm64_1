package qg1;

/* loaded from: classes9.dex */
public class j0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f336787d;

    /* renamed from: e, reason: collision with root package name */
    public int f336788e;

    /* renamed from: f, reason: collision with root package name */
    public int f336789f;

    /* renamed from: g, reason: collision with root package name */
    public int f336790g;

    /* renamed from: h, reason: collision with root package name */
    public int f336791h;

    /* renamed from: i, reason: collision with root package name */
    public int f336792i;

    /* renamed from: m, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f336793m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) fVar;
        return oy0.f.a(this.f336787d, j0Var.f336787d) && oy0.f.a(Integer.valueOf(this.f336788e), Integer.valueOf(j0Var.f336788e)) && oy0.f.a(Integer.valueOf(this.f336789f), Integer.valueOf(j0Var.f336789f)) && oy0.f.a(Integer.valueOf(this.f336790g), Integer.valueOf(j0Var.f336790g)) && oy0.f.a(Integer.valueOf(this.f336791h), Integer.valueOf(j0Var.f336791h)) && oy0.f.a(Integer.valueOf(this.f336792i), Integer.valueOf(j0Var.f336792i)) && oy0.f.a(this.f336793m, j0Var.f336793m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f336787d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f336788e);
            aVar.e(3, this.f336789f);
            aVar.e(4, this.f336790g);
            aVar.e(5, this.f336791h);
            aVar.e(6, this.f336792i);
            com.tencent.mm.protobuf.g gVar = this.f336793m;
            if (gVar != null) {
                aVar.b(7, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f336787d;
            int iJ = (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f336788e) + gl5.a.e(3, this.f336789f) + gl5.a.e(4, this.f336790g) + gl5.a.e(5, this.f336791h) + gl5.a.e(6, this.f336792i);
            com.tencent.mm.protobuf.g gVar2 = this.f336793m;
            return gVar2 != null ? iJ + gl5.a.b(7, gVar2) : iJ;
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
        j0 j0Var = (j0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                j0Var.f336787d = aVar3.k(iIntValue);
                return 0;
            case 2:
                j0Var.f336788e = aVar3.g(iIntValue);
                return 0;
            case 3:
                j0Var.f336789f = aVar3.g(iIntValue);
                return 0;
            case 4:
                j0Var.f336790g = aVar3.g(iIntValue);
                return 0;
            case 5:
                j0Var.f336791h = aVar3.g(iIntValue);
                return 0;
            case 6:
                j0Var.f336792i = aVar3.g(iIntValue);
                return 0;
            case 7:
                j0Var.f336793m = aVar3.d(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
