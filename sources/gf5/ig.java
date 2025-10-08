package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ig extends com.tencent.mm.protobuf.f {
    public String A;
    public long B;
    public kg C;
    public String D;
    public xd E;
    public boolean F;
    public boolean G;
    public gg I;

    /* renamed from: J */
    public q3 f241012J;
    public int K;
    public dg L;
    public boolean M;
    public v0 N;

    /* renamed from: d */
    public String f241013d;

    /* renamed from: e */
    public int f241014e;

    /* renamed from: f */
    public String f241015f;

    /* renamed from: g */
    public String f241016g;

    /* renamed from: h */
    public String f241017h;

    /* renamed from: i */
    public String f241018i;

    /* renamed from: m */
    public String f241019m;

    /* renamed from: n */
    public String f241020n;

    /* renamed from: o */
    public String f241021o;

    /* renamed from: p */
    public float f241022p;

    /* renamed from: q */
    public int f241023q;

    /* renamed from: r */
    public int f241024r;

    /* renamed from: s */
    public int f241025s;

    /* renamed from: t */
    public String f241026t;

    /* renamed from: u */
    public String f241027u;

    /* renamed from: v */
    public com.tencent.mm.protobuf.g f241028v;

    /* renamed from: w */
    public int f241029w;

    /* renamed from: x */
    public String f241030x;

    /* renamed from: y */
    public String f241031y;

    /* renamed from: z */
    public String f241032z;
    public final LinkedList H = new LinkedList();
    public final boolean[] P = new boolean[37];

    static {
        new ig();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public ig parseFrom(byte[] bArr) {
        return (ig) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ig)) {
            return false;
        }
        ig igVar = (ig) fVar;
        return oy0.f.a(this.f241013d, igVar.f241013d) && oy0.f.a(Integer.valueOf(this.f241014e), Integer.valueOf(igVar.f241014e)) && oy0.f.a(this.f241015f, igVar.f241015f) && oy0.f.a(this.f241016g, igVar.f241016g) && oy0.f.a(this.f241017h, igVar.f241017h) && oy0.f.a(this.f241018i, igVar.f241018i) && oy0.f.a(this.f241019m, igVar.f241019m) && oy0.f.a(this.f241020n, igVar.f241020n) && oy0.f.a(this.f241021o, igVar.f241021o) && oy0.f.a(Float.valueOf(this.f241022p), Float.valueOf(igVar.f241022p)) && oy0.f.a(Integer.valueOf(this.f241023q), Integer.valueOf(igVar.f241023q)) && oy0.f.a(Integer.valueOf(this.f241024r), Integer.valueOf(igVar.f241024r)) && oy0.f.a(Integer.valueOf(this.f241025s), Integer.valueOf(igVar.f241025s)) && oy0.f.a(this.f241026t, igVar.f241026t) && oy0.f.a(this.f241027u, igVar.f241027u) && oy0.f.a(this.f241028v, igVar.f241028v) && oy0.f.a(Integer.valueOf(this.f241029w), Integer.valueOf(igVar.f241029w)) && oy0.f.a(this.f241030x, igVar.f241030x) && oy0.f.a(this.f241031y, igVar.f241031y) && oy0.f.a(this.f241032z, igVar.f241032z) && oy0.f.a(this.A, igVar.A) && oy0.f.a(Long.valueOf(this.B), Long.valueOf(igVar.B)) && oy0.f.a(this.C, igVar.C) && oy0.f.a(this.D, igVar.D) && oy0.f.a(this.E, igVar.E) && oy0.f.a(Boolean.valueOf(this.F), Boolean.valueOf(igVar.F)) && oy0.f.a(Boolean.valueOf(this.G), Boolean.valueOf(igVar.G)) && oy0.f.a(this.H, igVar.H) && oy0.f.a(this.I, igVar.I) && oy0.f.a(this.f241012J, igVar.f241012J) && oy0.f.a(Integer.valueOf(this.K), Integer.valueOf(igVar.K)) && oy0.f.a(this.L, igVar.L) && oy0.f.a(Boolean.valueOf(this.M), Boolean.valueOf(igVar.M)) && oy0.f.a(this.N, igVar.N);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ig();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iA = 0;
        boolean[] zArr = this.P;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f241013d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.e(2, this.f241014e);
            }
            String str2 = this.f241015f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            String str3 = this.f241016g;
            if (str3 != null && zArr[4]) {
                aVar.j(4, str3);
            }
            String str4 = this.f241017h;
            if (str4 != null && zArr[5]) {
                aVar.j(5, str4);
            }
            String str5 = this.f241018i;
            if (str5 != null && zArr[6]) {
                aVar.j(6, str5);
            }
            String str6 = this.f241019m;
            if (str6 != null && zArr[7]) {
                aVar.j(7, str6);
            }
            String str7 = this.f241020n;
            if (str7 != null && zArr[8]) {
                aVar.j(8, str7);
            }
            String str8 = this.f241021o;
            if (str8 != null && zArr[9]) {
                aVar.j(9, str8);
            }
            if (zArr[10]) {
                aVar.d(10, this.f241022p);
            }
            if (zArr[11]) {
                aVar.e(11, this.f241023q);
            }
            if (zArr[12]) {
                aVar.e(12, this.f241024r);
            }
            if (zArr[13]) {
                aVar.e(13, this.f241025s);
            }
            String str9 = this.f241026t;
            if (str9 != null && zArr[14]) {
                aVar.j(14, str9);
            }
            String str10 = this.f241027u;
            if (str10 != null && zArr[15]) {
                aVar.j(15, str10);
            }
            com.tencent.mm.protobuf.g gVar = this.f241028v;
            if (gVar != null && zArr[16]) {
                aVar.b(16, gVar);
            }
            if (zArr[17]) {
                aVar.e(17, this.f241029w);
            }
            String str11 = this.f241030x;
            if (str11 != null && zArr[18]) {
                aVar.j(18, str11);
            }
            String str12 = this.f241031y;
            if (str12 != null && zArr[19]) {
                aVar.j(19, str12);
            }
            String str13 = this.f241032z;
            if (str13 != null && zArr[21]) {
                aVar.j(21, str13);
            }
            String str14 = this.A;
            if (str14 != null && zArr[22]) {
                aVar.j(22, str14);
            }
            if (zArr[23]) {
                aVar.h(23, this.B);
            }
            kg kgVar = this.C;
            if (kgVar != null && zArr[24]) {
                aVar.i(24, kgVar.computeSize());
                this.C.writeFields(aVar);
            }
            String str15 = this.D;
            if (str15 != null && zArr[25]) {
                aVar.j(25, str15);
            }
            xd xdVar = this.E;
            if (xdVar != null && zArr[26]) {
                aVar.i(26, xdVar.computeSize());
                this.E.writeFields(aVar);
            }
            if (zArr[27]) {
                aVar.a(27, this.F);
            }
            if (zArr[28]) {
                aVar.a(28, this.G);
            }
            aVar.g(29, 8, this.H);
            gg ggVar = this.I;
            if (ggVar != null && zArr[30]) {
                aVar.i(30, ggVar.computeSize());
                this.I.writeFields(aVar);
            }
            q3 q3Var = this.f241012J;
            if (q3Var != null && zArr[31]) {
                aVar.i(31, q3Var.computeSize());
                this.f241012J.writeFields(aVar);
            }
            if (zArr[32]) {
                aVar.e(32, this.K);
            }
            dg dgVar = this.L;
            if (dgVar != null && zArr[33]) {
                aVar.i(33, dgVar.computeSize());
                this.L.writeFields(aVar);
            }
            if (zArr[34]) {
                aVar.a(34, this.M);
            }
            v0 v0Var = this.N;
            if (v0Var != null && zArr[36]) {
                aVar.i(36, v0Var.computeSize());
                this.N.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str16 = this.f241013d;
            if (str16 != null && zArr[1]) {
                iA = gl5.a.j(1, str16) + 0;
            }
            if (zArr[2]) {
                iA += gl5.a.e(2, this.f241014e);
            }
            String str17 = this.f241015f;
            if (str17 != null && zArr[3]) {
                iA += gl5.a.j(3, str17);
            }
            String str18 = this.f241016g;
            if (str18 != null && zArr[4]) {
                iA += gl5.a.j(4, str18);
            }
            String str19 = this.f241017h;
            if (str19 != null && zArr[5]) {
                iA += gl5.a.j(5, str19);
            }
            String str20 = this.f241018i;
            if (str20 != null && zArr[6]) {
                iA += gl5.a.j(6, str20);
            }
            String str21 = this.f241019m;
            if (str21 != null && zArr[7]) {
                iA += gl5.a.j(7, str21);
            }
            String str22 = this.f241020n;
            if (str22 != null && zArr[8]) {
                iA += gl5.a.j(8, str22);
            }
            String str23 = this.f241021o;
            if (str23 != null && zArr[9]) {
                iA += gl5.a.j(9, str23);
            }
            if (zArr[10]) {
                iA += gl5.a.d(10, this.f241022p);
            }
            if (zArr[11]) {
                iA += gl5.a.e(11, this.f241023q);
            }
            if (zArr[12]) {
                iA += gl5.a.e(12, this.f241024r);
            }
            if (zArr[13]) {
                iA += gl5.a.e(13, this.f241025s);
            }
            String str24 = this.f241026t;
            if (str24 != null && zArr[14]) {
                iA += gl5.a.j(14, str24);
            }
            String str25 = this.f241027u;
            if (str25 != null && zArr[15]) {
                iA += gl5.a.j(15, str25);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f241028v;
            if (gVar2 != null && zArr[16]) {
                iA += gl5.a.b(16, gVar2);
            }
            if (zArr[17]) {
                iA += gl5.a.e(17, this.f241029w);
            }
            String str26 = this.f241030x;
            if (str26 != null && zArr[18]) {
                iA += gl5.a.j(18, str26);
            }
            String str27 = this.f241031y;
            if (str27 != null && zArr[19]) {
                iA += gl5.a.j(19, str27);
            }
            String str28 = this.f241032z;
            if (str28 != null && zArr[21]) {
                iA += gl5.a.j(21, str28);
            }
            String str29 = this.A;
            if (str29 != null && zArr[22]) {
                iA += gl5.a.j(22, str29);
            }
            if (zArr[23]) {
                iA += gl5.a.h(23, this.B);
            }
            kg kgVar2 = this.C;
            if (kgVar2 != null && zArr[24]) {
                iA += gl5.a.i(24, kgVar2.computeSize());
            }
            String str30 = this.D;
            if (str30 != null && zArr[25]) {
                iA += gl5.a.j(25, str30);
            }
            xd xdVar2 = this.E;
            if (xdVar2 != null && zArr[26]) {
                iA += gl5.a.i(26, xdVar2.computeSize());
            }
            if (zArr[27]) {
                iA += gl5.a.a(27, this.F);
            }
            if (zArr[28]) {
                iA += gl5.a.a(28, this.G);
            }
            int iG = iA + gl5.a.g(29, 8, this.H);
            gg ggVar2 = this.I;
            if (ggVar2 != null && zArr[30]) {
                iG += gl5.a.i(30, ggVar2.computeSize());
            }
            q3 q3Var2 = this.f241012J;
            if (q3Var2 != null && zArr[31]) {
                iG += gl5.a.i(31, q3Var2.computeSize());
            }
            if (zArr[32]) {
                iG += gl5.a.e(32, this.K);
            }
            dg dgVar2 = this.L;
            if (dgVar2 != null && zArr[33]) {
                iG += gl5.a.i(33, dgVar2.computeSize());
            }
            if (zArr[34]) {
                iG += gl5.a.a(34, this.M);
            }
            v0 v0Var2 = this.N;
            return (v0Var2 == null || !zArr[36]) ? iG : iG + gl5.a.i(36, v0Var2.computeSize());
        }
        if (i16 == 2) {
            this.H.clear();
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                this.f241013d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f241014e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f241015f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f241016g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f241017h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f241018i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f241019m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f241020n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f241021o = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f241022p = aVar3.f(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f241023q = aVar3.g(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f241024r = aVar3.g(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f241025s = aVar3.g(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f241026t = aVar3.k(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f241027u = aVar3.k(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                this.f241028v = aVar3.d(iIntValue);
                zArr[16] = true;
                return 0;
            case 17:
                this.f241029w = aVar3.g(iIntValue);
                zArr[17] = true;
                return 0;
            case 18:
                this.f241030x = aVar3.k(iIntValue);
                zArr[18] = true;
                return 0;
            case 19:
                this.f241031y = aVar3.k(iIntValue);
                zArr[19] = true;
                return 0;
            case 20:
            case 35:
            default:
                return -1;
            case 21:
                this.f241032z = aVar3.k(iIntValue);
                zArr[21] = true;
                return 0;
            case 22:
                this.A = aVar3.k(iIntValue);
                zArr[22] = true;
                return 0;
            case 23:
                this.B = aVar3.i(iIntValue);
                zArr[23] = true;
                return 0;
            case 24:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    kg kgVar3 = new kg();
                    if (bArr != null && bArr.length > 0) {
                        kgVar3.parseFrom(bArr);
                    }
                    this.C = kgVar3;
                }
                zArr[24] = true;
                return 0;
            case 25:
                this.D = aVar3.k(iIntValue);
                zArr[25] = true;
                return 0;
            case 26:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    xd xdVar3 = new xd();
                    if (bArr2 != null && bArr2.length > 0) {
                        xdVar3.parseFrom(bArr2);
                    }
                    this.E = xdVar3;
                }
                zArr[26] = true;
                return 0;
            case 27:
                this.F = aVar3.c(iIntValue);
                zArr[27] = true;
                return 0;
            case 28:
                this.G = aVar3.c(iIntValue);
                zArr[28] = true;
                return 0;
            case 29:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    eg egVar = new eg();
                    if (bArr3 != null && bArr3.length > 0) {
                        egVar.parseFrom(bArr3);
                    }
                    this.H.add(egVar);
                }
                zArr[29] = true;
                return 0;
            case 30:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    gg ggVar3 = new gg();
                    if (bArr4 != null && bArr4.length > 0) {
                        ggVar3.parseFrom(bArr4);
                    }
                    this.I = ggVar3;
                }
                zArr[30] = true;
                return 0;
            case 31:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    q3 q3Var3 = new q3();
                    if (bArr5 != null && bArr5.length > 0) {
                        q3Var3.parseFrom(bArr5);
                    }
                    this.f241012J = q3Var3;
                }
                zArr[31] = true;
                return 0;
            case 32:
                this.K = aVar3.g(iIntValue);
                zArr[32] = true;
                return 0;
            case 33:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i28);
                    dg dgVar3 = new dg();
                    if (bArr6 != null && bArr6.length > 0) {
                        dgVar3.parseFrom(bArr6);
                    }
                    this.L = dgVar3;
                }
                zArr[33] = true;
                return 0;
            case 34:
                this.M = aVar3.c(iIntValue);
                zArr[34] = true;
                return 0;
            case 36:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i29);
                    v0 v0Var3 = new v0();
                    if (bArr7 != null && bArr7.length > 0) {
                        v0Var3.parseFrom(bArr7);
                    }
                    this.N = v0Var3;
                }
                zArr[36] = true;
                return 0;
        }
    }
}
