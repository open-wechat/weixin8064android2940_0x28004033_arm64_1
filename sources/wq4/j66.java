package wq4;

/* loaded from: classes2.dex */
public class j66 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f402124d;

    /* renamed from: e, reason: collision with root package name */
    public String f402125e;

    /* renamed from: f, reason: collision with root package name */
    public String f402126f;

    /* renamed from: g, reason: collision with root package name */
    public String f402127g;

    /* renamed from: h, reason: collision with root package name */
    public String f402128h;

    /* renamed from: i, reason: collision with root package name */
    public String f402129i;

    /* renamed from: m, reason: collision with root package name */
    public String f402130m;

    /* renamed from: n, reason: collision with root package name */
    public int f402131n;

    /* renamed from: o, reason: collision with root package name */
    public String f402132o;

    /* renamed from: p, reason: collision with root package name */
    public int f402133p;

    /* renamed from: q, reason: collision with root package name */
    public int f402134q;

    /* renamed from: r, reason: collision with root package name */
    public int f402135r;

    /* renamed from: s, reason: collision with root package name */
    public int f402136s;

    /* renamed from: t, reason: collision with root package name */
    public long f402137t;

    /* renamed from: u, reason: collision with root package name */
    public String f402138u;

    /* renamed from: v, reason: collision with root package name */
    public int f402139v;

    /* renamed from: w, reason: collision with root package name */
    public int f402140w;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j66)) {
            return false;
        }
        j66 j66Var = (j66) fVar;
        return oy0.f.a(Integer.valueOf(this.f402124d), Integer.valueOf(j66Var.f402124d)) && oy0.f.a(this.f402125e, j66Var.f402125e) && oy0.f.a(this.f402126f, j66Var.f402126f) && oy0.f.a(this.f402127g, j66Var.f402127g) && oy0.f.a(this.f402128h, j66Var.f402128h) && oy0.f.a(this.f402129i, j66Var.f402129i) && oy0.f.a(this.f402130m, j66Var.f402130m) && oy0.f.a(Integer.valueOf(this.f402131n), Integer.valueOf(j66Var.f402131n)) && oy0.f.a(this.f402132o, j66Var.f402132o) && oy0.f.a(Integer.valueOf(this.f402133p), Integer.valueOf(j66Var.f402133p)) && oy0.f.a(Integer.valueOf(this.f402134q), Integer.valueOf(j66Var.f402134q)) && oy0.f.a(Integer.valueOf(this.f402135r), Integer.valueOf(j66Var.f402135r)) && oy0.f.a(Integer.valueOf(this.f402136s), Integer.valueOf(j66Var.f402136s)) && oy0.f.a(Long.valueOf(this.f402137t), Long.valueOf(j66Var.f402137t)) && oy0.f.a(this.f402138u, j66Var.f402138u) && oy0.f.a(Integer.valueOf(this.f402139v), Integer.valueOf(j66Var.f402139v)) && oy0.f.a(Integer.valueOf(this.f402140w), Integer.valueOf(j66Var.f402140w));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f402124d);
            String str = this.f402125e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f402126f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f402127g;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            String str4 = this.f402128h;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            String str5 = this.f402129i;
            if (str5 != null) {
                aVar.j(9, str5);
            }
            String str6 = this.f402130m;
            if (str6 != null) {
                aVar.j(10, str6);
            }
            aVar.e(11, this.f402131n);
            String str7 = this.f402132o;
            if (str7 != null) {
                aVar.j(15, str7);
            }
            aVar.e(16, this.f402133p);
            aVar.e(17, this.f402134q);
            aVar.e(18, this.f402135r);
            aVar.e(19, this.f402136s);
            aVar.h(20, this.f402137t);
            String str8 = this.f402138u;
            if (str8 != null) {
                aVar.j(21, str8);
            }
            aVar.e(22, this.f402139v);
            aVar.e(23, this.f402140w);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f402124d) + 0;
            String str9 = this.f402125e;
            if (str9 != null) {
                iE += gl5.a.j(2, str9);
            }
            String str10 = this.f402126f;
            if (str10 != null) {
                iE += gl5.a.j(3, str10);
            }
            String str11 = this.f402127g;
            if (str11 != null) {
                iE += gl5.a.j(6, str11);
            }
            String str12 = this.f402128h;
            if (str12 != null) {
                iE += gl5.a.j(8, str12);
            }
            String str13 = this.f402129i;
            if (str13 != null) {
                iE += gl5.a.j(9, str13);
            }
            String str14 = this.f402130m;
            if (str14 != null) {
                iE += gl5.a.j(10, str14);
            }
            int iE2 = iE + gl5.a.e(11, this.f402131n);
            String str15 = this.f402132o;
            if (str15 != null) {
                iE2 += gl5.a.j(15, str15);
            }
            int iE3 = iE2 + gl5.a.e(16, this.f402133p) + gl5.a.e(17, this.f402134q) + gl5.a.e(18, this.f402135r) + gl5.a.e(19, this.f402136s) + gl5.a.h(20, this.f402137t);
            String str16 = this.f402138u;
            if (str16 != null) {
                iE3 += gl5.a.j(21, str16);
            }
            return iE3 + gl5.a.e(22, this.f402139v) + gl5.a.e(23, this.f402140w);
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
        j66 j66Var = (j66) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                j66Var.f402124d = aVar3.g(iIntValue);
                return 0;
            case 2:
                j66Var.f402125e = aVar3.k(iIntValue);
                return 0;
            case 3:
                j66Var.f402126f = aVar3.k(iIntValue);
                return 0;
            case 4:
            case 5:
            case 7:
            case 12:
            case 13:
            case 14:
            default:
                return -1;
            case 6:
                j66Var.f402127g = aVar3.k(iIntValue);
                return 0;
            case 8:
                j66Var.f402128h = aVar3.k(iIntValue);
                return 0;
            case 9:
                j66Var.f402129i = aVar3.k(iIntValue);
                return 0;
            case 10:
                j66Var.f402130m = aVar3.k(iIntValue);
                return 0;
            case 11:
                j66Var.f402131n = aVar3.g(iIntValue);
                return 0;
            case 15:
                j66Var.f402132o = aVar3.k(iIntValue);
                return 0;
            case 16:
                j66Var.f402133p = aVar3.g(iIntValue);
                return 0;
            case 17:
                j66Var.f402134q = aVar3.g(iIntValue);
                return 0;
            case 18:
                j66Var.f402135r = aVar3.g(iIntValue);
                return 0;
            case 19:
                j66Var.f402136s = aVar3.g(iIntValue);
                return 0;
            case 20:
                j66Var.f402137t = aVar3.i(iIntValue);
                return 0;
            case 21:
                j66Var.f402138u = aVar3.k(iIntValue);
                return 0;
            case 22:
                j66Var.f402139v = aVar3.g(iIntValue);
                return 0;
            case 23:
                j66Var.f402140w = aVar3.g(iIntValue);
                return 0;
        }
    }
}
