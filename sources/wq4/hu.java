package wq4;

/* loaded from: classes8.dex */
public class hu extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f401038d;

    /* renamed from: e, reason: collision with root package name */
    public long f401039e;

    /* renamed from: f, reason: collision with root package name */
    public long f401040f;

    /* renamed from: g, reason: collision with root package name */
    public long f401041g;

    /* renamed from: h, reason: collision with root package name */
    public long f401042h;

    /* renamed from: i, reason: collision with root package name */
    public long f401043i;

    /* renamed from: m, reason: collision with root package name */
    public long f401044m;

    /* renamed from: n, reason: collision with root package name */
    public long f401045n;

    /* renamed from: o, reason: collision with root package name */
    public long f401046o;

    /* renamed from: p, reason: collision with root package name */
    public long f401047p;

    /* renamed from: q, reason: collision with root package name */
    public long f401048q;

    /* renamed from: r, reason: collision with root package name */
    public long f401049r;

    /* renamed from: s, reason: collision with root package name */
    public long f401050s;

    /* renamed from: t, reason: collision with root package name */
    public long f401051t;

    /* renamed from: u, reason: collision with root package name */
    public String f401052u;

    /* renamed from: v, reason: collision with root package name */
    public long f401053v;

    /* renamed from: w, reason: collision with root package name */
    public long f401054w;

    /* renamed from: x, reason: collision with root package name */
    public long f401055x;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hu)) {
            return false;
        }
        hu huVar = (hu) fVar;
        return oy0.f.a(Long.valueOf(this.f401038d), Long.valueOf(huVar.f401038d)) && oy0.f.a(Long.valueOf(this.f401039e), Long.valueOf(huVar.f401039e)) && oy0.f.a(Long.valueOf(this.f401040f), Long.valueOf(huVar.f401040f)) && oy0.f.a(Long.valueOf(this.f401041g), Long.valueOf(huVar.f401041g)) && oy0.f.a(Long.valueOf(this.f401042h), Long.valueOf(huVar.f401042h)) && oy0.f.a(Long.valueOf(this.f401043i), Long.valueOf(huVar.f401043i)) && oy0.f.a(Long.valueOf(this.f401044m), Long.valueOf(huVar.f401044m)) && oy0.f.a(Long.valueOf(this.f401045n), Long.valueOf(huVar.f401045n)) && oy0.f.a(Long.valueOf(this.f401046o), Long.valueOf(huVar.f401046o)) && oy0.f.a(Long.valueOf(this.f401047p), Long.valueOf(huVar.f401047p)) && oy0.f.a(Long.valueOf(this.f401048q), Long.valueOf(huVar.f401048q)) && oy0.f.a(Long.valueOf(this.f401049r), Long.valueOf(huVar.f401049r)) && oy0.f.a(Long.valueOf(this.f401050s), Long.valueOf(huVar.f401050s)) && oy0.f.a(Long.valueOf(this.f401051t), Long.valueOf(huVar.f401051t)) && oy0.f.a(this.f401052u, huVar.f401052u) && oy0.f.a(Long.valueOf(this.f401053v), Long.valueOf(huVar.f401053v)) && oy0.f.a(Long.valueOf(this.f401054w), Long.valueOf(huVar.f401054w)) && oy0.f.a(Long.valueOf(this.f401055x), Long.valueOf(huVar.f401055x));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f401038d);
            aVar.h(2, this.f401039e);
            aVar.h(3, this.f401040f);
            aVar.h(4, this.f401041g);
            aVar.h(5, this.f401042h);
            aVar.h(6, this.f401043i);
            aVar.h(7, this.f401044m);
            aVar.h(8, this.f401045n);
            aVar.h(9, this.f401046o);
            aVar.h(10, this.f401047p);
            aVar.h(11, this.f401048q);
            aVar.h(12, this.f401049r);
            aVar.h(13, this.f401050s);
            aVar.h(14, this.f401051t);
            String str = this.f401052u;
            if (str != null) {
                aVar.j(15, str);
            }
            aVar.h(16, this.f401053v);
            aVar.h(17, this.f401054w);
            aVar.h(18, this.f401055x);
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f401038d) + 0 + gl5.a.h(2, this.f401039e) + gl5.a.h(3, this.f401040f) + gl5.a.h(4, this.f401041g) + gl5.a.h(5, this.f401042h) + gl5.a.h(6, this.f401043i) + gl5.a.h(7, this.f401044m) + gl5.a.h(8, this.f401045n) + gl5.a.h(9, this.f401046o) + gl5.a.h(10, this.f401047p) + gl5.a.h(11, this.f401048q) + gl5.a.h(12, this.f401049r) + gl5.a.h(13, this.f401050s) + gl5.a.h(14, this.f401051t);
            String str2 = this.f401052u;
            if (str2 != null) {
                iH += gl5.a.j(15, str2);
            }
            return iH + gl5.a.h(16, this.f401053v) + gl5.a.h(17, this.f401054w) + gl5.a.h(18, this.f401055x);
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
        hu huVar = (hu) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                huVar.f401038d = aVar3.i(iIntValue);
                return 0;
            case 2:
                huVar.f401039e = aVar3.i(iIntValue);
                return 0;
            case 3:
                huVar.f401040f = aVar3.i(iIntValue);
                return 0;
            case 4:
                huVar.f401041g = aVar3.i(iIntValue);
                return 0;
            case 5:
                huVar.f401042h = aVar3.i(iIntValue);
                return 0;
            case 6:
                huVar.f401043i = aVar3.i(iIntValue);
                return 0;
            case 7:
                huVar.f401044m = aVar3.i(iIntValue);
                return 0;
            case 8:
                huVar.f401045n = aVar3.i(iIntValue);
                return 0;
            case 9:
                huVar.f401046o = aVar3.i(iIntValue);
                return 0;
            case 10:
                huVar.f401047p = aVar3.i(iIntValue);
                return 0;
            case 11:
                huVar.f401048q = aVar3.i(iIntValue);
                return 0;
            case 12:
                huVar.f401049r = aVar3.i(iIntValue);
                return 0;
            case 13:
                huVar.f401050s = aVar3.i(iIntValue);
                return 0;
            case 14:
                huVar.f401051t = aVar3.i(iIntValue);
                return 0;
            case 15:
                huVar.f401052u = aVar3.k(iIntValue);
                return 0;
            case 16:
                huVar.f401053v = aVar3.i(iIntValue);
                return 0;
            case 17:
                huVar.f401054w = aVar3.i(iIntValue);
                return 0;
            case 18:
                huVar.f401055x = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
