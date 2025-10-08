package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class la5 extends com.tencent.mm.protobuf.f {
    public String A;
    public String B;
    public int C;
    public u37 D;
    public ct3 E;
    public gf5.x5 F;
    public int G;

    /* renamed from: d */
    public String f403890d;

    /* renamed from: e */
    public String f403891e;

    /* renamed from: f */
    public String f403892f;

    /* renamed from: g */
    public String f403893g;

    /* renamed from: h */
    public String f403894h;

    /* renamed from: i */
    public final LinkedList f403895i = new LinkedList();

    /* renamed from: m */
    public int f403896m;

    /* renamed from: n */
    public String f403897n;

    /* renamed from: o */
    public String f403898o;

    /* renamed from: p */
    public String f403899p;

    /* renamed from: q */
    public String f403900q;

    /* renamed from: r */
    public ha5 f403901r;

    /* renamed from: s */
    public String f403902s;

    /* renamed from: t */
    public int f403903t;

    /* renamed from: u */
    public int f403904u;

    /* renamed from: v */
    public int f403905v;

    /* renamed from: w */
    public String f403906w;

    /* renamed from: x */
    public String f403907x;

    /* renamed from: y */
    public String f403908y;

    /* renamed from: z */
    public String f403909z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof la5)) {
            return false;
        }
        la5 la5Var = (la5) fVar;
        return oy0.f.a(this.f403890d, la5Var.f403890d) && oy0.f.a(this.f403891e, la5Var.f403891e) && oy0.f.a(this.f403892f, la5Var.f403892f) && oy0.f.a(this.f403893g, la5Var.f403893g) && oy0.f.a(this.f403894h, la5Var.f403894h) && oy0.f.a(this.f403895i, la5Var.f403895i) && oy0.f.a(Integer.valueOf(this.f403896m), Integer.valueOf(la5Var.f403896m)) && oy0.f.a(this.f403897n, la5Var.f403897n) && oy0.f.a(this.f403898o, la5Var.f403898o) && oy0.f.a(this.f403899p, la5Var.f403899p) && oy0.f.a(this.f403900q, la5Var.f403900q) && oy0.f.a(this.f403901r, la5Var.f403901r) && oy0.f.a(this.f403902s, la5Var.f403902s) && oy0.f.a(Integer.valueOf(this.f403903t), Integer.valueOf(la5Var.f403903t)) && oy0.f.a(Integer.valueOf(this.f403904u), Integer.valueOf(la5Var.f403904u)) && oy0.f.a(Integer.valueOf(this.f403905v), Integer.valueOf(la5Var.f403905v)) && oy0.f.a(this.f403906w, la5Var.f403906w) && oy0.f.a(this.f403907x, la5Var.f403907x) && oy0.f.a(this.f403908y, la5Var.f403908y) && oy0.f.a(this.f403909z, la5Var.f403909z) && oy0.f.a(this.A, la5Var.A) && oy0.f.a(this.B, la5Var.B) && oy0.f.a(Integer.valueOf(this.C), Integer.valueOf(la5Var.C)) && oy0.f.a(this.D, la5Var.D) && oy0.f.a(this.E, la5Var.E) && oy0.f.a(this.F, la5Var.F) && oy0.f.a(Integer.valueOf(this.G), Integer.valueOf(la5Var.G));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f403895i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f403890d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f403891e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f403892f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f403893g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f403894h;
            if (str5 != null) {
                aVar.j(9, str5);
            }
            aVar.g(10, 8, linkedList);
            aVar.e(11, this.f403896m);
            String str6 = this.f403897n;
            if (str6 != null) {
                aVar.j(12, str6);
            }
            String str7 = this.f403898o;
            if (str7 != null) {
                aVar.j(13, str7);
            }
            String str8 = this.f403899p;
            if (str8 != null) {
                aVar.j(14, str8);
            }
            String str9 = this.f403900q;
            if (str9 != null) {
                aVar.j(15, str9);
            }
            ha5 ha5Var = this.f403901r;
            if (ha5Var != null) {
                aVar.i(16, ha5Var.computeSize());
                this.f403901r.writeFields(aVar);
            }
            String str10 = this.f403902s;
            if (str10 != null) {
                aVar.j(17, str10);
            }
            aVar.e(18, this.f403903t);
            aVar.e(19, this.f403904u);
            aVar.e(20, this.f403905v);
            String str11 = this.f403906w;
            if (str11 != null) {
                aVar.j(21, str11);
            }
            String str12 = this.f403907x;
            if (str12 != null) {
                aVar.j(22, str12);
            }
            String str13 = this.f403908y;
            if (str13 != null) {
                aVar.j(23, str13);
            }
            String str14 = this.f403909z;
            if (str14 != null) {
                aVar.j(25, str14);
            }
            String str15 = this.A;
            if (str15 != null) {
                aVar.j(26, str15);
            }
            String str16 = this.B;
            if (str16 != null) {
                aVar.j(27, str16);
            }
            aVar.e(28, this.C);
            u37 u37Var = this.D;
            if (u37Var != null) {
                aVar.i(29, u37Var.computeSize());
                this.D.writeFields(aVar);
            }
            ct3 ct3Var = this.E;
            if (ct3Var != null) {
                aVar.i(30, ct3Var.computeSize());
                this.E.writeFields(aVar);
            }
            gf5.x5 x5Var = this.F;
            if (x5Var != null) {
                aVar.i(31, x5Var.computeSize());
                this.F.writeFields(aVar);
            }
            aVar.e(100, this.G);
            return 0;
        }
        if (i16 == 1) {
            String str17 = this.f403890d;
            int iJ = str17 != null ? gl5.a.j(1, str17) + 0 : 0;
            String str18 = this.f403891e;
            if (str18 != null) {
                iJ += gl5.a.j(2, str18);
            }
            String str19 = this.f403892f;
            if (str19 != null) {
                iJ += gl5.a.j(3, str19);
            }
            String str20 = this.f403893g;
            if (str20 != null) {
                iJ += gl5.a.j(4, str20);
            }
            String str21 = this.f403894h;
            if (str21 != null) {
                iJ += gl5.a.j(9, str21);
            }
            int iG = iJ + gl5.a.g(10, 8, linkedList) + gl5.a.e(11, this.f403896m);
            String str22 = this.f403897n;
            if (str22 != null) {
                iG += gl5.a.j(12, str22);
            }
            String str23 = this.f403898o;
            if (str23 != null) {
                iG += gl5.a.j(13, str23);
            }
            String str24 = this.f403899p;
            if (str24 != null) {
                iG += gl5.a.j(14, str24);
            }
            String str25 = this.f403900q;
            if (str25 != null) {
                iG += gl5.a.j(15, str25);
            }
            ha5 ha5Var2 = this.f403901r;
            if (ha5Var2 != null) {
                iG += gl5.a.i(16, ha5Var2.computeSize());
            }
            String str26 = this.f403902s;
            if (str26 != null) {
                iG += gl5.a.j(17, str26);
            }
            int iE = iG + gl5.a.e(18, this.f403903t) + gl5.a.e(19, this.f403904u) + gl5.a.e(20, this.f403905v);
            String str27 = this.f403906w;
            if (str27 != null) {
                iE += gl5.a.j(21, str27);
            }
            String str28 = this.f403907x;
            if (str28 != null) {
                iE += gl5.a.j(22, str28);
            }
            String str29 = this.f403908y;
            if (str29 != null) {
                iE += gl5.a.j(23, str29);
            }
            String str30 = this.f403909z;
            if (str30 != null) {
                iE += gl5.a.j(25, str30);
            }
            String str31 = this.A;
            if (str31 != null) {
                iE += gl5.a.j(26, str31);
            }
            String str32 = this.B;
            if (str32 != null) {
                iE += gl5.a.j(27, str32);
            }
            int iE2 = iE + gl5.a.e(28, this.C);
            u37 u37Var2 = this.D;
            if (u37Var2 != null) {
                iE2 += gl5.a.i(29, u37Var2.computeSize());
            }
            ct3 ct3Var2 = this.E;
            if (ct3Var2 != null) {
                iE2 += gl5.a.i(30, ct3Var2.computeSize());
            }
            gf5.x5 x5Var2 = this.F;
            if (x5Var2 != null) {
                iE2 += gl5.a.i(31, x5Var2.computeSize());
            }
            return iE2 + gl5.a.e(100, this.G);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        la5 la5Var = (la5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            la5Var.f403890d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            la5Var.f403891e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            la5Var.f403892f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            la5Var.f403893g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 100) {
            la5Var.G = aVar3.g(iIntValue);
            return 0;
        }
        switch (iIntValue) {
            case 9:
                la5Var.f403894h = aVar3.k(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    r16 r16Var = new r16();
                    if (bArr2 != null && bArr2.length > 0) {
                        r16Var.parseFrom(bArr2);
                    }
                    la5Var.f403895i.add(r16Var);
                }
                return 0;
            case 11:
                la5Var.f403896m = aVar3.g(iIntValue);
                return 0;
            case 12:
                la5Var.f403897n = aVar3.k(iIntValue);
                return 0;
            case 13:
                la5Var.f403898o = aVar3.k(iIntValue);
                return 0;
            case 14:
                la5Var.f403899p = aVar3.k(iIntValue);
                return 0;
            case 15:
                la5Var.f403900q = aVar3.k(iIntValue);
                return 0;
            case 16:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    ha5 ha5Var3 = new ha5();
                    if (bArr3 != null && bArr3.length > 0) {
                        ha5Var3.parseFrom(bArr3);
                    }
                    la5Var.f403901r = ha5Var3;
                }
                return 0;
            case 17:
                la5Var.f403902s = aVar3.k(iIntValue);
                return 0;
            case 18:
                la5Var.f403903t = aVar3.g(iIntValue);
                return 0;
            case 19:
                la5Var.f403904u = aVar3.g(iIntValue);
                return 0;
            case 20:
                la5Var.f403905v = aVar3.g(iIntValue);
                return 0;
            case 21:
                la5Var.f403906w = aVar3.k(iIntValue);
                return 0;
            case 22:
                la5Var.f403907x = aVar3.k(iIntValue);
                return 0;
            case 23:
                la5Var.f403908y = aVar3.k(iIntValue);
                return 0;
            default:
                switch (iIntValue) {
                    case 25:
                        la5Var.f403909z = aVar3.k(iIntValue);
                        return 0;
                    case 26:
                        la5Var.A = aVar3.k(iIntValue);
                        return 0;
                    case 27:
                        la5Var.B = aVar3.k(iIntValue);
                        return 0;
                    case 28:
                        la5Var.C = aVar3.g(iIntValue);
                        return 0;
                    case 29:
                        LinkedList linkedListJ3 = aVar3.j(iIntValue);
                        int size3 = linkedListJ3.size();
                        for (int i19 = 0; i19 < size3; i19++) {
                            byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                            u37 u37Var3 = new u37();
                            if (bArr4 != null && bArr4.length > 0) {
                                u37Var3.parseFrom(bArr4);
                            }
                            la5Var.D = u37Var3;
                        }
                        return 0;
                    case 30:
                        LinkedList linkedListJ4 = aVar3.j(iIntValue);
                        int size4 = linkedListJ4.size();
                        for (int i26 = 0; i26 < size4; i26++) {
                            byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
                            ct3 ct3Var3 = new ct3();
                            if (bArr5 != null && bArr5.length > 0) {
                                ct3Var3.parseFrom(bArr5);
                            }
                            la5Var.E = ct3Var3;
                        }
                        return 0;
                    case 31:
                        LinkedList linkedListJ5 = aVar3.j(iIntValue);
                        int size5 = linkedListJ5.size();
                        for (int i27 = 0; i27 < size5; i27++) {
                            byte[] bArr6 = (byte[]) linkedListJ5.get(i27);
                            gf5.x5 x5Var3 = new gf5.x5();
                            if (bArr6 != null && bArr6.length > 0) {
                                x5Var3.parseFrom(bArr6);
                            }
                            la5Var.F = x5Var3;
                        }
                        return 0;
                    default:
                        return -1;
                }
        }
    }
}
