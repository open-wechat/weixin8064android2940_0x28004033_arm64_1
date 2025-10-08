package wq4;

/* loaded from: classes7.dex */
public class km0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f403240d;

    /* renamed from: e, reason: collision with root package name */
    public int f403241e;

    /* renamed from: f, reason: collision with root package name */
    public int f403242f;

    /* renamed from: g, reason: collision with root package name */
    public int f403243g;

    /* renamed from: h, reason: collision with root package name */
    public int f403244h;

    /* renamed from: i, reason: collision with root package name */
    public int f403245i;

    /* renamed from: m, reason: collision with root package name */
    public int f403246m;

    /* renamed from: n, reason: collision with root package name */
    public int f403247n;

    /* renamed from: o, reason: collision with root package name */
    public int f403248o;

    /* renamed from: p, reason: collision with root package name */
    public int f403249p;

    /* renamed from: q, reason: collision with root package name */
    public int f403250q;

    /* renamed from: r, reason: collision with root package name */
    public int f403251r;

    /* renamed from: s, reason: collision with root package name */
    public int f403252s;

    /* renamed from: t, reason: collision with root package name */
    public int f403253t;

    /* renamed from: u, reason: collision with root package name */
    public int f403254u;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof km0)) {
            return false;
        }
        km0 km0Var = (km0) fVar;
        return oy0.f.a(Integer.valueOf(this.f403240d), Integer.valueOf(km0Var.f403240d)) && oy0.f.a(Integer.valueOf(this.f403241e), Integer.valueOf(km0Var.f403241e)) && oy0.f.a(Integer.valueOf(this.f403242f), Integer.valueOf(km0Var.f403242f)) && oy0.f.a(Integer.valueOf(this.f403243g), Integer.valueOf(km0Var.f403243g)) && oy0.f.a(Integer.valueOf(this.f403244h), Integer.valueOf(km0Var.f403244h)) && oy0.f.a(Integer.valueOf(this.f403245i), Integer.valueOf(km0Var.f403245i)) && oy0.f.a(Integer.valueOf(this.f403246m), Integer.valueOf(km0Var.f403246m)) && oy0.f.a(Integer.valueOf(this.f403247n), Integer.valueOf(km0Var.f403247n)) && oy0.f.a(Integer.valueOf(this.f403248o), Integer.valueOf(km0Var.f403248o)) && oy0.f.a(Integer.valueOf(this.f403249p), Integer.valueOf(km0Var.f403249p)) && oy0.f.a(Integer.valueOf(this.f403250q), Integer.valueOf(km0Var.f403250q)) && oy0.f.a(Integer.valueOf(this.f403251r), Integer.valueOf(km0Var.f403251r)) && oy0.f.a(Integer.valueOf(this.f403252s), Integer.valueOf(km0Var.f403252s)) && oy0.f.a(Integer.valueOf(this.f403253t), Integer.valueOf(km0Var.f403253t)) && oy0.f.a(Integer.valueOf(this.f403254u), Integer.valueOf(km0Var.f403254u));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f403240d);
            aVar.e(2, this.f403241e);
            aVar.e(3, this.f403242f);
            aVar.e(4, this.f403243g);
            aVar.e(5, this.f403244h);
            aVar.e(6, this.f403245i);
            aVar.e(7, this.f403246m);
            aVar.e(8, this.f403247n);
            aVar.e(9, this.f403248o);
            aVar.e(10, this.f403249p);
            aVar.e(11, this.f403250q);
            aVar.e(12, this.f403251r);
            aVar.e(13, this.f403252s);
            aVar.e(14, this.f403253t);
            aVar.e(15, this.f403254u);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f403240d) + 0 + gl5.a.e(2, this.f403241e) + gl5.a.e(3, this.f403242f) + gl5.a.e(4, this.f403243g) + gl5.a.e(5, this.f403244h) + gl5.a.e(6, this.f403245i) + gl5.a.e(7, this.f403246m) + gl5.a.e(8, this.f403247n) + gl5.a.e(9, this.f403248o) + gl5.a.e(10, this.f403249p) + gl5.a.e(11, this.f403250q) + gl5.a.e(12, this.f403251r) + gl5.a.e(13, this.f403252s) + gl5.a.e(14, this.f403253t) + gl5.a.e(15, this.f403254u);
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
        km0 km0Var = (km0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                km0Var.f403240d = aVar3.g(iIntValue);
                return 0;
            case 2:
                km0Var.f403241e = aVar3.g(iIntValue);
                return 0;
            case 3:
                km0Var.f403242f = aVar3.g(iIntValue);
                return 0;
            case 4:
                km0Var.f403243g = aVar3.g(iIntValue);
                return 0;
            case 5:
                km0Var.f403244h = aVar3.g(iIntValue);
                return 0;
            case 6:
                km0Var.f403245i = aVar3.g(iIntValue);
                return 0;
            case 7:
                km0Var.f403246m = aVar3.g(iIntValue);
                return 0;
            case 8:
                km0Var.f403247n = aVar3.g(iIntValue);
                return 0;
            case 9:
                km0Var.f403248o = aVar3.g(iIntValue);
                return 0;
            case 10:
                km0Var.f403249p = aVar3.g(iIntValue);
                return 0;
            case 11:
                km0Var.f403250q = aVar3.g(iIntValue);
                return 0;
            case 12:
                km0Var.f403251r = aVar3.g(iIntValue);
                return 0;
            case 13:
                km0Var.f403252s = aVar3.g(iIntValue);
                return 0;
            case 14:
                km0Var.f403253t = aVar3.g(iIntValue);
                return 0;
            case 15:
                km0Var.f403254u = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
