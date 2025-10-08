package wq4;

import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.qqmusic.mediaplayer.PlayerException;
import com.tencent.thumbplayer.api.TPOptionalID;
import com.tencent.thumbplayer.core.common.TPCodecParamers;

/* loaded from: classes13.dex */
public class ez2 extends com.tencent.mm.protobuf.f {
    public int A;
    public int A1;
    public int B;
    public int B1;
    public int C;
    public int C1;
    public int D;
    public int D1;
    public int E;
    public int F;
    public int F1;
    public int G;
    public int G1;
    public int H;
    public int H1;
    public int I;
    public int I1;

    /* renamed from: J, reason: collision with root package name */
    public int f398635J;
    public int J1;
    public int K;
    public int K1;
    public int L;
    public int L1;
    public int M1;
    public int N1;
    public int O1;
    public int P;

    /* renamed from: d, reason: collision with root package name */
    public int f398636d;

    /* renamed from: e, reason: collision with root package name */
    public int f398637e;

    /* renamed from: f, reason: collision with root package name */
    public int f398638f;

    /* renamed from: g, reason: collision with root package name */
    public int f398639g;

    /* renamed from: h, reason: collision with root package name */
    public int f398640h;

    /* renamed from: i, reason: collision with root package name */
    public int f398641i;

    /* renamed from: r, reason: collision with root package name */
    public int f398651r;

    /* renamed from: r1, reason: collision with root package name */
    public int f398652r1;

    /* renamed from: t, reason: collision with root package name */
    public int f398655t;

    /* renamed from: u, reason: collision with root package name */
    public int f398657u;

    /* renamed from: u1, reason: collision with root package name */
    public int f398658u1;

    /* renamed from: v, reason: collision with root package name */
    public int f398659v;

    /* renamed from: v1, reason: collision with root package name */
    public int f398660v1;

    /* renamed from: w1, reason: collision with root package name */
    public int f398662w1;

    /* renamed from: x1, reason: collision with root package name */
    public int f398665x1;

    /* renamed from: y1, reason: collision with root package name */
    public int f398668y1;

    /* renamed from: z1, reason: collision with root package name */
    public int f398670z1;

    /* renamed from: m, reason: collision with root package name */
    public int f398643m = 0;

    /* renamed from: n, reason: collision with root package name */
    public int f398644n = 0;

    /* renamed from: o, reason: collision with root package name */
    public int f398645o = 2;

    /* renamed from: p, reason: collision with root package name */
    public int f398646p = 2;

    /* renamed from: q, reason: collision with root package name */
    public int f398649q = 2;

    /* renamed from: s, reason: collision with root package name */
    public int f398653s = 20;

    /* renamed from: w, reason: collision with root package name */
    public int f398661w = 0;

    /* renamed from: x, reason: collision with root package name */
    public int f398663x = 0;

    /* renamed from: y, reason: collision with root package name */
    public int f398666y = 0;

    /* renamed from: z, reason: collision with root package name */
    public int f398669z = 0;
    public int M = 200;
    public int N = TPOptionalID.OPTION_ID_BEFORE_INT_AUDIO_STREAM_TYPE;
    public int Q = 2500;
    public int R = 2500;
    public int S = 200000;
    public int T = 0;
    public int U = 50;
    public int V = TPOptionalID.OPTION_ID_BEFORE_INT_AUDIO_STREAM_TYPE;
    public int W = com.tencent.mm.plugin.appbrand.jsapi.contact.n0.CTRL_INDEX;
    public int X = 750;
    public int Y = 4000;
    public int Z = 2000;

    /* renamed from: p0, reason: collision with root package name */
    public int f398647p0 = 1500;

    /* renamed from: x0, reason: collision with root package name */
    public int f398664x0 = 1200;

    /* renamed from: y0, reason: collision with root package name */
    public int f398667y0 = 25000;

    /* renamed from: l1, reason: collision with root package name */
    public int f398642l1 = 50000;

    /* renamed from: p1, reason: collision with root package name */
    public int f398648p1 = 1024;

    /* renamed from: q1, reason: collision with root package name */
    public int f398650q1 = 8000;

    /* renamed from: s1, reason: collision with root package name */
    public int f398654s1 = 2;

