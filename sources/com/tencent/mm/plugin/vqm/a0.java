package com.tencent.mm.plugin.vqm;

/* loaded from: classes2.dex */
public class a0 extends com.tencent.mm.protobuf.f {
    public static final a0 R = new a0();
    public long A;
    public long B;
    public long C;
    public long D;
    public long E;
    public long F;
    public long G;
    public long H;
    public long I;

    /* renamed from: J, reason: collision with root package name */
    public long f167288J;
    public long K;
    public long L;
    public long M;
    public long N;
    public long P;
    public final boolean[] Q = new boolean[36];

    /* renamed from: d, reason: collision with root package name */
    public long f167289d;

    /* renamed from: e, reason: collision with root package name */
    public long f167290e;

    /* renamed from: f, reason: collision with root package name */
    public long f167291f;

    /* renamed from: g, reason: collision with root package name */
    public long f167292g;

    /* renamed from: h, reason: collision with root package name */
    public long f167293h;

    /* renamed from: i, reason: collision with root package name */
    public long f167294i;

    /* renamed from: m, reason: collision with root package name */
    public long f167295m;

    /* renamed from: n, reason: collision with root package name */
    public long f167296n;

    /* renamed from: o, reason: collision with root package name */
    public long f167297o;

    /* renamed from: p, reason: collision with root package name */
    public long f167298p;

    /* renamed from: q, reason: collision with root package name */
    public long f167299q;

    /* renamed from: r, reason: collision with root package name */
    public long f167300r;

    /* renamed from: s, reason: collision with root package name */
    public long f167301s;

    /* renamed from: t, reason: collision with root package name */
    public long f167302t;

    /* renamed from: u, reason: collision with root package name */
    public long f167303u;

    /* renamed from: v, reason: collision with root package name */
    public long f167304v;

    /* renamed from: w, reason: collision with root package name */
    public long f167305w;

    /* renamed from: x, reason: collision with root package name */
    public long f167306x;

    /* renamed from: y, reason: collision with root package name */
    public long f167307y;

