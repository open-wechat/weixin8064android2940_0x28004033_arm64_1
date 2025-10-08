package wq4;

/* loaded from: classes8.dex */
public class fo3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f399240d;

    /* renamed from: e, reason: collision with root package name */
    public int f399241e;

    /* renamed from: f, reason: collision with root package name */
    public int f399242f;

    /* renamed from: g, reason: collision with root package name */
    public int f399243g;

    /* renamed from: h, reason: collision with root package name */
    public int f399244h;

    /* renamed from: i, reason: collision with root package name */
    public int f399245i;

    /* renamed from: m, reason: collision with root package name */
    public int f399246m;

    /* renamed from: n, reason: collision with root package name */
    public int f399247n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fo3)) {
            return false;
        }
        fo3 fo3Var = (fo3) fVar;
        return oy0.f.a(Integer.valueOf(this.f399240d), Integer.valueOf(fo3Var.f399240d)) && oy0.f.a(Integer.valueOf(this.f399241e), Integer.valueOf(fo3Var.f399241e)) && oy0.f.a(Integer.valueOf(this.f399242f), Integer.valueOf(fo3Var.f399242f)) && oy0.f.a(Integer.valueOf(this.f399243g), Integer.valueOf(fo3Var.f399243g)) && oy0.f.a(Integer.valueOf(this.f399244h), Integer.valueOf(fo3Var.f399244h)) && oy0.f.a(Integer.valueOf(this.f399245i), Integer.valueOf(fo3Var.f399245i)) && oy0.f.a(Integer.valueOf(this.f399246m), Integer.valueOf(fo3Var.f399246m)) && oy0.f.a(Integer.valueOf(this.f399247n), Integer.valueOf(fo3Var.f399247n));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f399240d);
            aVar.e(2, this.f399241e);
            aVar.e(3, this.f399242f);
            aVar.e(4, this.f399243g);
            aVar.e(5, this.f399244h);
            aVar.e(6, this.f399245i);
            aVar.e(7, this.f399246m);
            aVar.e(8, this.f399247n);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f399240d) + 0 + gl5.a.e(2, this.f399241e) + gl5.a.e(3, this.f399242f) + gl5.a.e(4, this.f399243g) + gl5.a.e(5, this.f399244h) + gl5.a.e(6, this.f399245i) + gl5.a.e(7, this.f399246m) + gl5.a.e(8, this.f399247n);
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
        fo3 fo3Var = (fo3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                fo3Var.f399240d = aVar3.g(iIntValue);
                return 0;
            case 2:
                fo3Var.f399241e = aVar3.g(iIntValue);
                return 0;
            case 3:
                fo3Var.f399242f = aVar3.g(iIntValue);
                return 0;
            case 4:
                fo3Var.f399243g = aVar3.g(iIntValue);
                return 0;
            case 5:
                fo3Var.f399244h = aVar3.g(iIntValue);
                return 0;
            case 6:
                fo3Var.f399245i = aVar3.g(iIntValue);
                return 0;
            case 7:
                fo3Var.f399246m = aVar3.g(iIntValue);
                return 0;
            case 8:
                fo3Var.f399247n = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
