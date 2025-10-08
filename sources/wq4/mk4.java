package wq4;

import java.util.LinkedList;

/* loaded from: classes11.dex */
public class mk4 extends yf5 {
    public sn3 A;
    public String B;
    public zp C;
    public String D;
    public String E;
    public nh5 F;
    public ft5 G;
    public zp H;
    public zp I;

    /* renamed from: J */
    public jl5 f404968J;
    public int K;
    public int L;
    public int M;
    public c47 N;
    public z37 P;
    public int Q;
    public zb R;

    /* renamed from: d */
    public int f404969d;

    /* renamed from: e */
    public String f404970e;

    /* renamed from: f */
    public String f404971f;

    /* renamed from: g */
    public String f404972g;

    /* renamed from: h */
    public String f404973h;

    /* renamed from: i */
    public String f404974i;

    /* renamed from: m */
    public int f404975m;

    /* renamed from: n */
    public int f404976n;

    /* renamed from: o */
    public String f404977o;

    /* renamed from: p */
    public pm f404978p;

    /* renamed from: q */
    public String f404979q;

    /* renamed from: r */
    public String f404980r;

    /* renamed from: s */
    public int f404981s;

    /* renamed from: t */
    public gi4 f404982t;

    /* renamed from: u */
    public int f404983u;

    /* renamed from: v */
    public int f404984v;

    /* renamed from: w */
    public String f404985w;

    /* renamed from: x */
    public tw4 f404986x;

    /* renamed from: y */
    public String f404987y;

