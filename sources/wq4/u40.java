package wq4;

/* loaded from: classes13.dex */
public class u40 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f411298d;

    /* renamed from: e, reason: collision with root package name */
    public String f411299e;

    /* renamed from: f, reason: collision with root package name */
    public int f411300f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f411301g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f411302h;

    /* renamed from: i, reason: collision with root package name */
    public int f411303i;

    /* renamed from: m, reason: collision with root package name */
    public String f411304m;

    /* renamed from: n, reason: collision with root package name */
    public String f411305n;

    /* renamed from: o, reason: collision with root package name */
    public String f411306o;

    /* renamed from: p, reason: collision with root package name */
    public int f411307p;

    /* renamed from: q, reason: collision with root package name */
    public int f411308q;

    /* renamed from: r, reason: collision with root package name */
    public int f411309r;

    /* renamed from: s, reason: collision with root package name */
    public int f411310s;

    /* renamed from: t, reason: collision with root package name */
    public String f411311t;

    /* renamed from: u, reason: collision with root package name */
    public String f411312u;

    /* renamed from: v, reason: collision with root package name */
    public long f411313v;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u40)) {
            return false;
        }
        u40 u40Var = (u40) fVar;
        return oy0.f.a(Long.valueOf(this.f411298d), Long.valueOf(u40Var.f411298d)) && oy0.f.a(this.f411299e, u40Var.f411299e) && oy0.f.a(Integer.valueOf(this.f411300f), Integer.valueOf(u40Var.f411300f)) && oy0.f.a(Boolean.valueOf(this.f411301g), Boolean.valueOf(u40Var.f411301g)) && oy0.f.a(Boolean.valueOf(this.f411302h), Boolean.valueOf(u40Var.f411302h)) && oy0.f.a(Integer.valueOf(this.f411303i), Integer.valueOf(u40Var.f411303i)) && oy0.f.a(this.f411304m, u40Var.f411304m) && oy0.f.a(this.f411305n, u40Var.f411305n) && oy0.f.a(this.f411306o, u40Var.f411306o) && oy0.f.a(Integer.valueOf(this.f411307p), Integer.valueOf(u40Var.f411307p)) && oy0.f.a(Integer.valueOf(this.f411308q), Integer.valueOf(u40Var.f411308q)) && oy0.f.a(Integer.valueOf(this.f411309r), Integer.valueOf(u40Var.f411309r)) && oy0.f.a(Integer.valueOf(this.f411310s), Integer.valueOf(u40Var.f411310s)) && oy0.f.a(this.f411311t, u40Var.f411311t) && oy0.f.a(this.f411312u, u40Var.f411312u) && oy0.f.a(Long.valueOf(this.f411313v), Long.valueOf(u40Var.f411313v));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f411298d);
            String str = this.f411299e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f411300f);
            aVar.a(4, this.f411301g);
            aVar.a(5, this.f411302h);
            aVar.e(6, this.f411303i);
            String str2 = this.f411304m;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            String str3 = this.f411305n;
            if (str3 != null) {
                aVar.j(8, str3);
            }
            String str4 = this.f411306o;
            if (str4 != null) {
                aVar.j(9, str4);
            }
            aVar.e(10, this.f411307p);
            aVar.e(11, this.f411308q);
            aVar.e(12, this.f411309r);
            aVar.e(13, this.f411310s);
            String str5 = this.f411311t;
            if (str5 != null) {
                aVar.j(14, str5);
            }
            String str6 = this.f411312u;
            if (str6 != null) {
                aVar.j(15, str6);
            }
            aVar.h(16, this.f411313v);
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f411298d) + 0;
            String str7 = this.f411299e;
            if (str7 != null) {
                iH += gl5.a.j(2, str7);
            }
            int iE = iH + gl5.a.e(3, this.f411300f) + gl5.a.a(4, this.f411301g) + gl5.a.a(5, this.f411302h) + gl5.a.e(6, this.f411303i);
            String str8 = this.f411304m;
            if (str8 != null) {
                iE += gl5.a.j(7, str8);
            }
            String str9 = this.f411305n;
            if (str9 != null) {
                iE += gl5.a.j(8, str9);
            }
            String str10 = this.f411306o;
            if (str10 != null) {
                iE += gl5.a.j(9, str10);
            }
            int iE2 = iE + gl5.a.e(10, this.f411307p) + gl5.a.e(11, this.f411308q) + gl5.a.e(12, this.f411309r) + gl5.a.e(13, this.f411310s);
            String str11 = this.f411311t;
            if (str11 != null) {
                iE2 += gl5.a.j(14, str11);
            }
            String str12 = this.f411312u;
            if (str12 != null) {
                iE2 += gl5.a.j(15, str12);
            }
            return iE2 + gl5.a.h(16, this.f411313v);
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
        u40 u40Var = (u40) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                u40Var.f411298d = aVar3.i(iIntValue);
                return 0;
            case 2:
                u40Var.f411299e = aVar3.k(iIntValue);
                return 0;
            case 3:
                u40Var.f411300f = aVar3.g(iIntValue);
                return 0;
            case 4:
                u40Var.f411301g = aVar3.c(iIntValue);
                return 0;
            case 5:
                u40Var.f411302h = aVar3.c(iIntValue);
                return 0;
            case 6:
                u40Var.f411303i = aVar3.g(iIntValue);
                return 0;
            case 7:
                u40Var.f411304m = aVar3.k(iIntValue);
                return 0;
            case 8:
                u40Var.f411305n = aVar3.k(iIntValue);
                return 0;
            case 9:
                u40Var.f411306o = aVar3.k(iIntValue);
                return 0;
            case 10:
                u40Var.f411307p = aVar3.g(iIntValue);
                return 0;
            case 11:
                u40Var.f411308q = aVar3.g(iIntValue);
                return 0;
            case 12:
                u40Var.f411309r = aVar3.g(iIntValue);
                return 0;
            case 13:
                u40Var.f411310s = aVar3.g(iIntValue);
                return 0;
            case 14:
                u40Var.f411311t = aVar3.k(iIntValue);
                return 0;
            case 15:
                u40Var.f411312u = aVar3.k(iIntValue);
                return 0;
            case 16:
                u40Var.f411313v = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
