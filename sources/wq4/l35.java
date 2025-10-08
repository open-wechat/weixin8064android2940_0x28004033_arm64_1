package wq4;

/* loaded from: classes3.dex */
public class l35 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f403718d;

    /* renamed from: e */
    public int f403719e;

    /* renamed from: f */
    public int f403720f;

    /* renamed from: g */
    public boolean f403721g;

    /* renamed from: h */
    public int f403722h;

    /* renamed from: i */
    public int f403723i = 10;

    /* renamed from: m */
    public boolean f403724m;

    /* renamed from: n */
    public long f403725n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l35)) {
            return false;
        }
        l35 l35Var = (l35) fVar;
        return oy0.f.a(Integer.valueOf(this.f403718d), Integer.valueOf(l35Var.f403718d)) && oy0.f.a(Integer.valueOf(this.f403719e), Integer.valueOf(l35Var.f403719e)) && oy0.f.a(Integer.valueOf(this.f403720f), Integer.valueOf(l35Var.f403720f)) && oy0.f.a(Boolean.valueOf(this.f403721g), Boolean.valueOf(l35Var.f403721g)) && oy0.f.a(Integer.valueOf(this.f403722h), Integer.valueOf(l35Var.f403722h)) && oy0.f.a(Integer.valueOf(this.f403723i), Integer.valueOf(l35Var.f403723i)) && oy0.f.a(Boolean.valueOf(this.f403724m), Boolean.valueOf(l35Var.f403724m)) && oy0.f.a(Long.valueOf(this.f403725n), Long.valueOf(l35Var.f403725n));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f403718d);
            aVar.e(2, this.f403719e);
            aVar.e(3, this.f403720f);
            aVar.a(4, this.f403721g);
            aVar.e(5, this.f403722h);
            aVar.e(6, this.f403723i);
            aVar.a(7, this.f403724m);
            aVar.h(8, this.f403725n);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f403718d) + 0 + gl5.a.e(2, this.f403719e) + gl5.a.e(3, this.f403720f) + gl5.a.a(4, this.f403721g) + gl5.a.e(5, this.f403722h) + gl5.a.e(6, this.f403723i) + gl5.a.a(7, this.f403724m) + gl5.a.h(8, this.f403725n);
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
        l35 l35Var = (l35) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                l35Var.f403718d = aVar3.g(iIntValue);
                return 0;
            case 2:
                l35Var.f403719e = aVar3.g(iIntValue);
                return 0;
            case 3:
                l35Var.f403720f = aVar3.g(iIntValue);
                return 0;
            case 4:
                l35Var.f403721g = aVar3.c(iIntValue);
                return 0;
            case 5:
                l35Var.f403722h = aVar3.g(iIntValue);
                return 0;
            case 6:
                l35Var.f403723i = aVar3.g(iIntValue);
                return 0;
            case 7:
                l35Var.f403724m = aVar3.c(iIntValue);
                return 0;
            case 8:
                l35Var.f403725n = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