    /* renamed from: z */
    public int f404988z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof mk4)) {
            return false;
        }
        mk4 mk4Var = (mk4) fVar;
        return oy0.f.a(this.BaseResponse, mk4Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f404969d), Integer.valueOf(mk4Var.f404969d)) && oy0.f.a(this.f404970e, mk4Var.f404970e) && oy0.f.a(this.f404971f, mk4Var.f404971f) && oy0.f.a(this.f404972g, mk4Var.f404972g) && oy0.f.a(this.f404973h, mk4Var.f404973h) && oy0.f.a(this.f404974i, mk4Var.f404974i) && oy0.f.a(Integer.valueOf(this.f404975m), Integer.valueOf(mk4Var.f404975m)) && oy0.f.a(Integer.valueOf(this.f404976n), Integer.valueOf(mk4Var.f404976n)) && oy0.f.a(this.f404977o, mk4Var.f404977o) && oy0.f.a(this.f404978p, mk4Var.f404978p) && oy0.f.a(this.f404979q, mk4Var.f404979q) && oy0.f.a(this.f404980r, mk4Var.f404980r) && oy0.f.a(Integer.valueOf(this.f404981s), Integer.valueOf(mk4Var.f404981s)) && oy0.f.a(this.f404982t, mk4Var.f404982t) && oy0.f.a(Integer.valueOf(this.f404983u), Integer.valueOf(mk4Var.f404983u)) && oy0.f.a(Integer.valueOf(this.f404984v), Integer.valueOf(mk4Var.f404984v)) && oy0.f.a(this.f404985w, mk4Var.f404985w) && oy0.f.a(this.f404986x, mk4Var.f404986x) && oy0.f.a(this.f404987y, mk4Var.f404987y) && oy0.f.a(Integer.valueOf(this.f404988z), Integer.valueOf(mk4Var.f404988z)) && oy0.f.a(this.A, mk4Var.A) && oy0.f.a(this.B, mk4Var.B) && oy0.f.a(this.C, mk4Var.C) && oy0.f.a(this.D, mk4Var.D) && oy0.f.a(this.E, mk4Var.E) && oy0.f.a(this.F, mk4Var.F) && oy0.f.a(this.G, mk4Var.G) && oy0.f.a(this.H, mk4Var.H) && oy0.f.a(this.I, mk4Var.I) && oy0.f.a(this.f404968J, mk4Var.f404968J) && oy0.f.a(Integer.valueOf(this.K), Integer.valueOf(mk4Var.K)) && oy0.f.a(Integer.valueOf(this.L), Integer.valueOf(mk4Var.L)) && oy0.f.a(Integer.valueOf(this.M), Integer.valueOf(mk4Var.M)) && oy0.f.a(this.N, mk4Var.N) && oy0.f.a(this.P, mk4Var.P) && oy0.f.a(Integer.valueOf(this.Q), Integer.valueOf(mk4Var.Q)) && oy0.f.a(this.R, mk4Var.R);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f404969d);
            String str = this.f404970e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f404971f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f404972g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f404973h;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f404974i;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            aVar.e(8, this.f404975m);
            aVar.e(9, this.f404976n);
            String str6 = this.f404977o;
            if (str6 != null) {
                aVar.j(10, str6);
            }
            pm pmVar = this.f404978p;
            if (pmVar != null) {
                aVar.i(14, pmVar.computeSize());
                this.f404978p.writeFields(aVar);
            }
            String str7 = this.f404979q;
            if (str7 != null) {
                aVar.j(15, str7);
            }
            String str8 = this.f404980r;
            if (str8 != null) {
                aVar.j(16, str8);
            }
            aVar.e(17, this.f404981s);
            gi4 gi4Var = this.f404982t;
            if (gi4Var != null) {
                aVar.i(18, gi4Var.computeSize());
                this.f404982t.writeFields(aVar);
            }
            aVar.e(19, this.f404983u);
            aVar.e(20, this.f404984v);
            String str9 = this.f404985w;
            if (str9 != null) {
                aVar.j(21, str9);
            }
            tw4 tw4Var = this.f404986x;
            if (tw4Var != null) {
                aVar.i(22, tw4Var.computeSize());
                this.f404986x.writeFields(aVar);
            }
            String str10 = this.f404987y;
            if (str10 != null) {
                aVar.j(23, str10);
            }
            aVar.e(24, this.f404988z);
            sn3 sn3Var = this.A;
            if (sn3Var != null) {
                aVar.i(25, sn3Var.computeSize());
                this.A.writeFields(aVar);
            }
            String str11 = this.B;
            if (str11 != null) {
                aVar.j(26, str11);
            }
            zp zpVar = this.C;
            if (zpVar != null) {
                aVar.i(27, zpVar.computeSize());
                this.C.writeFields(aVar);
            }
            String str12 = this.D;
            if (str12 != null) {
                aVar.j(28, str12);
            }
            String str13 = this.E;
            if (str13 != null) {
                aVar.j(29, str13);
            }
            nh5 nh5Var = this.F;
            if (nh5Var != null) {
                aVar.i(30, nh5Var.computeSize());
                this.F.writeFields(aVar);
            }
            ft5 ft5Var = this.G;
            if (ft5Var != null) {
                aVar.i(31, ft5Var.computeSize());
                this.G.writeFields(aVar);
            }
            zp zpVar2 = this.H;
            if (zpVar2 != null) {
                aVar.i(32, zpVar2.computeSize());
                this.H.writeFields(aVar);
            }
            zp zpVar3 = this.I;
            if (zpVar3 != null) {
                aVar.i(33, zpVar3.computeSize());
                this.I.writeFields(aVar);
            }
            jl5 jl5Var = this.f404968J;
            if (jl5Var != null) {
                aVar.i(34, jl5Var.computeSize());
                this.f404968J.writeFields(aVar);
            }
            aVar.e(35, this.K);
            aVar.e(36, this.L);
            aVar.e(37, this.M);
            c47 c47Var = this.N;
            if (c47Var != null) {
                aVar.i(38, c47Var.computeSize());
                this.N.writeFields(aVar);
            }
            z37 z37Var = this.P;
            if (z37Var != null) {
                aVar.i(39, z37Var.computeSize());
                this.P.writeFields(aVar);
            }
            aVar.e(40, this.Q);
            zb zbVar = this.R;
            if (zbVar != null) {
                aVar.i(41, zbVar.computeSize());
                this.R.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0) + gl5.a.e(2, this.f404969d);
            String str14 = this.f404970e;
            if (str14 != null) {
                i17 += gl5.a.j(3, str14);
            }
            String str15 = this.f404971f;
            if (str15 != null) {
                i17 += gl5.a.j(4, str15);
            }
            String str16 = this.f404972g;
            if (str16 != null) {
                i17 += gl5.a.j(5, str16);
            }
            String str17 = this.f404973h;
            if (str17 != null) {
                i17 += gl5.a.j(6, str17);
            }
            String str18 = this.f404974i;
            if (str18 != null) {
                i17 += gl5.a.j(7, str18);
            }
            int iE = i17 + gl5.a.e(8, this.f404975m) + gl5.a.e(9, this.f404976n);
            String str19 = this.f404977o;
            if (str19 != null) {
                iE += gl5.a.j(10, str19);
            }
            pm pmVar2 = this.f404978p;
            if (pmVar2 != null) {
                iE += gl5.a.i(14, pmVar2.computeSize());
            }
            String str20 = this.f404979q;
            if (str20 != null) {
                iE += gl5.a.j(15, str20);
            }
            String str21 = this.f404980r;
            if (str21 != null) {
                iE += gl5.a.j(16, str21);
            }
            int iE2 = iE + gl5.a.e(17, this.f404981s);
            gi4 gi4Var2 = this.f404982t;
            if (gi4Var2 != null) {
                iE2 += gl5.a.i(18, gi4Var2.computeSize());
            }
            int iE3 = iE2 + gl5.a.e(19, this.f404983u) + gl5.a.e(20, this.f404984v);
            String str22 = this.f404985w;
            if (str22 != null) {
                iE3 += gl5.a.j(21, str22);
            }
            tw4 tw4Var2 = this.f404986x;
            if (tw4Var2 != null) {
                iE3 += gl5.a.i(22, tw4Var2.computeSize());
            }
            String str23 = this.f404987y;
            if (str23 != null) {
                iE3 += gl5.a.j(23, str23);
            }
            int iE4 = iE3 + gl5.a.e(24, this.f404988z);
            sn3 sn3Var2 = this.A;
            if (sn3Var2 != null) {
                iE4 += gl5.a.i(25, sn3Var2.computeSize());
            }
            String str24 = this.B;
            if (str24 != null) {
                iE4 += gl5.a.j(26, str24);
            }
            zp zpVar4 = this.C;
            if (zpVar4 != null) {
                iE4 += gl5.a.i(27, zpVar4.computeSize());
            }
            String str25 = this.D;
            if (str25 != null) {
                iE4 += gl5.a.j(28, str25);
            }
            String str26 = this.E;
            if (str26 != null) {
                iE4 += gl5.a.j(29, str26);
            }
            nh5 nh5Var2 = this.F;
            if (nh5Var2 != null) {
                iE4 += gl5.a.i(30, nh5Var2.computeSize());
            }
            ft5 ft5Var2 = this.G;
            if (ft5Var2 != null) {
                iE4 += gl5.a.i(31, ft5Var2.computeSize());
            }
            zp zpVar5 = this.H;
            if (zpVar5 != null) {
                iE4 += gl5.a.i(32, zpVar5.computeSize());
            }
            zp zpVar6 = this.I;
            if (zpVar6 != null) {
                iE4 += gl5.a.i(33, zpVar6.computeSize());
            }
            jl5 jl5Var2 = this.f404968J;
            if (jl5Var2 != null) {
                iE4 += gl5.a.i(34, jl5Var2.computeSize());
            }
            int iE5 = iE4 + gl5.a.e(35, this.K) + gl5.a.e(36, this.L) + gl5.a.e(37, this.M);
            c47 c47Var2 = this.N;
            if (c47Var2 != null) {
                iE5 += gl5.a.i(38, c47Var2.computeSize());
            }
            z37 z37Var2 = this.P;
            if (z37Var2 != null) {
                iE5 += gl5.a.i(39, z37Var2.computeSize());
            }
            int iE6 = iE5 + gl5.a.e(40, this.Q);
            zb zbVar2 = this.R;
            return zbVar2 != null ? iE6 + gl5.a.i(41, zbVar2.computeSize()) : iE6;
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
        mk4 mk4Var = (mk4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr != null && bArr.length > 0) {
                        kdVar3.parseFrom(bArr);
                    }
                    mk4Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                mk4Var.f404969d = aVar3.g(iIntValue);
                return 0;
            case 3:
                mk4Var.f404970e = aVar3.k(iIntValue);
                return 0;
            case 4:
                mk4Var.f404971f = aVar3.k(iIntValue);
                return 0;
            case 5:
                mk4Var.f404972g = aVar3.k(iIntValue);
                return 0;
            case 6:
                mk4Var.f404973h = aVar3.k(iIntValue);
                return 0;
            case 7:
                mk4Var.f404974i = aVar3.k(iIntValue);
                return 0;
            case 8:
                mk4Var.f404975m = aVar3.g(iIntValue);
                return 0;
            case 9:
                mk4Var.f404976n = aVar3.g(iIntValue);
                return 0;
            case 10:
                mk4Var.f404977o = aVar3.k(iIntValue);
                return 0;
            case 11:
            case 12:
            case 13:
            default:
                return -1;
            case 14:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    pm pmVar3 = new pm();
                    if (bArr2 != null && bArr2.length > 0) {
                        pmVar3.parseFrom(bArr2);
                    }
                    mk4Var.f404978p = pmVar3;
                }
                return 0;
            case 15:
                mk4Var.f404979q = aVar3.k(iIntValue);
                return 0;
            case 16:
                mk4Var.f404980r = aVar3.k(iIntValue);
                return 0;
            case 17:
                mk4Var.f404981s = aVar3.g(iIntValue);
                return 0;
            case 18:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    gi4 gi4Var3 = new gi4();
                    if (bArr3 != null && bArr3.length > 0) {
                        gi4Var3.parseFrom(bArr3);
                    }
                    mk4Var.f404982t = gi4Var3;
                }
                return 0;
            case 19:
                mk4Var.f404983u = aVar3.g(iIntValue);
                return 0;
            case 20:
                mk4Var.f404984v = aVar3.g(iIntValue);
                return 0;
            case 21:
                mk4Var.f404985w = aVar3.k(iIntValue);
                return 0;
            case 22:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    tw4 tw4Var3 = new tw4();
                    if (bArr4 != null && bArr4.length > 0) {
                        tw4Var3.parseFrom(bArr4);
                    }
                    mk4Var.f404986x = tw4Var3;
                }
                return 0;
            case 23:
                mk4Var.f404987y = aVar3.k(iIntValue);
                return 0;
            case 24:
                mk4Var.f404988z = aVar3.g(iIntValue);
                return 0;
            case 25:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    sn3 sn3Var3 = new sn3();
                    if (bArr5 != null && bArr5.length > 0) {
                        sn3Var3.parseFrom(bArr5);
                    }
                    mk4Var.A = sn3Var3;
                }
                return 0;
            case 26:
                mk4Var.B = aVar3.k(iIntValue);
                return 0;
            case 27:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    zp zpVar7 = new zp();
                    if (bArr6 != null && bArr6.length > 0) {
                        zpVar7.parseFrom(bArr6);
                    }
                    mk4Var.C = zpVar7;
                }
                return 0;
            case 28:
                mk4Var.D = aVar3.k(iIntValue);
                return 0;
            case 29:
                mk4Var.E = aVar3.k(iIntValue);
                return 0;
            case 30:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i36);
                    nh5 nh5Var3 = new nh5();
                    if (bArr7 != null && bArr7.length > 0) {
                        nh5Var3.b(bArr7);
                    }
                    mk4Var.F = nh5Var3;
                }
                return 0;
            case 31:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i37);
                    ft5 ft5Var3 = new ft5();
                    if (bArr8 != null && bArr8.length > 0) {
                        ft5Var3.parseFrom(bArr8);
                    }
                    mk4Var.G = ft5Var3;
                }
                return 0;
            case 32:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i38 = 0; i38 < size9; i38++) {
                    byte[] bArr9 = (byte[]) linkedListJ9.get(i38);
                    zp zpVar8 = new zp();
                    if (bArr9 != null && bArr9.length > 0) {
                        zpVar8.parseFrom(bArr9);
                    }
                    mk4Var.H = zpVar8;
                }
                return 0;
            case 33:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i39 = 0; i39 < size10; i39++) {
                    byte[] bArr10 = (byte[]) linkedListJ10.get(i39);
                    zp zpVar9 = new zp();
                    if (bArr10 != null && bArr10.length > 0) {
                        zpVar9.parseFrom(bArr10);
                    }
                    mk4Var.I = zpVar9;
                }
                return 0;
            case 34:
                LinkedList linkedListJ11 = aVar3.j(iIntValue);
                int size11 = linkedListJ11.size();
                for (int i46 = 0; i46 < size11; i46++) {
                    byte[] bArr11 = (byte[]) linkedListJ11.get(i46);
                    jl5 jl5Var3 = new jl5();
                    if (bArr11 != null && bArr11.length > 0) {
                        jl5Var3.parseFrom(bArr11);
                    }
                    mk4Var.f404968J = jl5Var3;
                }
                return 0;
            case 35:
                mk4Var.K = aVar3.g(iIntValue);
                return 0;
            case 36:
                mk4Var.L = aVar3.g(iIntValue);
                return 0;
            case 37:
                mk4Var.M = aVar3.g(iIntValue);
                return 0;
            case 38:
                LinkedList linkedListJ12 = aVar3.j(iIntValue);
                int size12 = linkedListJ12.size();
                for (int i47 = 0; i47 < size12; i47++) {
                    byte[] bArr12 = (byte[]) linkedListJ12.get(i47);
                    c47 c47Var3 = new c47();
                    if (bArr12 != null && bArr12.length > 0) {
                        c47Var3.parseFrom(bArr12);
                    }
                    mk4Var.N = c47Var3;
                }
                return 0;
            case 39:
                LinkedList linkedListJ13 = aVar3.j(iIntValue);
                int size13 = linkedListJ13.size();
                for (int i48 = 0; i48 < size13; i48++) {
                    byte[] bArr13 = (byte[]) linkedListJ13.get(i48);
                    z37 z37Var3 = new z37();
                    if (bArr13 != null && bArr13.length > 0) {
                        z37Var3.parseFrom(bArr13);
                    }
                    mk4Var.P = z37Var3;
                }
                return 0;
            case 40:
                mk4Var.Q = aVar3.g(iIntValue);
                return 0;
            case 41:
                LinkedList linkedListJ14 = aVar3.j(iIntValue);
                int size14 = linkedListJ14.size();
                for (int i49 = 0; i49 < size14; i49++) {
                    byte[] bArr14 = (byte[]) linkedListJ14.get(i49);
                    zb zbVar3 = new zb();
                    if (bArr14 != null && bArr14.length > 0) {
                        zbVar3.parseFrom(bArr14);
                    }
                    mk4Var.R = zbVar3;
                }
                return 0;
        }
    }
}
