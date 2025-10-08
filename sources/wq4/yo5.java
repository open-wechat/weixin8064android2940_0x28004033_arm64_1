package wq4;

/* loaded from: classes7.dex */
public class yo5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f415376d;

    /* renamed from: e, reason: collision with root package name */
    public int f415377e;

    /* renamed from: f, reason: collision with root package name */
    public int f415378f;

    /* renamed from: g, reason: collision with root package name */
    public int f415379g;

    /* renamed from: h, reason: collision with root package name */
    public int f415380h;

    /* renamed from: i, reason: collision with root package name */
    public int f415381i;

    /* renamed from: m, reason: collision with root package name */
    public int f415382m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yo5)) {
            return false;
        }
        yo5 yo5Var = (yo5) fVar;
        return oy0.f.a(Integer.valueOf(this.f415376d), Integer.valueOf(yo5Var.f415376d)) && oy0.f.a(Integer.valueOf(this.f415377e), Integer.valueOf(yo5Var.f415377e)) && oy0.f.a(Integer.valueOf(this.f415378f), Integer.valueOf(yo5Var.f415378f)) && oy0.f.a(Integer.valueOf(this.f415379g), Integer.valueOf(yo5Var.f415379g)) && oy0.f.a(Integer.valueOf(this.f415380h), Integer.valueOf(yo5Var.f415380h)) && oy0.f.a(Integer.valueOf(this.f415381i), Integer.valueOf(yo5Var.f415381i)) && oy0.f.a(Integer.valueOf(this.f415382m), Integer.valueOf(yo5Var.f415382m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f415376d);
            aVar.e(2, this.f415377e);
            aVar.e(3, this.f415378f);
            aVar.e(4, this.f415379g);
            aVar.e(5, this.f415380h);
            aVar.e(6, this.f415381i);
            aVar.e(7, this.f415382m);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f415376d) + 0 + gl5.a.e(2, this.f415377e) + gl5.a.e(3, this.f415378f) + gl5.a.e(4, this.f415379g) + gl5.a.e(5, this.f415380h) + gl5.a.e(6, this.f415381i) + gl5.a.e(7, this.f415382m);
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
        yo5 yo5Var = (yo5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                yo5Var.f415376d = aVar3.g(iIntValue);
                return 0;
            case 2:
                yo5Var.f415377e = aVar3.g(iIntValue);
                return 0;
            case 3:
                yo5Var.f415378f = aVar3.g(iIntValue);
                return 0;
            case 4:
                yo5Var.f415379g = aVar3.g(iIntValue);
                return 0;
            case 5:
                yo5Var.f415380h = aVar3.g(iIntValue);
                return 0;
            case 6:
                yo5Var.f415381i = aVar3.g(iIntValue);
                return 0;
            case 7:
                yo5Var.f415382m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
