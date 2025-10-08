package wq4;

/* loaded from: classes10.dex */
public class nm0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public long f405754d;

    /* renamed from: e */
    public long f405755e;

    /* renamed from: f */
    public long f405756f;

    /* renamed from: g */
    public String f405757g;

    /* renamed from: h */
    public long f405758h;

    /* renamed from: i */
    public String f405759i;

    /* renamed from: m */
    public String f405760m;

    /* renamed from: n */
    public String f405761n;

    /* renamed from: o */
    public String f405762o;

    /* renamed from: p */
    public String f405763p;

    /* renamed from: q */
    public String f405764q;

    /* renamed from: r */
    public int f405765r;

    /* renamed from: s */
    public String f405766s;

    /* renamed from: t */
    public int f405767t;

    /* renamed from: u */
    public String f405768u;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nm0)) {
            return false;
        }
        nm0 nm0Var = (nm0) fVar;
        return oy0.f.a(Long.valueOf(this.f405754d), Long.valueOf(nm0Var.f405754d)) && oy0.f.a(Long.valueOf(this.f405755e), Long.valueOf(nm0Var.f405755e)) && oy0.f.a(Long.valueOf(this.f405756f), Long.valueOf(nm0Var.f405756f)) && oy0.f.a(this.f405757g, nm0Var.f405757g) && oy0.f.a(Long.valueOf(this.f405758h), Long.valueOf(nm0Var.f405758h)) && oy0.f.a(this.f405759i, nm0Var.f405759i) && oy0.f.a(this.f405760m, nm0Var.f405760m) && oy0.f.a(this.f405761n, nm0Var.f405761n) && oy0.f.a(this.f405762o, nm0Var.f405762o) && oy0.f.a(this.f405763p, nm0Var.f405763p) && oy0.f.a(this.f405764q, nm0Var.f405764q) && oy0.f.a(Integer.valueOf(this.f405765r), Integer.valueOf(nm0Var.f405765r)) && oy0.f.a(this.f405766s, nm0Var.f405766s) && oy0.f.a(Integer.valueOf(this.f405767t), Integer.valueOf(nm0Var.f405767t)) && oy0.f.a(this.f405768u, nm0Var.f405768u);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f405754d);
            aVar.h(2, this.f405755e);
            aVar.h(3, this.f405756f);
            String str = this.f405757g;
            if (str != null) {
                aVar.j(4, str);
            }
            aVar.h(5, this.f405758h);
            String str2 = this.f405759i;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            String str3 = this.f405760m;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            String str4 = this.f405761n;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            String str5 = this.f405762o;
            if (str5 != null) {
                aVar.j(9, str5);
            }
            String str6 = this.f405763p;
            if (str6 != null) {
                aVar.j(10, str6);
            }
            String str7 = this.f405764q;
            if (str7 != null) {
                aVar.j(11, str7);
            }
            aVar.e(12, this.f405765r);
            String str8 = this.f405766s;
            if (str8 != null) {
                aVar.j(13, str8);
            }
            aVar.e(14, this.f405767t);
            String str9 = this.f405768u;
            if (str9 != null) {
                aVar.j(15, str9);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f405754d) + 0 + gl5.a.h(2, this.f405755e) + gl5.a.h(3, this.f405756f);
            String str10 = this.f405757g;
            if (str10 != null) {
                iH += gl5.a.j(4, str10);
            }
            int iH2 = iH + gl5.a.h(5, this.f405758h);
            String str11 = this.f405759i;
            if (str11 != null) {
                iH2 += gl5.a.j(6, str11);
            }
            String str12 = this.f405760m;
            if (str12 != null) {
                iH2 += gl5.a.j(7, str12);
            }
            String str13 = this.f405761n;
            if (str13 != null) {
                iH2 += gl5.a.j(8, str13);
            }
            String str14 = this.f405762o;
            if (str14 != null) {
                iH2 += gl5.a.j(9, str14);
            }
            String str15 = this.f405763p;
            if (str15 != null) {
                iH2 += gl5.a.j(10, str15);
            }
            String str16 = this.f405764q;
            if (str16 != null) {
                iH2 += gl5.a.j(11, str16);
            }
            int iE = iH2 + gl5.a.e(12, this.f405765r);
            String str17 = this.f405766s;
            if (str17 != null) {
                iE += gl5.a.j(13, str17);
            }
            int iE2 = iE + gl5.a.e(14, this.f405767t);
            String str18 = this.f405768u;
            return str18 != null ? iE2 + gl5.a.j(15, str18) : iE2;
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
        nm0 nm0Var = (nm0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                nm0Var.f405754d = aVar3.i(iIntValue);
                return 0;
            case 2:
                nm0Var.f405755e = aVar3.i(iIntValue);
                return 0;
            case 3:
                nm0Var.f405756f = aVar3.i(iIntValue);
                return 0;
            case 4:
                nm0Var.f405757g = aVar3.k(iIntValue);
                return 0;
            case 5:
                nm0Var.f405758h = aVar3.i(iIntValue);
                return 0;
            case 6:
                nm0Var.f405759i = aVar3.k(iIntValue);
                return 0;
            case 7:
                nm0Var.f405760m = aVar3.k(iIntValue);
                return 0;
            case 8:
                nm0Var.f405761n = aVar3.k(iIntValue);
                return 0;
            case 9:
                nm0Var.f405762o = aVar3.k(iIntValue);
                return 0;
            case 10:
                nm0Var.f405763p = aVar3.k(iIntValue);
                return 0;
            case 11:
                nm0Var.f405764q = aVar3.k(iIntValue);
                return 0;
            case 12:
                nm0Var.f405765r = aVar3.g(iIntValue);
                return 0;
            case 13:
                nm0Var.f405766s = aVar3.k(iIntValue);
                return 0;
            case 14:
                nm0Var.f405767t = aVar3.g(iIntValue);
                return 0;
            case 15:
                nm0Var.f405768u = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
