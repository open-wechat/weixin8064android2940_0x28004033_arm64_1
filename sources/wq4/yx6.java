package wq4;

/* loaded from: classes2.dex */
public class yx6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f415614d = -1;

    /* renamed from: e, reason: collision with root package name */
    public int f415615e = -1;

    /* renamed from: f, reason: collision with root package name */
    public String f415616f;

    /* renamed from: g, reason: collision with root package name */
    public String f415617g;

    /* renamed from: h, reason: collision with root package name */
    public int f415618h;

    /* renamed from: i, reason: collision with root package name */
    public String f415619i;

    /* renamed from: m, reason: collision with root package name */
    public long f415620m;

    /* renamed from: n, reason: collision with root package name */
    public int f415621n;

    /* renamed from: o, reason: collision with root package name */
    public String f415622o;

    /* renamed from: p, reason: collision with root package name */
    public String f415623p;

    /* renamed from: q, reason: collision with root package name */
    public String f415624q;

    /* renamed from: r, reason: collision with root package name */
    public String f415625r;

    /* renamed from: s, reason: collision with root package name */
    public long f415626s;

    /* renamed from: t, reason: collision with root package name */
    public int f415627t;

    /* renamed from: u, reason: collision with root package name */
    public int f415628u;

    /* renamed from: v, reason: collision with root package name */
    public int f415629v;

    /* renamed from: w, reason: collision with root package name */
    public String f415630w;

    /* renamed from: x, reason: collision with root package name */
    public float f415631x;

    /* renamed from: y, reason: collision with root package name */
    public String f415632y;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yx6)) {
            return false;
        }
        yx6 yx6Var = (yx6) fVar;
        return oy0.f.a(Integer.valueOf(this.f415614d), Integer.valueOf(yx6Var.f415614d)) && oy0.f.a(Integer.valueOf(this.f415615e), Integer.valueOf(yx6Var.f415615e)) && oy0.f.a(this.f415616f, yx6Var.f415616f) && oy0.f.a(this.f415617g, yx6Var.f415617g) && oy0.f.a(Integer.valueOf(this.f415618h), Integer.valueOf(yx6Var.f415618h)) && oy0.f.a(this.f415619i, yx6Var.f415619i) && oy0.f.a(Long.valueOf(this.f415620m), Long.valueOf(yx6Var.f415620m)) && oy0.f.a(Integer.valueOf(this.f415621n), Integer.valueOf(yx6Var.f415621n)) && oy0.f.a(this.f415622o, yx6Var.f415622o) && oy0.f.a(this.f415623p, yx6Var.f415623p) && oy0.f.a(this.f415624q, yx6Var.f415624q) && oy0.f.a(this.f415625r, yx6Var.f415625r) && oy0.f.a(Long.valueOf(this.f415626s), Long.valueOf(yx6Var.f415626s)) && oy0.f.a(Integer.valueOf(this.f415627t), Integer.valueOf(yx6Var.f415627t)) && oy0.f.a(Integer.valueOf(this.f415628u), Integer.valueOf(yx6Var.f415628u)) && oy0.f.a(Integer.valueOf(this.f415629v), Integer.valueOf(yx6Var.f415629v)) && oy0.f.a(this.f415630w, yx6Var.f415630w) && oy0.f.a(Float.valueOf(this.f415631x), Float.valueOf(yx6Var.f415631x)) && oy0.f.a(this.f415632y, yx6Var.f415632y);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f415614d);
            aVar.e(2, this.f415615e);
            String str = this.f415616f;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f415617g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.e(5, this.f415618h);
            String str3 = this.f415619i;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            aVar.h(7, this.f415620m);
            aVar.e(8, this.f415621n);
            String str4 = this.f415622o;
            if (str4 != null) {
                aVar.j(9, str4);
            }
            String str5 = this.f415623p;
            if (str5 != null) {
                aVar.j(10, str5);
            }
            String str6 = this.f415624q;
            if (str6 != null) {
                aVar.j(11, str6);
            }
            String str7 = this.f415625r;
            if (str7 != null) {
                aVar.j(12, str7);
            }
            aVar.h(13, this.f415626s);
            aVar.e(14, this.f415627t);
            aVar.e(15, this.f415628u);
            aVar.e(16, this.f415629v);
            String str8 = this.f415630w;
            if (str8 != null) {
                aVar.j(17, str8);
            }
            aVar.d(18, this.f415631x);
            String str9 = this.f415632y;
            if (str9 != null) {
                aVar.j(19, str9);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f415614d) + 0 + gl5.a.e(2, this.f415615e);
            String str10 = this.f415616f;
            if (str10 != null) {
                iE += gl5.a.j(3, str10);
            }
            String str11 = this.f415617g;
            if (str11 != null) {
                iE += gl5.a.j(4, str11);
            }
            int iE2 = iE + gl5.a.e(5, this.f415618h);
            String str12 = this.f415619i;
            if (str12 != null) {
                iE2 += gl5.a.j(6, str12);
            }
            int iH = iE2 + gl5.a.h(7, this.f415620m) + gl5.a.e(8, this.f415621n);
            String str13 = this.f415622o;
            if (str13 != null) {
                iH += gl5.a.j(9, str13);
            }
            String str14 = this.f415623p;
            if (str14 != null) {
                iH += gl5.a.j(10, str14);
            }
            String str15 = this.f415624q;
            if (str15 != null) {
                iH += gl5.a.j(11, str15);
            }
            String str16 = this.f415625r;
            if (str16 != null) {
                iH += gl5.a.j(12, str16);
            }
            int iH2 = iH + gl5.a.h(13, this.f415626s) + gl5.a.e(14, this.f415627t) + gl5.a.e(15, this.f415628u) + gl5.a.e(16, this.f415629v);
            String str17 = this.f415630w;
            if (str17 != null) {
                iH2 += gl5.a.j(17, str17);
            }
            int iD = iH2 + gl5.a.d(18, this.f415631x);
            String str18 = this.f415632y;
            return str18 != null ? iD + gl5.a.j(19, str18) : iD;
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
        yx6 yx6Var = (yx6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                yx6Var.f415614d = aVar3.g(iIntValue);
                return 0;
            case 2:
                yx6Var.f415615e = aVar3.g(iIntValue);
                return 0;
            case 3:
                yx6Var.f415616f = aVar3.k(iIntValue);
                return 0;
            case 4:
                yx6Var.f415617g = aVar3.k(iIntValue);
                return 0;
            case 5:
                yx6Var.f415618h = aVar3.g(iIntValue);
                return 0;
            case 6:
                yx6Var.f415619i = aVar3.k(iIntValue);
                return 0;
            case 7:
                yx6Var.f415620m = aVar3.i(iIntValue);
                return 0;
            case 8:
                yx6Var.f415621n = aVar3.g(iIntValue);
                return 0;
            case 9:
                yx6Var.f415622o = aVar3.k(iIntValue);
                return 0;
            case 10:
                yx6Var.f415623p = aVar3.k(iIntValue);
                return 0;
            case 11:
                yx6Var.f415624q = aVar3.k(iIntValue);
                return 0;
            case 12:
                yx6Var.f415625r = aVar3.k(iIntValue);
                return 0;
            case 13:
                yx6Var.f415626s = aVar3.i(iIntValue);
                return 0;
            case 14:
                yx6Var.f415627t = aVar3.g(iIntValue);
                return 0;
            case 15:
                yx6Var.f415628u = aVar3.g(iIntValue);
                return 0;
            case 16:
                yx6Var.f415629v = aVar3.g(iIntValue);
                return 0;
            case 17:
                yx6Var.f415630w = aVar3.k(iIntValue);
                return 0;
            case 18:
                yx6Var.f415631x = aVar3.f(iIntValue);
                return 0;
            case 19:
                yx6Var.f415632y = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
