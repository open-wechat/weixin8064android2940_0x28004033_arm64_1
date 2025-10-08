package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class rz2 extends df5 {
    public int A;
    public nh5 B;
    public String C;
    public int D;
    public String E;
    public String F;
    public String G;
    public String H;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public wz2 f409402J;
    public int K;
    public int L;
    public nh5 M;
    public String N;
    public nh5 P;

    /* renamed from: d, reason: collision with root package name */
    public int f409403d;

    /* renamed from: e, reason: collision with root package name */
    public nh5 f409404e;

    /* renamed from: f, reason: collision with root package name */
    public oh5 f409405f;

    /* renamed from: g, reason: collision with root package name */
    public oh5 f409406g;

    /* renamed from: h, reason: collision with root package name */
    public oh5 f409407h;

    /* renamed from: i, reason: collision with root package name */
    public oh5 f409408i;

    /* renamed from: m, reason: collision with root package name */
    public String f409409m;

    /* renamed from: n, reason: collision with root package name */
    public int f409410n;

    /* renamed from: o, reason: collision with root package name */
    public int f409411o;

    /* renamed from: p, reason: collision with root package name */
    public String f409412p;

    /* renamed from: q, reason: collision with root package name */
    public String f409413q;

    /* renamed from: r, reason: collision with root package name */
    public nh5 f409414r;

    /* renamed from: s, reason: collision with root package name */
    public int f409415s;

    /* renamed from: t, reason: collision with root package name */
    public int f409416t;

    /* renamed from: u, reason: collision with root package name */
    public int f409417u;

    /* renamed from: v, reason: collision with root package name */
    public String f409418v;

    /* renamed from: w, reason: collision with root package name */
    public int f409419w;

    /* renamed from: x, reason: collision with root package name */
    public int f409420x;

    /* renamed from: y, reason: collision with root package name */
    public int f409421y;

    /* renamed from: z, reason: collision with root package name */
    public String f409422z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rz2)) {
            return false;
        }
        rz2 rz2Var = (rz2) fVar;
        return oy0.f.a(this.BaseRequest, rz2Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f409403d), Integer.valueOf(rz2Var.f409403d)) && oy0.f.a(this.f409404e, rz2Var.f409404e) && oy0.f.a(this.f409405f, rz2Var.f409405f) && oy0.f.a(this.f409406g, rz2Var.f409406g) && oy0.f.a(this.f409407h, rz2Var.f409407h) && oy0.f.a(this.f409408i, rz2Var.f409408i) && oy0.f.a(this.f409409m, rz2Var.f409409m) && oy0.f.a(Integer.valueOf(this.f409410n), Integer.valueOf(rz2Var.f409410n)) && oy0.f.a(Integer.valueOf(this.f409411o), Integer.valueOf(rz2Var.f409411o)) && oy0.f.a(this.f409412p, rz2Var.f409412p) && oy0.f.a(this.f409413q, rz2Var.f409413q) && oy0.f.a(this.f409414r, rz2Var.f409414r) && oy0.f.a(Integer.valueOf(this.f409415s), Integer.valueOf(rz2Var.f409415s)) && oy0.f.a(Integer.valueOf(this.f409416t), Integer.valueOf(rz2Var.f409416t)) && oy0.f.a(Integer.valueOf(this.f409417u), Integer.valueOf(rz2Var.f409417u)) && oy0.f.a(this.f409418v, rz2Var.f409418v) && oy0.f.a(Integer.valueOf(this.f409419w), Integer.valueOf(rz2Var.f409419w)) && oy0.f.a(Integer.valueOf(this.f409420x), Integer.valueOf(rz2Var.f409420x)) && oy0.f.a(Integer.valueOf(this.f409421y), Integer.valueOf(rz2Var.f409421y)) && oy0.f.a(this.f409422z, rz2Var.f409422z) && oy0.f.a(Integer.valueOf(this.A), Integer.valueOf(rz2Var.A)) && oy0.f.a(this.B, rz2Var.B) && oy0.f.a(this.C, rz2Var.C) && oy0.f.a(Integer.valueOf(this.D), Integer.valueOf(rz2Var.D)) && oy0.f.a(this.E, rz2Var.E) && oy0.f.a(this.F, rz2Var.F) && oy0.f.a(this.G, rz2Var.G) && oy0.f.a(this.H, rz2Var.H) && oy0.f.a(this.I, rz2Var.I) && oy0.f.a(this.f409402J, rz2Var.f409402J) && oy0.f.a(Integer.valueOf(this.K), Integer.valueOf(rz2Var.K)) && oy0.f.a(Integer.valueOf(this.L), Integer.valueOf(rz2Var.L)) && oy0.f.a(this.M, rz2Var.M) && oy0.f.a(this.N, rz2Var.N) && oy0.f.a(this.P, rz2Var.P);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            aVar.e(2, this.f409403d);
            nh5 nh5Var = this.f409404e;
            if (nh5Var != null) {
                aVar.i(3, nh5Var.computeSize());
                this.f409404e.writeFields(aVar);
            }
            oh5 oh5Var = this.f409405f;
            if (oh5Var != null) {
                aVar.i(4, oh5Var.computeSize());
                this.f409405f.writeFields(aVar);
            }
            oh5 oh5Var2 = this.f409406g;
            if (oh5Var2 != null) {
                aVar.i(5, oh5Var2.computeSize());
                this.f409406g.writeFields(aVar);
            }
            oh5 oh5Var3 = this.f409407h;
            if (oh5Var3 != null) {
                aVar.i(6, oh5Var3.computeSize());
                this.f409407h.writeFields(aVar);
            }
            oh5 oh5Var4 = this.f409408i;
            if (oh5Var4 != null) {
                aVar.i(7, oh5Var4.computeSize());
                this.f409408i.writeFields(aVar);
            }
            String str = this.f409409m;
            if (str != null) {
                aVar.j(8, str);
            }
            aVar.e(9, this.f409410n);
            aVar.e(10, this.f409411o);
            String str2 = this.f409412p;
            if (str2 != null) {
                aVar.j(11, str2);
            }
            String str3 = this.f409413q;
            if (str3 != null) {
                aVar.j(12, str3);
            }
            nh5 nh5Var2 = this.f409414r;
            if (nh5Var2 != null) {
                aVar.i(13, nh5Var2.computeSize());
                this.f409414r.writeFields(aVar);
            }
            aVar.e(14, this.f409415s);
            aVar.e(15, this.f409416t);
            aVar.e(16, this.f409417u);
            String str4 = this.f409418v;
            if (str4 != null) {
                aVar.j(17, str4);
            }
            aVar.e(18, this.f409419w);
            aVar.e(19, this.f409420x);
            aVar.e(20, this.f409421y);
            String str5 = this.f409422z;
            if (str5 != null) {
                aVar.j(21, str5);
            }
            aVar.e(22, this.A);
            nh5 nh5Var3 = this.B;
            if (nh5Var3 != null) {
                aVar.i(23, nh5Var3.computeSize());
                this.B.writeFields(aVar);
            }
            String str6 = this.C;
            if (str6 != null) {
                aVar.j(24, str6);
            }
            aVar.e(25, this.D);
            String str7 = this.E;
            if (str7 != null) {
                aVar.j(26, str7);
            }
            String str8 = this.F;
            if (str8 != null) {
                aVar.j(27, str8);
            }
            String str9 = this.G;
            if (str9 != null) {
                aVar.j(28, str9);
            }
            String str10 = this.H;
            if (str10 != null) {
                aVar.j(29, str10);
            }
            String str11 = this.I;
            if (str11 != null) {
                aVar.j(30, str11);
            }
            wz2 wz2Var = this.f409402J;
            if (wz2Var != null) {
                aVar.i(31, wz2Var.computeSize());
                this.f409402J.writeFields(aVar);
            }
            aVar.e(33, this.K);
            aVar.e(34, this.L);
            nh5 nh5Var4 = this.M;
            if (nh5Var4 != null) {
                aVar.i(35, nh5Var4.computeSize());
                this.M.writeFields(aVar);
            }
            String str12 = this.N;
            if (str12 != null) {
                aVar.j(36, str12);
            }
            nh5 nh5Var5 = this.P;
            if (nh5Var5 != null) {
                aVar.i(37, nh5Var5.computeSize());
                this.P.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? gl5.a.i(1, jdVar2.computeSize()) + 0 : 0) + gl5.a.e(2, this.f409403d);
            nh5 nh5Var6 = this.f409404e;
            if (nh5Var6 != null) {
                i17 += gl5.a.i(3, nh5Var6.computeSize());
            }
            oh5 oh5Var5 = this.f409405f;
            if (oh5Var5 != null) {
                i17 += gl5.a.i(4, oh5Var5.computeSize());
            }
            oh5 oh5Var6 = this.f409406g;
            if (oh5Var6 != null) {
                i17 += gl5.a.i(5, oh5Var6.computeSize());
            }
            oh5 oh5Var7 = this.f409407h;
            if (oh5Var7 != null) {
                i17 += gl5.a.i(6, oh5Var7.computeSize());
            }
            oh5 oh5Var8 = this.f409408i;
            if (oh5Var8 != null) {
                i17 += gl5.a.i(7, oh5Var8.computeSize());
            }
            String str13 = this.f409409m;
            if (str13 != null) {
                i17 += gl5.a.j(8, str13);
            }
            int iE = i17 + gl5.a.e(9, this.f409410n) + gl5.a.e(10, this.f409411o);
            String str14 = this.f409412p;
            if (str14 != null) {
                iE += gl5.a.j(11, str14);
            }
            String str15 = this.f409413q;
            if (str15 != null) {
                iE += gl5.a.j(12, str15);
            }
            nh5 nh5Var7 = this.f409414r;
            if (nh5Var7 != null) {
                iE += gl5.a.i(13, nh5Var7.computeSize());
            }
            int iE2 = iE + gl5.a.e(14, this.f409415s) + gl5.a.e(15, this.f409416t) + gl5.a.e(16, this.f409417u);
            String str16 = this.f409418v;
            if (str16 != null) {
                iE2 += gl5.a.j(17, str16);
            }
            int iE3 = iE2 + gl5.a.e(18, this.f409419w) + gl5.a.e(19, this.f409420x) + gl5.a.e(20, this.f409421y);
            String str17 = this.f409422z;
            if (str17 != null) {
                iE3 += gl5.a.j(21, str17);
            }
            int iE4 = iE3 + gl5.a.e(22, this.A);
            nh5 nh5Var8 = this.B;
            if (nh5Var8 != null) {
                iE4 += gl5.a.i(23, nh5Var8.computeSize());
            }
            String str18 = this.C;
            if (str18 != null) {
                iE4 += gl5.a.j(24, str18);
            }
            int iE5 = iE4 + gl5.a.e(25, this.D);
            String str19 = this.E;
            if (str19 != null) {
                iE5 += gl5.a.j(26, str19);
            }
            String str20 = this.F;
            if (str20 != null) {
                iE5 += gl5.a.j(27, str20);
            }
            String str21 = this.G;
            if (str21 != null) {
                iE5 += gl5.a.j(28, str21);
            }
            String str22 = this.H;
            if (str22 != null) {
                iE5 += gl5.a.j(29, str22);
            }
            String str23 = this.I;
            if (str23 != null) {
                iE5 += gl5.a.j(30, str23);
            }
            wz2 wz2Var2 = this.f409402J;
            if (wz2Var2 != null) {
                iE5 += gl5.a.i(31, wz2Var2.computeSize());
            }
            int iE6 = iE5 + gl5.a.e(33, this.K) + gl5.a.e(34, this.L);
            nh5 nh5Var9 = this.M;
            if (nh5Var9 != null) {
                iE6 += gl5.a.i(35, nh5Var9.computeSize());
            }
            String str24 = this.N;
            if (str24 != null) {
                iE6 += gl5.a.j(36, str24);
            }
            nh5 nh5Var10 = this.P;
            return nh5Var10 != null ? iE6 + gl5.a.i(37, nh5Var10.computeSize()) : iE6;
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
        rz2 rz2Var = (rz2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr != null && bArr.length > 0) {
                        jdVar3.parseFrom(bArr);
                    }
                    rz2Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                rz2Var.f409403d = aVar3.g(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    nh5 nh5Var11 = new nh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        nh5Var11.b(bArr2);
                    }
                    rz2Var.f409404e = nh5Var11;
                }
                return 0;
            case 4:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    oh5 oh5Var9 = new oh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        oh5Var9.b(bArr3);
                    }
                    rz2Var.f409405f = oh5Var9;
                }
                return 0;
            case 5:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    oh5 oh5Var10 = new oh5();
                    if (bArr4 != null && bArr4.length > 0) {
                        oh5Var10.b(bArr4);
                    }
                    rz2Var.f409406g = oh5Var10;
                }
                return 0;
            case 6:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    oh5 oh5Var11 = new oh5();
                    if (bArr5 != null && bArr5.length > 0) {
                        oh5Var11.b(bArr5);
                    }
                    rz2Var.f409407h = oh5Var11;
                }
                return 0;
            case 7:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    oh5 oh5Var12 = new oh5();
                    if (bArr6 != null && bArr6.length > 0) {
                        oh5Var12.b(bArr6);
                    }
                    rz2Var.f409408i = oh5Var12;
                }
                return 0;
            case 8:
                rz2Var.f409409m = aVar3.k(iIntValue);
                return 0;
            case 9:
                rz2Var.f409410n = aVar3.g(iIntValue);
                return 0;
            case 10:
                rz2Var.f409411o = aVar3.g(iIntValue);
                return 0;
            case 11:
                rz2Var.f409412p = aVar3.k(iIntValue);
                return 0;
            case 12:
                rz2Var.f409413q = aVar3.k(iIntValue);
                return 0;
            case 13:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i36);
                    nh5 nh5Var12 = new nh5();
                    if (bArr7 != null && bArr7.length > 0) {
                        nh5Var12.b(bArr7);
                    }
                    rz2Var.f409414r = nh5Var12;
                }
                return 0;
            case 14:
                rz2Var.f409415s = aVar3.g(iIntValue);
                return 0;
            case 15:
                rz2Var.f409416t = aVar3.g(iIntValue);
                return 0;
            case 16:
                rz2Var.f409417u = aVar3.g(iIntValue);
                return 0;
            case 17:
                rz2Var.f409418v = aVar3.k(iIntValue);
                return 0;
            case 18:
                rz2Var.f409419w = aVar3.g(iIntValue);
                return 0;
            case 19:
                rz2Var.f409420x = aVar3.g(iIntValue);
                return 0;
            case 20:
                rz2Var.f409421y = aVar3.g(iIntValue);
                return 0;
            case 21:
                rz2Var.f409422z = aVar3.k(iIntValue);
                return 0;
            case 22:
                rz2Var.A = aVar3.g(iIntValue);
                return 0;
            case 23:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i37);
                    nh5 nh5Var13 = new nh5();
                    if (bArr8 != null && bArr8.length > 0) {
                        nh5Var13.b(bArr8);
                    }
                    rz2Var.B = nh5Var13;
                }
                return 0;
            case 24:
                rz2Var.C = aVar3.k(iIntValue);
                return 0;
            case 25:
                rz2Var.D = aVar3.g(iIntValue);
                return 0;
            case 26:
                rz2Var.E = aVar3.k(iIntValue);
                return 0;
            case 27:
                rz2Var.F = aVar3.k(iIntValue);
                return 0;
            case 28:
                rz2Var.G = aVar3.k(iIntValue);
                return 0;
            case 29:
                rz2Var.H = aVar3.k(iIntValue);
                return 0;
            case 30:
                rz2Var.I = aVar3.k(iIntValue);
                return 0;
            case 31:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i38 = 0; i38 < size9; i38++) {
                    byte[] bArr9 = (byte[]) linkedListJ9.get(i38);
                    wz2 wz2Var3 = new wz2();
                    if (bArr9 != null && bArr9.length > 0) {
                        wz2Var3.parseFrom(bArr9);
                    }
                    rz2Var.f409402J = wz2Var3;
                }
                return 0;
            case 32:
            default:
                return -1;
            case 33:
                rz2Var.K = aVar3.g(iIntValue);
                return 0;
            case 34:
                rz2Var.L = aVar3.g(iIntValue);
                return 0;
            case 35:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i39 = 0; i39 < size10; i39++) {
                    byte[] bArr10 = (byte[]) linkedListJ10.get(i39);
                    nh5 nh5Var14 = new nh5();
                    if (bArr10 != null && bArr10.length > 0) {
                        nh5Var14.b(bArr10);
                    }
                    rz2Var.M = nh5Var14;
                }
                return 0;
            case 36:
                rz2Var.N = aVar3.k(iIntValue);
                return 0;
            case 37:
                LinkedList linkedListJ11 = aVar3.j(iIntValue);
                int size11 = linkedListJ11.size();
                for (int i46 = 0; i46 < size11; i46++) {
                    byte[] bArr11 = (byte[]) linkedListJ11.get(i46);
                    nh5 nh5Var15 = new nh5();
                    if (bArr11 != null && bArr11.length > 0) {
                        nh5Var15.b(bArr11);
                    }
                    rz2Var.P = nh5Var15;
                }
                return 0;
        }
    }
}
