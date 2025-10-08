package wq4;

/* loaded from: classes4.dex */
public class lv5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f404452d;

    /* renamed from: e */
    public String f404453e;

    /* renamed from: f */
    public int f404454f;

    /* renamed from: g */
    public int f404455g;

    /* renamed from: h */
    public int f404456h;

    /* renamed from: i */
    public int f404457i;

    /* renamed from: m */
    public int f404458m;

    /* renamed from: n */
    public String f404459n;

    /* renamed from: o */
    public String f404460o;

    /* renamed from: p */
    public String f404461p;

    /* renamed from: q */
    public String f404462q;

    /* renamed from: r */
    public String f404463r;

    /* renamed from: s */
    public String f404464s;

    /* renamed from: t */
    public String f404465t;

    /* renamed from: u */
    public String f404466u;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof lv5)) {
            return false;
        }
        lv5 lv5Var = (lv5) fVar;
        return oy0.f.a(this.f404452d, lv5Var.f404452d) && oy0.f.a(this.f404453e, lv5Var.f404453e) && oy0.f.a(Integer.valueOf(this.f404454f), Integer.valueOf(lv5Var.f404454f)) && oy0.f.a(Integer.valueOf(this.f404455g), Integer.valueOf(lv5Var.f404455g)) && oy0.f.a(Integer.valueOf(this.f404456h), Integer.valueOf(lv5Var.f404456h)) && oy0.f.a(Integer.valueOf(this.f404457i), Integer.valueOf(lv5Var.f404457i)) && oy0.f.a(Integer.valueOf(this.f404458m), Integer.valueOf(lv5Var.f404458m)) && oy0.f.a(this.f404459n, lv5Var.f404459n) && oy0.f.a(this.f404460o, lv5Var.f404460o) && oy0.f.a(this.f404461p, lv5Var.f404461p) && oy0.f.a(this.f404462q, lv5Var.f404462q) && oy0.f.a(this.f404463r, lv5Var.f404463r) && oy0.f.a(this.f404464s, lv5Var.f404464s) && oy0.f.a(this.f404465t, lv5Var.f404465t) && oy0.f.a(this.f404466u, lv5Var.f404466u);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f404452d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f404453e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f404454f);
            aVar.e(4, this.f404455g);
            aVar.e(5, this.f404456h);
            aVar.e(6, this.f404457i);
            aVar.e(7, this.f404458m);
            String str3 = this.f404459n;
            if (str3 != null) {
                aVar.j(8, str3);
            }
            String str4 = this.f404460o;
            if (str4 != null) {
                aVar.j(9, str4);
            }
            String str5 = this.f404461p;
            if (str5 != null) {
                aVar.j(10, str5);
            }
            String str6 = this.f404462q;
            if (str6 != null) {
                aVar.j(11, str6);
            }
            String str7 = this.f404463r;
            if (str7 != null) {
                aVar.j(12, str7);
            }
            String str8 = this.f404464s;
            if (str8 != null) {
                aVar.j(13, str8);
            }
            String str9 = this.f404465t;
            if (str9 != null) {
                aVar.j(14, str9);
            }
            String str10 = this.f404466u;
            if (str10 != null) {
                aVar.j(15, str10);
            }
            return 0;
        }
        if (i16 == 1) {
            String str11 = this.f404452d;
            int iJ = str11 != null ? gl5.a.j(1, str11) + 0 : 0;
            String str12 = this.f404453e;
            if (str12 != null) {
                iJ += gl5.a.j(2, str12);
            }
            int iE = iJ + gl5.a.e(3, this.f404454f) + gl5.a.e(4, this.f404455g) + gl5.a.e(5, this.f404456h) + gl5.a.e(6, this.f404457i) + gl5.a.e(7, this.f404458m);
            String str13 = this.f404459n;
            if (str13 != null) {
                iE += gl5.a.j(8, str13);
            }
            String str14 = this.f404460o;
            if (str14 != null) {
                iE += gl5.a.j(9, str14);
            }
            String str15 = this.f404461p;
            if (str15 != null) {
                iE += gl5.a.j(10, str15);
            }
            String str16 = this.f404462q;
            if (str16 != null) {
                iE += gl5.a.j(11, str16);
            }
            String str17 = this.f404463r;
            if (str17 != null) {
                iE += gl5.a.j(12, str17);
            }
            String str18 = this.f404464s;
            if (str18 != null) {
                iE += gl5.a.j(13, str18);
            }
            String str19 = this.f404465t;
            if (str19 != null) {
                iE += gl5.a.j(14, str19);
            }
            String str20 = this.f404466u;
            return str20 != null ? iE + gl5.a.j(15, str20) : iE;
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
        lv5 lv5Var = (lv5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                lv5Var.f404452d = aVar3.k(iIntValue);
                return 0;
            case 2:
                lv5Var.f404453e = aVar3.k(iIntValue);
                return 0;
            case 3:
                lv5Var.f404454f = aVar3.g(iIntValue);
                return 0;
            case 4:
                lv5Var.f404455g = aVar3.g(iIntValue);
                return 0;
            case 5:
                lv5Var.f404456h = aVar3.g(iIntValue);
                return 0;
            case 6:
                lv5Var.f404457i = aVar3.g(iIntValue);
                return 0;
            case 7:
                lv5Var.f404458m = aVar3.g(iIntValue);
                return 0;
            case 8:
                lv5Var.f404459n = aVar3.k(iIntValue);
                return 0;
            case 9:
                lv5Var.f404460o = aVar3.k(iIntValue);
                return 0;
            case 10:
                lv5Var.f404461p = aVar3.k(iIntValue);
                return 0;
            case 11:
                lv5Var.f404462q = aVar3.k(iIntValue);
                return 0;
            case 12:
                lv5Var.f404463r = aVar3.k(iIntValue);
                return 0;
            case 13:
                lv5Var.f404464s = aVar3.k(iIntValue);
                return 0;
            case 14:
                lv5Var.f404465t = aVar3.k(iIntValue);
                return 0;
            case 15:
                lv5Var.f404466u = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
