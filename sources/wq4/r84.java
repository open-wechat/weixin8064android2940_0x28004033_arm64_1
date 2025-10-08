package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class r84 extends com.tencent.mm.protobuf.f {
    public String A;
    public String B;
    public String C;
    public int D;
    public long E;
    public String F;
    public boolean G;
    public yu5 H;
    public xp4 I;
    public String K;
    public String L;
    public int M;
    public int P;
    public int R;
    public boolean S;

    /* renamed from: d */
    public int f408855d;

    /* renamed from: e */
    public int f408856e;

    /* renamed from: f */
    public int f408857f;

    /* renamed from: g */
    public String f408858g;

    /* renamed from: m */
    public int f408861m;

    /* renamed from: n */
    public int f408862n;

    /* renamed from: o */
    public long f408863o;

    /* renamed from: p */
    public int f408864p;

    /* renamed from: r */
    public int f408866r;

    /* renamed from: s */
    public int f408867s;

    /* renamed from: t */
    public String f408868t;

    /* renamed from: u */
    public String f408869u;

    /* renamed from: v */
    public int f408870v;

    /* renamed from: x */
    public cx5 f408872x;

    /* renamed from: y */
    public String f408873y;

    /* renamed from: h */
    public LinkedList f408859h = new LinkedList();

    /* renamed from: i */
    public LinkedList f408860i = new LinkedList();

    /* renamed from: q */
    public LinkedList f408865q = new LinkedList();

    /* renamed from: w */
    public LinkedList f408871w = new LinkedList();

    /* renamed from: z */
    public final LinkedList f408874z = new LinkedList();

    /* renamed from: J */
    public LinkedList f408854J = new LinkedList();
    public final LinkedList N = new LinkedList();
    public final LinkedList Q = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r84)) {
            return false;
        }
        r84 r84Var = (r84) fVar;
        return oy0.f.a(Integer.valueOf(this.f408855d), Integer.valueOf(r84Var.f408855d)) && oy0.f.a(Integer.valueOf(this.f408856e), Integer.valueOf(r84Var.f408856e)) && oy0.f.a(Integer.valueOf(this.f408857f), Integer.valueOf(r84Var.f408857f)) && oy0.f.a(this.f408858g, r84Var.f408858g) && oy0.f.a(this.f408859h, r84Var.f408859h) && oy0.f.a(this.f408860i, r84Var.f408860i) && oy0.f.a(Integer.valueOf(this.f408861m), Integer.valueOf(r84Var.f408861m)) && oy0.f.a(Integer.valueOf(this.f408862n), Integer.valueOf(r84Var.f408862n)) && oy0.f.a(Long.valueOf(this.f408863o), Long.valueOf(r84Var.f408863o)) && oy0.f.a(Integer.valueOf(this.f408864p), Integer.valueOf(r84Var.f408864p)) && oy0.f.a(this.f408865q, r84Var.f408865q) && oy0.f.a(Integer.valueOf(this.f408866r), Integer.valueOf(r84Var.f408866r)) && oy0.f.a(Integer.valueOf(this.f408867s), Integer.valueOf(r84Var.f408867s)) && oy0.f.a(this.f408868t, r84Var.f408868t) && oy0.f.a(this.f408869u, r84Var.f408869u) && oy0.f.a(Integer.valueOf(this.f408870v), Integer.valueOf(r84Var.f408870v)) && oy0.f.a(this.f408871w, r84Var.f408871w) && oy0.f.a(this.f408872x, r84Var.f408872x) && oy0.f.a(this.f408873y, r84Var.f408873y) && oy0.f.a(this.f408874z, r84Var.f408874z) && oy0.f.a(this.A, r84Var.A) && oy0.f.a(this.B, r84Var.B) && oy0.f.a(this.C, r84Var.C) && oy0.f.a(Integer.valueOf(this.D), Integer.valueOf(r84Var.D)) && oy0.f.a(Long.valueOf(this.E), Long.valueOf(r84Var.E)) && oy0.f.a(this.F, r84Var.F) && oy0.f.a(Boolean.valueOf(this.G), Boolean.valueOf(r84Var.G)) && oy0.f.a(this.H, r84Var.H) && oy0.f.a(this.I, r84Var.I) && oy0.f.a(this.f408854J, r84Var.f408854J) && oy0.f.a(this.K, r84Var.K) && oy0.f.a(this.L, r84Var.L) && oy0.f.a(Integer.valueOf(this.M), Integer.valueOf(r84Var.M)) && oy0.f.a(this.N, r84Var.N) && oy0.f.a(Integer.valueOf(this.P), Integer.valueOf(r84Var.P)) && oy0.f.a(this.Q, r84Var.Q) && oy0.f.a(Integer.valueOf(this.R), Integer.valueOf(r84Var.R)) && oy0.f.a(Boolean.valueOf(this.S), Boolean.valueOf(r84Var.S));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.Q;
        LinkedList linkedList2 = this.N;
        LinkedList linkedList3 = this.f408874z;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f408855d);
            aVar.e(2, this.f408856e);
            aVar.e(3, this.f408857f);
            String str = this.f408858g;
            if (str != null) {
                aVar.j(4, str);
            }
            aVar.g(5, 8, this.f408859h);
            aVar.g(6, 8, this.f408860i);
            aVar.e(7, this.f408861m);
            aVar.e(8, this.f408862n);
            aVar.h(9, this.f408863o);
            aVar.e(10, this.f408864p);
            aVar.g(11, 3, this.f408865q);
            aVar.e(12, this.f408866r);
            aVar.e(13, this.f408867s);
            String str2 = this.f408868t;
            if (str2 != null) {
                aVar.j(14, str2);
            }
            String str3 = this.f408869u;
            if (str3 != null) {
                aVar.j(15, str3);
            }
            aVar.e(16, this.f408870v);
            aVar.g(17, 8, this.f408871w);
            cx5 cx5Var = this.f408872x;
            if (cx5Var != null) {
                aVar.i(18, cx5Var.computeSize());
                this.f408872x.writeFields(aVar);
            }
            String str4 = this.f408873y;
            if (str4 != null) {
                aVar.j(19, str4);
            }
            aVar.g(20, 8, linkedList3);
            String str5 = this.A;
            if (str5 != null) {
                aVar.j(21, str5);
            }
            String str6 = this.B;
            if (str6 != null) {
                aVar.j(22, str6);
            }
            String str7 = this.C;
            if (str7 != null) {
                aVar.j(23, str7);
            }
            aVar.e(24, this.D);
            aVar.h(25, this.E);
            String str8 = this.F;
            if (str8 != null) {
                aVar.j(26, str8);
            }
            aVar.a(27, this.G);
            yu5 yu5Var = this.H;
            if (yu5Var != null) {
                aVar.i(28, yu5Var.computeSize());
                this.H.writeFields(aVar);
            }
            xp4 xp4Var = this.I;
            if (xp4Var != null) {
                aVar.i(29, xp4Var.computeSize());
                this.I.writeFields(aVar);
            }
            aVar.g(30, 8, this.f408854J);
            String str9 = this.K;
            if (str9 != null) {
                aVar.j(31, str9);
            }
            String str10 = this.L;
            if (str10 != null) {
                aVar.j(32, str10);
            }
            aVar.e(33, this.M);
            aVar.g(34, 2, linkedList2);
            aVar.e(35, this.P);
            aVar.g(36, 2, linkedList);
            aVar.e(37, this.R);
            aVar.a(38, this.S);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f408855d) + 0 + gl5.a.e(2, this.f408856e) + gl5.a.e(3, this.f408857f);
            String str11 = this.f408858g;
            if (str11 != null) {
                iE += gl5.a.j(4, str11);
            }
            int iG = iE + gl5.a.g(5, 8, this.f408859h) + gl5.a.g(6, 8, this.f408860i) + gl5.a.e(7, this.f408861m) + gl5.a.e(8, this.f408862n) + gl5.a.h(9, this.f408863o) + gl5.a.e(10, this.f408864p) + gl5.a.g(11, 3, this.f408865q) + gl5.a.e(12, this.f408866r) + gl5.a.e(13, this.f408867s);
            String str12 = this.f408868t;
            if (str12 != null) {
                iG += gl5.a.j(14, str12);
            }
            String str13 = this.f408869u;
            if (str13 != null) {
                iG += gl5.a.j(15, str13);
            }
            int iE2 = iG + gl5.a.e(16, this.f408870v) + gl5.a.g(17, 8, this.f408871w);
            cx5 cx5Var2 = this.f408872x;
            if (cx5Var2 != null) {
                iE2 += gl5.a.i(18, cx5Var2.computeSize());
            }
            String str14 = this.f408873y;
            if (str14 != null) {
                iE2 += gl5.a.j(19, str14);
            }
            int iG2 = iE2 + gl5.a.g(20, 8, linkedList3);
            String str15 = this.A;
            if (str15 != null) {
                iG2 += gl5.a.j(21, str15);
            }
            String str16 = this.B;
            if (str16 != null) {
                iG2 += gl5.a.j(22, str16);
            }
            String str17 = this.C;
            if (str17 != null) {
                iG2 += gl5.a.j(23, str17);
            }
            int iE3 = iG2 + gl5.a.e(24, this.D) + gl5.a.h(25, this.E);
            String str18 = this.F;
            if (str18 != null) {
                iE3 += gl5.a.j(26, str18);
            }
            int iA = iE3 + gl5.a.a(27, this.G);
            yu5 yu5Var2 = this.H;
            if (yu5Var2 != null) {
                iA += gl5.a.i(28, yu5Var2.computeSize());
            }
            xp4 xp4Var2 = this.I;
            if (xp4Var2 != null) {
                iA += gl5.a.i(29, xp4Var2.computeSize());
            }
            int iG3 = iA + gl5.a.g(30, 8, this.f408854J);
            String str19 = this.K;
            if (str19 != null) {
                iG3 += gl5.a.j(31, str19);
            }
            String str20 = this.L;
            if (str20 != null) {
                iG3 += gl5.a.j(32, str20);
            }
            return iG3 + gl5.a.e(33, this.M) + gl5.a.g(34, 2, linkedList2) + gl5.a.e(35, this.P) + gl5.a.g(36, 2, linkedList) + gl5.a.e(37, this.R) + gl5.a.a(38, this.S);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f408859h.clear();
            this.f408860i.clear();
            this.f408865q.clear();
            this.f408871w.clear();
            linkedList3.clear();
            this.f408854J.clear();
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
        r84 r84Var = (r84) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                r84Var.f408855d = aVar3.g(iIntValue);
                return 0;
            case 2:
                r84Var.f408856e = aVar3.g(iIntValue);
                return 0;
            case 3:
                r84Var.f408857f = aVar3.g(iIntValue);
                return 0;
            case 4:
                r84Var.f408858g = aVar3.k(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    j14 j14Var = new j14();
                    if (bArr2 != null && bArr2.length > 0) {
                        j14Var.parseFrom(bArr2);
                    }
                    r84Var.f408859h.add(j14Var);
                }
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    ly5 ly5Var = new ly5();
                    if (bArr3 != null && bArr3.length > 0) {
                        ly5Var.parseFrom(bArr3);
                    }
                    r84Var.f408860i.add(ly5Var);
                }
                return 0;
            case 7:
                r84Var.f408861m = aVar3.g(iIntValue);
                return 0;
            case 8:
                r84Var.f408862n = aVar3.g(iIntValue);
                return 0;
            case 9:
                r84Var.f408863o = aVar3.i(iIntValue);
                return 0;
            case 10:
                r84Var.f408864p = aVar3.g(iIntValue);
                return 0;
            case 11:
                r84Var.f408865q.add(Long.valueOf(aVar3.i(iIntValue)));
                return 0;
            case 12:
                r84Var.f408866r = aVar3.g(iIntValue);
                return 0;
            case 13:
                r84Var.f408867s = aVar3.g(iIntValue);
                return 0;
            case 14:
                r84Var.f408868t = aVar3.k(iIntValue);
                return 0;
            case 15:
                r84Var.f408869u = aVar3.k(iIntValue);
                return 0;
            case 16:
                r84Var.f408870v = aVar3.g(iIntValue);
                return 0;
            case 17:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    oh5 oh5Var = new oh5();
                    if (bArr4 != null && bArr4.length > 0) {
                        oh5Var.b(bArr4);
                    }
                    r84Var.f408871w.add(oh5Var);
                }
                return 0;
            case 18:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
                    cx5 cx5Var3 = new cx5();
                    if (bArr5 != null && bArr5.length > 0) {
                        cx5Var3.parseFrom(bArr5);
                    }
                    r84Var.f408872x = cx5Var3;
                }
                return 0;
            case 19:
                r84Var.f408873y = aVar3.k(iIntValue);
                return 0;
            case 20:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i27);
                    ix5 ix5Var = new ix5();
                    if (bArr6 != null && bArr6.length > 0) {
                        ix5Var.parseFrom(bArr6);
                    }
                    r84Var.f408874z.add(ix5Var);
                }
                return 0;
            case 21:
                r84Var.A = aVar3.k(iIntValue);
                return 0;
            case 22:
                r84Var.B = aVar3.k(iIntValue);
                return 0;
            case 23:
                r84Var.C = aVar3.k(iIntValue);
                return 0;
            case 24:
                r84Var.D = aVar3.g(iIntValue);
                return 0;
            case 25:
                r84Var.E = aVar3.i(iIntValue);
                return 0;
            case 26:
                r84Var.F = aVar3.k(iIntValue);
                return 0;
            case 27:
                r84Var.G = aVar3.c(iIntValue);
                return 0;
            case 28:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i28);
                    yu5 yu5Var3 = new yu5();
                    if (bArr7 != null && bArr7.length > 0) {
                        yu5Var3.parseFrom(bArr7);
                    }
                    r84Var.H = yu5Var3;
                }
                return 0;
            case 29:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr8 = (byte[]) linkedListJ7.get(i29);
                    xp4 xp4Var3 = new xp4();
                    if (bArr8 != null && bArr8.length > 0) {
                        xp4Var3.parseFrom(bArr8);
                    }
                    r84Var.I = xp4Var3;
                }
                return 0;
            case 30:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i36 = 0; i36 < size8; i36++) {
                    byte[] bArr9 = (byte[]) linkedListJ8.get(i36);
                    oh5 oh5Var2 = new oh5();
                    if (bArr9 != null && bArr9.length > 0) {
                        oh5Var2.b(bArr9);
                    }
                    r84Var.f408854J.add(oh5Var2);
                }
                return 0;
            case 31:
                r84Var.K = aVar3.k(iIntValue);
                return 0;
            case 32:
                r84Var.L = aVar3.k(iIntValue);
                return 0;
            case 33:
                r84Var.M = aVar3.g(iIntValue);
                return 0;
            case 34:
                r84Var.N.add(Integer.valueOf(aVar3.g(iIntValue)));
                return 0;
            case 35:
                r84Var.P = aVar3.g(iIntValue);
                return 0;
            case 36:
                r84Var.Q.add(Integer.valueOf(aVar3.g(iIntValue)));
                return 0;
            case 37:
                r84Var.R = aVar3.g(iIntValue);
                return 0;
            case 38:
                r84Var.S = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
