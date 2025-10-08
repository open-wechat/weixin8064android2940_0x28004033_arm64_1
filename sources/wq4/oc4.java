package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class oc4 extends com.tencent.mm.protobuf.f {
    public int A;
    public int B;
    public int C;
    public String D;
    public String E;
    public fy5 F;
    public String G;
    public String H;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public String f406448J;
    public i70 K;

    /* renamed from: d, reason: collision with root package name */
    public oh5 f406449d;

    /* renamed from: e, reason: collision with root package name */
    public oh5 f406450e;

    /* renamed from: f, reason: collision with root package name */
    public oh5 f406451f;

    /* renamed from: g, reason: collision with root package name */
    public oh5 f406452g;

    /* renamed from: h, reason: collision with root package name */
    public int f406453h;

    /* renamed from: i, reason: collision with root package name */
    public nh5 f406454i;

    /* renamed from: m, reason: collision with root package name */
    public int f406455m;

    /* renamed from: n, reason: collision with root package name */
    public oh5 f406456n;

    /* renamed from: o, reason: collision with root package name */
    public oh5 f406457o;

    /* renamed from: p, reason: collision with root package name */
    public oh5 f406458p;

    /* renamed from: q, reason: collision with root package name */
    public int f406459q;

    /* renamed from: r, reason: collision with root package name */
    public String f406460r;

    /* renamed from: s, reason: collision with root package name */
    public String f406461s;

    /* renamed from: t, reason: collision with root package name */
    public String f406462t;

    /* renamed from: u, reason: collision with root package name */
    public int f406463u;

    /* renamed from: v, reason: collision with root package name */
    public int f406464v;

    /* renamed from: w, reason: collision with root package name */
    public String f406465w;

    /* renamed from: x, reason: collision with root package name */
    public String f406466x;

    /* renamed from: y, reason: collision with root package name */
    public String f406467y;

    /* renamed from: z, reason: collision with root package name */
    public String f406468z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof oc4)) {
            return false;
        }
        oc4 oc4Var = (oc4) fVar;
        return oy0.f.a(this.f406449d, oc4Var.f406449d) && oy0.f.a(this.f406450e, oc4Var.f406450e) && oy0.f.a(this.f406451f, oc4Var.f406451f) && oy0.f.a(this.f406452g, oc4Var.f406452g) && oy0.f.a(Integer.valueOf(this.f406453h), Integer.valueOf(oc4Var.f406453h)) && oy0.f.a(this.f406454i, oc4Var.f406454i) && oy0.f.a(Integer.valueOf(this.f406455m), Integer.valueOf(oc4Var.f406455m)) && oy0.f.a(this.f406456n, oc4Var.f406456n) && oy0.f.a(this.f406457o, oc4Var.f406457o) && oy0.f.a(this.f406458p, oc4Var.f406458p) && oy0.f.a(Integer.valueOf(this.f406459q), Integer.valueOf(oc4Var.f406459q)) && oy0.f.a(this.f406460r, oc4Var.f406460r) && oy0.f.a(this.f406461s, oc4Var.f406461s) && oy0.f.a(this.f406462t, oc4Var.f406462t) && oy0.f.a(Integer.valueOf(this.f406463u), Integer.valueOf(oc4Var.f406463u)) && oy0.f.a(Integer.valueOf(this.f406464v), Integer.valueOf(oc4Var.f406464v)) && oy0.f.a(this.f406465w, oc4Var.f406465w) && oy0.f.a(this.f406466x, oc4Var.f406466x) && oy0.f.a(this.f406467y, oc4Var.f406467y) && oy0.f.a(this.f406468z, oc4Var.f406468z) && oy0.f.a(Integer.valueOf(this.A), Integer.valueOf(oc4Var.A)) && oy0.f.a(Integer.valueOf(this.B), Integer.valueOf(oc4Var.B)) && oy0.f.a(Integer.valueOf(this.C), Integer.valueOf(oc4Var.C)) && oy0.f.a(this.D, oc4Var.D) && oy0.f.a(this.E, oc4Var.E) && oy0.f.a(this.F, oc4Var.F) && oy0.f.a(this.G, oc4Var.G) && oy0.f.a(this.H, oc4Var.H) && oy0.f.a(this.I, oc4Var.I) && oy0.f.a(this.f406448J, oc4Var.f406448J) && oy0.f.a(this.K, oc4Var.K);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            oh5 oh5Var = this.f406449d;
            if (oh5Var != null) {
                aVar.i(1, oh5Var.computeSize());
                this.f406449d.writeFields(aVar);
            }
            oh5 oh5Var2 = this.f406450e;
            if (oh5Var2 != null) {
                aVar.i(2, oh5Var2.computeSize());
                this.f406450e.writeFields(aVar);
            }
            oh5 oh5Var3 = this.f406451f;
            if (oh5Var3 != null) {
                aVar.i(3, oh5Var3.computeSize());
                this.f406451f.writeFields(aVar);
            }
            oh5 oh5Var4 = this.f406452g;
            if (oh5Var4 != null) {
                aVar.i(4, oh5Var4.computeSize());
                this.f406452g.writeFields(aVar);
            }
            aVar.e(5, this.f406453h);
            nh5 nh5Var = this.f406454i;
            if (nh5Var != null) {
                aVar.i(6, nh5Var.computeSize());
                this.f406454i.writeFields(aVar);
            }
            aVar.e(7, this.f406455m);
            oh5 oh5Var5 = this.f406456n;
            if (oh5Var5 != null) {
                aVar.i(8, oh5Var5.computeSize());
                this.f406456n.writeFields(aVar);
            }
            oh5 oh5Var6 = this.f406457o;
            if (oh5Var6 != null) {
                aVar.i(9, oh5Var6.computeSize());
                this.f406457o.writeFields(aVar);
            }
            oh5 oh5Var7 = this.f406458p;
            if (oh5Var7 != null) {
                aVar.i(10, oh5Var7.computeSize());
                this.f406458p.writeFields(aVar);
            }
            aVar.e(11, this.f406459q);
            String str = this.f406460r;
            if (str != null) {
                aVar.j(12, str);
            }
            String str2 = this.f406461s;
            if (str2 != null) {
                aVar.j(13, str2);
            }
            String str3 = this.f406462t;
            if (str3 != null) {
                aVar.j(14, str3);
            }
            aVar.e(15, this.f406463u);
            aVar.e(16, this.f406464v);
            String str4 = this.f406465w;
            if (str4 != null) {
                aVar.j(17, str4);
            }
            String str5 = this.f406466x;
            if (str5 != null) {
                aVar.j(18, str5);
            }
            String str6 = this.f406467y;
            if (str6 != null) {
                aVar.j(19, str6);
            }
            String str7 = this.f406468z;
            if (str7 != null) {
                aVar.j(20, str7);
            }
            aVar.e(21, this.A);
            aVar.e(22, this.B);
            aVar.e(23, this.C);
            String str8 = this.D;
            if (str8 != null) {
                aVar.j(24, str8);
            }
            String str9 = this.E;
            if (str9 != null) {
                aVar.j(25, str9);
            }
            fy5 fy5Var = this.F;
            if (fy5Var != null) {
                aVar.i(26, fy5Var.computeSize());
                this.F.writeFields(aVar);
            }
            String str10 = this.G;
            if (str10 != null) {
                aVar.j(27, str10);
            }
            String str11 = this.H;
            if (str11 != null) {
                aVar.j(28, str11);
            }
            String str12 = this.I;
            if (str12 != null) {
                aVar.j(29, str12);
            }
            String str13 = this.f406448J;
            if (str13 != null) {
                aVar.j(30, str13);
            }
            i70 i70Var = this.K;
            if (i70Var != null) {
                aVar.i(31, i70Var.computeSize());
                this.K.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            oh5 oh5Var8 = this.f406449d;
            int i17 = oh5Var8 != null ? gl5.a.i(1, oh5Var8.computeSize()) + 0 : 0;
            oh5 oh5Var9 = this.f406450e;
            if (oh5Var9 != null) {
                i17 += gl5.a.i(2, oh5Var9.computeSize());
            }
            oh5 oh5Var10 = this.f406451f;
            if (oh5Var10 != null) {
                i17 += gl5.a.i(3, oh5Var10.computeSize());
            }
            oh5 oh5Var11 = this.f406452g;
            if (oh5Var11 != null) {
                i17 += gl5.a.i(4, oh5Var11.computeSize());
            }
            int iE = i17 + gl5.a.e(5, this.f406453h);
            nh5 nh5Var2 = this.f406454i;
            if (nh5Var2 != null) {
                iE += gl5.a.i(6, nh5Var2.computeSize());
            }
            int iE2 = iE + gl5.a.e(7, this.f406455m);
            oh5 oh5Var12 = this.f406456n;
            if (oh5Var12 != null) {
                iE2 += gl5.a.i(8, oh5Var12.computeSize());
            }
            oh5 oh5Var13 = this.f406457o;
            if (oh5Var13 != null) {
                iE2 += gl5.a.i(9, oh5Var13.computeSize());
            }
            oh5 oh5Var14 = this.f406458p;
            if (oh5Var14 != null) {
                iE2 += gl5.a.i(10, oh5Var14.computeSize());
            }
            int iE3 = iE2 + gl5.a.e(11, this.f406459q);
            String str14 = this.f406460r;
            if (str14 != null) {
                iE3 += gl5.a.j(12, str14);
            }
            String str15 = this.f406461s;
            if (str15 != null) {
                iE3 += gl5.a.j(13, str15);
            }
            String str16 = this.f406462t;
            if (str16 != null) {
                iE3 += gl5.a.j(14, str16);
            }
            int iE4 = iE3 + gl5.a.e(15, this.f406463u) + gl5.a.e(16, this.f406464v);
            String str17 = this.f406465w;
            if (str17 != null) {
                iE4 += gl5.a.j(17, str17);
            }
            String str18 = this.f406466x;
            if (str18 != null) {
                iE4 += gl5.a.j(18, str18);
            }
            String str19 = this.f406467y;
            if (str19 != null) {
                iE4 += gl5.a.j(19, str19);
            }
            String str20 = this.f406468z;
            if (str20 != null) {
                iE4 += gl5.a.j(20, str20);
            }
            int iE5 = iE4 + gl5.a.e(21, this.A) + gl5.a.e(22, this.B) + gl5.a.e(23, this.C);
            String str21 = this.D;
            if (str21 != null) {
                iE5 += gl5.a.j(24, str21);
            }
            String str22 = this.E;
            if (str22 != null) {
                iE5 += gl5.a.j(25, str22);
            }
            fy5 fy5Var2 = this.F;
            if (fy5Var2 != null) {
                iE5 += gl5.a.i(26, fy5Var2.computeSize());
            }
            String str23 = this.G;
            if (str23 != null) {
                iE5 += gl5.a.j(27, str23);
            }
            String str24 = this.H;
            if (str24 != null) {
                iE5 += gl5.a.j(28, str24);
            }
            String str25 = this.I;
            if (str25 != null) {
                iE5 += gl5.a.j(29, str25);
            }
            String str26 = this.f406448J;
            if (str26 != null) {
                iE5 += gl5.a.j(30, str26);
            }
            i70 i70Var2 = this.K;
            return i70Var2 != null ? iE5 + gl5.a.i(31, i70Var2.computeSize()) : iE5;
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
        oc4 oc4Var = (oc4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    oh5 oh5Var15 = new oh5();
                    if (bArr != null && bArr.length > 0) {
                        oh5Var15.b(bArr);
                    }
                    oc4Var.f406449d = oh5Var15;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    oh5 oh5Var16 = new oh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        oh5Var16.b(bArr2);
                    }
                    oc4Var.f406450e = oh5Var16;
                }
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    oh5 oh5Var17 = new oh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        oh5Var17.b(bArr3);
                    }
                    oc4Var.f406451f = oh5Var17;
                }
                return 0;
            case 4:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    oh5 oh5Var18 = new oh5();
                    if (bArr4 != null && bArr4.length > 0) {
                        oh5Var18.b(bArr4);
                    }
                    oc4Var.f406452g = oh5Var18;
                }
                return 0;
            case 5:
                oc4Var.f406453h = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    nh5 nh5Var3 = new nh5();
                    if (bArr5 != null && bArr5.length > 0) {
                        nh5Var3.b(bArr5);
                    }
                    oc4Var.f406454i = nh5Var3;
                }
                return 0;
            case 7:
                oc4Var.f406455m = aVar3.g(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    oh5 oh5Var19 = new oh5();
                    if (bArr6 != null && bArr6.length > 0) {
                        oh5Var19.b(bArr6);
                    }
                    oc4Var.f406456n = oh5Var19;
                }
                return 0;
            case 9:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i36);
                    oh5 oh5Var20 = new oh5();
                    if (bArr7 != null && bArr7.length > 0) {
                        oh5Var20.b(bArr7);
                    }
                    oc4Var.f406457o = oh5Var20;
                }
                return 0;
            case 10:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i37);
                    oh5 oh5Var21 = new oh5();
                    if (bArr8 != null && bArr8.length > 0) {
                        oh5Var21.b(bArr8);
                    }
                    oc4Var.f406458p = oh5Var21;
                }
                return 0;
            case 11:
                oc4Var.f406459q = aVar3.g(iIntValue);
                return 0;
            case 12:
                oc4Var.f406460r = aVar3.k(iIntValue);
                return 0;
            case 13:
                oc4Var.f406461s = aVar3.k(iIntValue);
                return 0;
            case 14:
                oc4Var.f406462t = aVar3.k(iIntValue);
                return 0;
            case 15:
                oc4Var.f406463u = aVar3.g(iIntValue);
                return 0;
            case 16:
                oc4Var.f406464v = aVar3.g(iIntValue);
                return 0;
            case 17:
                oc4Var.f406465w = aVar3.k(iIntValue);
                return 0;
            case 18:
                oc4Var.f406466x = aVar3.k(iIntValue);
                return 0;
            case 19:
                oc4Var.f406467y = aVar3.k(iIntValue);
                return 0;
            case 20:
                oc4Var.f406468z = aVar3.k(iIntValue);
                return 0;
            case 21:
                oc4Var.A = aVar3.g(iIntValue);
                return 0;
            case 22:
                oc4Var.B = aVar3.g(iIntValue);
                return 0;
            case 23:
                oc4Var.C = aVar3.g(iIntValue);
                return 0;
            case 24:
                oc4Var.D = aVar3.k(iIntValue);
                return 0;
            case 25:
                oc4Var.E = aVar3.k(iIntValue);
                return 0;
            case 26:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i38 = 0; i38 < size9; i38++) {
                    byte[] bArr9 = (byte[]) linkedListJ9.get(i38);
                    fy5 fy5Var3 = new fy5();
                    if (bArr9 != null && bArr9.length > 0) {
                        fy5Var3.parseFrom(bArr9);
                    }
                    oc4Var.F = fy5Var3;
                }
                return 0;
            case 27:
                oc4Var.G = aVar3.k(iIntValue);
                return 0;
            case 28:
                oc4Var.H = aVar3.k(iIntValue);
                return 0;
            case 29:
                oc4Var.I = aVar3.k(iIntValue);
                return 0;
            case 30:
                oc4Var.f406448J = aVar3.k(iIntValue);
                return 0;
            case 31:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i39 = 0; i39 < size10; i39++) {
                    byte[] bArr10 = (byte[]) linkedListJ10.get(i39);
                    i70 i70Var3 = new i70();
                    if (bArr10 != null && bArr10.length > 0) {
                        i70Var3.parseFrom(bArr10);
                    }
                    oc4Var.K = i70Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
