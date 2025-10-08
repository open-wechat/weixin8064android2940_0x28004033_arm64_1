package wq4;

/* loaded from: classes4.dex */
public class l16 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public long f403650d;

    /* renamed from: e */
    public int f403651e;

    /* renamed from: f */
    public String f403652f;

    /* renamed from: g */
    public String f403653g;

    /* renamed from: h */
    public String f403654h;

    /* renamed from: i */
    public int f403655i;

    /* renamed from: m */
    public String f403656m;

    /* renamed from: n */
    public int f403657n;

    /* renamed from: o */
    public int f403658o;

    /* renamed from: p */
    public int f403659p;

    /* renamed from: q */
    public int f403660q;

    /* renamed from: r */
    public String f403661r;

    /* renamed from: s */
    public String f403662s;

    /* renamed from: t */
    public int f403663t;

    /* renamed from: u */
    public int f403664u;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l16)) {
            return false;
        }
        l16 l16Var = (l16) fVar;
        return oy0.f.a(Long.valueOf(this.f403650d), Long.valueOf(l16Var.f403650d)) && oy0.f.a(Integer.valueOf(this.f403651e), Integer.valueOf(l16Var.f403651e)) && oy0.f.a(this.f403652f, l16Var.f403652f) && oy0.f.a(this.f403653g, l16Var.f403653g) && oy0.f.a(this.f403654h, l16Var.f403654h) && oy0.f.a(Integer.valueOf(this.f403655i), Integer.valueOf(l16Var.f403655i)) && oy0.f.a(this.f403656m, l16Var.f403656m) && oy0.f.a(Integer.valueOf(this.f403657n), Integer.valueOf(l16Var.f403657n)) && oy0.f.a(Integer.valueOf(this.f403658o), Integer.valueOf(l16Var.f403658o)) && oy0.f.a(Integer.valueOf(this.f403659p), Integer.valueOf(l16Var.f403659p)) && oy0.f.a(Integer.valueOf(this.f403660q), Integer.valueOf(l16Var.f403660q)) && oy0.f.a(this.f403661r, l16Var.f403661r) && oy0.f.a(this.f403662s, l16Var.f403662s) && oy0.f.a(Integer.valueOf(this.f403663t), Integer.valueOf(l16Var.f403663t)) && oy0.f.a(Integer.valueOf(this.f403664u), Integer.valueOf(l16Var.f403664u));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f403650d);
            aVar.e(2, this.f403651e);
            String str = this.f403652f;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f403653g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f403654h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.e(6, this.f403655i);
            String str4 = this.f403656m;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            aVar.e(8, this.f403657n);
            aVar.e(9, this.f403658o);
            aVar.e(10, this.f403659p);
            aVar.e(11, this.f403660q);
            String str5 = this.f403661r;
            if (str5 != null) {
                aVar.j(12, str5);
            }
            String str6 = this.f403662s;
            if (str6 != null) {
                aVar.j(13, str6);
            }
            aVar.e(14, this.f403663t);
            aVar.e(15, this.f403664u);
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f403650d) + 0 + gl5.a.e(2, this.f403651e);
            String str7 = this.f403652f;
            if (str7 != null) {
                iH += gl5.a.j(3, str7);
            }
            String str8 = this.f403653g;
            if (str8 != null) {
                iH += gl5.a.j(4, str8);
            }
            String str9 = this.f403654h;
            if (str9 != null) {
                iH += gl5.a.j(5, str9);
            }
            int iE = iH + gl5.a.e(6, this.f403655i);
            String str10 = this.f403656m;
            if (str10 != null) {
                iE += gl5.a.j(7, str10);
            }
            int iE2 = iE + gl5.a.e(8, this.f403657n) + gl5.a.e(9, this.f403658o) + gl5.a.e(10, this.f403659p) + gl5.a.e(11, this.f403660q);
            String str11 = this.f403661r;
            if (str11 != null) {
                iE2 += gl5.a.j(12, str11);
            }
            String str12 = this.f403662s;
            if (str12 != null) {
                iE2 += gl5.a.j(13, str12);
            }
            return iE2 + gl5.a.e(14, this.f403663t) + gl5.a.e(15, this.f403664u);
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
        l16 l16Var = (l16) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                l16Var.f403650d = aVar3.i(iIntValue);
                return 0;
            case 2:
                l16Var.f403651e = aVar3.g(iIntValue);
                return 0;
            case 3:
                l16Var.f403652f = aVar3.k(iIntValue);
                return 0;
            case 4:
                l16Var.f403653g = aVar3.k(iIntValue);
                return 0;
            case 5:
                l16Var.f403654h = aVar3.k(iIntValue);
                return 0;
            case 6:
                l16Var.f403655i = aVar3.g(iIntValue);
                return 0;
            case 7:
                l16Var.f403656m = aVar3.k(iIntValue);
                return 0;
            case 8:
                l16Var.f403657n = aVar3.g(iIntValue);
                return 0;
            case 9:
                l16Var.f403658o = aVar3.g(iIntValue);
                return 0;
            case 10:
                l16Var.f403659p = aVar3.g(iIntValue);
                return 0;
            case 11:
                l16Var.f403660q = aVar3.g(iIntValue);
                return 0;
            case 12:
                l16Var.f403661r = aVar3.k(iIntValue);
                return 0;
            case 13:
                l16Var.f403662s = aVar3.k(iIntValue);
                return 0;
            case 14:
                l16Var.f403663t = aVar3.g(iIntValue);
                return 0;
            case 15:
                l16Var.f403664u = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
