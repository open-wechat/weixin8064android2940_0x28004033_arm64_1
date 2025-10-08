package wq4;

/* loaded from: classes7.dex */
public class ub extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f411451d;

    /* renamed from: e, reason: collision with root package name */
    public String f411452e;

    /* renamed from: f, reason: collision with root package name */
    public String f411453f;

    /* renamed from: g, reason: collision with root package name */
    public int f411454g;

    /* renamed from: h, reason: collision with root package name */
    public long f411455h;

    /* renamed from: i, reason: collision with root package name */
    public int f411456i;

    /* renamed from: m, reason: collision with root package name */
    public int f411457m;

    /* renamed from: n, reason: collision with root package name */
    public long f411458n;

    /* renamed from: o, reason: collision with root package name */
    public long f411459o;

    /* renamed from: p, reason: collision with root package name */
    public int f411460p;

    /* renamed from: q, reason: collision with root package name */
    public long f411461q;

    /* renamed from: r, reason: collision with root package name */
    public double f411462r;

    /* renamed from: s, reason: collision with root package name */
    public int f411463s;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ub)) {
            return false;
        }
        ub ubVar = (ub) fVar;
        return oy0.f.a(Long.valueOf(this.f411451d), Long.valueOf(ubVar.f411451d)) && oy0.f.a(this.f411452e, ubVar.f411452e) && oy0.f.a(this.f411453f, ubVar.f411453f) && oy0.f.a(Integer.valueOf(this.f411454g), Integer.valueOf(ubVar.f411454g)) && oy0.f.a(Long.valueOf(this.f411455h), Long.valueOf(ubVar.f411455h)) && oy0.f.a(Integer.valueOf(this.f411456i), Integer.valueOf(ubVar.f411456i)) && oy0.f.a(Integer.valueOf(this.f411457m), Integer.valueOf(ubVar.f411457m)) && oy0.f.a(Long.valueOf(this.f411458n), Long.valueOf(ubVar.f411458n)) && oy0.f.a(Long.valueOf(this.f411459o), Long.valueOf(ubVar.f411459o)) && oy0.f.a(Integer.valueOf(this.f411460p), Integer.valueOf(ubVar.f411460p)) && oy0.f.a(Long.valueOf(this.f411461q), Long.valueOf(ubVar.f411461q)) && oy0.f.a(Double.valueOf(this.f411462r), Double.valueOf(ubVar.f411462r)) && oy0.f.a(Integer.valueOf(this.f411463s), Integer.valueOf(ubVar.f411463s));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f411451d);
            String str = this.f411452e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f411453f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f411454g);
            aVar.h(5, this.f411455h);
            aVar.e(6, this.f411456i);
            aVar.e(7, this.f411457m);
            aVar.h(8, this.f411458n);
            aVar.h(9, this.f411459o);
            aVar.e(10, this.f411460p);
            aVar.h(11, this.f411461q);
            aVar.c(12, this.f411462r);
            aVar.e(13, this.f411463s);
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f411451d) + 0;
            String str3 = this.f411452e;
            if (str3 != null) {
                iH += gl5.a.j(2, str3);
            }
            String str4 = this.f411453f;
            if (str4 != null) {
                iH += gl5.a.j(3, str4);
            }
            return iH + gl5.a.e(4, this.f411454g) + gl5.a.h(5, this.f411455h) + gl5.a.e(6, this.f411456i) + gl5.a.e(7, this.f411457m) + gl5.a.h(8, this.f411458n) + gl5.a.h(9, this.f411459o) + gl5.a.e(10, this.f411460p) + gl5.a.h(11, this.f411461q) + gl5.a.c(12, this.f411462r) + gl5.a.e(13, this.f411463s);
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
        ub ubVar = (ub) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ubVar.f411451d = aVar3.i(iIntValue);
                return 0;
            case 2:
                ubVar.f411452e = aVar3.k(iIntValue);
                return 0;
            case 3:
                ubVar.f411453f = aVar3.k(iIntValue);
                return 0;
            case 4:
                ubVar.f411454g = aVar3.g(iIntValue);
                return 0;
            case 5:
                ubVar.f411455h = aVar3.i(iIntValue);
                return 0;
            case 6:
                ubVar.f411456i = aVar3.g(iIntValue);
                return 0;
            case 7:
                ubVar.f411457m = aVar3.g(iIntValue);
                return 0;
            case 8:
                ubVar.f411458n = aVar3.i(iIntValue);
                return 0;
            case 9:
                ubVar.f411459o = aVar3.i(iIntValue);
                return 0;
            case 10:
                ubVar.f411460p = aVar3.g(iIntValue);
                return 0;
            case 11:
                ubVar.f411461q = aVar3.i(iIntValue);
                return 0;
            case 12:
                ubVar.f411462r = aVar3.e(iIntValue);
                return 0;
            case 13:
                ubVar.f411463s = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
