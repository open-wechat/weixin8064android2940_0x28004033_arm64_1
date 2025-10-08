package gf5;

import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class zn extends com.tencent.mm.protobuf.f {
    public int A;
    public int B;
    public int C;
    public int D;
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public double f246697J;
    public int K;
    public boolean L;
    public boolean M;
    public int N;
    public int P;
    public int Q;
    public boolean R;
    public pu S;
    public boolean T;
    public int U;
    public int V;
    public int W;
    public int X;
    public int Y;
    public int Z;

    /* renamed from: d, reason: collision with root package name */
    public int f246698d;

    /* renamed from: e, reason: collision with root package name */
    public int f246699e;

    /* renamed from: f, reason: collision with root package name */
    public int f246700f;

    /* renamed from: g, reason: collision with root package name */
    public float f246701g;

    /* renamed from: h, reason: collision with root package name */
    public int f246702h;

    /* renamed from: i, reason: collision with root package name */
    public int f246703i;

    /* renamed from: m, reason: collision with root package name */
    public int f246705m;

    /* renamed from: n, reason: collision with root package name */
    public int f246706n;

    /* renamed from: o, reason: collision with root package name */
    public float f246707o;

    /* renamed from: p, reason: collision with root package name */
    public int f246708p;

    /* renamed from: p0, reason: collision with root package name */
    public boolean f246709p0;

    /* renamed from: q, reason: collision with root package name */
    public int f246711q;

    /* renamed from: r, reason: collision with root package name */
    public int f246712r;

    /* renamed from: s, reason: collision with root package name */
    public int f246713s;

    /* renamed from: t, reason: collision with root package name */
    public int f246714t;

    /* renamed from: u, reason: collision with root package name */
    public int f246715u;

    /* renamed from: v, reason: collision with root package name */
    public int f246716v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f246717w;

    /* renamed from: x, reason: collision with root package name */
    public int f246718x;

    /* renamed from: x0, reason: collision with root package name */
    public int f246719x0;

    /* renamed from: y, reason: collision with root package name */
    public int f246720y;

    /* renamed from: y0, reason: collision with root package name */
    public int f246721y0;

    /* renamed from: z, reason: collision with root package name */
    public int f246722z;

    /* renamed from: l1, reason: collision with root package name */
    public final LinkedList f246704l1 = new LinkedList();

    /* renamed from: p1, reason: collision with root package name */
    public final boolean[] f246710p1 = new boolean[54];

    static {
        new zn();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public zn parseFrom(byte[] bArr) {
        return (zn) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zn)) {
            return false;
        }
        zn znVar = (zn) fVar;
        return oy0.f.a(Integer.valueOf(this.f246698d), Integer.valueOf(znVar.f246698d)) && oy0.f.a(Integer.valueOf(this.f246699e), Integer.valueOf(znVar.f246699e)) && oy0.f.a(Integer.valueOf(this.f246700f), Integer.valueOf(znVar.f246700f)) && oy0.f.a(Float.valueOf(this.f246701g), Float.valueOf(znVar.f246701g)) && oy0.f.a(Integer.valueOf(this.f246702h), Integer.valueOf(znVar.f246702h)) && oy0.f.a(Integer.valueOf(this.f246703i), Integer.valueOf(znVar.f246703i)) && oy0.f.a(Integer.valueOf(this.f246705m), Integer.valueOf(znVar.f246705m)) && oy0.f.a(Integer.valueOf(this.f246706n), Integer.valueOf(znVar.f246706n)) && oy0.f.a(Float.valueOf(this.f246707o), Float.valueOf(znVar.f246707o)) && oy0.f.a(Integer.valueOf(this.f246708p), Integer.valueOf(znVar.f246708p)) && oy0.f.a(Integer.valueOf(this.f246711q), Integer.valueOf(znVar.f246711q)) && oy0.f.a(Integer.valueOf(this.f246712r), Integer.valueOf(znVar.f246712r)) && oy0.f.a(Integer.valueOf(this.f246713s), Integer.valueOf(znVar.f246713s)) && oy0.f.a(Integer.valueOf(this.f246714t), Integer.valueOf(znVar.f246714t)) && oy0.f.a(Integer.valueOf(this.f246715u), Integer.valueOf(znVar.f246715u)) && oy0.f.a(Integer.valueOf(this.f246716v), Integer.valueOf(znVar.f246716v)) && oy0.f.a(Boolean.valueOf(this.f246717w), Boolean.valueOf(znVar.f246717w)) && oy0.f.a(Integer.valueOf(this.f246718x), Integer.valueOf(znVar.f246718x)) && oy0.f.a(Integer.valueOf(this.f246720y), Integer.valueOf(znVar.f246720y)) && oy0.f.a(Integer.valueOf(this.f246722z), Integer.valueOf(znVar.f246722z)) && oy0.f.a(Integer.valueOf(this.A), Integer.valueOf(znVar.A)) && oy0.f.a(Integer.valueOf(this.B), Integer.valueOf(znVar.B)) && oy0.f.a(Integer.valueOf(this.C), Integer.valueOf(znVar.C)) && oy0.f.a(Integer.valueOf(this.D), Integer.valueOf(znVar.D)) && oy0.f.a(Integer.valueOf(this.E), Integer.valueOf(znVar.E)) && oy0.f.a(Integer.valueOf(this.F), Integer.valueOf(znVar.F)) && oy0.f.a(Integer.valueOf(this.G), Integer.valueOf(znVar.G)) && oy0.f.a(Integer.valueOf(this.H), Integer.valueOf(znVar.H)) && oy0.f.a(Integer.valueOf(this.I), Integer.valueOf(znVar.I)) && oy0.f.a(Double.valueOf(this.f246697J), Double.valueOf(znVar.f246697J)) && oy0.f.a(Integer.valueOf(this.K), Integer.valueOf(znVar.K)) && oy0.f.a(Boolean.valueOf(this.L), Boolean.valueOf(znVar.L)) && oy0.f.a(Boolean.valueOf(this.M), Boolean.valueOf(znVar.M)) && oy0.f.a(Integer.valueOf(this.N), Integer.valueOf(znVar.N)) && oy0.f.a(Integer.valueOf(this.P), Integer.valueOf(znVar.P)) && oy0.f.a(Integer.valueOf(this.Q), Integer.valueOf(znVar.Q)) && oy0.f.a(Boolean.valueOf(this.R), Boolean.valueOf(znVar.R)) && oy0.f.a(this.S, znVar.S) && oy0.f.a(Boolean.valueOf(this.T), Boolean.valueOf(znVar.T)) && oy0.f.a(Integer.valueOf(this.U), Integer.valueOf(znVar.U)) && oy0.f.a(Integer.valueOf(this.V), Integer.valueOf(znVar.V)) && oy0.f.a(Integer.valueOf(this.W), Integer.valueOf(znVar.W)) && oy0.f.a(Integer.valueOf(this.X), Integer.valueOf(znVar.X)) && oy0.f.a(Integer.valueOf(this.Y), Integer.valueOf(znVar.Y)) && oy0.f.a(Integer.valueOf(this.Z), Integer.valueOf(znVar.Z)) && oy0.f.a(Boolean.valueOf(this.f246709p0), Boolean.valueOf(znVar.f246709p0)) && oy0.f.a(Integer.valueOf(this.f246719x0), Integer.valueOf(znVar.f246719x0)) && oy0.f.a(Integer.valueOf(this.f246721y0), Integer.valueOf(znVar.f246721y0)) && oy0.f.a(this.f246704l1, znVar.f246704l1);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new zn();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f246710p1;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f246698d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f246699e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f246700f);
            }
            if (zArr[4]) {
                aVar.d(4, this.f246701g);
            }
            if (zArr[5]) {
                aVar.e(5, this.f246702h);
            }
            if (zArr[6]) {
                aVar.e(6, this.f246703i);
            }
            if (zArr[7]) {
                aVar.e(7, this.f246705m);
            }
            if (zArr[8]) {
                aVar.e(8, this.f246706n);
            }
            if (zArr[9]) {
                aVar.d(9, this.f246707o);
            }
            if (zArr[10]) {
                aVar.e(10, this.f246708p);
            }
            if (zArr[11]) {
                aVar.e(11, this.f246711q);
            }
            if (zArr[12]) {
                aVar.e(12, this.f246712r);
            }
            if (zArr[13]) {
                aVar.e(13, this.f246713s);
            }
            if (zArr[14]) {
                aVar.e(14, this.f246714t);
            }
            if (zArr[15]) {
                aVar.e(15, this.f246715u);
            }
            if (zArr[16]) {
                aVar.e(16, this.f246716v);
            }
            if (zArr[17]) {
                aVar.a(17, this.f246717w);
            }
            if (zArr[18]) {
                aVar.e(18, this.f246718x);
            }
            if (zArr[19]) {
                aVar.e(19, this.f246720y);
            }
            if (zArr[20]) {
                aVar.e(20, this.f246722z);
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
                aVar.e(29, this.I);
            }
            if (zArr[30]) {
                aVar.c(30, this.f246697J);
            }
            if (zArr[31]) {
                aVar.e(31, this.K);
            }
            if (zArr[32]) {
                aVar.a(32, this.L);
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
            if (zArr[36]) {
                aVar.e(36, this.Q);
            }
            if (zArr[37]) {
                aVar.a(37, this.R);
            }
            pu puVar = this.S;
            if (puVar != null && zArr[39]) {
                aVar.i(39, puVar.computeSize());
                this.S.writeFields(aVar);
            }
            if (zArr[41]) {
                aVar.a(41, this.T);
            }
            if (zArr[42]) {
                aVar.e(42, this.U);
            }
            if (zArr[43]) {
                aVar.e(43, this.V);
            }
            if (zArr[44]) {
                aVar.e(44, this.W);
            }
            if (zArr[45]) {
                aVar.e(45, this.X);
            }
            if (zArr[46]) {
                aVar.e(46, this.Y);
            }
            if (zArr[47]) {
                aVar.e(47, this.Z);
            }
            if (zArr[49]) {
                aVar.a(49, this.f246709p0);
            }
            if (zArr[50]) {
                aVar.e(50, this.f246719x0);
            }
            if (zArr[52]) {
                aVar.e(52, this.f246721y0);
            }
            aVar.g(53, 8, this.f246704l1);
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? gl5.a.e(1, this.f246698d) + 0 : 0;
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f246699e);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f246700f);
            }
            if (zArr[4]) {
                iE += gl5.a.d(4, this.f246701g);
            }
            if (zArr[5]) {
                iE += gl5.a.e(5, this.f246702h);
            }
            if (zArr[6]) {
                iE += gl5.a.e(6, this.f246703i);
            }
            if (zArr[7]) {
                iE += gl5.a.e(7, this.f246705m);
            }
            if (zArr[8]) {
                iE += gl5.a.e(8, this.f246706n);
            }
            if (zArr[9]) {
                iE += gl5.a.d(9, this.f246707o);
            }
            if (zArr[10]) {
                iE += gl5.a.e(10, this.f246708p);
            }
            if (zArr[11]) {
                iE += gl5.a.e(11, this.f246711q);
            }
            if (zArr[12]) {
                iE += gl5.a.e(12, this.f246712r);
            }
            if (zArr[13]) {
                iE += gl5.a.e(13, this.f246713s);
            }
            if (zArr[14]) {
                iE += gl5.a.e(14, this.f246714t);
            }
            if (zArr[15]) {
                iE += gl5.a.e(15, this.f246715u);
            }
            if (zArr[16]) {
                iE += gl5.a.e(16, this.f246716v);
            }
            if (zArr[17]) {
                iE += gl5.a.a(17, this.f246717w);
            }
            if (zArr[18]) {
                iE += gl5.a.e(18, this.f246718x);
            }
            if (zArr[19]) {
                iE += gl5.a.e(19, this.f246720y);
            }
            if (zArr[20]) {
                iE += gl5.a.e(20, this.f246722z);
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
                iE += gl5.a.e(29, this.I);
            }
            if (zArr[30]) {
                iE += gl5.a.c(30, this.f246697J);
            }
            if (zArr[31]) {
                iE += gl5.a.e(31, this.K);
            }
            if (zArr[32]) {
                iE += gl5.a.a(32, this.L);
            }
            if (zArr[33]) {
                iE += gl5.a.a(33, this.M);
            }
            if (zArr[34]) {
                iE += gl5.a.e(34, this.N);
            }
            if (zArr[35]) {
                iE += gl5.a.e(35, this.P);
            }
            if (zArr[36]) {
                iE += gl5.a.e(36, this.Q);
            }
            if (zArr[37]) {
                iE += gl5.a.a(37, this.R);
            }
            pu puVar2 = this.S;
            if (puVar2 != null && zArr[39]) {
                iE += gl5.a.i(39, puVar2.computeSize());
            }
            if (zArr[41]) {
                iE += gl5.a.a(41, this.T);
            }
            if (zArr[42]) {
                iE += gl5.a.e(42, this.U);
            }
            if (zArr[43]) {
                iE += gl5.a.e(43, this.V);
            }
            if (zArr[44]) {
                iE += gl5.a.e(44, this.W);
            }
            if (zArr[45]) {
                iE += gl5.a.e(45, this.X);
            }
            if (zArr[46]) {
                iE += gl5.a.e(46, this.Y);
            }
            if (zArr[47]) {
                iE += gl5.a.e(47, this.Z);
            }
            if (zArr[49]) {
                iE += gl5.a.a(49, this.f246709p0);
            }
            if (zArr[50]) {
                iE += gl5.a.e(50, this.f246719x0);
            }
            if (zArr[52]) {
                iE += gl5.a.e(52, this.f246721y0);
            }
            return iE + gl5.a.g(53, 8, this.f246704l1);
        }
        if (i16 == 2) {
            this.f246704l1.clear();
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
                this.f246698d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f246699e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f246700f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f246701g = aVar3.f(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f246702h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f246703i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f246705m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f246706n = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f246707o = aVar3.f(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f246708p = aVar3.g(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f246711q = aVar3.g(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f246712r = aVar3.g(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f246713s = aVar3.g(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f246714t = aVar3.g(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f246715u = aVar3.g(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                this.f246716v = aVar3.g(iIntValue);
                zArr[16] = true;
                return 0;
            case 17:
                this.f246717w = aVar3.c(iIntValue);
                zArr[17] = true;
                return 0;
            case 18:
                this.f246718x = aVar3.g(iIntValue);
                zArr[18] = true;
                return 0;
            case 19:
                this.f246720y = aVar3.g(iIntValue);
                zArr[19] = true;
                return 0;
            case 20:
                this.f246722z = aVar3.g(iIntValue);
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
                this.I = aVar3.g(iIntValue);
                zArr[29] = true;
                return 0;
            case 30:
                this.f246697J = aVar3.e(iIntValue);
                zArr[30] = true;
                return 0;
            case 31:
                this.K = aVar3.g(iIntValue);
                zArr[31] = true;
                return 0;
            case 32:
                this.L = aVar3.c(iIntValue);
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
            case 36:
                this.Q = aVar3.g(iIntValue);
                zArr[36] = true;
                return 0;
            case 37:
                this.R = aVar3.c(iIntValue);
                zArr[37] = true;
                return 0;
            case 38:
            case 40:
            case 48:
            case 51:
            default:
                return -1;
            case 39:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    pu puVar3 = new pu();
                    if (bArr != null && bArr.length > 0) {
                        puVar3.parseFrom(bArr);
                    }
                    this.S = puVar3;
                }
                zArr[39] = true;
                return 0;
            case 41:
                this.T = aVar3.c(iIntValue);
                zArr[41] = true;
                return 0;
            case 42:
                this.U = aVar3.g(iIntValue);
                zArr[42] = true;
                return 0;
            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
                this.V = aVar3.g(iIntValue);
                zArr[43] = true;
                return 0;
            case 44:
                this.W = aVar3.g(iIntValue);
                zArr[44] = true;
                return 0;
            case 45:
                this.X = aVar3.g(iIntValue);
                zArr[45] = true;
                return 0;
            case 46:
                this.Y = aVar3.g(iIntValue);
                zArr[46] = true;
                return 0;
            case 47:
                this.Z = aVar3.g(iIntValue);
                zArr[47] = true;
                return 0;
            case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
                this.f246709p0 = aVar3.c(iIntValue);
                zArr[49] = true;
                return 0;
            case 50:
                this.f246719x0 = aVar3.g(iIntValue);
                zArr[50] = true;
                return 0;
            case 52:
                this.f246721y0 = aVar3.g(iIntValue);
                zArr[52] = true;
                return 0;
            case 53:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    nj njVar = new nj();
                    if (bArr2 != null && bArr2.length > 0) {
                        njVar.parseFrom(bArr2);
                    }
                    this.f246704l1.add(njVar);
                }
                zArr[53] = true;
                return 0;
        }
    }
}
