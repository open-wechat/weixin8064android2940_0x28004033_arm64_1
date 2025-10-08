package wq4;

/* loaded from: classes4.dex */
public class z2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f415695d;

    /* renamed from: e, reason: collision with root package name */
    public int f415696e;

    /* renamed from: f, reason: collision with root package name */
    public float f415697f;

    /* renamed from: g, reason: collision with root package name */
    public float f415698g;

    /* renamed from: h, reason: collision with root package name */
    public float f415699h;

    /* renamed from: i, reason: collision with root package name */
    public long f415700i;

    /* renamed from: m, reason: collision with root package name */
    public long f415701m;

    /* renamed from: n, reason: collision with root package name */
    public long f415702n;

    /* renamed from: o, reason: collision with root package name */
    public long f415703o;

    /* renamed from: p, reason: collision with root package name */
    public long f415704p;

    /* renamed from: q, reason: collision with root package name */
    public long f415705q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof z2)) {
            return false;
        }
        z2 z2Var = (z2) fVar;
        return oy0.f.a(Integer.valueOf(this.f415695d), Integer.valueOf(z2Var.f415695d)) && oy0.f.a(Integer.valueOf(this.f415696e), Integer.valueOf(z2Var.f415696e)) && oy0.f.a(Float.valueOf(this.f415697f), Float.valueOf(z2Var.f415697f)) && oy0.f.a(Float.valueOf(this.f415698g), Float.valueOf(z2Var.f415698g)) && oy0.f.a(Float.valueOf(this.f415699h), Float.valueOf(z2Var.f415699h)) && oy0.f.a(Long.valueOf(this.f415700i), Long.valueOf(z2Var.f415700i)) && oy0.f.a(Long.valueOf(this.f415701m), Long.valueOf(z2Var.f415701m)) && oy0.f.a(Long.valueOf(this.f415702n), Long.valueOf(z2Var.f415702n)) && oy0.f.a(Long.valueOf(this.f415703o), Long.valueOf(z2Var.f415703o)) && oy0.f.a(Long.valueOf(this.f415704p), Long.valueOf(z2Var.f415704p)) && oy0.f.a(Long.valueOf(this.f415705q), Long.valueOf(z2Var.f415705q));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f415695d);
            aVar.e(2, this.f415696e);
            aVar.d(3, this.f415697f);
            aVar.d(4, this.f415698g);
            aVar.d(5, this.f415699h);
            aVar.h(6, this.f415700i);
            aVar.h(7, this.f415701m);
            aVar.h(8, this.f415702n);
            aVar.h(9, this.f415703o);
            aVar.h(10, this.f415704p);
            aVar.h(11, this.f415705q);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f415695d) + 0 + gl5.a.e(2, this.f415696e) + gl5.a.d(3, this.f415697f) + gl5.a.d(4, this.f415698g) + gl5.a.d(5, this.f415699h) + gl5.a.h(6, this.f415700i) + gl5.a.h(7, this.f415701m) + gl5.a.h(8, this.f415702n) + gl5.a.h(9, this.f415703o) + gl5.a.h(10, this.f415704p) + gl5.a.h(11, this.f415705q);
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
        z2 z2Var = (z2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                z2Var.f415695d = aVar3.g(iIntValue);
                return 0;
            case 2:
                z2Var.f415696e = aVar3.g(iIntValue);
                return 0;
            case 3:
                z2Var.f415697f = aVar3.f(iIntValue);
                return 0;
            case 4:
                z2Var.f415698g = aVar3.f(iIntValue);
                return 0;
            case 5:
                z2Var.f415699h = aVar3.f(iIntValue);
                return 0;
            case 6:
                z2Var.f415700i = aVar3.i(iIntValue);
                return 0;
            case 7:
                z2Var.f415701m = aVar3.i(iIntValue);
                return 0;
            case 8:
                z2Var.f415702n = aVar3.i(iIntValue);
                return 0;
            case 9:
                z2Var.f415703o = aVar3.i(iIntValue);
                return 0;
            case 10:
                z2Var.f415704p = aVar3.i(iIntValue);
                return 0;
            case 11:
                z2Var.f415705q = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
