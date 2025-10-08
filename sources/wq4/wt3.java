package wq4;

/* loaded from: classes10.dex */
public class wt3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f413710d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f413711e;

    /* renamed from: f, reason: collision with root package name */
    public int f413712f;

    /* renamed from: g, reason: collision with root package name */
    public int f413713g;

    /* renamed from: h, reason: collision with root package name */
    public int f413714h;

    /* renamed from: i, reason: collision with root package name */
    public int f413715i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wt3)) {
            return false;
        }
        wt3 wt3Var = (wt3) fVar;
        return oy0.f.a(Integer.valueOf(this.f413710d), Integer.valueOf(wt3Var.f413710d)) && oy0.f.a(this.f413711e, wt3Var.f413711e) && oy0.f.a(Integer.valueOf(this.f413712f), Integer.valueOf(wt3Var.f413712f)) && oy0.f.a(Integer.valueOf(this.f413713g), Integer.valueOf(wt3Var.f413713g)) && oy0.f.a(Integer.valueOf(this.f413714h), Integer.valueOf(wt3Var.f413714h)) && oy0.f.a(Integer.valueOf(this.f413715i), Integer.valueOf(wt3Var.f413715i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f413710d);
            com.tencent.mm.protobuf.g gVar = this.f413711e;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            aVar.e(3, this.f413712f);
            aVar.e(4, this.f413713g);
            aVar.e(5, this.f413714h);
            aVar.e(6, this.f413715i);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f413710d) + 0;
            com.tencent.mm.protobuf.g gVar2 = this.f413711e;
            if (gVar2 != null) {
                iE += gl5.a.b(2, gVar2);
            }
            return iE + gl5.a.e(3, this.f413712f) + gl5.a.e(4, this.f413713g) + gl5.a.e(5, this.f413714h) + gl5.a.e(6, this.f413715i);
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
        wt3 wt3Var = (wt3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                wt3Var.f413710d = aVar3.g(iIntValue);
                return 0;
            case 2:
                wt3Var.f413711e = aVar3.d(iIntValue);
                return 0;
            case 3:
                wt3Var.f413712f = aVar3.g(iIntValue);
                return 0;
            case 4:
                wt3Var.f413713g = aVar3.g(iIntValue);
                return 0;
            case 5:
                wt3Var.f413714h = aVar3.g(iIntValue);
                return 0;
            case 6:
                wt3Var.f413715i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
