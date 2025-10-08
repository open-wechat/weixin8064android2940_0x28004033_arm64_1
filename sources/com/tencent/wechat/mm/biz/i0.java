package com.tencent.wechat.mm.biz;

import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class i0 extends com.tencent.mm.protobuf.f {
    public com.tencent.mm.protobuf.g G;
    public int H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public int f203220J;
    public g3 K;
    public String L;
    public String M;
    public String N;
    public g1 P;
    public h0 Q;
    public g0 R;
    public int S;
    public int T;
    public String U;
    public String V;
    public String W;
    public int X;
    public String Y;
    public com.tencent.mm.protobuf.g Z;

    /* renamed from: d, reason: collision with root package name */
    public String f203221d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f203222e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f203223f = "";

    /* renamed from: g, reason: collision with root package name */
    public int f203224g = 0;

    /* renamed from: h, reason: collision with root package name */
    public String f203225h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f203226i = "";

    /* renamed from: m, reason: collision with root package name */
    public String f203227m = "";

    /* renamed from: n, reason: collision with root package name */
    public String f203228n = "";

    /* renamed from: o, reason: collision with root package name */
    public String f203229o = "";

    /* renamed from: p, reason: collision with root package name */
    public int f203230p = 0;

    /* renamed from: q, reason: collision with root package name */
    public String f203231q = "";

    /* renamed from: r, reason: collision with root package name */
    public int f203232r = 0;

    /* renamed from: s, reason: collision with root package name */
    public int f203233s = 0;

    /* renamed from: t, reason: collision with root package name */
    public int f203234t = 0;

    /* renamed from: u, reason: collision with root package name */
    public int f203235u = 0;

    /* renamed from: v, reason: collision with root package name */
    public String f203236v = "";

    /* renamed from: w, reason: collision with root package name */
    public String f203237w = "";

    /* renamed from: x, reason: collision with root package name */
    public int f203238x = 0;

    /* renamed from: y, reason: collision with root package name */
    public int f203239y = 0;

    /* renamed from: z, reason: collision with root package name */
    public int f203240z = 0;
    public String A = "";
    public String B = "";
    public int C = 0;
    public String D = "";
    public int E = 0;
    public int F = 0;

    static {
        new i0();
    }

    public i0() {
        com.tencent.mm.protobuf.g gVar = com.tencent.mm.protobuf.g.f181695b;
        this.G = gVar;
        this.H = 0;
        this.I = 0;
        this.f203220J = 0;
        this.K = g3.f203197g;
        this.L = "";
        this.M = "";
        this.N = "";
        this.P = g1.f203174w;
        this.Q = h0.f203201g;
        this.R = g0.f203172e;
        this.S = 0;
        this.T = 0;
        this.U = "";
        this.V = "";
        this.W = "";
        this.X = 0;
        this.Y = "";
        this.Z = gVar;
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public i0 parseFrom(byte[] bArr) {
        return (i0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) fVar;
        return oy0.f.a(this.f203221d, i0Var.f203221d) && oy0.f.a(this.f203222e, i0Var.f203222e) && oy0.f.a(this.f203223f, i0Var.f203223f) && oy0.f.a(Integer.valueOf(this.f203224g), Integer.valueOf(i0Var.f203224g)) && oy0.f.a(this.f203225h, i0Var.f203225h) && oy0.f.a(this.f203226i, i0Var.f203226i) && oy0.f.a(this.f203227m, i0Var.f203227m) && oy0.f.a(this.f203228n, i0Var.f203228n) && oy0.f.a(this.f203229o, i0Var.f203229o) && oy0.f.a(Integer.valueOf(this.f203230p), Integer.valueOf(i0Var.f203230p)) && oy0.f.a(this.f203231q, i0Var.f203231q) && oy0.f.a(Integer.valueOf(this.f203232r), Integer.valueOf(i0Var.f203232r)) && oy0.f.a(Integer.valueOf(this.f203233s), Integer.valueOf(i0Var.f203233s)) && oy0.f.a(Integer.valueOf(this.f203234t), Integer.valueOf(i0Var.f203234t)) && oy0.f.a(Integer.valueOf(this.f203235u), Integer.valueOf(i0Var.f203235u)) && oy0.f.a(this.f203236v, i0Var.f203236v) && oy0.f.a(this.f203237w, i0Var.f203237w) && oy0.f.a(Integer.valueOf(this.f203238x), Integer.valueOf(i0Var.f203238x)) && oy0.f.a(Integer.valueOf(this.f203239y), Integer.valueOf(i0Var.f203239y)) && oy0.f.a(Integer.valueOf(this.f203240z), Integer.valueOf(i0Var.f203240z)) && oy0.f.a(this.A, i0Var.A) && oy0.f.a(this.B, i0Var.B) && oy0.f.a(Integer.valueOf(this.C), Integer.valueOf(i0Var.C)) && oy0.f.a(this.D, i0Var.D) && oy0.f.a(Integer.valueOf(this.E), Integer.valueOf(i0Var.E)) && oy0.f.a(Integer.valueOf(this.F), Integer.valueOf(i0Var.F)) && oy0.f.a(this.G, i0Var.G) && oy0.f.a(Integer.valueOf(this.H), Integer.valueOf(i0Var.H)) && oy0.f.a(Integer.valueOf(this.I), Integer.valueOf(i0Var.I)) && oy0.f.a(Integer.valueOf(this.f203220J), Integer.valueOf(i0Var.f203220J)) && oy0.f.a(this.K, i0Var.K) && oy0.f.a(this.L, i0Var.L) && oy0.f.a(this.M, i0Var.M) && oy0.f.a(this.N, i0Var.N) && oy0.f.a(this.P, i0Var.P) && oy0.f.a(this.Q, i0Var.Q) && oy0.f.a(this.R, i0Var.R) && oy0.f.a(Integer.valueOf(this.S), Integer.valueOf(i0Var.S)) && oy0.f.a(Integer.valueOf(this.T), Integer.valueOf(i0Var.T)) && oy0.f.a(this.U, i0Var.U) && oy0.f.a(this.V, i0Var.V) && oy0.f.a(this.W, i0Var.W) && oy0.f.a(Integer.valueOf(this.X), Integer.valueOf(i0Var.X)) && oy0.f.a(this.Y, i0Var.Y) && oy0.f.a(this.Z, i0Var.Z);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new i0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f203221d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f203222e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f203223f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.e(4, this.f203224g);
            String str4 = this.f203225h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f203226i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f203227m;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            String str7 = this.f203228n;
            if (str7 != null) {
                aVar.j(8, str7);
            }
            String str8 = this.f203229o;
            if (str8 != null) {
                aVar.j(9, str8);
            }
            aVar.e(10, this.f203230p);
            String str9 = this.f203231q;
            if (str9 != null) {
                aVar.j(11, str9);
            }
            aVar.e(12, this.f203232r);
            aVar.e(13, this.f203233s);
            aVar.e(14, this.f203234t);
            aVar.e(15, this.f203235u);
            String str10 = this.f203236v;
            if (str10 != null) {
                aVar.j(16, str10);
            }
            String str11 = this.f203237w;
            if (str11 != null) {
                aVar.j(17, str11);
            }
            aVar.e(18, this.f203238x);
            aVar.e(19, this.f203239y);
            aVar.e(20, this.f203240z);
            String str12 = this.A;
            if (str12 != null) {
                aVar.j(21, str12);
            }
            String str13 = this.B;
            if (str13 != null) {
                aVar.j(22, str13);
            }
            aVar.e(23, this.C);
            String str14 = this.D;
            if (str14 != null) {
                aVar.j(24, str14);
            }
            aVar.e(25, this.E);
            aVar.e(26, this.F);
            com.tencent.mm.protobuf.g gVar = this.G;
            if (gVar != null) {
                aVar.b(27, gVar);
            }
            aVar.e(28, this.H);
            aVar.e(29, this.I);
            aVar.e(30, this.f203220J);
            g3 g3Var = this.K;
            if (g3Var != null) {
                aVar.i(31, g3Var.computeSize());
                this.K.writeFields(aVar);
            }
            String str15 = this.L;
            if (str15 != null) {
                aVar.j(32, str15);
            }
            String str16 = this.M;
            if (str16 != null) {
                aVar.j(33, str16);
            }
            String str17 = this.N;
            if (str17 != null) {
                aVar.j(36, str17);
            }
            g1 g1Var = this.P;
            if (g1Var != null) {
                aVar.i(39, g1Var.computeSize());
                this.P.writeFields(aVar);
            }
            h0 h0Var = this.Q;
            if (h0Var != null) {
                aVar.i(40, h0Var.computeSize());
                this.Q.writeFields(aVar);
            }
            g0 g0Var = this.R;
            if (g0Var != null) {
                aVar.i(41, g0Var.computeSize());
                this.R.writeFields(aVar);
            }
            aVar.e(42, this.S);
            aVar.e(43, this.T);
            String str18 = this.U;
            if (str18 != null) {
                aVar.j(45, str18);
            }
            String str19 = this.V;
            if (str19 != null) {
                aVar.j(46, str19);
            }
            String str20 = this.W;
            if (str20 != null) {
                aVar.j(47, str20);
            }
            aVar.e(48, this.X);
            String str21 = this.Y;
            if (str21 != null) {
                aVar.j(51, str21);
            }
            com.tencent.mm.protobuf.g gVar2 = this.Z;
            if (gVar2 != null) {
                aVar.b(55, gVar2);
            }
            return 0;
        }
        if (i16 == 1) {
            String str22 = this.f203221d;
            int iJ = str22 != null ? gl5.a.j(1, str22) + 0 : 0;
            String str23 = this.f203222e;
            if (str23 != null) {
                iJ += gl5.a.j(2, str23);
            }
            String str24 = this.f203223f;
            if (str24 != null) {
                iJ += gl5.a.j(3, str24);
            }
            int iE = iJ + gl5.a.e(4, this.f203224g);
            String str25 = this.f203225h;
            if (str25 != null) {
                iE += gl5.a.j(5, str25);
            }
            String str26 = this.f203226i;
            if (str26 != null) {
                iE += gl5.a.j(6, str26);
            }
            String str27 = this.f203227m;
            if (str27 != null) {
                iE += gl5.a.j(7, str27);
            }
            String str28 = this.f203228n;
            if (str28 != null) {
                iE += gl5.a.j(8, str28);
            }
            String str29 = this.f203229o;
            if (str29 != null) {
                iE += gl5.a.j(9, str29);
            }
            int iE2 = iE + gl5.a.e(10, this.f203230p);
            String str30 = this.f203231q;
            if (str30 != null) {
                iE2 += gl5.a.j(11, str30);
            }
            int iE3 = iE2 + gl5.a.e(12, this.f203232r) + gl5.a.e(13, this.f203233s) + gl5.a.e(14, this.f203234t) + gl5.a.e(15, this.f203235u);
            String str31 = this.f203236v;
            if (str31 != null) {
                iE3 += gl5.a.j(16, str31);
            }
            String str32 = this.f203237w;
            if (str32 != null) {
                iE3 += gl5.a.j(17, str32);
            }
            int iE4 = iE3 + gl5.a.e(18, this.f203238x) + gl5.a.e(19, this.f203239y) + gl5.a.e(20, this.f203240z);
            String str33 = this.A;
            if (str33 != null) {
                iE4 += gl5.a.j(21, str33);
            }
            String str34 = this.B;
            if (str34 != null) {
                iE4 += gl5.a.j(22, str34);
            }
            int iE5 = iE4 + gl5.a.e(23, this.C);
            String str35 = this.D;
            if (str35 != null) {
                iE5 += gl5.a.j(24, str35);
            }
            int iE6 = iE5 + gl5.a.e(25, this.E) + gl5.a.e(26, this.F);
            com.tencent.mm.protobuf.g gVar3 = this.G;
            if (gVar3 != null) {
                iE6 += gl5.a.b(27, gVar3);
            }
            int iE7 = iE6 + gl5.a.e(28, this.H) + gl5.a.e(29, this.I) + gl5.a.e(30, this.f203220J);
            g3 g3Var2 = this.K;
            if (g3Var2 != null) {
                iE7 += gl5.a.i(31, g3Var2.computeSize());
            }
            String str36 = this.L;
            if (str36 != null) {
                iE7 += gl5.a.j(32, str36);
            }
            String str37 = this.M;
            if (str37 != null) {
                iE7 += gl5.a.j(33, str37);
            }
            String str38 = this.N;
            if (str38 != null) {
                iE7 += gl5.a.j(36, str38);
            }
            g1 g1Var2 = this.P;
            if (g1Var2 != null) {
                iE7 += gl5.a.i(39, g1Var2.computeSize());
            }
            h0 h0Var2 = this.Q;
            if (h0Var2 != null) {
                iE7 += gl5.a.i(40, h0Var2.computeSize());
            }
            g0 g0Var2 = this.R;
            if (g0Var2 != null) {
                iE7 += gl5.a.i(41, g0Var2.computeSize());
            }
            int iE8 = iE7 + gl5.a.e(42, this.S) + gl5.a.e(43, this.T);
            String str39 = this.U;
            if (str39 != null) {
                iE8 += gl5.a.j(45, str39);
            }
            String str40 = this.V;
            if (str40 != null) {
                iE8 += gl5.a.j(46, str40);
            }
            String str41 = this.W;
            if (str41 != null) {
                iE8 += gl5.a.j(47, str41);
            }
            int iE9 = iE8 + gl5.a.e(48, this.X);
            String str42 = this.Y;
            if (str42 != null) {
                iE9 += gl5.a.j(51, str42);
            }
            com.tencent.mm.protobuf.g gVar4 = this.Z;
            return gVar4 != null ? iE9 + gl5.a.b(55, gVar4) : iE9;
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
                this.f203221d = aVar3.k(iIntValue);
                return 0;
            case 2:
                this.f203222e = aVar3.k(iIntValue);
                return 0;
            case 3:
                this.f203223f = aVar3.k(iIntValue);
                return 0;
            case 4:
                this.f203224g = aVar3.g(iIntValue);
                return 0;
            case 5:
                this.f203225h = aVar3.k(iIntValue);
                return 0;
            case 6:
                this.f203226i = aVar3.k(iIntValue);
                return 0;
            case 7:
                this.f203227m = aVar3.k(iIntValue);
                return 0;
            case 8:
                this.f203228n = aVar3.k(iIntValue);
                return 0;
            case 9:
                this.f203229o = aVar3.k(iIntValue);
                return 0;
            case 10:
                this.f203230p = aVar3.g(iIntValue);
                return 0;
            case 11:
                this.f203231q = aVar3.k(iIntValue);
                return 0;
            case 12:
                this.f203232r = aVar3.g(iIntValue);
                return 0;
            case 13:
                this.f203233s = aVar3.g(iIntValue);
                return 0;
            case 14:
                this.f203234t = aVar3.g(iIntValue);
                return 0;
            case 15:
                this.f203235u = aVar3.g(iIntValue);
                return 0;
            case 16:
                this.f203236v = aVar3.k(iIntValue);
                return 0;
            case 17:
                this.f203237w = aVar3.k(iIntValue);
                return 0;
            case 18:
                this.f203238x = aVar3.g(iIntValue);
                return 0;
            case 19:
                this.f203239y = aVar3.g(iIntValue);
                return 0;
            case 20:
                this.f203240z = aVar3.g(iIntValue);
                return 0;
            case 21:
                this.A = aVar3.k(iIntValue);
                return 0;
            case 22:
                this.B = aVar3.k(iIntValue);
                return 0;
            case 23:
                this.C = aVar3.g(iIntValue);
                return 0;
            case 24:
                this.D = aVar3.k(iIntValue);
                return 0;
            case 25:
                this.E = aVar3.g(iIntValue);
                return 0;
            case 26:
                this.F = aVar3.g(iIntValue);
                return 0;
            case 27:
                this.G = aVar3.d(iIntValue);
                return 0;
            case 28:
                this.H = aVar3.g(iIntValue);
                return 0;
            case 29:
                this.I = aVar3.g(iIntValue);
                return 0;
            case 30:
                this.f203220J = aVar3.g(iIntValue);
                return 0;
            case 31:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    g3 g3Var3 = new g3();
                    if (bArr != null && bArr.length > 0) {
                        g3Var3.parseFrom(bArr);
                    }
                    this.K = g3Var3;
                }
                return 0;
            case 32:
                this.L = aVar3.k(iIntValue);
                return 0;
            case 33:
                this.M = aVar3.k(iIntValue);
                return 0;
            case 34:
            case 35:
            case 37:
            case 38:
            case 44:
            case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
            case 50:
            case 52:
            case 53:
            case 54:
            default:
                return -1;
            case 36:
                this.N = aVar3.k(iIntValue);
                return 0;
            case 39:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    g1 g1Var3 = new g1();
                    if (bArr2 != null && bArr2.length > 0) {
                        g1Var3.parseFrom(bArr2);
                    }
                    this.P = g1Var3;
                }
                return 0;
            case 40:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    h0 h0Var3 = new h0();
                    if (bArr3 != null && bArr3.length > 0) {
                        h0Var3.parseFrom(bArr3);
                    }
                    this.Q = h0Var3;
                }
                return 0;
            case 41:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    g0 g0Var3 = new g0();
                    if (bArr4 != null && bArr4.length > 0) {
                        g0Var3.parseFrom(bArr4);
                    }
                    this.R = g0Var3;
                }
                return 0;
            case 42:
                this.S = aVar3.g(iIntValue);
                return 0;
            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
                this.T = aVar3.g(iIntValue);
                return 0;
            case 45:
                this.U = aVar3.k(iIntValue);
                return 0;
            case 46:
                this.V = aVar3.k(iIntValue);
                return 0;
            case 47:
                this.W = aVar3.k(iIntValue);
                return 0;
            case 48:
                this.X = aVar3.g(iIntValue);
                return 0;
            case 51:
                this.Y = aVar3.k(iIntValue);
                return 0;
            case 55:
                this.Z = aVar3.d(iIntValue);
                return 0;
        }
    }
}
