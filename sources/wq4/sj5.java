package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class sj5 extends com.tencent.mm.protobuf.f {
    public String A;
    public String B;
    public i70 C;
    public String D;
    public String E;
    public String F;
    public int G;

    /* renamed from: d */
    public oh5 f409907d;

    /* renamed from: e */
    public oh5 f409908e;

    /* renamed from: f */
    public oh5 f409909f;

    /* renamed from: g */
    public oh5 f409910g;

    /* renamed from: h */
    public int f409911h;

    /* renamed from: i */
    public nh5 f409912i;

    /* renamed from: m */
    public String f409913m;

    /* renamed from: n */
    public String f409914n;

    /* renamed from: o */
    public String f409915o;

    /* renamed from: p */
    public int f409916p;

    /* renamed from: q */
    public int f409917q;

    /* renamed from: r */
    public String f409918r;

    /* renamed from: s */
    public String f409919s;

    /* renamed from: t */
    public String f409920t;

    /* renamed from: u */
    public String f409921u;

    /* renamed from: v */
    public int f409922v;

    /* renamed from: w */
    public int f409923w;

    /* renamed from: x */
    public int f409924x;

    /* renamed from: y */
    public String f409925y;

    /* renamed from: z */
    public fy5 f409926z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sj5)) {
            return false;
        }
        sj5 sj5Var = (sj5) fVar;
        return oy0.f.a(this.f409907d, sj5Var.f409907d) && oy0.f.a(this.f409908e, sj5Var.f409908e) && oy0.f.a(this.f409909f, sj5Var.f409909f) && oy0.f.a(this.f409910g, sj5Var.f409910g) && oy0.f.a(Integer.valueOf(this.f409911h), Integer.valueOf(sj5Var.f409911h)) && oy0.f.a(this.f409912i, sj5Var.f409912i) && oy0.f.a(this.f409913m, sj5Var.f409913m) && oy0.f.a(this.f409914n, sj5Var.f409914n) && oy0.f.a(this.f409915o, sj5Var.f409915o) && oy0.f.a(Integer.valueOf(this.f409916p), Integer.valueOf(sj5Var.f409916p)) && oy0.f.a(Integer.valueOf(this.f409917q), Integer.valueOf(sj5Var.f409917q)) && oy0.f.a(this.f409918r, sj5Var.f409918r) && oy0.f.a(this.f409919s, sj5Var.f409919s) && oy0.f.a(this.f409920t, sj5Var.f409920t) && oy0.f.a(this.f409921u, sj5Var.f409921u) && oy0.f.a(Integer.valueOf(this.f409922v), Integer.valueOf(sj5Var.f409922v)) && oy0.f.a(Integer.valueOf(this.f409923w), Integer.valueOf(sj5Var.f409923w)) && oy0.f.a(Integer.valueOf(this.f409924x), Integer.valueOf(sj5Var.f409924x)) && oy0.f.a(this.f409925y, sj5Var.f409925y) && oy0.f.a(this.f409926z, sj5Var.f409926z) && oy0.f.a(this.A, sj5Var.A) && oy0.f.a(this.B, sj5Var.B) && oy0.f.a(this.C, sj5Var.C) && oy0.f.a(this.D, sj5Var.D) && oy0.f.a(this.E, sj5Var.E) && oy0.f.a(this.F, sj5Var.F) && oy0.f.a(Integer.valueOf(this.G), Integer.valueOf(sj5Var.G));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            oh5 oh5Var = this.f409907d;
            if (oh5Var != null) {
                aVar.i(1, oh5Var.computeSize());
                this.f409907d.writeFields(aVar);
            }
            oh5 oh5Var2 = this.f409908e;
            if (oh5Var2 != null) {
                aVar.i(2, oh5Var2.computeSize());
                this.f409908e.writeFields(aVar);
            }
            oh5 oh5Var3 = this.f409909f;
            if (oh5Var3 != null) {
                aVar.i(3, oh5Var3.computeSize());
                this.f409909f.writeFields(aVar);
            }
            oh5 oh5Var4 = this.f409910g;
            if (oh5Var4 != null) {
                aVar.i(4, oh5Var4.computeSize());
                this.f409910g.writeFields(aVar);
            }
            aVar.e(5, this.f409911h);
            nh5 nh5Var = this.f409912i;
            if (nh5Var != null) {
                aVar.i(6, nh5Var.computeSize());
                this.f409912i.writeFields(aVar);
            }
            String str = this.f409913m;
            if (str != null) {
                aVar.j(7, str);
            }
            String str2 = this.f409914n;
            if (str2 != null) {
                aVar.j(8, str2);
            }
            String str3 = this.f409915o;
            if (str3 != null) {
                aVar.j(9, str3);
            }
            aVar.e(10, this.f409916p);
            aVar.e(11, this.f409917q);
            String str4 = this.f409918r;
            if (str4 != null) {
                aVar.j(12, str4);
            }
            String str5 = this.f409919s;
            if (str5 != null) {
                aVar.j(13, str5);
            }
            String str6 = this.f409920t;
            if (str6 != null) {
                aVar.j(14, str6);
            }
            String str7 = this.f409921u;
            if (str7 != null) {
                aVar.j(15, str7);
            }
            aVar.e(16, this.f409922v);
            aVar.e(17, this.f409923w);
            aVar.e(18, this.f409924x);
            String str8 = this.f409925y;
            if (str8 != null) {
                aVar.j(19, str8);
            }
            fy5 fy5Var = this.f409926z;
            if (fy5Var != null) {
                aVar.i(20, fy5Var.computeSize());
                this.f409926z.writeFields(aVar);
            }
            String str9 = this.A;
            if (str9 != null) {
                aVar.j(21, str9);
            }
            String str10 = this.B;
            if (str10 != null) {
                aVar.j(22, str10);
            }
            i70 i70Var = this.C;
            if (i70Var != null) {
                aVar.i(23, i70Var.computeSize());
                this.C.writeFields(aVar);
            }
            String str11 = this.D;
            if (str11 != null) {
                aVar.j(24, str11);
            }
            String str12 = this.E;
            if (str12 != null) {
                aVar.j(25, str12);
            }
            String str13 = this.F;
            if (str13 != null) {
                aVar.j(26, str13);
            }
            aVar.e(27, this.G);
            return 0;
        }
        if (i16 == 1) {
            oh5 oh5Var5 = this.f409907d;
            int i17 = oh5Var5 != null ? gl5.a.i(1, oh5Var5.computeSize()) + 0 : 0;
            oh5 oh5Var6 = this.f409908e;
            if (oh5Var6 != null) {
                i17 += gl5.a.i(2, oh5Var6.computeSize());
            }
            oh5 oh5Var7 = this.f409909f;
            if (oh5Var7 != null) {
                i17 += gl5.a.i(3, oh5Var7.computeSize());
            }
            oh5 oh5Var8 = this.f409910g;
            if (oh5Var8 != null) {
                i17 += gl5.a.i(4, oh5Var8.computeSize());
            }
            int iE = i17 + gl5.a.e(5, this.f409911h);
            nh5 nh5Var2 = this.f409912i;
            if (nh5Var2 != null) {
                iE += gl5.a.i(6, nh5Var2.computeSize());
            }
            String str14 = this.f409913m;
            if (str14 != null) {
                iE += gl5.a.j(7, str14);
            }
            String str15 = this.f409914n;
            if (str15 != null) {
                iE += gl5.a.j(8, str15);
            }
            String str16 = this.f409915o;
            if (str16 != null) {
                iE += gl5.a.j(9, str16);
            }
            int iE2 = iE + gl5.a.e(10, this.f409916p) + gl5.a.e(11, this.f409917q);
            String str17 = this.f409918r;
            if (str17 != null) {
                iE2 += gl5.a.j(12, str17);
            }
            String str18 = this.f409919s;
            if (str18 != null) {
                iE2 += gl5.a.j(13, str18);
            }
            String str19 = this.f409920t;
            if (str19 != null) {
                iE2 += gl5.a.j(14, str19);
            }
            String str20 = this.f409921u;
            if (str20 != null) {
                iE2 += gl5.a.j(15, str20);
            }
            int iE3 = iE2 + gl5.a.e(16, this.f409922v) + gl5.a.e(17, this.f409923w) + gl5.a.e(18, this.f409924x);
            String str21 = this.f409925y;
            if (str21 != null) {
                iE3 += gl5.a.j(19, str21);
            }
            fy5 fy5Var2 = this.f409926z;
            if (fy5Var2 != null) {
                iE3 += gl5.a.i(20, fy5Var2.computeSize());
            }
            String str22 = this.A;
            if (str22 != null) {
                iE3 += gl5.a.j(21, str22);
            }
            String str23 = this.B;
            if (str23 != null) {
                iE3 += gl5.a.j(22, str23);
            }
            i70 i70Var2 = this.C;
            if (i70Var2 != null) {
                iE3 += gl5.a.i(23, i70Var2.computeSize());
            }
            String str24 = this.D;
            if (str24 != null) {
                iE3 += gl5.a.j(24, str24);
            }
            String str25 = this.E;
            if (str25 != null) {
                iE3 += gl5.a.j(25, str25);
            }
            String str26 = this.F;
            if (str26 != null) {
                iE3 += gl5.a.j(26, str26);
            }
            return iE3 + gl5.a.e(27, this.G);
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
        sj5 sj5Var = (sj5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    oh5 oh5Var9 = new oh5();
                    if (bArr != null && bArr.length > 0) {
                        oh5Var9.b(bArr);
                    }
                    sj5Var.f409907d = oh5Var9;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    oh5 oh5Var10 = new oh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        oh5Var10.b(bArr2);
                    }
                    sj5Var.f409908e = oh5Var10;
                }
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    oh5 oh5Var11 = new oh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        oh5Var11.b(bArr3);
                    }
                    sj5Var.f409909f = oh5Var11;
                }
                return 0;
            case 4:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    oh5 oh5Var12 = new oh5();
                    if (bArr4 != null && bArr4.length > 0) {
                        oh5Var12.b(bArr4);
                    }
                    sj5Var.f409910g = oh5Var12;
                }
                return 0;
            case 5:
                sj5Var.f409911h = aVar3.g(iIntValue);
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
                    sj5Var.f409912i = nh5Var3;
                }
                return 0;
            case 7:
                sj5Var.f409913m = aVar3.k(iIntValue);
                return 0;
            case 8:
                sj5Var.f409914n = aVar3.k(iIntValue);
                return 0;
            case 9:
                sj5Var.f409915o = aVar3.k(iIntValue);
                return 0;
            case 10:
                sj5Var.f409916p = aVar3.g(iIntValue);
                return 0;
            case 11:
                sj5Var.f409917q = aVar3.g(iIntValue);
                return 0;
            case 12:
                sj5Var.f409918r = aVar3.k(iIntValue);
                return 0;
            case 13:
                sj5Var.f409919s = aVar3.k(iIntValue);
                return 0;
            case 14:
                sj5Var.f409920t = aVar3.k(iIntValue);
                return 0;
            case 15:
                sj5Var.f409921u = aVar3.k(iIntValue);
                return 0;
            case 16:
                sj5Var.f409922v = aVar3.g(iIntValue);
                return 0;
            case 17:
                sj5Var.f409923w = aVar3.g(iIntValue);
                return 0;
            case 18:
                sj5Var.f409924x = aVar3.g(iIntValue);
                return 0;
            case 19:
                sj5Var.f409925y = aVar3.k(iIntValue);
                return 0;
            case 20:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    fy5 fy5Var3 = new fy5();
                    if (bArr6 != null && bArr6.length > 0) {
                        fy5Var3.parseFrom(bArr6);
                    }
                    sj5Var.f409926z = fy5Var3;
                }
                return 0;
            case 21:
                sj5Var.A = aVar3.k(iIntValue);
                return 0;
            case 22:
                sj5Var.B = aVar3.k(iIntValue);
                return 0;
            case 23:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i36);
                    i70 i70Var3 = new i70();
                    if (bArr7 != null && bArr7.length > 0) {
                        i70Var3.parseFrom(bArr7);
                    }
                    sj5Var.C = i70Var3;
                }
                return 0;
            case 24:
                sj5Var.D = aVar3.k(iIntValue);
                return 0;
            case 25:
                sj5Var.E = aVar3.k(iIntValue);
                return 0;
            case 26:
                sj5Var.F = aVar3.k(iIntValue);
                return 0;
            case 27:
                sj5Var.G = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