    /* renamed from: t1, reason: collision with root package name */
    public int f398656t1 = 15;
    public int E1 = 8000;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ez2)) {
            return false;
        }
        ez2 ez2Var = (ez2) fVar;
        return oy0.f.a(Integer.valueOf(this.f398636d), Integer.valueOf(ez2Var.f398636d)) && oy0.f.a(Integer.valueOf(this.f398637e), Integer.valueOf(ez2Var.f398637e)) && oy0.f.a(Integer.valueOf(this.f398638f), Integer.valueOf(ez2Var.f398638f)) && oy0.f.a(Integer.valueOf(this.f398639g), Integer.valueOf(ez2Var.f398639g)) && oy0.f.a(Integer.valueOf(this.f398640h), Integer.valueOf(ez2Var.f398640h)) && oy0.f.a(Integer.valueOf(this.f398641i), Integer.valueOf(ez2Var.f398641i)) && oy0.f.a(Integer.valueOf(this.f398643m), Integer.valueOf(ez2Var.f398643m)) && oy0.f.a(Integer.valueOf(this.f398644n), Integer.valueOf(ez2Var.f398644n)) && oy0.f.a(Integer.valueOf(this.f398645o), Integer.valueOf(ez2Var.f398645o)) && oy0.f.a(Integer.valueOf(this.f398646p), Integer.valueOf(ez2Var.f398646p)) && oy0.f.a(Integer.valueOf(this.f398649q), Integer.valueOf(ez2Var.f398649q)) && oy0.f.a(Integer.valueOf(this.f398651r), Integer.valueOf(ez2Var.f398651r)) && oy0.f.a(Integer.valueOf(this.f398653s), Integer.valueOf(ez2Var.f398653s)) && oy0.f.a(Integer.valueOf(this.f398655t), Integer.valueOf(ez2Var.f398655t)) && oy0.f.a(Integer.valueOf(this.f398657u), Integer.valueOf(ez2Var.f398657u)) && oy0.f.a(Integer.valueOf(this.f398659v), Integer.valueOf(ez2Var.f398659v)) && oy0.f.a(Integer.valueOf(this.f398661w), Integer.valueOf(ez2Var.f398661w)) && oy0.f.a(Integer.valueOf(this.f398663x), Integer.valueOf(ez2Var.f398663x)) && oy0.f.a(Integer.valueOf(this.f398666y), Integer.valueOf(ez2Var.f398666y)) && oy0.f.a(Integer.valueOf(this.f398669z), Integer.valueOf(ez2Var.f398669z)) && oy0.f.a(Integer.valueOf(this.A), Integer.valueOf(ez2Var.A)) && oy0.f.a(Integer.valueOf(this.B), Integer.valueOf(ez2Var.B)) && oy0.f.a(Integer.valueOf(this.C), Integer.valueOf(ez2Var.C)) && oy0.f.a(Integer.valueOf(this.D), Integer.valueOf(ez2Var.D)) && oy0.f.a(Integer.valueOf(this.E), Integer.valueOf(ez2Var.E)) && oy0.f.a(Integer.valueOf(this.F), Integer.valueOf(ez2Var.F)) && oy0.f.a(Integer.valueOf(this.G), Integer.valueOf(ez2Var.G)) && oy0.f.a(Integer.valueOf(this.H), Integer.valueOf(ez2Var.H)) && oy0.f.a(Integer.valueOf(this.I), Integer.valueOf(ez2Var.I)) && oy0.f.a(Integer.valueOf(this.f398635J), Integer.valueOf(ez2Var.f398635J)) && oy0.f.a(Integer.valueOf(this.K), Integer.valueOf(ez2Var.K)) && oy0.f.a(Integer.valueOf(this.L), Integer.valueOf(ez2Var.L)) && oy0.f.a(Integer.valueOf(this.M), Integer.valueOf(ez2Var.M)) && oy0.f.a(Integer.valueOf(this.N), Integer.valueOf(ez2Var.N)) && oy0.f.a(Integer.valueOf(this.P), Integer.valueOf(ez2Var.P)) && oy0.f.a(Integer.valueOf(this.Q), Integer.valueOf(ez2Var.Q)) && oy0.f.a(Integer.valueOf(this.R), Integer.valueOf(ez2Var.R)) && oy0.f.a(Integer.valueOf(this.S), Integer.valueOf(ez2Var.S)) && oy0.f.a(Integer.valueOf(this.T), Integer.valueOf(ez2Var.T)) && oy0.f.a(Integer.valueOf(this.U), Integer.valueOf(ez2Var.U)) && oy0.f.a(Integer.valueOf(this.V), Integer.valueOf(ez2Var.V)) && oy0.f.a(Integer.valueOf(this.W), Integer.valueOf(ez2Var.W)) && oy0.f.a(Integer.valueOf(this.X), Integer.valueOf(ez2Var.X)) && oy0.f.a(Integer.valueOf(this.Y), Integer.valueOf(ez2Var.Y)) && oy0.f.a(Integer.valueOf(this.Z), Integer.valueOf(ez2Var.Z)) && oy0.f.a(Integer.valueOf(this.f398647p0), Integer.valueOf(ez2Var.f398647p0)) && oy0.f.a(Integer.valueOf(this.f398664x0), Integer.valueOf(ez2Var.f398664x0)) && oy0.f.a(Integer.valueOf(this.f398667y0), Integer.valueOf(ez2Var.f398667y0)) && oy0.f.a(Integer.valueOf(this.f398642l1), Integer.valueOf(ez2Var.f398642l1)) && oy0.f.a(Integer.valueOf(this.f398648p1), Integer.valueOf(ez2Var.f398648p1)) && oy0.f.a(Integer.valueOf(this.f398650q1), Integer.valueOf(ez2Var.f398650q1)) && oy0.f.a(Integer.valueOf(this.f398652r1), Integer.valueOf(ez2Var.f398652r1)) && oy0.f.a(Integer.valueOf(this.f398654s1), Integer.valueOf(ez2Var.f398654s1)) && oy0.f.a(Integer.valueOf(this.f398656t1), Integer.valueOf(ez2Var.f398656t1)) && oy0.f.a(Integer.valueOf(this.f398658u1), Integer.valueOf(ez2Var.f398658u1)) && oy0.f.a(Integer.valueOf(this.f398660v1), Integer.valueOf(ez2Var.f398660v1)) && oy0.f.a(Integer.valueOf(this.f398662w1), Integer.valueOf(ez2Var.f398662w1)) && oy0.f.a(Integer.valueOf(this.f398665x1), Integer.valueOf(ez2Var.f398665x1)) && oy0.f.a(Integer.valueOf(this.f398668y1), Integer.valueOf(ez2Var.f398668y1)) && oy0.f.a(Integer.valueOf(this.f398670z1), Integer.valueOf(ez2Var.f398670z1)) && oy0.f.a(Integer.valueOf(this.A1), Integer.valueOf(ez2Var.A1)) && oy0.f.a(Integer.valueOf(this.B1), Integer.valueOf(ez2Var.B1)) && oy0.f.a(Integer.valueOf(this.C1), Integer.valueOf(ez2Var.C1)) && oy0.f.a(Integer.valueOf(this.D1), Integer.valueOf(ez2Var.D1)) && oy0.f.a(Integer.valueOf(this.E1), Integer.valueOf(ez2Var.E1)) && oy0.f.a(Integer.valueOf(this.F1), Integer.valueOf(ez2Var.F1)) && oy0.f.a(Integer.valueOf(this.G1), Integer.valueOf(ez2Var.G1)) && oy0.f.a(Integer.valueOf(this.H1), Integer.valueOf(ez2Var.H1)) && oy0.f.a(Integer.valueOf(this.I1), Integer.valueOf(ez2Var.I1)) && oy0.f.a(Integer.valueOf(this.J1), Integer.valueOf(ez2Var.J1)) && oy0.f.a(Integer.valueOf(this.K1), Integer.valueOf(ez2Var.K1)) && oy0.f.a(Integer.valueOf(this.L1), Integer.valueOf(ez2Var.L1)) && oy0.f.a(Integer.valueOf(this.M1), Integer.valueOf(ez2Var.M1)) && oy0.f.a(Integer.valueOf(this.N1), Integer.valueOf(ez2Var.N1)) && oy0.f.a(Integer.valueOf(this.O1), Integer.valueOf(ez2Var.O1));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f398636d);
            aVar.e(2, this.f398637e);
            aVar.e(3, this.f398638f);
            aVar.e(4, this.f398639g);
            aVar.e(5, this.f398640h);
            aVar.e(6, this.f398641i);
            aVar.e(7, this.f398643m);
            aVar.e(8, this.f398644n);
            aVar.e(9, this.f398645o);
            aVar.e(10, this.f398646p);
            aVar.e(11, this.f398649q);
            aVar.e(12, this.f398651r);
            aVar.e(13, this.f398653s);
            aVar.e(14, this.f398655t);
            aVar.e(15, this.f398657u);
            aVar.e(16, this.f398659v);
            aVar.e(17, this.f398661w);
            aVar.e(18, this.f398663x);
            aVar.e(19, this.f398666y);
            aVar.e(20, this.f398669z);
            aVar.e(21, this.A);
            aVar.e(22, this.B);
            aVar.e(23, this.C);
            aVar.e(24, this.D);
            aVar.e(25, this.E);
            aVar.e(26, this.F);
            aVar.e(27, this.G);
            aVar.e(28, this.H);
            aVar.e(29, this.I);
            aVar.e(30, this.f398635J);
            aVar.e(31, this.K);
            aVar.e(32, this.L);
            aVar.e(33, this.M);
            aVar.e(34, this.N);
            aVar.e(35, this.P);
            aVar.e(36, this.Q);
            aVar.e(37, this.R);
            aVar.e(38, this.S);
            aVar.e(39, this.T);
            aVar.e(40, this.U);
            aVar.e(41, this.V);
            aVar.e(42, this.W);
            aVar.e(43, this.X);
            aVar.e(44, this.Y);
            aVar.e(45, this.Z);
            aVar.e(46, this.f398647p0);
            aVar.e(47, this.f398664x0);
            aVar.e(48, this.f398667y0);
            aVar.e(49, this.f398642l1);
            aVar.e(50, this.f398648p1);
            aVar.e(51, this.f398650q1);
            aVar.e(52, this.f398652r1);
            aVar.e(53, this.f398654s1);
            aVar.e(54, this.f398656t1);
            aVar.e(55, this.f398658u1);
            aVar.e(56, this.f398660v1);
            aVar.e(57, this.f398662w1);
            aVar.e(58, this.f398665x1);
            aVar.e(59, this.f398668y1);
            aVar.e(60, this.f398670z1);
            aVar.e(61, this.A1);
            aVar.e(62, this.B1);
            aVar.e(63, this.C1);
            aVar.e(64, this.D1);
            aVar.e(65, this.E1);
            aVar.e(66, this.F1);
            aVar.e(67, this.G1);
            aVar.e(68, this.H1);
            aVar.e(76, this.I1);
            aVar.e(77, this.J1);
            aVar.e(87, this.K1);
            aVar.e(88, this.L1);
            aVar.e(89, this.M1);
            aVar.e(90, this.N1);
            aVar.e(99, this.O1);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f398636d) + 0 + gl5.a.e(2, this.f398637e) + gl5.a.e(3, this.f398638f) + gl5.a.e(4, this.f398639g) + gl5.a.e(5, this.f398640h) + gl5.a.e(6, this.f398641i) + gl5.a.e(7, this.f398643m) + gl5.a.e(8, this.f398644n) + gl5.a.e(9, this.f398645o) + gl5.a.e(10, this.f398646p) + gl5.a.e(11, this.f398649q) + gl5.a.e(12, this.f398651r) + gl5.a.e(13, this.f398653s) + gl5.a.e(14, this.f398655t) + gl5.a.e(15, this.f398657u) + gl5.a.e(16, this.f398659v) + gl5.a.e(17, this.f398661w) + gl5.a.e(18, this.f398663x) + gl5.a.e(19, this.f398666y) + gl5.a.e(20, this.f398669z) + gl5.a.e(21, this.A) + gl5.a.e(22, this.B) + gl5.a.e(23, this.C) + gl5.a.e(24, this.D) + gl5.a.e(25, this.E) + gl5.a.e(26, this.F) + gl5.a.e(27, this.G) + gl5.a.e(28, this.H) + gl5.a.e(29, this.I) + gl5.a.e(30, this.f398635J) + gl5.a.e(31, this.K) + gl5.a.e(32, this.L) + gl5.a.e(33, this.M) + gl5.a.e(34, this.N) + gl5.a.e(35, this.P) + gl5.a.e(36, this.Q) + gl5.a.e(37, this.R) + gl5.a.e(38, this.S) + gl5.a.e(39, this.T) + gl5.a.e(40, this.U) + gl5.a.e(41, this.V) + gl5.a.e(42, this.W) + gl5.a.e(43, this.X) + gl5.a.e(44, this.Y) + gl5.a.e(45, this.Z) + gl5.a.e(46, this.f398647p0) + gl5.a.e(47, this.f398664x0) + gl5.a.e(48, this.f398667y0) + gl5.a.e(49, this.f398642l1) + gl5.a.e(50, this.f398648p1) + gl5.a.e(51, this.f398650q1) + gl5.a.e(52, this.f398652r1) + gl5.a.e(53, this.f398654s1) + gl5.a.e(54, this.f398656t1) + gl5.a.e(55, this.f398658u1) + gl5.a.e(56, this.f398660v1) + gl5.a.e(57, this.f398662w1) + gl5.a.e(58, this.f398665x1) + gl5.a.e(59, this.f398668y1) + gl5.a.e(60, this.f398670z1) + gl5.a.e(61, this.A1) + gl5.a.e(62, this.B1) + gl5.a.e(63, this.C1) + gl5.a.e(64, this.D1) + gl5.a.e(65, this.E1) + gl5.a.e(66, this.F1) + gl5.a.e(67, this.G1) + gl5.a.e(68, this.H1) + gl5.a.e(76, this.I1) + gl5.a.e(77, this.J1) + gl5.a.e(87, this.K1) + gl5.a.e(88, this.L1) + gl5.a.e(89, this.M1) + gl5.a.e(90, this.N1) + gl5.a.e(99, this.O1);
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
        ez2 ez2Var = (ez2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 76) {
            ez2Var.I1 = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 77) {
            ez2Var.J1 = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 99) {
            ez2Var.O1 = aVar3.g(iIntValue);
            return 0;
        }
        switch (iIntValue) {
            case 1:
                ez2Var.f398636d = aVar3.g(iIntValue);
                return 0;
            case 2:
                ez2Var.f398637e = aVar3.g(iIntValue);
                return 0;
            case 3:
                ez2Var.f398638f = aVar3.g(iIntValue);
                return 0;
            case 4:
                ez2Var.f398639g = aVar3.g(iIntValue);
                return 0;
            case 5:
                ez2Var.f398640h = aVar3.g(iIntValue);
                return 0;
            case 6:
                ez2Var.f398641i = aVar3.g(iIntValue);
                return 0;
            case 7:
                ez2Var.f398643m = aVar3.g(iIntValue);
                return 0;
            case 8:
                ez2Var.f398644n = aVar3.g(iIntValue);
                return 0;
            case 9:
                ez2Var.f398645o = aVar3.g(iIntValue);
                return 0;
            case 10:
                ez2Var.f398646p = aVar3.g(iIntValue);
                return 0;
            case 11:
                ez2Var.f398649q = aVar3.g(iIntValue);
                return 0;
            case 12:
                ez2Var.f398651r = aVar3.g(iIntValue);
                return 0;
            case 13:
                ez2Var.f398653s = aVar3.g(iIntValue);
                return 0;
            case 14:
                ez2Var.f398655t = aVar3.g(iIntValue);
                return 0;
            case 15:
                ez2Var.f398657u = aVar3.g(iIntValue);
                return 0;
            case 16:
                ez2Var.f398659v = aVar3.g(iIntValue);
                return 0;
            case 17:
                ez2Var.f398661w = aVar3.g(iIntValue);
                return 0;
            case 18:
                ez2Var.f398663x = aVar3.g(iIntValue);
                return 0;
            case 19:
                ez2Var.f398666y = aVar3.g(iIntValue);
                return 0;
            case 20:
                ez2Var.f398669z = aVar3.g(iIntValue);
                return 0;
            case 21:
                ez2Var.A = aVar3.g(iIntValue);
                return 0;
            case 22:
                ez2Var.B = aVar3.g(iIntValue);
                return 0;
            case 23:
                ez2Var.C = aVar3.g(iIntValue);
                return 0;
            case 24:
                ez2Var.D = aVar3.g(iIntValue);
                return 0;
            case 25:
                ez2Var.E = aVar3.g(iIntValue);
                return 0;
            case 26:
                ez2Var.F = aVar3.g(iIntValue);
                return 0;
            case 27:
                ez2Var.G = aVar3.g(iIntValue);
                return 0;
            case 28:
                ez2Var.H = aVar3.g(iIntValue);
                return 0;
            case 29:
                ez2Var.I = aVar3.g(iIntValue);
                return 0;
            case 30:
                ez2Var.f398635J = aVar3.g(iIntValue);
                return 0;
            case 31:
                ez2Var.K = aVar3.g(iIntValue);
                return 0;
            case 32:
                ez2Var.L = aVar3.g(iIntValue);
                return 0;
            case 33:
                ez2Var.M = aVar3.g(iIntValue);
                return 0;
            case 34:
                ez2Var.N = aVar3.g(iIntValue);
                return 0;
            case 35:
                ez2Var.P = aVar3.g(iIntValue);
                return 0;
            case 36:
                ez2Var.Q = aVar3.g(iIntValue);
                return 0;
            case 37:
                ez2Var.R = aVar3.g(iIntValue);
                return 0;
            case 38:
                ez2Var.S = aVar3.g(iIntValue);
                return 0;
            case 39:
                ez2Var.T = aVar3.g(iIntValue);
                return 0;
            case 40:
                ez2Var.U = aVar3.g(iIntValue);
                return 0;
            case 41:
                ez2Var.V = aVar3.g(iIntValue);
                return 0;
            case 42:
                ez2Var.W = aVar3.g(iIntValue);
                return 0;
            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
                ez2Var.X = aVar3.g(iIntValue);
                return 0;
            case 44:
                ez2Var.Y = aVar3.g(iIntValue);
                return 0;
            case 45:
                ez2Var.Z = aVar3.g(iIntValue);
                return 0;
            case 46:
                ez2Var.f398647p0 = aVar3.g(iIntValue);
                return 0;
            case 47:
                ez2Var.f398664x0 = aVar3.g(iIntValue);
                return 0;
            case 48:
                ez2Var.f398667y0 = aVar3.g(iIntValue);
                return 0;
            case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
                ez2Var.f398642l1 = aVar3.g(iIntValue);
                return 0;
            case 50:
                ez2Var.f398648p1 = aVar3.g(iIntValue);
                return 0;
            case 51:
                ez2Var.f398650q1 = aVar3.g(iIntValue);
                return 0;
            case 52:
                ez2Var.f398652r1 = aVar3.g(iIntValue);
                return 0;
            case 53:
                ez2Var.f398654s1 = aVar3.g(iIntValue);
                return 0;
            case 54:
                ez2Var.f398656t1 = aVar3.g(iIntValue);
                return 0;
            case 55:
                ez2Var.f398658u1 = aVar3.g(iIntValue);
                return 0;
            case 56:
                ez2Var.f398660v1 = aVar3.g(iIntValue);
                return 0;
            case com.tencent.mm.plugin.appbrand.jsapi.pay.s1.CTRL_INDEX /* 57 */:
                ez2Var.f398662w1 = aVar3.g(iIntValue);
                return 0;
            case 58:
                ez2Var.f398665x1 = aVar3.g(iIntValue);
                return 0;
            case com.tencent.mm.plugin.appbrand.jsapi.a9.CTRL_INDEX /* 59 */:
                ez2Var.f398668y1 = aVar3.g(iIntValue);
                return 0;
            case 60:
                ez2Var.f398670z1 = aVar3.g(iIntValue);
                return 0;
            case PlayerException.EXCEPTION_TYPE_INITLIB /* 61 */:
                ez2Var.A1 = aVar3.g(iIntValue);
                return 0;
            case 62:
                ez2Var.B1 = aVar3.g(iIntValue);
                return 0;
            case 63:
                ez2Var.C1 = aVar3.g(iIntValue);
                return 0;
            case 64:
                ez2Var.D1 = aVar3.g(iIntValue);
                return 0;
            case 65:
                ez2Var.E1 = aVar3.g(iIntValue);
                return 0;
            case 66:
                ez2Var.F1 = aVar3.g(iIntValue);
                return 0;
            case 67:
                ez2Var.G1 = aVar3.g(iIntValue);
                return 0;
            case 68:
                ez2Var.H1 = aVar3.g(iIntValue);
                return 0;
            default:
                switch (iIntValue) {
                    case 87:
                        ez2Var.K1 = aVar3.g(iIntValue);
                        return 0;
                    case TPCodecParamers.TP_PROFILE_H264_EXTENDED /* 88 */:
                        ez2Var.L1 = aVar3.g(iIntValue);
                        return 0;
                    case PlayerException.EXCEPTION_IN_CHECK_STATE /* 89 */:
                        ez2Var.M1 = aVar3.g(iIntValue);
                        return 0;
                    case 90:
                        ez2Var.N1 = aVar3.g(iIntValue);
                        return 0;
                    default:
                        return -1;
                }
        }
    }
}
