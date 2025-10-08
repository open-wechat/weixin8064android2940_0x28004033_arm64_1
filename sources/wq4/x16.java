package wq4;

/* loaded from: classes4.dex */
public class x16 extends com.tencent.mm.protobuf.f {
    public String A;

    /* renamed from: d */
    public String f413917d;

    /* renamed from: e */
    public int f413918e;

    /* renamed from: f */
    public String f413919f;

    /* renamed from: g */
    public int f413920g;

    /* renamed from: h */
    public String f413921h;

    /* renamed from: i */
    public int f413922i;

    /* renamed from: m */
    public int f413923m;

    /* renamed from: n */
    public String f413924n;

    /* renamed from: o */
    public String f413925o;

    /* renamed from: p */
    public int f413926p;

    /* renamed from: q */
    public int f413927q;

    /* renamed from: r */
    public long f413928r;

    /* renamed from: s */
    public String f413929s;

    /* renamed from: t */
    public String f413930t;

    /* renamed from: u */
    public int f413931u;

    /* renamed from: v */
    public String f413932v;

    /* renamed from: w */
    public String f413933w;

    /* renamed from: x */
    public int f413934x;

    /* renamed from: y */
    public String f413935y;

    /* renamed from: z */
    public float f413936z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x16)) {
            return false;
        }
        x16 x16Var = (x16) fVar;
        return oy0.f.a(this.f413917d, x16Var.f413917d) && oy0.f.a(Integer.valueOf(this.f413918e), Integer.valueOf(x16Var.f413918e)) && oy0.f.a(this.f413919f, x16Var.f413919f) && oy0.f.a(Integer.valueOf(this.f413920g), Integer.valueOf(x16Var.f413920g)) && oy0.f.a(this.f413921h, x16Var.f413921h) && oy0.f.a(Integer.valueOf(this.f413922i), Integer.valueOf(x16Var.f413922i)) && oy0.f.a(Integer.valueOf(this.f413923m), Integer.valueOf(x16Var.f413923m)) && oy0.f.a(this.f413924n, x16Var.f413924n) && oy0.f.a(this.f413925o, x16Var.f413925o) && oy0.f.a(Integer.valueOf(this.f413926p), Integer.valueOf(x16Var.f413926p)) && oy0.f.a(Integer.valueOf(this.f413927q), Integer.valueOf(x16Var.f413927q)) && oy0.f.a(Long.valueOf(this.f413928r), Long.valueOf(x16Var.f413928r)) && oy0.f.a(this.f413929s, x16Var.f413929s) && oy0.f.a(this.f413930t, x16Var.f413930t) && oy0.f.a(Integer.valueOf(this.f413931u), Integer.valueOf(x16Var.f413931u)) && oy0.f.a(this.f413932v, x16Var.f413932v) && oy0.f.a(this.f413933w, x16Var.f413933w) && oy0.f.a(Integer.valueOf(this.f413934x), Integer.valueOf(x16Var.f413934x)) && oy0.f.a(this.f413935y, x16Var.f413935y) && oy0.f.a(Float.valueOf(this.f413936z), Float.valueOf(x16Var.f413936z)) && oy0.f.a(this.A, x16Var.A);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f413917d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f413918e);
            String str2 = this.f413919f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f413920g);
            String str3 = this.f413921h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.e(6, this.f413922i);
            aVar.e(7, this.f413923m);
            String str4 = this.f413924n;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            String str5 = this.f413925o;
            if (str5 != null) {
                aVar.j(9, str5);
            }
            aVar.e(10, this.f413926p);
            aVar.e(11, this.f413927q);
            aVar.h(12, this.f413928r);
            String str6 = this.f413929s;
            if (str6 != null) {
                aVar.j(13, str6);
            }
            String str7 = this.f413930t;
            if (str7 != null) {
                aVar.j(14, str7);
            }
            aVar.e(15, this.f413931u);
            String str8 = this.f413932v;
            if (str8 != null) {
                aVar.j(16, str8);
            }
            String str9 = this.f413933w;
            if (str9 != null) {
                aVar.j(17, str9);
            }
            aVar.e(18, this.f413934x);
            String str10 = this.f413935y;
            if (str10 != null) {
                aVar.j(19, str10);
            }
            aVar.d(20, this.f413936z);
            String str11 = this.A;
            if (str11 != null) {
                aVar.j(21, str11);
            }
            return 0;
        }
        if (i16 == 1) {
            String str12 = this.f413917d;
            int iJ = (str12 != null ? gl5.a.j(1, str12) + 0 : 0) + gl5.a.e(2, this.f413918e);
            String str13 = this.f413919f;
            if (str13 != null) {
                iJ += gl5.a.j(3, str13);
            }
            int iE = iJ + gl5.a.e(4, this.f413920g);
            String str14 = this.f413921h;
            if (str14 != null) {
                iE += gl5.a.j(5, str14);
            }
            int iE2 = iE + gl5.a.e(6, this.f413922i) + gl5.a.e(7, this.f413923m);
            String str15 = this.f413924n;
            if (str15 != null) {
                iE2 += gl5.a.j(8, str15);
            }
            String str16 = this.f413925o;
            if (str16 != null) {
                iE2 += gl5.a.j(9, str16);
            }
            int iE3 = iE2 + gl5.a.e(10, this.f413926p) + gl5.a.e(11, this.f413927q) + gl5.a.h(12, this.f413928r);
            String str17 = this.f413929s;
            if (str17 != null) {
                iE3 += gl5.a.j(13, str17);
            }
            String str18 = this.f413930t;
            if (str18 != null) {
                iE3 += gl5.a.j(14, str18);
            }
            int iE4 = iE3 + gl5.a.e(15, this.f413931u);
            String str19 = this.f413932v;
            if (str19 != null) {
                iE4 += gl5.a.j(16, str19);
            }
            String str20 = this.f413933w;
            if (str20 != null) {
                iE4 += gl5.a.j(17, str20);
            }
            int iE5 = iE4 + gl5.a.e(18, this.f413934x);
            String str21 = this.f413935y;
            if (str21 != null) {
                iE5 += gl5.a.j(19, str21);
            }
            int iD = iE5 + gl5.a.d(20, this.f413936z);
            String str22 = this.A;
            return str22 != null ? iD + gl5.a.j(21, str22) : iD;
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
        x16 x16Var = (x16) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                x16Var.f413917d = aVar3.k(iIntValue);
                return 0;
            case 2:
                x16Var.f413918e = aVar3.g(iIntValue);
                return 0;
            case 3:
                x16Var.f413919f = aVar3.k(iIntValue);
                return 0;
            case 4:
                x16Var.f413920g = aVar3.g(iIntValue);
                return 0;
            case 5:
                x16Var.f413921h = aVar3.k(iIntValue);
                return 0;
            case 6:
                x16Var.f413922i = aVar3.g(iIntValue);
                return 0;
            case 7:
                x16Var.f413923m = aVar3.g(iIntValue);
                return 0;
            case 8:
                x16Var.f413924n = aVar3.k(iIntValue);
                return 0;
            case 9:
                x16Var.f413925o = aVar3.k(iIntValue);
                return 0;
            case 10:
                x16Var.f413926p = aVar3.g(iIntValue);
                return 0;
            case 11:
                x16Var.f413927q = aVar3.g(iIntValue);
                return 0;
            case 12:
                x16Var.f413928r = aVar3.i(iIntValue);
                return 0;
            case 13:
                x16Var.f413929s = aVar3.k(iIntValue);
                return 0;
            case 14:
                x16Var.f413930t = aVar3.k(iIntValue);
                return 0;
            case 15:
                x16Var.f413931u = aVar3.g(iIntValue);
                return 0;
            case 16:
                x16Var.f413932v = aVar3.k(iIntValue);
                return 0;
            case 17:
                x16Var.f413933w = aVar3.k(iIntValue);
                return 0;
            case 18:
                x16Var.f413934x = aVar3.g(iIntValue);
                return 0;
            case 19:
                x16Var.f413935y = aVar3.k(iIntValue);
                return 0;
            case 20:
                x16Var.f413936z = aVar3.f(iIntValue);
                return 0;
            case 21:
                x16Var.A = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
