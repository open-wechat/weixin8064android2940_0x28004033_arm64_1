package wq4;

/* loaded from: classes10.dex */
public class uj extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f411652d;

    /* renamed from: e, reason: collision with root package name */
    public int f411653e;

    /* renamed from: f, reason: collision with root package name */
    public String f411654f;

    /* renamed from: g, reason: collision with root package name */
    public int f411655g;

    /* renamed from: h, reason: collision with root package name */
    public long f411656h;

    /* renamed from: i, reason: collision with root package name */
    public int f411657i;

    /* renamed from: m, reason: collision with root package name */
    public int f411658m;

    /* renamed from: n, reason: collision with root package name */
    public int f411659n;

    /* renamed from: o, reason: collision with root package name */
    public int f411660o;

    /* renamed from: p, reason: collision with root package name */
    public int f411661p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof uj)) {
            return false;
        }
        uj ujVar = (uj) fVar;
        return oy0.f.a(Integer.valueOf(this.f411652d), Integer.valueOf(ujVar.f411652d)) && oy0.f.a(Integer.valueOf(this.f411653e), Integer.valueOf(ujVar.f411653e)) && oy0.f.a(this.f411654f, ujVar.f411654f) && oy0.f.a(Integer.valueOf(this.f411655g), Integer.valueOf(ujVar.f411655g)) && oy0.f.a(Long.valueOf(this.f411656h), Long.valueOf(ujVar.f411656h)) && oy0.f.a(Integer.valueOf(this.f411657i), Integer.valueOf(ujVar.f411657i)) && oy0.f.a(Integer.valueOf(this.f411658m), Integer.valueOf(ujVar.f411658m)) && oy0.f.a(Integer.valueOf(this.f411659n), Integer.valueOf(ujVar.f411659n)) && oy0.f.a(Integer.valueOf(this.f411660o), Integer.valueOf(ujVar.f411660o)) && oy0.f.a(Integer.valueOf(this.f411661p), Integer.valueOf(ujVar.f411661p));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f411652d);
            aVar.e(5, this.f411653e);
            String str = this.f411654f;
            if (str != null) {
                aVar.j(6, str);
            }
            aVar.e(7, this.f411655g);
            aVar.h(8, this.f411656h);
            aVar.e(9, this.f411657i);
            aVar.e(10, this.f411658m);
            aVar.e(11, this.f411659n);
            aVar.e(12, this.f411660o);
            aVar.e(13, this.f411661p);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f411652d) + 0 + gl5.a.e(5, this.f411653e);
            String str2 = this.f411654f;
            if (str2 != null) {
                iE += gl5.a.j(6, str2);
            }
            return iE + gl5.a.e(7, this.f411655g) + gl5.a.h(8, this.f411656h) + gl5.a.e(9, this.f411657i) + gl5.a.e(10, this.f411658m) + gl5.a.e(11, this.f411659n) + gl5.a.e(12, this.f411660o) + gl5.a.e(13, this.f411661p);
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
        uj ujVar = (uj) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ujVar.f411652d = aVar3.g(iIntValue);
            return 0;
        }
        switch (iIntValue) {
            case 5:
                ujVar.f411653e = aVar3.g(iIntValue);
                return 0;
            case 6:
                ujVar.f411654f = aVar3.k(iIntValue);
                return 0;
            case 7:
                ujVar.f411655g = aVar3.g(iIntValue);
                return 0;
            case 8:
                ujVar.f411656h = aVar3.i(iIntValue);
                return 0;
            case 9:
                ujVar.f411657i = aVar3.g(iIntValue);
                return 0;
            case 10:
                ujVar.f411658m = aVar3.g(iIntValue);
                return 0;
            case 11:
                ujVar.f411659n = aVar3.g(iIntValue);
                return 0;
            case 12:
                ujVar.f411660o = aVar3.g(iIntValue);
                return 0;
            case 13:
                ujVar.f411661p = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
