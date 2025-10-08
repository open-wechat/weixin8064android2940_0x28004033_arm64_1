package wq4;

/* loaded from: classes7.dex */
public class mp4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public boolean f405075d;

    /* renamed from: e */
    public String f405076e;

    /* renamed from: f */
    public String f405077f;

    /* renamed from: g */
    public String f405078g;

    /* renamed from: h */
    public boolean f405079h;

    /* renamed from: i */
    public String f405080i;

    /* renamed from: m */
    public String f405081m;

    /* renamed from: n */
    public String f405082n;

    /* renamed from: o */
    public String f405083o;

    /* renamed from: p */
    public String f405084p;

    /* renamed from: q */
    public int f405085q;

    /* renamed from: r */
    public int f405086r;

    /* renamed from: s */
    public String f405087s;

    /* renamed from: t */
    public int f405088t;

    /* renamed from: u */
    public String f405089u;

    /* renamed from: v */
    public String f405090v;

    /* renamed from: w */
    public String f405091w;

    /* renamed from: x */
    public String f405092x;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof mp4)) {
            return false;
        }
        mp4 mp4Var = (mp4) fVar;
        return oy0.f.a(Boolean.valueOf(this.f405075d), Boolean.valueOf(mp4Var.f405075d)) && oy0.f.a(this.f405076e, mp4Var.f405076e) && oy0.f.a(this.f405077f, mp4Var.f405077f) && oy0.f.a(this.f405078g, mp4Var.f405078g) && oy0.f.a(Boolean.valueOf(this.f405079h), Boolean.valueOf(mp4Var.f405079h)) && oy0.f.a(this.f405080i, mp4Var.f405080i) && oy0.f.a(this.f405081m, mp4Var.f405081m) && oy0.f.a(this.f405082n, mp4Var.f405082n) && oy0.f.a(this.f405083o, mp4Var.f405083o) && oy0.f.a(this.f405084p, mp4Var.f405084p) && oy0.f.a(Integer.valueOf(this.f405085q), Integer.valueOf(mp4Var.f405085q)) && oy0.f.a(Integer.valueOf(this.f405086r), Integer.valueOf(mp4Var.f405086r)) && oy0.f.a(this.f405087s, mp4Var.f405087s) && oy0.f.a(Integer.valueOf(this.f405088t), Integer.valueOf(mp4Var.f405088t)) && oy0.f.a(this.f405089u, mp4Var.f405089u) && oy0.f.a(this.f405090v, mp4Var.f405090v) && oy0.f.a(this.f405091w, mp4Var.f405091w) && oy0.f.a(this.f405092x, mp4Var.f405092x);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f405075d);
            String str = this.f405076e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f405077f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f405078g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.a(5, this.f405079h);
            String str4 = this.f405080i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f405081m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            String str6 = this.f405082n;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            String str7 = this.f405083o;
            if (str7 != null) {
                aVar.j(9, str7);
            }
            String str8 = this.f405084p;
            if (str8 != null) {
                aVar.j(10, str8);
            }
            aVar.e(11, this.f405085q);
            aVar.e(12, this.f405086r);
            String str9 = this.f405087s;
            if (str9 != null) {
                aVar.j(13, str9);
            }
            aVar.e(14, this.f405088t);
            String str10 = this.f405089u;
            if (str10 != null) {
                aVar.j(15, str10);
            }
            String str11 = this.f405090v;
            if (str11 != null) {
                aVar.j(16, str11);
            }
            String str12 = this.f405091w;
            if (str12 != null) {
                aVar.j(17, str12);
            }
            String str13 = this.f405092x;
            if (str13 != null) {
                aVar.j(18, str13);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = gl5.a.a(1, this.f405075d) + 0;
            String str14 = this.f405076e;
            if (str14 != null) {
                iA += gl5.a.j(2, str14);
            }
            String str15 = this.f405077f;
            if (str15 != null) {
                iA += gl5.a.j(3, str15);
            }
            String str16 = this.f405078g;
            if (str16 != null) {
                iA += gl5.a.j(4, str16);
            }
            int iA2 = iA + gl5.a.a(5, this.f405079h);
            String str17 = this.f405080i;
            if (str17 != null) {
                iA2 += gl5.a.j(6, str17);
            }
            String str18 = this.f405081m;
            if (str18 != null) {
                iA2 += gl5.a.j(7, str18);
            }
            String str19 = this.f405082n;
            if (str19 != null) {
                iA2 += gl5.a.j(8, str19);
            }
            String str20 = this.f405083o;
            if (str20 != null) {
                iA2 += gl5.a.j(9, str20);
            }
            String str21 = this.f405084p;
            if (str21 != null) {
                iA2 += gl5.a.j(10, str21);
            }
            int iE = iA2 + gl5.a.e(11, this.f405085q) + gl5.a.e(12, this.f405086r);
            String str22 = this.f405087s;
            if (str22 != null) {
                iE += gl5.a.j(13, str22);
            }
            int iE2 = iE + gl5.a.e(14, this.f405088t);
            String str23 = this.f405089u;
            if (str23 != null) {
                iE2 += gl5.a.j(15, str23);
            }
            String str24 = this.f405090v;
            if (str24 != null) {
                iE2 += gl5.a.j(16, str24);
            }
            String str25 = this.f405091w;
            if (str25 != null) {
                iE2 += gl5.a.j(17, str25);
            }
            String str26 = this.f405092x;
            return str26 != null ? iE2 + gl5.a.j(18, str26) : iE2;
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
        mp4 mp4Var = (mp4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                mp4Var.f405075d = aVar3.c(iIntValue);
                return 0;
            case 2:
                mp4Var.f405076e = aVar3.k(iIntValue);
                return 0;
            case 3:
                mp4Var.f405077f = aVar3.k(iIntValue);
                return 0;
            case 4:
                mp4Var.f405078g = aVar3.k(iIntValue);
                return 0;
            case 5:
                mp4Var.f405079h = aVar3.c(iIntValue);
                return 0;
            case 6:
                mp4Var.f405080i = aVar3.k(iIntValue);
                return 0;
            case 7:
                mp4Var.f405081m = aVar3.k(iIntValue);
                return 0;
            case 8:
                mp4Var.f405082n = aVar3.k(iIntValue);
                return 0;
            case 9:
                mp4Var.f405083o = aVar3.k(iIntValue);
                return 0;
            case 10:
                mp4Var.f405084p = aVar3.k(iIntValue);
                return 0;
            case 11:
                mp4Var.f405085q = aVar3.g(iIntValue);
                return 0;
            case 12:
                mp4Var.f405086r = aVar3.g(iIntValue);
                return 0;
            case 13:
                mp4Var.f405087s = aVar3.k(iIntValue);
                return 0;
            case 14:
                mp4Var.f405088t = aVar3.g(iIntValue);
                return 0;
            case 15:
                mp4Var.f405089u = aVar3.k(iIntValue);
                return 0;
            case 16:
                mp4Var.f405090v = aVar3.k(iIntValue);
                return 0;
            case 17:
                mp4Var.f405091w = aVar3.k(iIntValue);
                return 0;
            case 18:
                mp4Var.f405092x = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
