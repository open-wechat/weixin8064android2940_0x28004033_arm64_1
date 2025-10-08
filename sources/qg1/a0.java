package qg1;

/* loaded from: classes13.dex */
public class a0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f336710d;

    /* renamed from: e, reason: collision with root package name */
    public int f336711e;

    /* renamed from: f, reason: collision with root package name */
    public int f336712f;

    /* renamed from: g, reason: collision with root package name */
    public int f336713g;

    /* renamed from: h, reason: collision with root package name */
    public int f336714h;

    /* renamed from: i, reason: collision with root package name */
    public int f336715i;

    /* renamed from: m, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f336716m;

    /* renamed from: n, reason: collision with root package name */
    public int f336717n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) fVar;
        return oy0.f.a(this.f336710d, a0Var.f336710d) && oy0.f.a(Integer.valueOf(this.f336711e), Integer.valueOf(a0Var.f336711e)) && oy0.f.a(Integer.valueOf(this.f336712f), Integer.valueOf(a0Var.f336712f)) && oy0.f.a(Integer.valueOf(this.f336713g), Integer.valueOf(a0Var.f336713g)) && oy0.f.a(Integer.valueOf(this.f336714h), Integer.valueOf(a0Var.f336714h)) && oy0.f.a(Integer.valueOf(this.f336715i), Integer.valueOf(a0Var.f336715i)) && oy0.f.a(this.f336716m, a0Var.f336716m) && oy0.f.a(Integer.valueOf(this.f336717n), Integer.valueOf(a0Var.f336717n));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f336710d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f336711e);
            aVar.e(3, this.f336712f);
            aVar.e(4, this.f336713g);
            aVar.e(5, this.f336714h);
            aVar.e(6, this.f336715i);
            com.tencent.mm.protobuf.g gVar = this.f336716m;
            if (gVar != null) {
                aVar.b(7, gVar);
            }
            aVar.e(8, this.f336717n);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f336710d;
            int iJ = (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f336711e) + gl5.a.e(3, this.f336712f) + gl5.a.e(4, this.f336713g) + gl5.a.e(5, this.f336714h) + gl5.a.e(6, this.f336715i);
            com.tencent.mm.protobuf.g gVar2 = this.f336716m;
            if (gVar2 != null) {
                iJ += gl5.a.b(7, gVar2);
            }
            return iJ + gl5.a.e(8, this.f336717n);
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
        a0 a0Var = (a0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                a0Var.f336710d = aVar3.k(iIntValue);
                return 0;
            case 2:
                a0Var.f336711e = aVar3.g(iIntValue);
                return 0;
            case 3:
                a0Var.f336712f = aVar3.g(iIntValue);
                return 0;
            case 4:
                a0Var.f336713g = aVar3.g(iIntValue);
                return 0;
            case 5:
                a0Var.f336714h = aVar3.g(iIntValue);
                return 0;
            case 6:
                a0Var.f336715i = aVar3.g(iIntValue);
                return 0;
            case 7:
                a0Var.f336716m = aVar3.d(iIntValue);
                return 0;
            case 8:
                a0Var.f336717n = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
