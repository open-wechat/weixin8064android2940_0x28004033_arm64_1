package wq4;

/* loaded from: classes4.dex */
public class k16 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public long f402803d;

    /* renamed from: e */
    public String f402804e;

    /* renamed from: f */
    public String f402805f;

    /* renamed from: g */
    public String f402806g;

    /* renamed from: h */
    public String f402807h;

    /* renamed from: i */
    public int f402808i;

    /* renamed from: m */
    public String f402809m;

    /* renamed from: n */
    public int f402810n;

    /* renamed from: o */
    public int f402811o;

    /* renamed from: p */
    public int f402812p;

    /* renamed from: q */
    public int f402813q;

    /* renamed from: r */
    public int f402814r;

    /* renamed from: s */
    public String f402815s;

    /* renamed from: t */
    public int f402816t;

    /* renamed from: u */
    public int f402817u;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k16)) {
            return false;
        }
        k16 k16Var = (k16) fVar;
        return oy0.f.a(Long.valueOf(this.f402803d), Long.valueOf(k16Var.f402803d)) && oy0.f.a(this.f402804e, k16Var.f402804e) && oy0.f.a(this.f402805f, k16Var.f402805f) && oy0.f.a(this.f402806g, k16Var.f402806g) && oy0.f.a(this.f402807h, k16Var.f402807h) && oy0.f.a(Integer.valueOf(this.f402808i), Integer.valueOf(k16Var.f402808i)) && oy0.f.a(this.f402809m, k16Var.f402809m) && oy0.f.a(Integer.valueOf(this.f402810n), Integer.valueOf(k16Var.f402810n)) && oy0.f.a(Integer.valueOf(this.f402811o), Integer.valueOf(k16Var.f402811o)) && oy0.f.a(Integer.valueOf(this.f402812p), Integer.valueOf(k16Var.f402812p)) && oy0.f.a(Integer.valueOf(this.f402813q), Integer.valueOf(k16Var.f402813q)) && oy0.f.a(Integer.valueOf(this.f402814r), Integer.valueOf(k16Var.f402814r)) && oy0.f.a(this.f402815s, k16Var.f402815s) && oy0.f.a(Integer.valueOf(this.f402816t), Integer.valueOf(k16Var.f402816t)) && oy0.f.a(Integer.valueOf(this.f402817u), Integer.valueOf(k16Var.f402817u));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f402803d);
            String str = this.f402804e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f402805f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f402806g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f402807h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            aVar.e(6, this.f402808i);
            String str5 = this.f402809m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            aVar.e(8, this.f402810n);
            aVar.e(9, this.f402811o);
            aVar.e(10, this.f402812p);
            aVar.e(11, this.f402813q);
            aVar.e(12, this.f402814r);
            String str6 = this.f402815s;
            if (str6 != null) {
                aVar.j(13, str6);
            }
            aVar.e(14, this.f402816t);
            aVar.e(15, this.f402817u);
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f402803d) + 0;
            String str7 = this.f402804e;
            if (str7 != null) {
                iH += gl5.a.j(2, str7);
            }
            String str8 = this.f402805f;
            if (str8 != null) {
                iH += gl5.a.j(3, str8);
            }
            String str9 = this.f402806g;
            if (str9 != null) {
                iH += gl5.a.j(4, str9);
            }
            String str10 = this.f402807h;
            if (str10 != null) {
                iH += gl5.a.j(5, str10);
            }
            int iE = iH + gl5.a.e(6, this.f402808i);
            String str11 = this.f402809m;
            if (str11 != null) {
                iE += gl5.a.j(7, str11);
            }
            int iE2 = iE + gl5.a.e(8, this.f402810n) + gl5.a.e(9, this.f402811o) + gl5.a.e(10, this.f402812p) + gl5.a.e(11, this.f402813q) + gl5.a.e(12, this.f402814r);
            String str12 = this.f402815s;
            if (str12 != null) {
                iE2 += gl5.a.j(13, str12);
            }
            return iE2 + gl5.a.e(14, this.f402816t) + gl5.a.e(15, this.f402817u);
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
        k16 k16Var = (k16) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                k16Var.f402803d = aVar3.i(iIntValue);
                return 0;
            case 2:
                k16Var.f402804e = aVar3.k(iIntValue);
                return 0;
            case 3:
                k16Var.f402805f = aVar3.k(iIntValue);
                return 0;
            case 4:
                k16Var.f402806g = aVar3.k(iIntValue);
                return 0;
            case 5:
                k16Var.f402807h = aVar3.k(iIntValue);
                return 0;
            case 6:
                k16Var.f402808i = aVar3.g(iIntValue);
                return 0;
            case 7:
                k16Var.f402809m = aVar3.k(iIntValue);
                return 0;
            case 8:
                k16Var.f402810n = aVar3.g(iIntValue);
                return 0;
            case 9:
                k16Var.f402811o = aVar3.g(iIntValue);
                return 0;
            case 10:
                k16Var.f402812p = aVar3.g(iIntValue);
                return 0;
            case 11:
                k16Var.f402813q = aVar3.g(iIntValue);
                return 0;
            case 12:
                k16Var.f402814r = aVar3.g(iIntValue);
                return 0;
            case 13:
                k16Var.f402815s = aVar3.k(iIntValue);
                return 0;
            case 14:
                k16Var.f402816t = aVar3.g(iIntValue);
                return 0;
            case 15:
                k16Var.f402817u = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