    /* renamed from: z, reason: collision with root package name */
    public long f167308z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) fVar;
        return oy0.f.a(Long.valueOf(this.f167289d), Long.valueOf(a0Var.f167289d)) && oy0.f.a(Long.valueOf(this.f167290e), Long.valueOf(a0Var.f167290e)) && oy0.f.a(Long.valueOf(this.f167291f), Long.valueOf(a0Var.f167291f)) && oy0.f.a(Long.valueOf(this.f167292g), Long.valueOf(a0Var.f167292g)) && oy0.f.a(Long.valueOf(this.f167293h), Long.valueOf(a0Var.f167293h)) && oy0.f.a(Long.valueOf(this.f167294i), Long.valueOf(a0Var.f167294i)) && oy0.f.a(Long.valueOf(this.f167295m), Long.valueOf(a0Var.f167295m)) && oy0.f.a(Long.valueOf(this.f167296n), Long.valueOf(a0Var.f167296n)) && oy0.f.a(Long.valueOf(this.f167297o), Long.valueOf(a0Var.f167297o)) && oy0.f.a(Long.valueOf(this.f167298p), Long.valueOf(a0Var.f167298p)) && oy0.f.a(Long.valueOf(this.f167299q), Long.valueOf(a0Var.f167299q)) && oy0.f.a(Long.valueOf(this.f167300r), Long.valueOf(a0Var.f167300r)) && oy0.f.a(Long.valueOf(this.f167301s), Long.valueOf(a0Var.f167301s)) && oy0.f.a(Long.valueOf(this.f167302t), Long.valueOf(a0Var.f167302t)) && oy0.f.a(Long.valueOf(this.f167303u), Long.valueOf(a0Var.f167303u)) && oy0.f.a(Long.valueOf(this.f167304v), Long.valueOf(a0Var.f167304v)) && oy0.f.a(Long.valueOf(this.f167305w), Long.valueOf(a0Var.f167305w)) && oy0.f.a(Long.valueOf(this.f167306x), Long.valueOf(a0Var.f167306x)) && oy0.f.a(Long.valueOf(this.f167307y), Long.valueOf(a0Var.f167307y)) && oy0.f.a(Long.valueOf(this.f167308z), Long.valueOf(a0Var.f167308z)) && oy0.f.a(Long.valueOf(this.A), Long.valueOf(a0Var.A)) && oy0.f.a(Long.valueOf(this.B), Long.valueOf(a0Var.B)) && oy0.f.a(Long.valueOf(this.C), Long.valueOf(a0Var.C)) && oy0.f.a(Long.valueOf(this.D), Long.valueOf(a0Var.D)) && oy0.f.a(Long.valueOf(this.E), Long.valueOf(a0Var.E)) && oy0.f.a(Long.valueOf(this.F), Long.valueOf(a0Var.F)) && oy0.f.a(Long.valueOf(this.G), Long.valueOf(a0Var.G)) && oy0.f.a(Long.valueOf(this.H), Long.valueOf(a0Var.H)) && oy0.f.a(Long.valueOf(this.I), Long.valueOf(a0Var.I)) && oy0.f.a(Long.valueOf(this.f167288J), Long.valueOf(a0Var.f167288J)) && oy0.f.a(Long.valueOf(this.K), Long.valueOf(a0Var.K)) && oy0.f.a(Long.valueOf(this.L), Long.valueOf(a0Var.L)) && oy0.f.a(Long.valueOf(this.M), Long.valueOf(a0Var.M)) && oy0.f.a(Long.valueOf(this.N), Long.valueOf(a0Var.N)) && oy0.f.a(Long.valueOf(this.P), Long.valueOf(a0Var.P));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new a0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.Q;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f167289d);
            }
            if (zArr[2]) {
                aVar.h(2, this.f167290e);
            }
            if (zArr[3]) {
                aVar.h(3, this.f167291f);
            }
            if (zArr[4]) {
                aVar.h(4, this.f167292g);
            }
            if (zArr[5]) {
                aVar.h(5, this.f167293h);
            }
            if (zArr[6]) {
                aVar.h(6, this.f167294i);
            }
            if (zArr[7]) {
                aVar.h(7, this.f167295m);
            }
            if (zArr[8]) {
                aVar.h(8, this.f167296n);
            }
            if (zArr[9]) {
                aVar.h(9, this.f167297o);
            }
            if (zArr[10]) {
                aVar.h(10, this.f167298p);
            }
            if (zArr[11]) {
                aVar.h(11, this.f167299q);
            }
            if (zArr[12]) {
                aVar.h(12, this.f167300r);
            }
            if (zArr[13]) {
                aVar.h(13, this.f167301s);
            }
            if (zArr[14]) {
                aVar.h(14, this.f167302t);
            }
            if (zArr[15]) {
                aVar.h(15, this.f167303u);
            }
            if (zArr[16]) {
                aVar.h(16, this.f167304v);
            }
            if (zArr[17]) {
                aVar.h(17, this.f167305w);
            }
            if (zArr[18]) {
                aVar.h(18, this.f167306x);
            }
            if (zArr[19]) {
                aVar.h(19, this.f167307y);
            }
            if (zArr[20]) {
                aVar.h(20, this.f167308z);
            }
            if (zArr[21]) {
                aVar.h(21, this.A);
            }
            if (zArr[22]) {
                aVar.h(22, this.B);
            }
            if (zArr[23]) {
                aVar.h(23, this.C);
            }
            if (zArr[24]) {
                aVar.h(24, this.D);
            }
            if (zArr[25]) {
                aVar.h(25, this.E);
            }
            if (zArr[26]) {
                aVar.h(26, this.F);
            }
            if (zArr[27]) {
                aVar.h(27, this.G);
            }
            if (zArr[28]) {
                aVar.h(28, this.H);
            }
            if (zArr[29]) {
                aVar.h(29, this.I);
            }
            if (zArr[30]) {
                aVar.h(30, this.f167288J);
            }
            if (zArr[31]) {
                aVar.h(31, this.K);
            }
            if (zArr[32]) {
                aVar.h(32, this.L);
            }
            if (zArr[33]) {
                aVar.h(33, this.M);
            }
            if (zArr[34]) {
                aVar.h(34, this.N);
            }
            if (zArr[35]) {
                aVar.h(35, this.P);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? gl5.a.h(1, this.f167289d) + 0 : 0;
            if (zArr[2]) {
                iH += gl5.a.h(2, this.f167290e);
            }
            if (zArr[3]) {
                iH += gl5.a.h(3, this.f167291f);
            }
            if (zArr[4]) {
                iH += gl5.a.h(4, this.f167292g);
            }
            if (zArr[5]) {
                iH += gl5.a.h(5, this.f167293h);
            }
            if (zArr[6]) {
                iH += gl5.a.h(6, this.f167294i);
            }
            if (zArr[7]) {
                iH += gl5.a.h(7, this.f167295m);
            }
            if (zArr[8]) {
                iH += gl5.a.h(8, this.f167296n);
            }
            if (zArr[9]) {
                iH += gl5.a.h(9, this.f167297o);
            }
            if (zArr[10]) {
                iH += gl5.a.h(10, this.f167298p);
            }
            if (zArr[11]) {
                iH += gl5.a.h(11, this.f167299q);
            }
            if (zArr[12]) {
                iH += gl5.a.h(12, this.f167300r);
            }
            if (zArr[13]) {
                iH += gl5.a.h(13, this.f167301s);
            }
            if (zArr[14]) {
                iH += gl5.a.h(14, this.f167302t);
            }
            if (zArr[15]) {
                iH += gl5.a.h(15, this.f167303u);
            }
            if (zArr[16]) {
                iH += gl5.a.h(16, this.f167304v);
            }
            if (zArr[17]) {
                iH += gl5.a.h(17, this.f167305w);
            }
            if (zArr[18]) {
                iH += gl5.a.h(18, this.f167306x);
            }
            if (zArr[19]) {
                iH += gl5.a.h(19, this.f167307y);
            }
            if (zArr[20]) {
                iH += gl5.a.h(20, this.f167308z);
            }
            if (zArr[21]) {
                iH += gl5.a.h(21, this.A);
            }
            if (zArr[22]) {
                iH += gl5.a.h(22, this.B);
            }
            if (zArr[23]) {
                iH += gl5.a.h(23, this.C);
            }
            if (zArr[24]) {
                iH += gl5.a.h(24, this.D);
            }
            if (zArr[25]) {
                iH += gl5.a.h(25, this.E);
            }
            if (zArr[26]) {
                iH += gl5.a.h(26, this.F);
            }
            if (zArr[27]) {
                iH += gl5.a.h(27, this.G);
            }
            if (zArr[28]) {
                iH += gl5.a.h(28, this.H);
            }
            if (zArr[29]) {
                iH += gl5.a.h(29, this.I);
            }
            if (zArr[30]) {
                iH += gl5.a.h(30, this.f167288J);
            }
            if (zArr[31]) {
                iH += gl5.a.h(31, this.K);
            }
            if (zArr[32]) {
                iH += gl5.a.h(32, this.L);
            }
            if (zArr[33]) {
                iH += gl5.a.h(33, this.M);
            }
            if (zArr[34]) {
                iH += gl5.a.h(34, this.N);
            }
            return zArr[35] ? iH + gl5.a.h(35, this.P) : iH;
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
                this.f167289d = aVar3.i(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f167290e = aVar3.i(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f167291f = aVar3.i(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f167292g = aVar3.i(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f167293h = aVar3.i(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f167294i = aVar3.i(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f167295m = aVar3.i(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f167296n = aVar3.i(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f167297o = aVar3.i(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f167298p = aVar3.i(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f167299q = aVar3.i(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f167300r = aVar3.i(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f167301s = aVar3.i(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f167302t = aVar3.i(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f167303u = aVar3.i(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                this.f167304v = aVar3.i(iIntValue);
                zArr[16] = true;
                return 0;
            case 17:
                this.f167305w = aVar3.i(iIntValue);
                zArr[17] = true;
                return 0;
            case 18:
                this.f167306x = aVar3.i(iIntValue);
                zArr[18] = true;
                return 0;
            case 19:
                this.f167307y = aVar3.i(iIntValue);
                zArr[19] = true;
                return 0;
            case 20:
                this.f167308z = aVar3.i(iIntValue);
                zArr[20] = true;
                return 0;
            case 21:
                this.A = aVar3.i(iIntValue);
                zArr[21] = true;
                return 0;
            case 22:
                this.B = aVar3.i(iIntValue);
                zArr[22] = true;
                return 0;
            case 23:
                this.C = aVar3.i(iIntValue);
                zArr[23] = true;
                return 0;
            case 24:
                this.D = aVar3.i(iIntValue);
                zArr[24] = true;
                return 0;
            case 25:
                this.E = aVar3.i(iIntValue);
                zArr[25] = true;
                return 0;
            case 26:
                this.F = aVar3.i(iIntValue);
                zArr[26] = true;
                return 0;
            case 27:
                this.G = aVar3.i(iIntValue);
                zArr[27] = true;
                return 0;
            case 28:
                this.H = aVar3.i(iIntValue);
                zArr[28] = true;
                return 0;
            case 29:
                this.I = aVar3.i(iIntValue);
                zArr[29] = true;
                return 0;
            case 30:
                this.f167288J = aVar3.i(iIntValue);
                zArr[30] = true;
                return 0;
            case 31:
                this.K = aVar3.i(iIntValue);
                zArr[31] = true;
                return 0;
            case 32:
                this.L = aVar3.i(iIntValue);
                zArr[32] = true;
                return 0;
            case 33:
                this.M = aVar3.i(iIntValue);
                zArr[33] = true;
                return 0;
            case 34:
                this.N = aVar3.i(iIntValue);
                zArr[34] = true;
                return 0;
            case 35:
                this.P = aVar3.i(iIntValue);
                zArr[35] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (a0) super.parseFrom(bArr);
    }
}
