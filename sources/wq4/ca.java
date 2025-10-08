package wq4;

/* loaded from: classes4.dex */
public class ca extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f396264d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f396265e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f396266f;

    /* renamed from: g, reason: collision with root package name */
    public int f396267g;

    /* renamed from: h, reason: collision with root package name */
    public int f396268h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f396269i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f396270m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f396271n;

    /* renamed from: o, reason: collision with root package name */
    public String f396272o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f396273p;

    /* renamed from: q, reason: collision with root package name */
    public int f396274q;

    /* renamed from: r, reason: collision with root package name */
    public float f396275r;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ca)) {
            return false;
        }
        ca caVar = (ca) fVar;
        return oy0.f.a(Integer.valueOf(this.f396264d), Integer.valueOf(caVar.f396264d)) && oy0.f.a(Boolean.valueOf(this.f396265e), Boolean.valueOf(caVar.f396265e)) && oy0.f.a(Boolean.valueOf(this.f396266f), Boolean.valueOf(caVar.f396266f)) && oy0.f.a(Integer.valueOf(this.f396267g), Integer.valueOf(caVar.f396267g)) && oy0.f.a(Integer.valueOf(this.f396268h), Integer.valueOf(caVar.f396268h)) && oy0.f.a(Boolean.valueOf(this.f396269i), Boolean.valueOf(caVar.f396269i)) && oy0.f.a(Boolean.valueOf(this.f396270m), Boolean.valueOf(caVar.f396270m)) && oy0.f.a(Boolean.valueOf(this.f396271n), Boolean.valueOf(caVar.f396271n)) && oy0.f.a(this.f396272o, caVar.f396272o) && oy0.f.a(Boolean.valueOf(this.f396273p), Boolean.valueOf(caVar.f396273p)) && oy0.f.a(Integer.valueOf(this.f396274q), Integer.valueOf(caVar.f396274q)) && oy0.f.a(Float.valueOf(this.f396275r), Float.valueOf(caVar.f396275r));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f396264d);
            aVar.a(2, this.f396265e);
            aVar.a(3, this.f396266f);
            aVar.e(4, this.f396267g);
            aVar.e(5, this.f396268h);
            aVar.a(6, this.f396269i);
            aVar.a(7, this.f396270m);
            aVar.a(8, this.f396271n);
            String str = this.f396272o;
            if (str != null) {
                aVar.j(9, str);
            }
            aVar.a(10, this.f396273p);
            aVar.e(11, this.f396274q);
            aVar.d(12, this.f396275r);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f396264d) + 0 + gl5.a.a(2, this.f396265e) + gl5.a.a(3, this.f396266f) + gl5.a.e(4, this.f396267g) + gl5.a.e(5, this.f396268h) + gl5.a.a(6, this.f396269i) + gl5.a.a(7, this.f396270m) + gl5.a.a(8, this.f396271n);
            String str2 = this.f396272o;
            if (str2 != null) {
                iE += gl5.a.j(9, str2);
            }
            return iE + gl5.a.a(10, this.f396273p) + gl5.a.e(11, this.f396274q) + gl5.a.d(12, this.f396275r);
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
        ca caVar = (ca) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                caVar.f396264d = aVar3.g(iIntValue);
                return 0;
            case 2:
                caVar.f396265e = aVar3.c(iIntValue);
                return 0;
            case 3:
                caVar.f396266f = aVar3.c(iIntValue);
                return 0;
            case 4:
                caVar.f396267g = aVar3.g(iIntValue);
                return 0;
            case 5:
                caVar.f396268h = aVar3.g(iIntValue);
                return 0;
            case 6:
                caVar.f396269i = aVar3.c(iIntValue);
                return 0;
            case 7:
                caVar.f396270m = aVar3.c(iIntValue);
                return 0;
            case 8:
                caVar.f396271n = aVar3.c(iIntValue);
                return 0;
            case 9:
                caVar.f396272o = aVar3.k(iIntValue);
                return 0;
            case 10:
                caVar.f396273p = aVar3.c(iIntValue);
                return 0;
            case 11:
                caVar.f396274q = aVar3.g(iIntValue);
                return 0;
            case 12:
                caVar.f396275r = aVar3.f(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
