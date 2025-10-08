package gf5;

import com.tencent.mm.opensdk.constants.ConstantsAPI;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class f9 extends com.tencent.mm.protobuf.f {
    public String A;
    public i9 B;
    public int C;
    public int D;
    public String E;
    public String F;
    public int G;
    public int H;
    public hb I;
    public String K;
    public int L;
    public b M;
    public int P;
    public int Q;
    public int R;
    public long S;
    public long T;
    public g9 U;
    public m9 V;

    /* renamed from: d */
    public String f239886d;

    /* renamed from: e */
    public String f239887e;

    /* renamed from: f */
    public String f239888f;

    /* renamed from: g */
    public long f239889g;

    /* renamed from: h */
    public String f239890h;

    /* renamed from: i */
    public int f239891i;

    /* renamed from: m */
    public int f239892m;

    /* renamed from: n */
    public u7 f239893n;

    /* renamed from: o */
    public String f239894o;

    /* renamed from: p */
    public int f239895p;

    /* renamed from: q */
    public int f239896q;

    /* renamed from: r */
    public h9 f239897r;

    /* renamed from: s */
    public int f239898s;

    /* renamed from: t */
    public mn f239899t;

    /* renamed from: u */
    public int f239900u;

    /* renamed from: v */
    public j9 f239901v;

    /* renamed from: w */
    public int f239902w;

    /* renamed from: x */
    public String f239903x;

    /* renamed from: y */
    public int f239904y;

    /* renamed from: z */
    public sh f239905z;

    /* renamed from: J */
    public final LinkedList f239885J = new LinkedList();
    public final LinkedList N = new LinkedList();
    public final boolean[] W = new boolean[45];

    static {
        new f9();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public f9 parseFrom(byte[] bArr) {
        return (f9) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f9)) {
            return false;
        }
        f9 f9Var = (f9) fVar;
        return oy0.f.a(this.f239886d, f9Var.f239886d) && oy0.f.a(this.f239887e, f9Var.f239887e) && oy0.f.a(this.f239888f, f9Var.f239888f) && oy0.f.a(Long.valueOf(this.f239889g), Long.valueOf(f9Var.f239889g)) && oy0.f.a(this.f239890h, f9Var.f239890h) && oy0.f.a(Integer.valueOf(this.f239891i), Integer.valueOf(f9Var.f239891i)) && oy0.f.a(Integer.valueOf(this.f239892m), Integer.valueOf(f9Var.f239892m)) && oy0.f.a(this.f239893n, f9Var.f239893n) && oy0.f.a(this.f239894o, f9Var.f239894o) && oy0.f.a(Integer.valueOf(this.f239895p), Integer.valueOf(f9Var.f239895p)) && oy0.f.a(Integer.valueOf(this.f239896q), Integer.valueOf(f9Var.f239896q)) && oy0.f.a(this.f239897r, f9Var.f239897r) && oy0.f.a(Integer.valueOf(this.f239898s), Integer.valueOf(f9Var.f239898s)) && oy0.f.a(this.f239899t, f9Var.f239899t) && oy0.f.a(Integer.valueOf(this.f239900u), Integer.valueOf(f9Var.f239900u)) && oy0.f.a(this.f239901v, f9Var.f239901v) && oy0.f.a(Integer.valueOf(this.f239902w), Integer.valueOf(f9Var.f239902w)) && oy0.f.a(this.f239903x, f9Var.f239903x) && oy0.f.a(Integer.valueOf(this.f239904y), Integer.valueOf(f9Var.f239904y)) && oy0.f.a(this.f239905z, f9Var.f239905z) && oy0.f.a(this.A, f9Var.A) && oy0.f.a(this.B, f9Var.B) && oy0.f.a(Integer.valueOf(this.C), Integer.valueOf(f9Var.C)) && oy0.f.a(Integer.valueOf(this.D), Integer.valueOf(f9Var.D)) && oy0.f.a(this.E, f9Var.E) && oy0.f.a(this.F, f9Var.F) && oy0.f.a(Integer.valueOf(this.G), Integer.valueOf(f9Var.G)) && oy0.f.a(Integer.valueOf(this.H), Integer.valueOf(f9Var.H)) && oy0.f.a(this.I, f9Var.I) && oy0.f.a(this.f239885J, f9Var.f239885J) && oy0.f.a(this.K, f9Var.K) && oy0.f.a(Integer.valueOf(this.L), Integer.valueOf(f9Var.L)) && oy0.f.a(this.M, f9Var.M) && oy0.f.a(this.N, f9Var.N) && oy0.f.a(Integer.valueOf(this.P), Integer.valueOf(f9Var.P)) && oy0.f.a(Integer.valueOf(this.Q), Integer.valueOf(f9Var.Q)) && oy0.f.a(Integer.valueOf(this.R), Integer.valueOf(f9Var.R)) && oy0.f.a(Long.valueOf(this.S), Long.valueOf(f9Var.S)) && oy0.f.a(Long.valueOf(this.T), Long.valueOf(f9Var.T)) && oy0.f.a(this.U, f9Var.U) && oy0.f.a(this.V, f9Var.V);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new f9();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int i17 = 0;
        boolean[] zArr = this.W;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f239886d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f239887e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f239888f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            if (zArr[4]) {
                aVar.h(4, this.f239889g);
            }
            String str4 = this.f239890h;
            if (str4 != null && zArr[5]) {
                aVar.j(5, str4);
            }
            if (zArr[6]) {
                aVar.f(6, this.f239891i);
            }
            if (zArr[7]) {
                aVar.f(7, this.f239892m);
            }
            u7 u7Var = this.f239893n;
            if (u7Var != null && zArr[8]) {
                aVar.i(8, u7Var.computeSize());
                this.f239893n.writeFields(aVar);
            }
            String str5 = this.f239894o;
            if (str5 != null && zArr[9]) {
                aVar.j(9, str5);
            }
            if (zArr[10]) {
                aVar.f(10, this.f239895p);
            }
            if (zArr[11]) {
                aVar.f(11, this.f239896q);
            }
            h9 h9Var = this.f239897r;
            if (h9Var != null && zArr[12]) {
                aVar.i(12, h9Var.computeSize());
                this.f239897r.writeFields(aVar);
            }
            if (zArr[13]) {
                aVar.f(13, this.f239898s);
            }
            mn mnVar = this.f239899t;
            if (mnVar != null && zArr[14]) {
                aVar.i(14, mnVar.computeSize());
                this.f239899t.writeFields(aVar);
            }
            if (zArr[15]) {
                aVar.f(15, this.f239900u);
            }
            j9 j9Var = this.f239901v;
            if (j9Var != null && zArr[16]) {
                aVar.i(16, j9Var.computeSize());
                this.f239901v.writeFields(aVar);
            }
            if (zArr[17]) {
                aVar.f(17, this.f239902w);
            }
            String str6 = this.f239903x;
            if (str6 != null && zArr[18]) {
                aVar.j(18, str6);
            }
            if (zArr[19]) {
                aVar.f(19, this.f239904y);
            }
            sh shVar = this.f239905z;
            if (shVar != null && zArr[20]) {
                aVar.i(20, shVar.computeSize());
                this.f239905z.writeFields(aVar);
            }
            String str7 = this.A;
            if (str7 != null && zArr[21]) {
                aVar.j(21, str7);
            }
            i9 i9Var = this.B;
            if (i9Var != null && zArr[22]) {
                aVar.i(22, i9Var.computeSize());
                this.B.writeFields(aVar);
            }
            if (zArr[23]) {
                aVar.f(23, this.C);
            }
            if (zArr[24]) {
                aVar.f(24, this.D);
            }
            String str8 = this.E;
            if (str8 != null && zArr[25]) {
                aVar.j(25, str8);
            }
            String str9 = this.F;
            if (str9 != null && zArr[26]) {
                aVar.j(26, str9);
            }
            if (zArr[27]) {
                aVar.f(27, this.G);
            }
            if (zArr[28]) {
                aVar.f(28, this.H);
            }
            hb hbVar = this.I;
            if (hbVar != null && zArr[29]) {
                aVar.i(29, hbVar.computeSize());
                this.I.writeFields(aVar);
            }
            aVar.g(30, 8, this.f239885J);
            String str10 = this.K;
            if (str10 != null && zArr[31]) {
                aVar.j(31, str10);
            }
            if (zArr[32]) {
                aVar.f(32, this.L);
            }
            b bVar = this.M;
            if (bVar != null && zArr[33]) {
                aVar.i(33, bVar.computeSize());
                this.M.writeFields(aVar);
            }
            aVar.g(34, 8, this.N);
            if (zArr[35]) {
                aVar.f(35, this.P);
            }
            if (zArr[36]) {
                aVar.f(36, this.Q);
            }
            if (zArr[37]) {
                aVar.f(37, this.R);
            }
            if (zArr[38]) {
                aVar.h(38, this.S);
            }
            if (zArr[40]) {
                aVar.h(40, this.T);
            }
            g9 g9Var = this.U;
            if (g9Var != null && zArr[43]) {
                aVar.i(43, g9Var.computeSize());
                this.U.writeFields(aVar);
            }
            m9 m9Var = this.V;
            if (m9Var != null && zArr[44]) {
                aVar.i(44, m9Var.computeSize());
                this.V.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str11 = this.f239886d;
            if (str11 != null && zArr[1]) {
                i17 = gl5.a.j(1, str11) + 0;
            }
            String str12 = this.f239887e;
            if (str12 != null && zArr[2]) {
                i17 += gl5.a.j(2, str12);
            }
            String str13 = this.f239888f;
            if (str13 != null && zArr[3]) {
                i17 += gl5.a.j(3, str13);
            }
            if (zArr[4]) {
                i17 += gl5.a.h(4, this.f239889g);
            }
            String str14 = this.f239890h;
            if (str14 != null && zArr[5]) {
                i17 += gl5.a.j(5, str14);
            }
            if (zArr[6]) {
                i17 += gl5.a.f(6, this.f239891i);
            }
            if (zArr[7]) {
                i17 += gl5.a.f(7, this.f239892m);
            }
            u7 u7Var2 = this.f239893n;
            if (u7Var2 != null && zArr[8]) {
                i17 += gl5.a.i(8, u7Var2.computeSize());
            }
            String str15 = this.f239894o;
            if (str15 != null && zArr[9]) {
                i17 += gl5.a.j(9, str15);
            }
            if (zArr[10]) {
                i17 += gl5.a.f(10, this.f239895p);
            }
            if (zArr[11]) {
                i17 += gl5.a.f(11, this.f239896q);
            }
            h9 h9Var2 = this.f239897r;
            if (h9Var2 != null && zArr[12]) {
                i17 += gl5.a.i(12, h9Var2.computeSize());
            }
            if (zArr[13]) {
                i17 += gl5.a.f(13, this.f239898s);
            }
            mn mnVar2 = this.f239899t;
            if (mnVar2 != null && zArr[14]) {
                i17 += gl5.a.i(14, mnVar2.computeSize());
            }
            if (zArr[15]) {
                i17 += gl5.a.f(15, this.f239900u);
            }
            j9 j9Var2 = this.f239901v;
            if (j9Var2 != null && zArr[16]) {
                i17 += gl5.a.i(16, j9Var2.computeSize());
            }
            if (zArr[17]) {
                i17 += gl5.a.f(17, this.f239902w);
            }
            String str16 = this.f239903x;
            if (str16 != null && zArr[18]) {
                i17 += gl5.a.j(18, str16);
            }
            if (zArr[19]) {
                i17 += gl5.a.f(19, this.f239904y);
            }
            sh shVar2 = this.f239905z;
            if (shVar2 != null && zArr[20]) {
                i17 += gl5.a.i(20, shVar2.computeSize());
            }
            String str17 = this.A;
            if (str17 != null && zArr[21]) {
                i17 += gl5.a.j(21, str17);
            }
            i9 i9Var2 = this.B;
            if (i9Var2 != null && zArr[22]) {
                i17 += gl5.a.i(22, i9Var2.computeSize());
            }
            if (zArr[23]) {
                i17 += gl5.a.f(23, this.C);
            }
            if (zArr[24]) {
                i17 += gl5.a.f(24, this.D);
            }
            String str18 = this.E;
            if (str18 != null && zArr[25]) {
                i17 += gl5.a.j(25, str18);
            }
            String str19 = this.F;
            if (str19 != null && zArr[26]) {
                i17 += gl5.a.j(26, str19);
            }
            if (zArr[27]) {
                i17 += gl5.a.f(27, this.G);
            }
            if (zArr[28]) {
                i17 += gl5.a.f(28, this.H);
            }
            hb hbVar2 = this.I;
            if (hbVar2 != null && zArr[29]) {
                i17 += gl5.a.i(29, hbVar2.computeSize());
            }
            int iG = i17 + gl5.a.g(30, 8, this.f239885J);
            String str20 = this.K;
            if (str20 != null && zArr[31]) {
                iG += gl5.a.j(31, str20);
            }
            if (zArr[32]) {
                iG += gl5.a.f(32, this.L);
            }
            b bVar2 = this.M;
            if (bVar2 != null && zArr[33]) {
                iG += gl5.a.i(33, bVar2.computeSize());
            }
            int iG2 = iG + gl5.a.g(34, 8, this.N);
            if (zArr[35]) {
                iG2 += gl5.a.f(35, this.P);
            }
            if (zArr[36]) {
                iG2 += gl5.a.f(36, this.Q);
            }
            if (zArr[37]) {
                iG2 += gl5.a.f(37, this.R);
            }
            if (zArr[38]) {
                iG2 += gl5.a.h(38, this.S);
            }
            if (zArr[40]) {
                iG2 += gl5.a.h(40, this.T);
            }
            g9 g9Var2 = this.U;
            if (g9Var2 != null && zArr[43]) {
                iG2 += gl5.a.i(43, g9Var2.computeSize());
            }
            m9 m9Var2 = this.V;
            return (m9Var2 == null || !zArr[44]) ? iG2 : iG2 + gl5.a.i(44, m9Var2.computeSize());
        }
        if (i16 == 2) {
            this.f239885J.clear();
            this.N.clear();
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
                this.f239886d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f239887e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f239888f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f239889g = aVar3.i(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f239890h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f239891i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f239892m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    u7 u7Var3 = new u7();
                    if (bArr != null && bArr.length > 0) {
                        u7Var3.parseFrom(bArr);
                    }
                    this.f239893n = u7Var3;
                }
                zArr[8] = true;
                return 0;
            case 9:
                this.f239894o = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f239895p = aVar3.g(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f239896q = aVar3.g(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    h9 h9Var3 = new h9();
                    if (bArr2 != null && bArr2.length > 0) {
                        h9Var3.parseFrom(bArr2);
                    }
                    this.f239897r = h9Var3;
                }
                zArr[12] = true;
                return 0;
            case 13:
                this.f239898s = aVar3.g(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    mn mnVar3 = new mn();
                    if (bArr3 != null && bArr3.length > 0) {
                        mnVar3.parseFrom(bArr3);
                    }
                    this.f239899t = mnVar3;
                }
                zArr[14] = true;
                return 0;
            case 15:
                this.f239900u = aVar3.g(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    j9 j9Var3 = new j9();
                    if (bArr4 != null && bArr4.length > 0) {
                        j9Var3.parseFrom(bArr4);
                    }
                    this.f239901v = j9Var3;
                }
                zArr[16] = true;
                return 0;
            case 17:
                this.f239902w = aVar3.g(iIntValue);
                zArr[17] = true;
                return 0;
            case 18:
                this.f239903x = aVar3.k(iIntValue);
                zArr[18] = true;
                return 0;
            case 19:
                this.f239904y = aVar3.g(iIntValue);
                zArr[19] = true;
                return 0;
            case 20:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    sh shVar3 = new sh();
                    if (bArr5 != null && bArr5.length > 0) {
                        shVar3.parseFrom(bArr5);
                    }
                    this.f239905z = shVar3;
                }
                zArr[20] = true;
                return 0;
            case 21:
                this.A = aVar3.k(iIntValue);
                zArr[21] = true;
                return 0;
            case 22:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    i9 i9Var3 = new i9();
                    if (bArr6 != null && bArr6.length > 0) {
                        i9Var3.parseFrom(bArr6);
                    }
                    this.B = i9Var3;
                }
                zArr[22] = true;
                return 0;
            case 23:
                this.C = aVar3.g(iIntValue);
                zArr[23] = true;
                return 0;
            case 24:
                this.D = aVar3.g(iIntValue);
                zArr[24] = true;
                return 0;
            case 25:
                this.E = aVar3.k(iIntValue);
                zArr[25] = true;
                return 0;
            case 26:
                this.F = aVar3.k(iIntValue);
                zArr[26] = true;
                return 0;
            case 27:
                this.G = aVar3.g(iIntValue);
                zArr[27] = true;
                return 0;
            case 28:
                this.H = aVar3.g(iIntValue);
                zArr[28] = true;
                return 0;
            case 29:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i36);
                    hb hbVar3 = new hb();
                    if (bArr7 != null && bArr7.length > 0) {
                        hbVar3.parseFrom(bArr7);
                    }
                    this.I = hbVar3;
                }
                zArr[29] = true;
                return 0;
            case 30:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i37);
                    b8 b8Var = new b8();
                    if (bArr8 != null && bArr8.length > 0) {
                        b8Var.parseFrom(bArr8);
                    }
                    this.f239885J.add(b8Var);
                }
                zArr[30] = true;
                return 0;
            case 31:
                this.K = aVar3.k(iIntValue);
                zArr[31] = true;
                return 0;
            case 32:
                this.L = aVar3.g(iIntValue);
                zArr[32] = true;
                return 0;
            case 33:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i38 = 0; i38 < size9; i38++) {
                    byte[] bArr9 = (byte[]) linkedListJ9.get(i38);
                    b bVar3 = new b();
                    if (bArr9 != null && bArr9.length > 0) {
                        bVar3.parseFrom(bArr9);
                    }
                    this.M = bVar3;
                }
                zArr[33] = true;
                return 0;
            case 34:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i39 = 0; i39 < size10; i39++) {
                    byte[] bArr10 = (byte[]) linkedListJ10.get(i39);
                    xd xdVar = new xd();
                    if (bArr10 != null && bArr10.length > 0) {
                        xdVar.parseFrom(bArr10);
                    }
                    this.N.add(xdVar);
                }
                zArr[34] = true;
                return 0;
            case 35:
                this.P = aVar3.h(iIntValue);
                zArr[35] = true;
                return 0;
            case 36:
                this.Q = aVar3.h(iIntValue);
                zArr[36] = true;
                return 0;
            case 37:
                this.R = aVar3.h(iIntValue);
                zArr[37] = true;
                return 0;
            case 38:
                this.S = aVar3.i(iIntValue);
                zArr[38] = true;
                return 0;
            case 39:
            case 41:
            case 42:
            default:
                return -1;
            case 40:
                this.T = aVar3.i(iIntValue);
                zArr[40] = true;
                return 0;
            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
                LinkedList linkedListJ11 = aVar3.j(iIntValue);
                int size11 = linkedListJ11.size();
                for (int i46 = 0; i46 < size11; i46++) {
                    byte[] bArr11 = (byte[]) linkedListJ11.get(i46);
                    g9 g9Var3 = new g9();
                    if (bArr11 != null && bArr11.length > 0) {
                        g9Var3.parseFrom(bArr11);
                    }
                    this.U = g9Var3;
                }
                zArr[43] = true;
                return 0;
            case 44:
                LinkedList linkedListJ12 = aVar3.j(iIntValue);
                int size12 = linkedListJ12.size();
                for (int i47 = 0; i47 < size12; i47++) {
                    byte[] bArr12 = (byte[]) linkedListJ12.get(i47);
                    m9 m9Var3 = new m9();
                    if (bArr12 != null && bArr12.length > 0) {
                        m9Var3.parseFrom(bArr12);
                    }
                    this.V = m9Var3;
                }
                zArr[44] = true;
                return 0;
        }
    }
}
