package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class qo extends com.tencent.mm.protobuf.f {
    public int A;
    public int B;
    public xd C;
    public int D;
    public int E;
    public fq F;
    public int G;
    public int H;
    public x3 I;

    /* renamed from: J, reason: collision with root package name */
    public int f243738J;
    public int K;
    public int L;
    public zf M;
    public hi N;
    public String P;
    public ro Q;
    public final boolean[] R = new boolean[38];

    /* renamed from: d, reason: collision with root package name */
    public String f243739d;

    /* renamed from: e, reason: collision with root package name */
    public String f243740e;

    /* renamed from: f, reason: collision with root package name */
    public int f243741f;

    /* renamed from: g, reason: collision with root package name */
    public long f243742g;

    /* renamed from: h, reason: collision with root package name */
    public int f243743h;

    /* renamed from: i, reason: collision with root package name */
    public int f243744i;

    /* renamed from: m, reason: collision with root package name */
    public long f243745m;

    /* renamed from: n, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f243746n;

    /* renamed from: o, reason: collision with root package name */
    public String f243747o;

    /* renamed from: p, reason: collision with root package name */
    public int f243748p;

    /* renamed from: q, reason: collision with root package name */
    public int f243749q;

    /* renamed from: r, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f243750r;

    /* renamed from: s, reason: collision with root package name */
    public int f243751s;

    /* renamed from: t, reason: collision with root package name */
    public int f243752t;

    /* renamed from: u, reason: collision with root package name */
    public String f243753u;

    /* renamed from: v, reason: collision with root package name */
    public String f243754v;

    /* renamed from: w, reason: collision with root package name */
    public String f243755w;

    /* renamed from: x, reason: collision with root package name */
    public int f243756x;

    /* renamed from: y, reason: collision with root package name */
    public tb f243757y;

    /* renamed from: z, reason: collision with root package name */
    public int f243758z;

    static {
        new qo();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public qo parseFrom(byte[] bArr) {
        return (qo) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qo)) {
            return false;
        }
        qo qoVar = (qo) fVar;
        return oy0.f.a(this.f243739d, qoVar.f243739d) && oy0.f.a(this.f243740e, qoVar.f243740e) && oy0.f.a(Integer.valueOf(this.f243741f), Integer.valueOf(qoVar.f243741f)) && oy0.f.a(Long.valueOf(this.f243742g), Long.valueOf(qoVar.f243742g)) && oy0.f.a(Integer.valueOf(this.f243743h), Integer.valueOf(qoVar.f243743h)) && oy0.f.a(Integer.valueOf(this.f243744i), Integer.valueOf(qoVar.f243744i)) && oy0.f.a(Long.valueOf(this.f243745m), Long.valueOf(qoVar.f243745m)) && oy0.f.a(this.f243746n, qoVar.f243746n) && oy0.f.a(this.f243747o, qoVar.f243747o) && oy0.f.a(Integer.valueOf(this.f243748p), Integer.valueOf(qoVar.f243748p)) && oy0.f.a(Integer.valueOf(this.f243749q), Integer.valueOf(qoVar.f243749q)) && oy0.f.a(this.f243750r, qoVar.f243750r) && oy0.f.a(Integer.valueOf(this.f243751s), Integer.valueOf(qoVar.f243751s)) && oy0.f.a(Integer.valueOf(this.f243752t), Integer.valueOf(qoVar.f243752t)) && oy0.f.a(this.f243753u, qoVar.f243753u) && oy0.f.a(this.f243754v, qoVar.f243754v) && oy0.f.a(this.f243755w, qoVar.f243755w) && oy0.f.a(Integer.valueOf(this.f243756x), Integer.valueOf(qoVar.f243756x)) && oy0.f.a(this.f243757y, qoVar.f243757y) && oy0.f.a(Integer.valueOf(this.f243758z), Integer.valueOf(qoVar.f243758z)) && oy0.f.a(Integer.valueOf(this.A), Integer.valueOf(qoVar.A)) && oy0.f.a(Integer.valueOf(this.B), Integer.valueOf(qoVar.B)) && oy0.f.a(this.C, qoVar.C) && oy0.f.a(Integer.valueOf(this.D), Integer.valueOf(qoVar.D)) && oy0.f.a(Integer.valueOf(this.E), Integer.valueOf(qoVar.E)) && oy0.f.a(this.F, qoVar.F) && oy0.f.a(Integer.valueOf(this.G), Integer.valueOf(qoVar.G)) && oy0.f.a(Integer.valueOf(this.H), Integer.valueOf(qoVar.H)) && oy0.f.a(this.I, qoVar.I) && oy0.f.a(Integer.valueOf(this.f243738J), Integer.valueOf(qoVar.f243738J)) && oy0.f.a(Integer.valueOf(this.K), Integer.valueOf(qoVar.K)) && oy0.f.a(Integer.valueOf(this.L), Integer.valueOf(qoVar.L)) && oy0.f.a(this.M, qoVar.M) && oy0.f.a(this.N, qoVar.N) && oy0.f.a(this.P, qoVar.P) && oy0.f.a(this.Q, qoVar.Q);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new qo();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.R;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f243739d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f243740e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            if (zArr[3]) {
                aVar.e(3, this.f243741f);
            }
            if (zArr[4]) {
                aVar.h(4, this.f243742g);
            }
            if (zArr[5]) {
                aVar.e(5, this.f243743h);
            }
            if (zArr[6]) {
                aVar.e(6, this.f243744i);
            }
            if (zArr[7]) {
                aVar.h(7, this.f243745m);
            }
            com.tencent.mm.protobuf.g gVar = this.f243746n;
            if (gVar != null && zArr[8]) {
                aVar.b(8, gVar);
            }
            String str3 = this.f243747o;
            if (str3 != null && zArr[9]) {
                aVar.j(9, str3);
            }
            if (zArr[10]) {
                aVar.e(10, this.f243748p);
            }
            if (zArr[11]) {
                aVar.e(11, this.f243749q);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f243750r;
            if (gVar2 != null && zArr[12]) {
                aVar.b(12, gVar2);
            }
            if (zArr[13]) {
                aVar.e(13, this.f243751s);
            }
            if (zArr[14]) {
                aVar.e(14, this.f243752t);
            }
            String str4 = this.f243753u;
            if (str4 != null && zArr[15]) {
                aVar.j(15, str4);
            }
            String str5 = this.f243754v;
            if (str5 != null && zArr[16]) {
                aVar.j(16, str5);
            }
            String str6 = this.f243755w;
            if (str6 != null && zArr[17]) {
                aVar.j(17, str6);
            }
            if (zArr[18]) {
                aVar.e(18, this.f243756x);
            }
            tb tbVar = this.f243757y;
            if (tbVar != null && zArr[19]) {
                aVar.i(19, tbVar.computeSize());
                this.f243757y.writeFields(aVar);
            }
            if (zArr[20]) {
                aVar.e(20, this.f243758z);
            }
            if (zArr[21]) {
                aVar.e(21, this.A);
            }
            if (zArr[22]) {
                aVar.e(22, this.B);
            }
            xd xdVar = this.C;
            if (xdVar != null && zArr[23]) {
                aVar.i(23, xdVar.computeSize());
                this.C.writeFields(aVar);
            }
            if (zArr[24]) {
                aVar.e(24, this.D);
            }
            if (zArr[25]) {
                aVar.e(25, this.E);
            }
            fq fqVar = this.F;
            if (fqVar != null && zArr[26]) {
                aVar.i(26, fqVar.computeSize());
                this.F.writeFields(aVar);
            }
            if (zArr[28]) {
                aVar.e(28, this.G);
            }
            if (zArr[29]) {
                aVar.e(29, this.H);
            }
            x3 x3Var = this.I;
            if (x3Var != null && zArr[30]) {
                aVar.i(30, x3Var.computeSize());
                this.I.writeFields(aVar);
            }
            if (zArr[31]) {
                aVar.e(31, this.f243738J);
            }
            if (zArr[32]) {
                aVar.e(32, this.K);
            }
            if (zArr[33]) {
                aVar.e(33, this.L);
            }
            zf zfVar = this.M;
            if (zfVar != null && zArr[34]) {
                aVar.i(34, zfVar.computeSize());
                this.M.writeFields(aVar);
            }
            hi hiVar = this.N;
            if (hiVar != null && zArr[35]) {
                aVar.i(35, hiVar.computeSize());
                this.N.writeFields(aVar);
            }
            String str7 = this.P;
            if (str7 != null && zArr[36]) {
                aVar.j(36, str7);
            }
            ro roVar = this.Q;
            if (roVar != null && zArr[37]) {
                aVar.i(37, roVar.computeSize());
                this.Q.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str8 = this.f243739d;
            if (str8 != null && zArr[1]) {
                iJ = gl5.a.j(1, str8) + 0;
            }
            String str9 = this.f243740e;
            if (str9 != null && zArr[2]) {
                iJ += gl5.a.j(2, str9);
            }
            if (zArr[3]) {
                iJ += gl5.a.e(3, this.f243741f);
            }
            if (zArr[4]) {
                iJ += gl5.a.h(4, this.f243742g);
            }
            if (zArr[5]) {
                iJ += gl5.a.e(5, this.f243743h);
            }
            if (zArr[6]) {
                iJ += gl5.a.e(6, this.f243744i);
            }
            if (zArr[7]) {
                iJ += gl5.a.h(7, this.f243745m);
            }
            com.tencent.mm.protobuf.g gVar3 = this.f243746n;
            if (gVar3 != null && zArr[8]) {
                iJ += gl5.a.b(8, gVar3);
            }
            String str10 = this.f243747o;
            if (str10 != null && zArr[9]) {
                iJ += gl5.a.j(9, str10);
            }
            if (zArr[10]) {
                iJ += gl5.a.e(10, this.f243748p);
            }
            if (zArr[11]) {
                iJ += gl5.a.e(11, this.f243749q);
            }
            com.tencent.mm.protobuf.g gVar4 = this.f243750r;
            if (gVar4 != null && zArr[12]) {
                iJ += gl5.a.b(12, gVar4);
            }
            if (zArr[13]) {
                iJ += gl5.a.e(13, this.f243751s);
            }
            if (zArr[14]) {
                iJ += gl5.a.e(14, this.f243752t);
            }
            String str11 = this.f243753u;
            if (str11 != null && zArr[15]) {
                iJ += gl5.a.j(15, str11);
            }
            String str12 = this.f243754v;
            if (str12 != null && zArr[16]) {
                iJ += gl5.a.j(16, str12);
            }
            String str13 = this.f243755w;
            if (str13 != null && zArr[17]) {
                iJ += gl5.a.j(17, str13);
            }
            if (zArr[18]) {
                iJ += gl5.a.e(18, this.f243756x);
            }
            tb tbVar2 = this.f243757y;
            if (tbVar2 != null && zArr[19]) {
                iJ += gl5.a.i(19, tbVar2.computeSize());
            }
            if (zArr[20]) {
                iJ += gl5.a.e(20, this.f243758z);
            }
            if (zArr[21]) {
                iJ += gl5.a.e(21, this.A);
            }
            if (zArr[22]) {
                iJ += gl5.a.e(22, this.B);
            }
            xd xdVar2 = this.C;
            if (xdVar2 != null && zArr[23]) {
                iJ += gl5.a.i(23, xdVar2.computeSize());
            }
            if (zArr[24]) {
                iJ += gl5.a.e(24, this.D);
            }
            if (zArr[25]) {
                iJ += gl5.a.e(25, this.E);
            }
            fq fqVar2 = this.F;
            if (fqVar2 != null && zArr[26]) {
                iJ += gl5.a.i(26, fqVar2.computeSize());
            }
            if (zArr[28]) {
                iJ += gl5.a.e(28, this.G);
            }
            if (zArr[29]) {
                iJ += gl5.a.e(29, this.H);
            }
            x3 x3Var2 = this.I;
            if (x3Var2 != null && zArr[30]) {
                iJ += gl5.a.i(30, x3Var2.computeSize());
            }
            if (zArr[31]) {
                iJ += gl5.a.e(31, this.f243738J);
            }
            if (zArr[32]) {
                iJ += gl5.a.e(32, this.K);
            }
            if (zArr[33]) {
                iJ += gl5.a.e(33, this.L);
            }
            zf zfVar2 = this.M;
            if (zfVar2 != null && zArr[34]) {
                iJ += gl5.a.i(34, zfVar2.computeSize());
            }
            hi hiVar2 = this.N;
            if (hiVar2 != null && zArr[35]) {
                iJ += gl5.a.i(35, hiVar2.computeSize());
            }
            String str14 = this.P;
            if (str14 != null && zArr[36]) {
                iJ += gl5.a.j(36, str14);
            }
            ro roVar2 = this.Q;
            return (roVar2 == null || !zArr[37]) ? iJ : iJ + gl5.a.i(37, roVar2.computeSize());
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                this.f243739d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f243740e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f243741f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f243742g = aVar3.i(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f243743h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f243744i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f243745m = aVar3.i(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f243746n = aVar3.d(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f243747o = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f243748p = aVar3.g(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f243749q = aVar3.g(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f243750r = aVar3.d(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f243751s = aVar3.g(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f243752t = aVar3.g(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f243753u = aVar3.k(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                this.f243754v = aVar3.k(iIntValue);
                zArr[16] = true;
                return 0;
            case 17:
                this.f243755w = aVar3.k(iIntValue);
                zArr[17] = true;
                return 0;
            case 18:
                this.f243756x = aVar3.g(iIntValue);
                zArr[18] = true;
                return 0;
            case 19:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    tb tbVar3 = new tb();
                    if (bArr != null && bArr.length > 0) {
                        tbVar3.parseFrom(bArr);
                    }
                    this.f243757y = tbVar3;
                }
                zArr[19] = true;
                return 0;
            case 20:
                this.f243758z = aVar3.g(iIntValue);
                zArr[20] = true;
                return 0;
            case 21:
                this.A = aVar3.g(iIntValue);
                zArr[21] = true;
                return 0;
            case 22:
                this.B = aVar3.g(iIntValue);
                zArr[22] = true;
                return 0;
            case 23:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    xd xdVar3 = new xd();
                    if (bArr2 != null && bArr2.length > 0) {
                        xdVar3.parseFrom(bArr2);
                    }
                    this.C = xdVar3;
                }
                zArr[23] = true;
                return 0;
            case 24:
                this.D = aVar3.g(iIntValue);
                zArr[24] = true;
                return 0;
            case 25:
                this.E = aVar3.g(iIntValue);
                zArr[25] = true;
                return 0;
            case 26:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    fq fqVar3 = new fq();
                    if (bArr3 != null && bArr3.length > 0) {
                        fqVar3.parseFrom(bArr3);
                    }
                    this.F = fqVar3;
                }
                zArr[26] = true;
                return 0;
            case 27:
            default:
                return -1;
            case 28:
                this.G = aVar3.g(iIntValue);
                zArr[28] = true;
                return 0;
            case 29:
                this.H = aVar3.g(iIntValue);
                zArr[29] = true;
                return 0;
            case 30:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    x3 x3Var3 = new x3();
                    if (bArr4 != null && bArr4.length > 0) {
                        x3Var3.parseFrom(bArr4);
                    }
                    this.I = x3Var3;
                }
                zArr[30] = true;
                return 0;
            case 31:
                this.f243738J = aVar3.g(iIntValue);
                zArr[31] = true;
                return 0;
            case 32:
                this.K = aVar3.g(iIntValue);
                zArr[32] = true;
                return 0;
            case 33:
                this.L = aVar3.g(iIntValue);
                zArr[33] = true;
                return 0;
            case 34:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    zf zfVar3 = new zf();
                    if (bArr5 != null && bArr5.length > 0) {
                        zfVar3.parseFrom(bArr5);
                    }
                    this.M = zfVar3;
                }
                zArr[34] = true;
                return 0;
            case 35:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i28);
                    hi hiVar3 = new hi();
                    if (bArr6 != null && bArr6.length > 0) {
                        hiVar3.parseFrom(bArr6);
                    }
                    this.N = hiVar3;
                }
                zArr[35] = true;
                return 0;
            case 36:
                this.P = aVar3.k(iIntValue);
                zArr[36] = true;
                return 0;
            case 37:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i29);
                    ro roVar3 = new ro();
                    if (bArr7 != null && bArr7.length > 0) {
                        roVar3.parseFrom(bArr7);
                    }
                    this.Q = roVar3;
                }
                zArr[37] = true;
                return 0;
        }
    }
}
