package wq4;

import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.LinkedList;

/* loaded from: classes13.dex */
public class p40 extends com.tencent.mm.protobuf.f {
    public boolean A;
    public boolean B;
    public long C;
    public boolean D;
    public boolean E;
    public int F;
    public int G;
    public int H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public int f407039J;
    public String K;
    public String L;
    public String M;
    public String N;
    public String P;
    public String Q;
    public com.tencent.mm.protobuf.g R;
    public String S;
    public String T;
    public int U;
    public String V;
    public String W;
    public f25 X;
    public int Y;
    public int Z;

    /* renamed from: d, reason: collision with root package name */
    public String f407040d;

    /* renamed from: e, reason: collision with root package name */
    public String f407041e;

    /* renamed from: f, reason: collision with root package name */
    public String f407042f;

    /* renamed from: g, reason: collision with root package name */
    public String f407043g;

    /* renamed from: h, reason: collision with root package name */
    public String f407044h;

    /* renamed from: i, reason: collision with root package name */
    public String f407045i;

    /* renamed from: m, reason: collision with root package name */
    public int f407046m;

    /* renamed from: n, reason: collision with root package name */
    public String f407047n;

    /* renamed from: o, reason: collision with root package name */
    public String f407048o;

    /* renamed from: p, reason: collision with root package name */
    public int f407049p;

    /* renamed from: p0, reason: collision with root package name */
    public boolean f407050p0;

    /* renamed from: q, reason: collision with root package name */
    public int f407051q;

    /* renamed from: r, reason: collision with root package name */
    public int f407052r;

    /* renamed from: s, reason: collision with root package name */
    public int f407053s;

    /* renamed from: t, reason: collision with root package name */
    public int f407054t;

    /* renamed from: u, reason: collision with root package name */
    public int f407055u;

    /* renamed from: v, reason: collision with root package name */
    public int f407056v;

    /* renamed from: w, reason: collision with root package name */
    public int f407057w;

    /* renamed from: x, reason: collision with root package name */
    public int f407058x;

    /* renamed from: y, reason: collision with root package name */
    public int f407059y;

