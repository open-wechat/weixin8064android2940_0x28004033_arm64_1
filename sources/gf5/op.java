package gf5;

/* loaded from: classes2.dex */
public class op extends com.tencent.mm.protobuf.f {
    public int A;
    public int B;
    public int C;
    public int D;
    public int E;
    public int F;
    public int G;
    public int H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f243113J;
    public int K;
    public int L;
    public boolean M;
    public int N;
    public int P;
    public final boolean[] Q = new boolean[36];

    /* renamed from: d, reason: collision with root package name */
    public int f243114d;

    /* renamed from: e, reason: collision with root package name */
    public int f243115e;

    /* renamed from: f, reason: collision with root package name */
    public int f243116f;

    /* renamed from: g, reason: collision with root package name */
    public int f243117g;

    /* renamed from: h, reason: collision with root package name */
    public int f243118h;

    /* renamed from: i, reason: collision with root package name */
    public int f243119i;

    /* renamed from: m, reason: collision with root package name */
    public int f243120m;

    /* renamed from: n, reason: collision with root package name */
    public int f243121n;

    /* renamed from: o, reason: collision with root package name */
    public int f243122o;

    /* renamed from: p, reason: collision with root package name */
    public int f243123p;

    /* renamed from: q, reason: collision with root package name */
    public int f243124q;

    /* renamed from: r, reason: collision with root package name */
    public int f243125r;

    /* renamed from: s, reason: collision with root package name */
    public int f243126s;

    /* renamed from: t, reason: collision with root package name */
    public int f243127t;

    /* renamed from: u, reason: collision with root package name */
    public int f243128u;

    /* renamed from: v, reason: collision with root package name */
    public int f243129v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f243130w;

    /* renamed from: x, reason: collision with root package name */
    public int f243131x;

    /* renamed from: y, reason: collision with root package name */
    public int f243132y;

    /* renamed from: z, reason: collision with root package name */
    public int f243133z;

