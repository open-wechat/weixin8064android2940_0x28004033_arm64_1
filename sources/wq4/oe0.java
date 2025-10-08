package wq4;

/* loaded from: classes13.dex */
public class oe0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f406504d;

    /* renamed from: e, reason: collision with root package name */
    public int f406505e;

    /* renamed from: f, reason: collision with root package name */
    public int f406506f;

    /* renamed from: g, reason: collision with root package name */
    public int f406507g;

    /* renamed from: h, reason: collision with root package name */
    public int f406508h;

    /* renamed from: i, reason: collision with root package name */
    public float f406509i;

    /* renamed from: m, reason: collision with root package name */
    public int f406510m;

    /* renamed from: n, reason: collision with root package name */
    public int f406511n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof oe0)) {
            return false;
        }
        oe0 oe0Var = (oe0) fVar;
        return oy0.f.a(Integer.valueOf(this.f406504d), Integer.valueOf(oe0Var.f406504d)) && oy0.f.a(Integer.valueOf(this.f406505e), Integer.valueOf(oe0Var.f406505e)) && oy0.f.a(Integer.valueOf(this.f406506f), Integer.valueOf(oe0Var.f406506f)) && oy0.f.a(Integer.valueOf(this.f406507g), Integer.valueOf(oe0Var.f406507g)) && oy0.f.a(Integer.valueOf(this.f406508h), Integer.valueOf(oe0Var.f406508h)) && oy0.f.a(Float.valueOf(this.f406509i), Float.valueOf(oe0Var.f406509i)) && oy0.f.a(Integer.valueOf(this.f406510m), Integer.valueOf(oe0Var.f406510m)) && oy0.f.a(Integer.valueOf(this.f406511n), Integer.valueOf(oe0Var.f406511n));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f406504d);
            aVar.e(2, this.f406505e);
            aVar.e(3, this.f406506f);
            aVar.e(4, this.f406507g);
            aVar.e(5, this.f406508h);
            aVar.d(6, this.f406509i);
            aVar.e(7, this.f406510m);
            aVar.e(8, this.f406511n);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f406504d) + 0 + gl5.a.e(2, this.f406505e) + gl5.a.e(3, this.f406506f) + gl5.a.e(4, this.f406507g) + gl5.a.e(5, this.f406508h) + gl5.a.d(6, this.f406509i) + gl5.a.e(7, this.f406510m) + gl5.a.e(8, this.f406511n);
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
        oe0 oe0Var = (oe0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                oe0Var.f406504d = aVar3.g(iIntValue);
                return 0;
            case 2:
                oe0Var.f406505e = aVar3.g(iIntValue);
                return 0;
            case 3:
                oe0Var.f406506f = aVar3.g(iIntValue);
                return 0;
            case 4:
                oe0Var.f406507g = aVar3.g(iIntValue);
                return 0;
            case 5:
                oe0Var.f406508h = aVar3.g(iIntValue);
                return 0;
            case 6:
                oe0Var.f406509i = aVar3.f(iIntValue);
                return 0;
            case 7:
                oe0Var.f406510m = aVar3.g(iIntValue);
                return 0;
            case 8:
                oe0Var.f406511n = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