    /* renamed from: z, reason: collision with root package name */
    public int f407060z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p40)) {
            return false;
        }
        p40 p40Var = (p40) fVar;
        return oy0.f.a(this.f407040d, p40Var.f407040d) && oy0.f.a(this.f407041e, p40Var.f407041e) && oy0.f.a(this.f407042f, p40Var.f407042f) && oy0.f.a(this.f407043g, p40Var.f407043g) && oy0.f.a(this.f407044h, p40Var.f407044h) && oy0.f.a(this.f407045i, p40Var.f407045i) && oy0.f.a(Integer.valueOf(this.f407046m), Integer.valueOf(p40Var.f407046m)) && oy0.f.a(this.f407047n, p40Var.f407047n) && oy0.f.a(this.f407048o, p40Var.f407048o) && oy0.f.a(Integer.valueOf(this.f407049p), Integer.valueOf(p40Var.f407049p)) && oy0.f.a(Integer.valueOf(this.f407051q), Integer.valueOf(p40Var.f407051q)) && oy0.f.a(Integer.valueOf(this.f407052r), Integer.valueOf(p40Var.f407052r)) && oy0.f.a(Integer.valueOf(this.f407053s), Integer.valueOf(p40Var.f407053s)) && oy0.f.a(Integer.valueOf(this.f407054t), Integer.valueOf(p40Var.f407054t)) && oy0.f.a(Integer.valueOf(this.f407055u), Integer.valueOf(p40Var.f407055u)) && oy0.f.a(Integer.valueOf(this.f407056v), Integer.valueOf(p40Var.f407056v)) && oy0.f.a(Integer.valueOf(this.f407057w), Integer.valueOf(p40Var.f407057w)) && oy0.f.a(Integer.valueOf(this.f407058x), Integer.valueOf(p40Var.f407058x)) && oy0.f.a(Integer.valueOf(this.f407059y), Integer.valueOf(p40Var.f407059y)) && oy0.f.a(Integer.valueOf(this.f407060z), Integer.valueOf(p40Var.f407060z)) && oy0.f.a(Boolean.valueOf(this.A), Boolean.valueOf(p40Var.A)) && oy0.f.a(Boolean.valueOf(this.B), Boolean.valueOf(p40Var.B)) && oy0.f.a(Long.valueOf(this.C), Long.valueOf(p40Var.C)) && oy0.f.a(Boolean.valueOf(this.D), Boolean.valueOf(p40Var.D)) && oy0.f.a(Boolean.valueOf(this.E), Boolean.valueOf(p40Var.E)) && oy0.f.a(Integer.valueOf(this.F), Integer.valueOf(p40Var.F)) && oy0.f.a(Integer.valueOf(this.G), Integer.valueOf(p40Var.G)) && oy0.f.a(Integer.valueOf(this.H), Integer.valueOf(p40Var.H)) && oy0.f.a(Integer.valueOf(this.I), Integer.valueOf(p40Var.I)) && oy0.f.a(Integer.valueOf(this.f407039J), Integer.valueOf(p40Var.f407039J)) && oy0.f.a(this.K, p40Var.K) && oy0.f.a(this.L, p40Var.L) && oy0.f.a(this.M, p40Var.M) && oy0.f.a(this.N, p40Var.N) && oy0.f.a(this.P, p40Var.P) && oy0.f.a(this.Q, p40Var.Q) && oy0.f.a(this.R, p40Var.R) && oy0.f.a(this.S, p40Var.S) && oy0.f.a(this.T, p40Var.T) && oy0.f.a(Integer.valueOf(this.U), Integer.valueOf(p40Var.U)) && oy0.f.a(this.V, p40Var.V) && oy0.f.a(this.W, p40Var.W) && oy0.f.a(this.X, p40Var.X) && oy0.f.a(Integer.valueOf(this.Y), Integer.valueOf(p40Var.Y)) && oy0.f.a(Integer.valueOf(this.Z), Integer.valueOf(p40Var.Z)) && oy0.f.a(Boolean.valueOf(this.f407050p0), Boolean.valueOf(p40Var.f407050p0));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f407040d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f407041e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f407042f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f407043g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f407044h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f407045i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            aVar.e(7, this.f407046m);
            String str7 = this.f407047n;
            if (str7 != null) {
                aVar.j(8, str7);
            }
            String str8 = this.f407048o;
            if (str8 != null) {
                aVar.j(9, str8);
            }
            aVar.e(10, this.f407049p);
            aVar.e(11, this.f407051q);
            aVar.e(12, this.f407052r);
            aVar.e(13, this.f407053s);
            aVar.e(14, this.f407054t);
            aVar.e(15, this.f407055u);
            aVar.e(16, this.f407056v);
            aVar.e(17, this.f407057w);
            aVar.e(18, this.f407058x);
            aVar.e(19, this.f407059y);
            aVar.e(20, this.f407060z);
            aVar.a(21, this.A);
            aVar.a(22, this.B);
            aVar.h(23, this.C);
            aVar.a(24, this.D);
            aVar.a(25, this.E);
            aVar.e(27, this.F);
            aVar.e(28, this.G);
            aVar.e(31, this.H);
            aVar.e(32, this.I);
            aVar.e(33, this.f407039J);
            String str9 = this.K;
            if (str9 != null) {
                aVar.j(34, str9);
            }
            String str10 = this.L;
            if (str10 != null) {
                aVar.j(36, str10);
            }
            String str11 = this.M;
            if (str11 != null) {
                aVar.j(37, str11);
            }
            String str12 = this.N;
            if (str12 != null) {
                aVar.j(38, str12);
            }
            String str13 = this.P;
            if (str13 != null) {
                aVar.j(39, str13);
            }
            String str14 = this.Q;
            if (str14 != null) {
                aVar.j(40, str14);
            }
            com.tencent.mm.protobuf.g gVar = this.R;
            if (gVar != null) {
                aVar.b(41, gVar);
            }
            String str15 = this.S;
            if (str15 != null) {
                aVar.j(45, str15);
            }
            String str16 = this.T;
            if (str16 != null) {
                aVar.j(46, str16);
            }
            aVar.e(47, this.U);
            String str17 = this.V;
            if (str17 != null) {
                aVar.j(48, str17);
            }
            String str18 = this.W;
            if (str18 != null) {
                aVar.j(49, str18);
            }
            f25 f25Var = this.X;
            if (f25Var != null) {
                aVar.i(50, f25Var.computeSize());
                this.X.writeFields(aVar);
            }
            aVar.e(54, this.Y);
            aVar.e(55, this.Z);
            aVar.a(56, this.f407050p0);
            return 0;
        }
        if (i16 == 1) {
            String str19 = this.f407040d;
            int iJ = str19 != null ? gl5.a.j(1, str19) + 0 : 0;
            String str20 = this.f407041e;
            if (str20 != null) {
                iJ += gl5.a.j(2, str20);
            }
            String str21 = this.f407042f;
            if (str21 != null) {
                iJ += gl5.a.j(3, str21);
            }
            String str22 = this.f407043g;
            if (str22 != null) {
                iJ += gl5.a.j(4, str22);
            }
            String str23 = this.f407044h;
            if (str23 != null) {
                iJ += gl5.a.j(5, str23);
            }
            String str24 = this.f407045i;
            if (str24 != null) {
                iJ += gl5.a.j(6, str24);
            }
            int iE = iJ + gl5.a.e(7, this.f407046m);
            String str25 = this.f407047n;
            if (str25 != null) {
                iE += gl5.a.j(8, str25);
            }
            String str26 = this.f407048o;
            if (str26 != null) {
                iE += gl5.a.j(9, str26);
            }
            int iE2 = iE + gl5.a.e(10, this.f407049p) + gl5.a.e(11, this.f407051q) + gl5.a.e(12, this.f407052r) + gl5.a.e(13, this.f407053s) + gl5.a.e(14, this.f407054t) + gl5.a.e(15, this.f407055u) + gl5.a.e(16, this.f407056v) + gl5.a.e(17, this.f407057w) + gl5.a.e(18, this.f407058x) + gl5.a.e(19, this.f407059y) + gl5.a.e(20, this.f407060z) + gl5.a.a(21, this.A) + gl5.a.a(22, this.B) + gl5.a.h(23, this.C) + gl5.a.a(24, this.D) + gl5.a.a(25, this.E) + gl5.a.e(27, this.F) + gl5.a.e(28, this.G) + gl5.a.e(31, this.H) + gl5.a.e(32, this.I) + gl5.a.e(33, this.f407039J);
            String str27 = this.K;
            if (str27 != null) {
                iE2 += gl5.a.j(34, str27);
            }
            String str28 = this.L;
            if (str28 != null) {
                iE2 += gl5.a.j(36, str28);
            }
            String str29 = this.M;
            if (str29 != null) {
                iE2 += gl5.a.j(37, str29);
            }
            String str30 = this.N;
            if (str30 != null) {
                iE2 += gl5.a.j(38, str30);
            }
            String str31 = this.P;
            if (str31 != null) {
                iE2 += gl5.a.j(39, str31);
            }
            String str32 = this.Q;
            if (str32 != null) {
                iE2 += gl5.a.j(40, str32);
            }
            com.tencent.mm.protobuf.g gVar2 = this.R;
            if (gVar2 != null) {
                iE2 += gl5.a.b(41, gVar2);
            }
            String str33 = this.S;
            if (str33 != null) {
                iE2 += gl5.a.j(45, str33);
            }
            String str34 = this.T;
            if (str34 != null) {
                iE2 += gl5.a.j(46, str34);
            }
            int iE3 = iE2 + gl5.a.e(47, this.U);
            String str35 = this.V;
            if (str35 != null) {
                iE3 += gl5.a.j(48, str35);
            }
            String str36 = this.W;
            if (str36 != null) {
                iE3 += gl5.a.j(49, str36);
            }
            f25 f25Var2 = this.X;
            if (f25Var2 != null) {
                iE3 += gl5.a.i(50, f25Var2.computeSize());
            }
            return iE3 + gl5.a.e(54, this.Y) + gl5.a.e(55, this.Z) + gl5.a.a(56, this.f407050p0);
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
        p40 p40Var = (p40) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                p40Var.f407040d = aVar3.k(iIntValue);
                return 0;
            case 2:
                p40Var.f407041e = aVar3.k(iIntValue);
                return 0;
            case 3:
                p40Var.f407042f = aVar3.k(iIntValue);
                return 0;
            case 4:
                p40Var.f407043g = aVar3.k(iIntValue);
                return 0;
            case 5:
                p40Var.f407044h = aVar3.k(iIntValue);
                return 0;
            case 6:
                p40Var.f407045i = aVar3.k(iIntValue);
                return 0;
            case 7:
                p40Var.f407046m = aVar3.g(iIntValue);
                return 0;
            case 8:
                p40Var.f407047n = aVar3.k(iIntValue);
                return 0;
            case 9:
                p40Var.f407048o = aVar3.k(iIntValue);
                return 0;
            case 10:
                p40Var.f407049p = aVar3.g(iIntValue);
                return 0;
            case 11:
                p40Var.f407051q = aVar3.g(iIntValue);
                return 0;
            case 12:
                p40Var.f407052r = aVar3.g(iIntValue);
                return 0;
            case 13:
                p40Var.f407053s = aVar3.g(iIntValue);
                return 0;
            case 14:
                p40Var.f407054t = aVar3.g(iIntValue);
                return 0;
            case 15:
                p40Var.f407055u = aVar3.g(iIntValue);
                return 0;
            case 16:
                p40Var.f407056v = aVar3.g(iIntValue);
                return 0;
            case 17:
                p40Var.f407057w = aVar3.g(iIntValue);
                return 0;
            case 18:
                p40Var.f407058x = aVar3.g(iIntValue);
                return 0;
            case 19:
                p40Var.f407059y = aVar3.g(iIntValue);
                return 0;
            case 20:
                p40Var.f407060z = aVar3.g(iIntValue);
                return 0;
            case 21:
                p40Var.A = aVar3.c(iIntValue);
                return 0;
            case 22:
                p40Var.B = aVar3.c(iIntValue);
                return 0;
            case 23:
                p40Var.C = aVar3.i(iIntValue);
                return 0;
            case 24:
                p40Var.D = aVar3.c(iIntValue);
                return 0;
            case 25:
                p40Var.E = aVar3.c(iIntValue);
                return 0;
            case 26:
            case 29:
            case 30:
            case 35:
            case 42:
            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
            case 44:
            case 51:
            case 52:
            case 53:
            default:
                return -1;
            case 27:
                p40Var.F = aVar3.g(iIntValue);
                return 0;
            case 28:
                p40Var.G = aVar3.g(iIntValue);
                return 0;
            case 31:
                p40Var.H = aVar3.g(iIntValue);
                return 0;
            case 32:
                p40Var.I = aVar3.g(iIntValue);
                return 0;
            case 33:
                p40Var.f407039J = aVar3.g(iIntValue);
                return 0;
            case 34:
                p40Var.K = aVar3.k(iIntValue);
                return 0;
            case 36:
                p40Var.L = aVar3.k(iIntValue);
                return 0;
            case 37:
                p40Var.M = aVar3.k(iIntValue);
                return 0;
            case 38:
                p40Var.N = aVar3.k(iIntValue);
                return 0;
            case 39:
                p40Var.P = aVar3.k(iIntValue);
                return 0;
            case 40:
                p40Var.Q = aVar3.k(iIntValue);
                return 0;
            case 41:
                p40Var.R = aVar3.d(iIntValue);
                return 0;
            case 45:
                p40Var.S = aVar3.k(iIntValue);
                return 0;
            case 46:
                p40Var.T = aVar3.k(iIntValue);
                return 0;
            case 47:
                p40Var.U = aVar3.g(iIntValue);
                return 0;
            case 48:
                p40Var.V = aVar3.k(iIntValue);
                return 0;
            case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
                p40Var.W = aVar3.k(iIntValue);
                return 0;
            case 50:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    f25 f25Var3 = new f25();
                    if (bArr != null && bArr.length > 0) {
                        f25Var3.parseFrom(bArr);
                    }
                    p40Var.X = f25Var3;
                }
                return 0;
            case 54:
                p40Var.Y = aVar3.g(iIntValue);
                return 0;
            case 55:
                p40Var.Z = aVar3.g(iIntValue);
                return 0;
            case 56:
                p40Var.f407050p0 = aVar3.c(iIntValue);
                return 0;
        }
    }
}