    static {
        new op();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public op parseFrom(byte[] bArr) {
        return (op) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof op)) {
            return false;
        }
        op opVar = (op) fVar;
        return oy0.f.a(Integer.valueOf(this.f243114d), Integer.valueOf(opVar.f243114d)) && oy0.f.a(Integer.valueOf(this.f243115e), Integer.valueOf(opVar.f243115e)) && oy0.f.a(Integer.valueOf(this.f243116f), Integer.valueOf(opVar.f243116f)) && oy0.f.a(Integer.valueOf(this.f243117g), Integer.valueOf(opVar.f243117g)) && oy0.f.a(Integer.valueOf(this.f243118h), Integer.valueOf(opVar.f243118h)) && oy0.f.a(Integer.valueOf(this.f243119i), Integer.valueOf(opVar.f243119i)) && oy0.f.a(Integer.valueOf(this.f243120m), Integer.valueOf(opVar.f243120m)) && oy0.f.a(Integer.valueOf(this.f243121n), Integer.valueOf(opVar.f243121n)) && oy0.f.a(Integer.valueOf(this.f243122o), Integer.valueOf(opVar.f243122o)) && oy0.f.a(Integer.valueOf(this.f243123p), Integer.valueOf(opVar.f243123p)) && oy0.f.a(Integer.valueOf(this.f243124q), Integer.valueOf(opVar.f243124q)) && oy0.f.a(Integer.valueOf(this.f243125r), Integer.valueOf(opVar.f243125r)) && oy0.f.a(Integer.valueOf(this.f243126s), Integer.valueOf(opVar.f243126s)) && oy0.f.a(Integer.valueOf(this.f243127t), Integer.valueOf(opVar.f243127t)) && oy0.f.a(Integer.valueOf(this.f243128u), Integer.valueOf(opVar.f243128u)) && oy0.f.a(Integer.valueOf(this.f243129v), Integer.valueOf(opVar.f243129v)) && oy0.f.a(Boolean.valueOf(this.f243130w), Boolean.valueOf(opVar.f243130w)) && oy0.f.a(Integer.valueOf(this.f243131x), Integer.valueOf(opVar.f243131x)) && oy0.f.a(Integer.valueOf(this.f243132y), Integer.valueOf(opVar.f243132y)) && oy0.f.a(Integer.valueOf(this.f243133z), Integer.valueOf(opVar.f243133z)) && oy0.f.a(Integer.valueOf(this.A), Integer.valueOf(opVar.A)) && oy0.f.a(Integer.valueOf(this.B), Integer.valueOf(opVar.B)) && oy0.f.a(Integer.valueOf(this.C), Integer.valueOf(opVar.C)) && oy0.f.a(Integer.valueOf(this.D), Integer.valueOf(opVar.D)) && oy0.f.a(Integer.valueOf(this.E), Integer.valueOf(opVar.E)) && oy0.f.a(Integer.valueOf(this.F), Integer.valueOf(opVar.F)) && oy0.f.a(Integer.valueOf(this.G), Integer.valueOf(opVar.G)) && oy0.f.a(Integer.valueOf(this.H), Integer.valueOf(opVar.H)) && oy0.f.a(Boolean.valueOf(this.I), Boolean.valueOf(opVar.I)) && oy0.f.a(this.f243113J, opVar.f243113J) && oy0.f.a(Integer.valueOf(this.K), Integer.valueOf(opVar.K)) && oy0.f.a(Integer.valueOf(this.L), Integer.valueOf(opVar.L)) && oy0.f.a(Boolean.valueOf(this.M), Boolean.valueOf(opVar.M)) && oy0.f.a(Integer.valueOf(this.N), Integer.valueOf(opVar.N)) && oy0.f.a(Integer.valueOf(this.P), Integer.valueOf(opVar.P));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new op();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.Q;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f243114d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f243115e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f243116f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f243117g);
            }
            if (zArr[5]) {
                aVar.e(5, this.f243118h);
            }
            if (zArr[6]) {
                aVar.e(6, this.f243119i);
            }
            if (zArr[7]) {
                aVar.e(7, this.f243120m);
            }
            if (zArr[8]) {
                aVar.e(8, this.f243121n);
            }
            if (zArr[9]) {
                aVar.e(9, this.f243122o);
            }
            if (zArr[10]) {
                aVar.e(10, this.f243123p);
            }
            if (zArr[11]) {
                aVar.e(11, this.f243124q);
            }
            if (zArr[12]) {
                aVar.e(12, this.f243125r);
            }
            if (zArr[13]) {
                aVar.e(13, this.f243126s);
            }
            if (zArr[14]) {
                aVar.e(14, this.f243127t);
            }
            if (zArr[15]) {
                aVar.e(15, this.f243128u);
            }
            if (zArr[16]) {
                aVar.e(16, this.f243129v);
            }
            if (zArr[17]) {
                aVar.a(17, this.f243130w);
            }
            if (zArr[18]) {
                aVar.e(18, this.f243131x);
            }
            if (zArr[19]) {
                aVar.e(19, this.f243132y);
            }
            if (zArr[20]) {
                aVar.e(20, this.f243133z);
            }
            if (zArr[21]) {
                aVar.e(21, this.A);
            }
            if (zArr[22]) {
                aVar.e(22, this.B);
            }
            if (zArr[23]) {
                aVar.e(23, this.C);
            }
            if (zArr[24]) {
                aVar.e(24, this.D);
            }
            if (zArr[25]) {
                aVar.e(25, this.E);
            }
            if (zArr[26]) {
                aVar.e(26, this.F);
            }
            if (zArr[27]) {
                aVar.e(27, this.G);
            }
            if (zArr[28]) {
                aVar.e(28, this.H);
            }
            if (zArr[29]) {
                aVar.a(29, this.I);
            }
            com.tencent.mm.protobuf.g gVar = this.f243113J;
            if (gVar != null && zArr[30]) {
                aVar.b(30, gVar);
            }
            if (zArr[31]) {
                aVar.e(31, this.K);
            }
            if (zArr[32]) {
                aVar.e(32, this.L);
            }
            if (zArr[33]) {
                aVar.a(33, this.M);
            }
            if (zArr[34]) {
                aVar.e(34, this.N);
            }
            if (zArr[35]) {
                aVar.e(35, this.P);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? gl5.a.e(1, this.f243114d) + 0 : 0;
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f243115e);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f243116f);
            }
            if (zArr[4]) {
                iE += gl5.a.e(4, this.f243117g);
            }
            if (zArr[5]) {
                iE += gl5.a.e(5, this.f243118h);
            }
            if (zArr[6]) {
                iE += gl5.a.e(6, this.f243119i);
            }
            if (zArr[7]) {
                iE += gl5.a.e(7, this.f243120m);
            }
            if (zArr[8]) {
                iE += gl5.a.e(8, this.f243121n);
            }
            if (zArr[9]) {
                iE += gl5.a.e(9, this.f243122o);
            }
            if (zArr[10]) {
                iE += gl5.a.e(10, this.f243123p);
            }
            if (zArr[11]) {
                iE += gl5.a.e(11, this.f243124q);
            }
            if (zArr[12]) {
                iE += gl5.a.e(12, this.f243125r);
            }
            if (zArr[13]) {
                iE += gl5.a.e(13, this.f243126s);
            }
            if (zArr[14]) {
                iE += gl5.a.e(14, this.f243127t);
            }
            if (zArr[15]) {
                iE += gl5.a.e(15, this.f243128u);
            }
            if (zArr[16]) {
                iE += gl5.a.e(16, this.f243129v);
            }
            if (zArr[17]) {
                iE += gl5.a.a(17, this.f243130w);
            }
            if (zArr[18]) {
                iE += gl5.a.e(18, this.f243131x);
            }
            if (zArr[19]) {
                iE += gl5.a.e(19, this.f243132y);
            }
            if (zArr[20]) {
                iE += gl5.a.e(20, this.f243133z);
            }
            if (zArr[21]) {
                iE += gl5.a.e(21, this.A);
            }
            if (zArr[22]) {
                iE += gl5.a.e(22, this.B);
            }
            if (zArr[23]) {
                iE += gl5.a.e(23, this.C);
            }
            if (zArr[24]) {
                iE += gl5.a.e(24, this.D);
            }
            if (zArr[25]) {
                iE += gl5.a.e(25, this.E);
            }
            if (zArr[26]) {
                iE += gl5.a.e(26, this.F);
            }
            if (zArr[27]) {
                iE += gl5.a.e(27, this.G);
            }
            if (zArr[28]) {
                iE += gl5.a.e(28, this.H);
            }
            if (zArr[29]) {
                iE += gl5.a.a(29, this.I);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f243113J;
            if (gVar2 != null && zArr[30]) {
                iE += gl5.a.b(30, gVar2);
            }
            if (zArr[31]) {
                iE += gl5.a.e(31, this.K);
            }
            if (zArr[32]) {
                iE += gl5.a.e(32, this.L);
            }
            if (zArr[33]) {
                iE += gl5.a.a(33, this.M);
            }
            if (zArr[34]) {
                iE += gl5.a.e(34, this.N);
            }
            return zArr[35] ? iE + gl5.a.e(35, this.P) : iE;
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
                this.f243114d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f243115e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f243116f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f243117g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f243118h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f243119i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f243120m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f243121n = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f243122o = aVar3.g(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f243123p = aVar3.g(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f243124q = aVar3.g(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f243125r = aVar3.g(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f243126s = aVar3.g(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f243127t = aVar3.g(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f243128u = aVar3.g(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                this.f243129v = aVar3.g(iIntValue);
                zArr[16] = true;
                return 0;
            case 17:
                this.f243130w = aVar3.c(iIntValue);
                zArr[17] = true;
                return 0;
            case 18:
                this.f243131x = aVar3.g(iIntValue);
                zArr[18] = true;
                return 0;
            case 19:
                this.f243132y = aVar3.g(iIntValue);
                zArr[19] = true;
                return 0;
            case 20:
                this.f243133z = aVar3.g(iIntValue);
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
                this.C = aVar3.g(iIntValue);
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
                this.F = aVar3.g(iIntValue);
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
                this.I = aVar3.c(iIntValue);
                zArr[29] = true;
                return 0;
            case 30:
                this.f243113J = aVar3.d(iIntValue);
                zArr[30] = true;
                return 0;
            case 31:
                this.K = aVar3.g(iIntValue);
                zArr[31] = true;
                return 0;
            case 32:
                this.L = aVar3.g(iIntValue);
                zArr[32] = true;
                return 0;
            case 33:
                this.M = aVar3.c(iIntValue);
                zArr[33] = true;
                return 0;
            case 34:
                this.N = aVar3.g(iIntValue);
                zArr[34] = true;
                return 0;
            case 35:
                this.P = aVar3.g(iIntValue);
                zArr[35] = true;
                return 0;
            default:
                return -1;
        }
    }
}
