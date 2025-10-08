package wq4;

/* loaded from: classes13.dex */
public class pa0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f407212d;

    /* renamed from: e, reason: collision with root package name */
    public int f407213e;

    /* renamed from: f, reason: collision with root package name */
    public int f407214f;

    /* renamed from: g, reason: collision with root package name */
    public int f407215g;

    /* renamed from: h, reason: collision with root package name */
    public int f407216h;

    /* renamed from: i, reason: collision with root package name */
    public int f407217i;

    /* renamed from: m, reason: collision with root package name */
    public int f407218m;

    /* renamed from: n, reason: collision with root package name */
    public int f407219n;

    /* renamed from: o, reason: collision with root package name */
    public int f407220o;

    /* renamed from: p, reason: collision with root package name */
    public int f407221p;

    /* renamed from: q, reason: collision with root package name */
    public int f407222q;

    /* renamed from: r, reason: collision with root package name */
    public int f407223r;

    /* renamed from: s, reason: collision with root package name */
    public int f407224s;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pa0)) {
            return false;
        }
        pa0 pa0Var = (pa0) fVar;
        return oy0.f.a(Integer.valueOf(this.f407212d), Integer.valueOf(pa0Var.f407212d)) && oy0.f.a(Integer.valueOf(this.f407213e), Integer.valueOf(pa0Var.f407213e)) && oy0.f.a(Integer.valueOf(this.f407214f), Integer.valueOf(pa0Var.f407214f)) && oy0.f.a(Integer.valueOf(this.f407215g), Integer.valueOf(pa0Var.f407215g)) && oy0.f.a(Integer.valueOf(this.f407216h), Integer.valueOf(pa0Var.f407216h)) && oy0.f.a(Integer.valueOf(this.f407217i), Integer.valueOf(pa0Var.f407217i)) && oy0.f.a(Integer.valueOf(this.f407218m), Integer.valueOf(pa0Var.f407218m)) && oy0.f.a(Integer.valueOf(this.f407219n), Integer.valueOf(pa0Var.f407219n)) && oy0.f.a(Integer.valueOf(this.f407220o), Integer.valueOf(pa0Var.f407220o)) && oy0.f.a(Integer.valueOf(this.f407221p), Integer.valueOf(pa0Var.f407221p)) && oy0.f.a(Integer.valueOf(this.f407222q), Integer.valueOf(pa0Var.f407222q)) && oy0.f.a(Integer.valueOf(this.f407223r), Integer.valueOf(pa0Var.f407223r)) && oy0.f.a(Integer.valueOf(this.f407224s), Integer.valueOf(pa0Var.f407224s));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f407212d);
            aVar.e(2, this.f407213e);
            aVar.e(3, this.f407214f);
            aVar.e(4, this.f407215g);
            aVar.e(5, this.f407216h);
            aVar.e(6, this.f407217i);
            aVar.e(7, this.f407218m);
            aVar.e(8, this.f407219n);
            aVar.e(9, this.f407220o);
            aVar.e(10, this.f407221p);
            aVar.e(11, this.f407222q);
            aVar.e(12, this.f407223r);
            aVar.e(13, this.f407224s);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f407212d) + 0 + gl5.a.e(2, this.f407213e) + gl5.a.e(3, this.f407214f) + gl5.a.e(4, this.f407215g) + gl5.a.e(5, this.f407216h) + gl5.a.e(6, this.f407217i) + gl5.a.e(7, this.f407218m) + gl5.a.e(8, this.f407219n) + gl5.a.e(9, this.f407220o) + gl5.a.e(10, this.f407221p) + gl5.a.e(11, this.f407222q) + gl5.a.e(12, this.f407223r) + gl5.a.e(13, this.f407224s);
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
        pa0 pa0Var = (pa0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                pa0Var.f407212d = aVar3.g(iIntValue);
                return 0;
            case 2:
                pa0Var.f407213e = aVar3.g(iIntValue);
                return 0;
            case 3:
                pa0Var.f407214f = aVar3.g(iIntValue);
                return 0;
            case 4:
                pa0Var.f407215g = aVar3.g(iIntValue);
                return 0;
            case 5:
                pa0Var.f407216h = aVar3.g(iIntValue);
                return 0;
            case 6:
                pa0Var.f407217i = aVar3.g(iIntValue);
                return 0;
            case 7:
                pa0Var.f407218m = aVar3.g(iIntValue);
                return 0;
            case 8:
                pa0Var.f407219n = aVar3.g(iIntValue);
                return 0;
            case 9:
                pa0Var.f407220o = aVar3.g(iIntValue);
                return 0;
            case 10:
                pa0Var.f407221p = aVar3.g(iIntValue);
                return 0;
            case 11:
                pa0Var.f407222q = aVar3.g(iIntValue);
                return 0;
            case 12:
                pa0Var.f407223r = aVar3.g(iIntValue);
                return 0;
            case 13:
                pa0Var.f407224s = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
