package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class uj5 extends yf5 {
    public String A;
    public String B;
    public i70 C;
    public int D;
    public String F;
    public String G;
    public nh5 H;
    public String I;

    /* renamed from: J */
    public String f411669J;
    public int K;
    public String L;
    public int M;
    public int P;

    /* renamed from: d */
    public oh5 f411670d;

    /* renamed from: e */
    public oh5 f411671e;

    /* renamed from: f */
    public oh5 f411672f;

    /* renamed from: g */
    public oh5 f411673g;

    /* renamed from: h */
    public int f411674h;

    /* renamed from: i */
    public nh5 f411675i;

    /* renamed from: m */
    public String f411676m;

    /* renamed from: n */
    public String f411677n;

    /* renamed from: o */
    public String f411678o;

    /* renamed from: p */
    public int f411679p;

    /* renamed from: q */
    public int f411680q;

    /* renamed from: r */
    public String f411681r;

    /* renamed from: s */
    public String f411682s;

    /* renamed from: t */
    public String f411683t;

    /* renamed from: u */
    public String f411684u;

    /* renamed from: v */
    public int f411685v;

    /* renamed from: w */
    public int f411686w;

    /* renamed from: x */
    public int f411687x;

    /* renamed from: y */
    public String f411688y;

    /* renamed from: z */
    public fy5 f411689z;
    public final LinkedList E = new LinkedList();
    public final LinkedList N = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof uj5)) {
            return false;
        }
        uj5 uj5Var = (uj5) fVar;
        return oy0.f.a(this.BaseResponse, uj5Var.BaseResponse) && oy0.f.a(this.f411670d, uj5Var.f411670d) && oy0.f.a(this.f411671e, uj5Var.f411671e) && oy0.f.a(this.f411672f, uj5Var.f411672f) && oy0.f.a(this.f411673g, uj5Var.f411673g) && oy0.f.a(Integer.valueOf(this.f411674h), Integer.valueOf(uj5Var.f411674h)) && oy0.f.a(this.f411675i, uj5Var.f411675i) && oy0.f.a(this.f411676m, uj5Var.f411676m) && oy0.f.a(this.f411677n, uj5Var.f411677n) && oy0.f.a(this.f411678o, uj5Var.f411678o) && oy0.f.a(Integer.valueOf(this.f411679p), Integer.valueOf(uj5Var.f411679p)) && oy0.f.a(Integer.valueOf(this.f411680q), Integer.valueOf(uj5Var.f411680q)) && oy0.f.a(this.f411681r, uj5Var.f411681r) && oy0.f.a(this.f411682s, uj5Var.f411682s) && oy0.f.a(this.f411683t, uj5Var.f411683t) && oy0.f.a(this.f411684u, uj5Var.f411684u) && oy0.f.a(Integer.valueOf(this.f411685v), Integer.valueOf(uj5Var.f411685v)) && oy0.f.a(Integer.valueOf(this.f411686w), Integer.valueOf(uj5Var.f411686w)) && oy0.f.a(Integer.valueOf(this.f411687x), Integer.valueOf(uj5Var.f411687x)) && oy0.f.a(this.f411688y, uj5Var.f411688y) && oy0.f.a(this.f411689z, uj5Var.f411689z) && oy0.f.a(this.A, uj5Var.A) && oy0.f.a(this.B, uj5Var.B) && oy0.f.a(this.C, uj5Var.C) && oy0.f.a(Integer.valueOf(this.D), Integer.valueOf(uj5Var.D)) && oy0.f.a(this.E, uj5Var.E) && oy0.f.a(this.F, uj5Var.F) && oy0.f.a(this.G, uj5Var.G) && oy0.f.a(this.H, uj5Var.H) && oy0.f.a(this.I, uj5Var.I) && oy0.f.a(this.f411669J, uj5Var.f411669J) && oy0.f.a(Integer.valueOf(this.K), Integer.valueOf(uj5Var.K)) && oy0.f.a(this.L, uj5Var.L) && oy0.f.a(Integer.valueOf(this.M), Integer.valueOf(uj5Var.M)) && oy0.f.a(this.N, uj5Var.N) && oy0.f.a(Integer.valueOf(this.P), Integer.valueOf(uj5Var.P));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.N;
        LinkedList linkedList2 = this.E;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            oh5 oh5Var = this.f411670d;
            if (oh5Var != null) {
                aVar.i(2, oh5Var.computeSize());
                this.f411670d.writeFields(aVar);
            }
            oh5 oh5Var2 = this.f411671e;
            if (oh5Var2 != null) {
                aVar.i(3, oh5Var2.computeSize());
                this.f411671e.writeFields(aVar);
            }
            oh5 oh5Var3 = this.f411672f;
            if (oh5Var3 != null) {
                aVar.i(4, oh5Var3.computeSize());
                this.f411672f.writeFields(aVar);
            }
            oh5 oh5Var4 = this.f411673g;
            if (oh5Var4 != null) {
                aVar.i(5, oh5Var4.computeSize());
                this.f411673g.writeFields(aVar);
            }
            aVar.e(6, this.f411674h);
            nh5 nh5Var = this.f411675i;
            if (nh5Var != null) {
                aVar.i(7, nh5Var.computeSize());
                this.f411675i.writeFields(aVar);
            }
            String str = this.f411676m;
            if (str != null) {
                aVar.j(8, str);
            }
            String str2 = this.f411677n;
            if (str2 != null) {
                aVar.j(9, str2);
            }
            String str3 = this.f411678o;
            if (str3 != null) {
                aVar.j(10, str3);
            }
            aVar.e(11, this.f411679p);
            aVar.e(12, this.f411680q);
            String str4 = this.f411681r;
            if (str4 != null) {
                aVar.j(13, str4);
            }
            String str5 = this.f411682s;
            if (str5 != null) {
                aVar.j(14, str5);
            }
            String str6 = this.f411683t;
            if (str6 != null) {
                aVar.j(15, str6);
            }
            String str7 = this.f411684u;
            if (str7 != null) {
                aVar.j(16, str7);
            }
            aVar.e(17, this.f411685v);
            aVar.e(18, this.f411686w);
            aVar.e(19, this.f411687x);
            String str8 = this.f411688y;
            if (str8 != null) {
                aVar.j(20, str8);
            }
            fy5 fy5Var = this.f411689z;
            if (fy5Var != null) {
                aVar.i(21, fy5Var.computeSize());
                this.f411689z.writeFields(aVar);
            }
            String str9 = this.A;
            if (str9 != null) {
                aVar.j(22, str9);
            }
            String str10 = this.B;
            if (str10 != null) {
                aVar.j(23, str10);
            }
            i70 i70Var = this.C;
            if (i70Var != null) {
                aVar.i(24, i70Var.computeSize());
                this.C.writeFields(aVar);
            }
            aVar.e(25, this.D);
            aVar.g(26, 8, linkedList2);
            String str11 = this.F;
            if (str11 != null) {
                aVar.j(27, str11);
            }
            String str12 = this.G;
            if (str12 != null) {
                aVar.j(28, str12);
            }
            nh5 nh5Var2 = this.H;
            if (nh5Var2 != null) {
                aVar.i(29, nh5Var2.computeSize());
                this.H.writeFields(aVar);
            }
            String str13 = this.I;
            if (str13 != null) {
                aVar.j(30, str13);
            }
            String str14 = this.f411669J;
            if (str14 != null) {
                aVar.j(31, str14);
            }
            aVar.e(32, this.K);
            String str15 = this.L;
            if (str15 != null) {
                aVar.j(33, str15);
            }
            aVar.e(34, this.M);
            aVar.g(35, 8, linkedList);
            aVar.e(36, this.P);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0;
            oh5 oh5Var5 = this.f411670d;
            if (oh5Var5 != null) {
                i17 += gl5.a.i(2, oh5Var5.computeSize());
            }
            oh5 oh5Var6 = this.f411671e;
            if (oh5Var6 != null) {
                i17 += gl5.a.i(3, oh5Var6.computeSize());
            }
            oh5 oh5Var7 = this.f411672f;
            if (oh5Var7 != null) {
                i17 += gl5.a.i(4, oh5Var7.computeSize());
            }
            oh5 oh5Var8 = this.f411673g;
            if (oh5Var8 != null) {
                i17 += gl5.a.i(5, oh5Var8.computeSize());
            }
            int iE = i17 + gl5.a.e(6, this.f411674h);
            nh5 nh5Var3 = this.f411675i;
            if (nh5Var3 != null) {
                iE += gl5.a.i(7, nh5Var3.computeSize());
            }
            String str16 = this.f411676m;
            if (str16 != null) {
                iE += gl5.a.j(8, str16);
            }
            String str17 = this.f411677n;
            if (str17 != null) {
                iE += gl5.a.j(9, str17);
            }
            String str18 = this.f411678o;
            if (str18 != null) {
                iE += gl5.a.j(10, str18);
            }
            int iE2 = iE + gl5.a.e(11, this.f411679p) + gl5.a.e(12, this.f411680q);
            String str19 = this.f411681r;
            if (str19 != null) {
                iE2 += gl5.a.j(13, str19);
            }
            String str20 = this.f411682s;
            if (str20 != null) {
                iE2 += gl5.a.j(14, str20);
            }
            String str21 = this.f411683t;
            if (str21 != null) {
                iE2 += gl5.a.j(15, str21);
            }
            String str22 = this.f411684u;
            if (str22 != null) {
                iE2 += gl5.a.j(16, str22);
            }
            int iE3 = iE2 + gl5.a.e(17, this.f411685v) + gl5.a.e(18, this.f411686w) + gl5.a.e(19, this.f411687x);
            String str23 = this.f411688y;
            if (str23 != null) {
                iE3 += gl5.a.j(20, str23);
            }
            fy5 fy5Var2 = this.f411689z;
            if (fy5Var2 != null) {
                iE3 += gl5.a.i(21, fy5Var2.computeSize());
            }
            String str24 = this.A;
            if (str24 != null) {
                iE3 += gl5.a.j(22, str24);
            }
            String str25 = this.B;
            if (str25 != null) {
                iE3 += gl5.a.j(23, str25);
            }
            i70 i70Var2 = this.C;
            if (i70Var2 != null) {
                iE3 += gl5.a.i(24, i70Var2.computeSize());
            }
            int iE4 = iE3 + gl5.a.e(25, this.D) + gl5.a.g(26, 8, linkedList2);
            String str26 = this.F;
            if (str26 != null) {
                iE4 += gl5.a.j(27, str26);
            }
            String str27 = this.G;
            if (str27 != null) {
                iE4 += gl5.a.j(28, str27);
            }
            nh5 nh5Var4 = this.H;
            if (nh5Var4 != null) {
                iE4 += gl5.a.i(29, nh5Var4.computeSize());
            }
            String str28 = this.I;
            if (str28 != null) {
                iE4 += gl5.a.j(30, str28);
            }
            String str29 = this.f411669J;
            if (str29 != null) {
                iE4 += gl5.a.j(31, str29);
            }
            int iE5 = iE4 + gl5.a.e(32, this.K);
            String str30 = this.L;
            if (str30 != null) {
                iE5 += gl5.a.j(33, str30);
            }
            return iE5 + gl5.a.e(34, this.M) + gl5.a.g(35, 8, linkedList) + gl5.a.e(36, this.P);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList2.clear();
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
        uj5 uj5Var = (uj5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr2 != null && bArr2.length > 0) {
                        kdVar3.parseFrom(bArr2);
                    }
                    uj5Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    oh5 oh5Var9 = new oh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        oh5Var9.b(bArr3);
                    }
                    uj5Var.f411670d = oh5Var9;
                }
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    oh5 oh5Var10 = new oh5();
                    if (bArr4 != null && bArr4.length > 0) {
                        oh5Var10.b(bArr4);
                    }
                    uj5Var.f411671e = oh5Var10;
                }
                return 0;
            case 4:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    oh5 oh5Var11 = new oh5();
                    if (bArr5 != null && bArr5.length > 0) {
                        oh5Var11.b(bArr5);
                    }
                    uj5Var.f411672f = oh5Var11;
                }
                return 0;
            case 5:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    oh5 oh5Var12 = new oh5();
                    if (bArr6 != null && bArr6.length > 0) {
                        oh5Var12.b(bArr6);
                    }
                    uj5Var.f411673g = oh5Var12;
                }
                return 0;
            case 6:
                uj5Var.f411674h = aVar3.g(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i29);
                    nh5 nh5Var5 = new nh5();
                    if (bArr7 != null && bArr7.length > 0) {
                        nh5Var5.b(bArr7);
                    }
                    uj5Var.f411675i = nh5Var5;
                }
                return 0;
            case 8:
                uj5Var.f411676m = aVar3.k(iIntValue);
                return 0;
            case 9:
                uj5Var.f411677n = aVar3.k(iIntValue);
                return 0;
            case 10:
                uj5Var.f411678o = aVar3.k(iIntValue);
                return 0;
            case 11:
                uj5Var.f411679p = aVar3.g(iIntValue);
                return 0;
            case 12:
                uj5Var.f411680q = aVar3.g(iIntValue);
                return 0;
            case 13:
                uj5Var.f411681r = aVar3.k(iIntValue);
                return 0;
            case 14:
                uj5Var.f411682s = aVar3.k(iIntValue);
                return 0;
            case 15:
                uj5Var.f411683t = aVar3.k(iIntValue);
                return 0;
            case 16:
                uj5Var.f411684u = aVar3.k(iIntValue);
                return 0;
            case 17:
                uj5Var.f411685v = aVar3.g(iIntValue);
                return 0;
            case 18:
                uj5Var.f411686w = aVar3.g(iIntValue);
                return 0;
            case 19:
                uj5Var.f411687x = aVar3.g(iIntValue);
                return 0;
            case 20:
                uj5Var.f411688y = aVar3.k(iIntValue);
                return 0;
            case 21:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ7.get(i36);
                    fy5 fy5Var3 = new fy5();
                    if (bArr8 != null && bArr8.length > 0) {
                        fy5Var3.parseFrom(bArr8);
                    }
                    uj5Var.f411689z = fy5Var3;
                }
                return 0;
            case 22:
                uj5Var.A = aVar3.k(iIntValue);
                return 0;
            case 23:
                uj5Var.B = aVar3.k(iIntValue);
                return 0;
            case 24:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr9 = (byte[]) linkedListJ8.get(i37);
                    i70 i70Var3 = new i70();
                    if (bArr9 != null && bArr9.length > 0) {
                        i70Var3.parseFrom(bArr9);
                    }
                    uj5Var.C = i70Var3;
                }
                return 0;
            case 25:
                uj5Var.D = aVar3.g(iIntValue);
                return 0;
            case 26:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i38 = 0; i38 < size9; i38++) {
                    byte[] bArr10 = (byte[]) linkedListJ9.get(i38);
                    sj5 sj5Var = new sj5();
                    if (bArr10 != null && bArr10.length > 0) {
                        sj5Var.parseFrom(bArr10);
                    }
                    uj5Var.E.add(sj5Var);
                }
                return 0;
            case 27:
                uj5Var.F = aVar3.k(iIntValue);
                return 0;
            case 28:
                uj5Var.G = aVar3.k(iIntValue);
                return 0;
            case 29:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i39 = 0; i39 < size10; i39++) {
                    byte[] bArr11 = (byte[]) linkedListJ10.get(i39);
                    nh5 nh5Var6 = new nh5();
                    if (bArr11 != null && bArr11.length > 0) {
                        nh5Var6.b(bArr11);
                    }
                    uj5Var.H = nh5Var6;
                }
                return 0;
            case 30:
                uj5Var.I = aVar3.k(iIntValue);
                return 0;
            case 31:
                uj5Var.f411669J = aVar3.k(iIntValue);
                return 0;
            case 32:
                uj5Var.K = aVar3.g(iIntValue);
                return 0;
            case 33:
                uj5Var.L = aVar3.k(iIntValue);
                return 0;
            case 34:
                uj5Var.M = aVar3.g(iIntValue);
                return 0;
            case 35:
                LinkedList linkedListJ11 = aVar3.j(iIntValue);
                int size11 = linkedListJ11.size();
                for (int i46 = 0; i46 < size11; i46++) {
                    byte[] bArr12 = (byte[]) linkedListJ11.get(i46);
                    ok5 ok5Var = new ok5();
                    if (bArr12 != null && bArr12.length > 0) {
                        ok5Var.parseFrom(bArr12);
                    }
                    uj5Var.N.add(ok5Var);
                }
                return 0;
            case 36:
                uj5Var.P = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
