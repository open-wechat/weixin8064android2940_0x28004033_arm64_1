package wq4;

/* loaded from: classes9.dex */
public class vh4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f412524d;

    /* renamed from: e, reason: collision with root package name */
    public String f412525e;

    /* renamed from: f, reason: collision with root package name */
    public int f412526f;

    /* renamed from: g, reason: collision with root package name */
    public String f412527g;

    /* renamed from: h, reason: collision with root package name */
    public int f412528h;

    /* renamed from: i, reason: collision with root package name */
    public String f412529i;

    /* renamed from: m, reason: collision with root package name */
    public int f412530m;

    /* renamed from: n, reason: collision with root package name */
    public int f412531n;

    /* renamed from: o, reason: collision with root package name */
    public long f412532o;

    /* renamed from: p, reason: collision with root package name */
    public long f412533p;

    /* renamed from: q, reason: collision with root package name */
    public long f412534q;

    /* renamed from: r, reason: collision with root package name */
    public int f412535r;

    /* renamed from: s, reason: collision with root package name */
    public int f412536s;

    /* renamed from: t, reason: collision with root package name */
    public int f412537t;

    /* renamed from: u, reason: collision with root package name */
    public int f412538u;

    /* renamed from: v, reason: collision with root package name */
    public long f412539v;

    /* renamed from: w, reason: collision with root package name */
    public int f412540w;

    /* renamed from: x, reason: collision with root package name */
    public int f412541x;

    /* renamed from: y, reason: collision with root package name */
    public int f412542y;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vh4)) {
            return false;
        }
        vh4 vh4Var = (vh4) fVar;
        return oy0.f.a(Integer.valueOf(this.f412524d), Integer.valueOf(vh4Var.f412524d)) && oy0.f.a(this.f412525e, vh4Var.f412525e) && oy0.f.a(Integer.valueOf(this.f412526f), Integer.valueOf(vh4Var.f412526f)) && oy0.f.a(this.f412527g, vh4Var.f412527g) && oy0.f.a(Integer.valueOf(this.f412528h), Integer.valueOf(vh4Var.f412528h)) && oy0.f.a(this.f412529i, vh4Var.f412529i) && oy0.f.a(Integer.valueOf(this.f412530m), Integer.valueOf(vh4Var.f412530m)) && oy0.f.a(Integer.valueOf(this.f412531n), Integer.valueOf(vh4Var.f412531n)) && oy0.f.a(Long.valueOf(this.f412532o), Long.valueOf(vh4Var.f412532o)) && oy0.f.a(Long.valueOf(this.f412533p), Long.valueOf(vh4Var.f412533p)) && oy0.f.a(Long.valueOf(this.f412534q), Long.valueOf(vh4Var.f412534q)) && oy0.f.a(Integer.valueOf(this.f412535r), Integer.valueOf(vh4Var.f412535r)) && oy0.f.a(Integer.valueOf(this.f412536s), Integer.valueOf(vh4Var.f412536s)) && oy0.f.a(Integer.valueOf(this.f412537t), Integer.valueOf(vh4Var.f412537t)) && oy0.f.a(Integer.valueOf(this.f412538u), Integer.valueOf(vh4Var.f412538u)) && oy0.f.a(Long.valueOf(this.f412539v), Long.valueOf(vh4Var.f412539v)) && oy0.f.a(Integer.valueOf(this.f412540w), Integer.valueOf(vh4Var.f412540w)) && oy0.f.a(Integer.valueOf(this.f412541x), Integer.valueOf(vh4Var.f412541x)) && oy0.f.a(Integer.valueOf(this.f412542y), Integer.valueOf(vh4Var.f412542y));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f412524d);
            String str = this.f412525e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f412526f);
            String str2 = this.f412527g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.e(5, this.f412528h);
            String str3 = this.f412529i;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            aVar.e(7, this.f412530m);
            aVar.e(8, this.f412531n);
            aVar.h(9, this.f412532o);
            aVar.h(10, this.f412533p);
            aVar.h(11, this.f412534q);
            aVar.e(12, this.f412535r);
            aVar.e(13, this.f412536s);
            aVar.e(14, this.f412537t);
            aVar.e(15, this.f412538u);
            aVar.h(16, this.f412539v);
            aVar.e(17, this.f412540w);
            aVar.e(18, this.f412541x);
            aVar.e(19, this.f412542y);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f412524d) + 0;
            String str4 = this.f412525e;
            if (str4 != null) {
                iE += gl5.a.j(2, str4);
            }
            int iE2 = iE + gl5.a.e(3, this.f412526f);
            String str5 = this.f412527g;
            if (str5 != null) {
                iE2 += gl5.a.j(4, str5);
            }
            int iE3 = iE2 + gl5.a.e(5, this.f412528h);
            String str6 = this.f412529i;
            if (str6 != null) {
                iE3 += gl5.a.j(6, str6);
            }
            return iE3 + gl5.a.e(7, this.f412530m) + gl5.a.e(8, this.f412531n) + gl5.a.h(9, this.f412532o) + gl5.a.h(10, this.f412533p) + gl5.a.h(11, this.f412534q) + gl5.a.e(12, this.f412535r) + gl5.a.e(13, this.f412536s) + gl5.a.e(14, this.f412537t) + gl5.a.e(15, this.f412538u) + gl5.a.h(16, this.f412539v) + gl5.a.e(17, this.f412540w) + gl5.a.e(18, this.f412541x) + gl5.a.e(19, this.f412542y);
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
        vh4 vh4Var = (vh4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                vh4Var.f412524d = aVar3.g(iIntValue);
                return 0;
            case 2:
                vh4Var.f412525e = aVar3.k(iIntValue);
                return 0;
            case 3:
                vh4Var.f412526f = aVar3.g(iIntValue);
                return 0;
            case 4:
                vh4Var.f412527g = aVar3.k(iIntValue);
                return 0;
            case 5:
                vh4Var.f412528h = aVar3.g(iIntValue);
                return 0;
            case 6:
                vh4Var.f412529i = aVar3.k(iIntValue);
                return 0;
            case 7:
                vh4Var.f412530m = aVar3.g(iIntValue);
                return 0;
            case 8:
                vh4Var.f412531n = aVar3.g(iIntValue);
                return 0;
            case 9:
                vh4Var.f412532o = aVar3.i(iIntValue);
                return 0;
            case 10:
                vh4Var.f412533p = aVar3.i(iIntValue);
                return 0;
            case 11:
                vh4Var.f412534q = aVar3.i(iIntValue);
                return 0;
            case 12:
                vh4Var.f412535r = aVar3.g(iIntValue);
                return 0;
            case 13:
                vh4Var.f412536s = aVar3.g(iIntValue);
                return 0;
            case 14:
                vh4Var.f412537t = aVar3.g(iIntValue);
                return 0;
            case 15:
                vh4Var.f412538u = aVar3.g(iIntValue);
                return 0;
            case 16:
                vh4Var.f412539v = aVar3.i(iIntValue);
                return 0;
            case 17:
                vh4Var.f412540w = aVar3.g(iIntValue);
                return 0;
            case 18:
                vh4Var.f412541x = aVar3.g(iIntValue);
                return 0;
            case 19:
                vh4Var.f412542y = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
