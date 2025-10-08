package wq4;

/* loaded from: classes8.dex */
public class ir6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f401834d;

    /* renamed from: e, reason: collision with root package name */
    public int f401835e;

    /* renamed from: f, reason: collision with root package name */
    public String f401836f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f401837g;

    /* renamed from: h, reason: collision with root package name */
    public int f401838h;

    /* renamed from: i, reason: collision with root package name */
    public int f401839i;

    /* renamed from: m, reason: collision with root package name */
    public int f401840m;

    /* renamed from: n, reason: collision with root package name */
    public int f401841n;

    /* renamed from: o, reason: collision with root package name */
    public int f401842o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ir6)) {
            return false;
        }
        ir6 ir6Var = (ir6) fVar;
        return oy0.f.a(Integer.valueOf(this.f401834d), Integer.valueOf(ir6Var.f401834d)) && oy0.f.a(Integer.valueOf(this.f401835e), Integer.valueOf(ir6Var.f401835e)) && oy0.f.a(this.f401836f, ir6Var.f401836f) && oy0.f.a(this.f401837g, ir6Var.f401837g) && oy0.f.a(Integer.valueOf(this.f401838h), Integer.valueOf(ir6Var.f401838h)) && oy0.f.a(Integer.valueOf(this.f401839i), Integer.valueOf(ir6Var.f401839i)) && oy0.f.a(Integer.valueOf(this.f401840m), Integer.valueOf(ir6Var.f401840m)) && oy0.f.a(Integer.valueOf(this.f401841n), Integer.valueOf(ir6Var.f401841n)) && oy0.f.a(Integer.valueOf(this.f401842o), Integer.valueOf(ir6Var.f401842o));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f401834d);
            aVar.e(2, this.f401835e);
            String str = this.f401836f;
            if (str != null) {
                aVar.j(3, str);
            }
            com.tencent.mm.protobuf.g gVar = this.f401837g;
            if (gVar != null) {
                aVar.b(4, gVar);
            }
            aVar.e(5, this.f401838h);
            aVar.e(6, this.f401839i);
            aVar.e(7, this.f401840m);
            aVar.e(8, this.f401841n);
            aVar.e(9, this.f401842o);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f401834d) + 0 + gl5.a.e(2, this.f401835e);
            String str2 = this.f401836f;
            if (str2 != null) {
                iE += gl5.a.j(3, str2);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f401837g;
            if (gVar2 != null) {
                iE += gl5.a.b(4, gVar2);
            }
            return iE + gl5.a.e(5, this.f401838h) + gl5.a.e(6, this.f401839i) + gl5.a.e(7, this.f401840m) + gl5.a.e(8, this.f401841n) + gl5.a.e(9, this.f401842o);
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
        ir6 ir6Var = (ir6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ir6Var.f401834d = aVar3.g(iIntValue);
                return 0;
            case 2:
                ir6Var.f401835e = aVar3.g(iIntValue);
                return 0;
            case 3:
                ir6Var.f401836f = aVar3.k(iIntValue);
                return 0;
            case 4:
                ir6Var.f401837g = aVar3.d(iIntValue);
                return 0;
            case 5:
                ir6Var.f401838h = aVar3.g(iIntValue);
                return 0;
            case 6:
                ir6Var.f401839i = aVar3.g(iIntValue);
                return 0;
            case 7:
                ir6Var.f401840m = aVar3.g(iIntValue);
                return 0;
            case 8:
                ir6Var.f401841n = aVar3.g(iIntValue);
                return 0;
            case 9:
                ir6Var.f401842o = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
