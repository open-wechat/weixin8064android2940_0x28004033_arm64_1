package com.tencent.wechat.mm.brand_service;

import com.tencent.mm.plugin.appbrand.jsapi.a9;
import com.tencent.mm.plugin.appbrand.jsapi.pay.s1;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class v0 extends com.tencent.mm.protobuf.f {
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
    public long f204050J;
    public int K;
    public u0 L;
    public String M;
    public int N;
    public String P;
    public String Q;
    public int R;
    public int S;
    public String T;
    public String U;
    public int V;
    public String W;
    public long X;
    public int Y;
    public int Z;

    /* renamed from: d, reason: collision with root package name */
    public int f204051d;

    /* renamed from: e, reason: collision with root package name */
    public String f204052e;

    /* renamed from: f, reason: collision with root package name */
    public String f204053f;

    /* renamed from: g, reason: collision with root package name */
    public String f204054g;

    /* renamed from: h, reason: collision with root package name */
    public int f204055h;

    /* renamed from: i, reason: collision with root package name */
    public int f204056i;

    /* renamed from: l1, reason: collision with root package name */
    public String f204057l1;

    /* renamed from: m, reason: collision with root package name */
    public int f204058m;

    /* renamed from: n, reason: collision with root package name */
    public int f204059n;

    /* renamed from: o, reason: collision with root package name */
    public String f204060o;

    /* renamed from: p, reason: collision with root package name */
    public String f204061p;

    /* renamed from: p0, reason: collision with root package name */
    public boolean f204062p0;

    /* renamed from: p1, reason: collision with root package name */
    public String f204063p1;

    /* renamed from: q, reason: collision with root package name */
    public String f204064q;

    /* renamed from: r, reason: collision with root package name */
    public String f204065r;

    /* renamed from: s, reason: collision with root package name */
    public String f204066s;

    /* renamed from: t, reason: collision with root package name */
    public String f204067t;

    /* renamed from: u, reason: collision with root package name */
    public String f204068u;

    /* renamed from: v, reason: collision with root package name */
    public int f204069v;

    /* renamed from: w, reason: collision with root package name */
    public String f204070w;

    /* renamed from: x, reason: collision with root package name */
    public int f204071x;

    /* renamed from: x0, reason: collision with root package name */
    public s0 f204072x0;

    /* renamed from: y, reason: collision with root package name */
    public String f204073y;

    /* renamed from: y0, reason: collision with root package name */
    public int f204074y0;

    /* renamed from: z, reason: collision with root package name */
    public int f204075z;

    static {
        new v0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public v0 parseFrom(byte[] bArr) {
        return (v0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v0)) {
            return false;
        }
        v0 v0Var = (v0) fVar;
        return oy0.f.a(Integer.valueOf(this.f204051d), Integer.valueOf(v0Var.f204051d)) && oy0.f.a(this.f204052e, v0Var.f204052e) && oy0.f.a(this.f204053f, v0Var.f204053f) && oy0.f.a(this.f204054g, v0Var.f204054g) && oy0.f.a(Integer.valueOf(this.f204055h), Integer.valueOf(v0Var.f204055h)) && oy0.f.a(Integer.valueOf(this.f204056i), Integer.valueOf(v0Var.f204056i)) && oy0.f.a(Integer.valueOf(this.f204058m), Integer.valueOf(v0Var.f204058m)) && oy0.f.a(Integer.valueOf(this.f204059n), Integer.valueOf(v0Var.f204059n)) && oy0.f.a(this.f204060o, v0Var.f204060o) && oy0.f.a(this.f204061p, v0Var.f204061p) && oy0.f.a(this.f204064q, v0Var.f204064q) && oy0.f.a(this.f204065r, v0Var.f204065r) && oy0.f.a(this.f204066s, v0Var.f204066s) && oy0.f.a(this.f204067t, v0Var.f204067t) && oy0.f.a(this.f204068u, v0Var.f204068u) && oy0.f.a(Integer.valueOf(this.f204069v), Integer.valueOf(v0Var.f204069v)) && oy0.f.a(this.f204070w, v0Var.f204070w) && oy0.f.a(Integer.valueOf(this.f204071x), Integer.valueOf(v0Var.f204071x)) && oy0.f.a(this.f204073y, v0Var.f204073y) && oy0.f.a(Integer.valueOf(this.f204075z), Integer.valueOf(v0Var.f204075z)) && oy0.f.a(Integer.valueOf(this.A), Integer.valueOf(v0Var.A)) && oy0.f.a(Integer.valueOf(this.B), Integer.valueOf(v0Var.B)) && oy0.f.a(Integer.valueOf(this.C), Integer.valueOf(v0Var.C)) && oy0.f.a(Integer.valueOf(this.D), Integer.valueOf(v0Var.D)) && oy0.f.a(Integer.valueOf(this.E), Integer.valueOf(v0Var.E)) && oy0.f.a(Integer.valueOf(this.F), Integer.valueOf(v0Var.F)) && oy0.f.a(Integer.valueOf(this.G), Integer.valueOf(v0Var.G)) && oy0.f.a(Integer.valueOf(this.H), Integer.valueOf(v0Var.H)) && oy0.f.a(Integer.valueOf(this.I), Integer.valueOf(v0Var.I)) && oy0.f.a(Long.valueOf(this.f204050J), Long.valueOf(v0Var.f204050J)) && oy0.f.a(Integer.valueOf(this.K), Integer.valueOf(v0Var.K)) && oy0.f.a(this.L, v0Var.L) && oy0.f.a(this.M, v0Var.M) && oy0.f.a(Integer.valueOf(this.N), Integer.valueOf(v0Var.N)) && oy0.f.a(this.P, v0Var.P) && oy0.f.a(this.Q, v0Var.Q) && oy0.f.a(Integer.valueOf(this.R), Integer.valueOf(v0Var.R)) && oy0.f.a(Integer.valueOf(this.S), Integer.valueOf(v0Var.S)) && oy0.f.a(this.T, v0Var.T) && oy0.f.a(this.U, v0Var.U) && oy0.f.a(Integer.valueOf(this.V), Integer.valueOf(v0Var.V)) && oy0.f.a(this.W, v0Var.W) && oy0.f.a(Long.valueOf(this.X), Long.valueOf(v0Var.X)) && oy0.f.a(Integer.valueOf(this.Y), Integer.valueOf(v0Var.Y)) && oy0.f.a(Integer.valueOf(this.Z), Integer.valueOf(v0Var.Z)) && oy0.f.a(Boolean.valueOf(this.f204062p0), Boolean.valueOf(v0Var.f204062p0)) && oy0.f.a(this.f204072x0, v0Var.f204072x0) && oy0.f.a(Integer.valueOf(this.f204074y0), Integer.valueOf(v0Var.f204074y0)) && oy0.f.a(this.f204057l1, v0Var.f204057l1) && oy0.f.a(this.f204063p1, v0Var.f204063p1);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new v0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f204051d);
            String str = this.f204052e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f204053f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f204054g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.e(5, this.f204055h);
            aVar.e(6, this.f204056i);
            aVar.e(7, this.f204058m);
            aVar.e(8, this.f204059n);
            String str4 = this.f204060o;
            if (str4 != null) {
                aVar.j(11, str4);
            }
            String str5 = this.f204061p;
            if (str5 != null) {
                aVar.j(12, str5);
            }
            String str6 = this.f204064q;
            if (str6 != null) {
                aVar.j(13, str6);
            }
            String str7 = this.f204065r;
            if (str7 != null) {
                aVar.j(14, str7);
            }
            String str8 = this.f204066s;
            if (str8 != null) {
                aVar.j(15, str8);
            }
            String str9 = this.f204067t;
            if (str9 != null) {
                aVar.j(16, str9);
            }
            String str10 = this.f204068u;
            if (str10 != null) {
                aVar.j(17, str10);
            }
            aVar.e(18, this.f204069v);
            String str11 = this.f204070w;
            if (str11 != null) {
                aVar.j(19, str11);
            }
            aVar.e(20, this.f204071x);
            String str12 = this.f204073y;
            if (str12 != null) {
                aVar.j(21, str12);
            }
            aVar.e(22, this.f204075z);
            aVar.e(23, this.A);
            aVar.e(24, this.B);
            aVar.e(25, this.C);
            aVar.e(26, this.D);
            aVar.e(27, this.E);
            aVar.e(28, this.F);
            aVar.e(29, this.G);
            aVar.e(30, this.H);
            aVar.e(31, this.I);
            aVar.h(32, this.f204050J);
            aVar.e(33, this.K);
            u0 u0Var = this.L;
            if (u0Var != null) {
                aVar.i(50, u0Var.computeSize());
                this.L.writeFields(aVar);
            }
            String str13 = this.M;
            if (str13 != null) {
                aVar.j(51, str13);
            }
            aVar.e(52, this.N);
            String str14 = this.P;
            if (str14 != null) {
                aVar.j(53, str14);
            }
            String str15 = this.Q;
            if (str15 != null) {
                aVar.j(54, str15);
            }
            aVar.e(55, this.R);
            aVar.e(56, this.S);
            String str16 = this.T;
            if (str16 != null) {
                aVar.j(57, str16);
            }
            String str17 = this.U;
            if (str17 != null) {
                aVar.j(58, str17);
            }
            aVar.e(59, this.V);
            String str18 = this.W;
            if (str18 != null) {
                aVar.j(60, str18);
            }
            aVar.h(66, this.X);
            aVar.e(67, this.Y);
            aVar.e(68, this.Z);
            aVar.a(69, this.f204062p0);
            s0 s0Var = this.f204072x0;
            if (s0Var != null) {
                aVar.i(70, s0Var.computeSize());
                this.f204072x0.writeFields(aVar);
            }
            aVar.e(73, this.f204074y0);
            String str19 = this.f204057l1;
            if (str19 != null) {
                aVar.j(74, str19);
            }
            String str20 = this.f204063p1;
            if (str20 != null) {
                aVar.j(75, str20);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f204051d) + 0;
            String str21 = this.f204052e;
            if (str21 != null) {
                iE += gl5.a.j(2, str21);
            }
            String str22 = this.f204053f;
            if (str22 != null) {
                iE += gl5.a.j(3, str22);
            }
            String str23 = this.f204054g;
            if (str23 != null) {
                iE += gl5.a.j(4, str23);
            }
            int iE2 = iE + gl5.a.e(5, this.f204055h) + gl5.a.e(6, this.f204056i) + gl5.a.e(7, this.f204058m) + gl5.a.e(8, this.f204059n);
            String str24 = this.f204060o;
            if (str24 != null) {
                iE2 += gl5.a.j(11, str24);
            }
            String str25 = this.f204061p;
            if (str25 != null) {
                iE2 += gl5.a.j(12, str25);
            }
            String str26 = this.f204064q;
            if (str26 != null) {
                iE2 += gl5.a.j(13, str26);
            }
            String str27 = this.f204065r;
            if (str27 != null) {
                iE2 += gl5.a.j(14, str27);
            }
            String str28 = this.f204066s;
            if (str28 != null) {
                iE2 += gl5.a.j(15, str28);
            }
            String str29 = this.f204067t;
            if (str29 != null) {
                iE2 += gl5.a.j(16, str29);
            }
            String str30 = this.f204068u;
            if (str30 != null) {
                iE2 += gl5.a.j(17, str30);
            }
            int iE3 = iE2 + gl5.a.e(18, this.f204069v);
            String str31 = this.f204070w;
            if (str31 != null) {
                iE3 += gl5.a.j(19, str31);
            }
            int iE4 = iE3 + gl5.a.e(20, this.f204071x);
            String str32 = this.f204073y;
            if (str32 != null) {
                iE4 += gl5.a.j(21, str32);
            }
            int iE5 = iE4 + gl5.a.e(22, this.f204075z) + gl5.a.e(23, this.A) + gl5.a.e(24, this.B) + gl5.a.e(25, this.C) + gl5.a.e(26, this.D) + gl5.a.e(27, this.E) + gl5.a.e(28, this.F) + gl5.a.e(29, this.G) + gl5.a.e(30, this.H) + gl5.a.e(31, this.I) + gl5.a.h(32, this.f204050J) + gl5.a.e(33, this.K);
            u0 u0Var2 = this.L;
            if (u0Var2 != null) {
                iE5 += gl5.a.i(50, u0Var2.computeSize());
            }
            String str33 = this.M;
            if (str33 != null) {
                iE5 += gl5.a.j(51, str33);
            }
            int iE6 = iE5 + gl5.a.e(52, this.N);
            String str34 = this.P;
            if (str34 != null) {
                iE6 += gl5.a.j(53, str34);
            }
            String str35 = this.Q;
            if (str35 != null) {
                iE6 += gl5.a.j(54, str35);
            }
            int iE7 = iE6 + gl5.a.e(55, this.R) + gl5.a.e(56, this.S);
            String str36 = this.T;
            if (str36 != null) {
                iE7 += gl5.a.j(57, str36);
            }
            String str37 = this.U;
            if (str37 != null) {
                iE7 += gl5.a.j(58, str37);
            }
            int iE8 = iE7 + gl5.a.e(59, this.V);
            String str38 = this.W;
            if (str38 != null) {
                iE8 += gl5.a.j(60, str38);
            }
            int iH = iE8 + gl5.a.h(66, this.X) + gl5.a.e(67, this.Y) + gl5.a.e(68, this.Z) + gl5.a.a(69, this.f204062p0);
            s0 s0Var2 = this.f204072x0;
            if (s0Var2 != null) {
                iH += gl5.a.i(70, s0Var2.computeSize());
            }
            int iE9 = iH + gl5.a.e(73, this.f204074y0);
            String str39 = this.f204057l1;
            if (str39 != null) {
                iE9 += gl5.a.j(74, str39);
            }
            String str40 = this.f204063p1;
            return str40 != null ? iE9 + gl5.a.j(75, str40) : iE9;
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
                this.f204051d = aVar3.g(iIntValue);
                return 0;
            case 2:
                this.f204052e = aVar3.k(iIntValue);
                return 0;
            case 3:
                this.f204053f = aVar3.k(iIntValue);
                return 0;
            case 4:
                this.f204054g = aVar3.k(iIntValue);
                return 0;
            case 5:
                this.f204055h = aVar3.g(iIntValue);
                return 0;
            case 6:
                this.f204056i = aVar3.g(iIntValue);
                return 0;
            case 7:
                this.f204058m = aVar3.g(iIntValue);
                return 0;
            case 8:
                this.f204059n = aVar3.g(iIntValue);
                return 0;
            default:
                switch (iIntValue) {
                    case 11:
                        this.f204060o = aVar3.k(iIntValue);
                        return 0;
                    case 12:
                        this.f204061p = aVar3.k(iIntValue);
                        return 0;
                    case 13:
                        this.f204064q = aVar3.k(iIntValue);
                        return 0;
                    case 14:
                        this.f204065r = aVar3.k(iIntValue);
                        return 0;
                    case 15:
                        this.f204066s = aVar3.k(iIntValue);
                        return 0;
                    case 16:
                        this.f204067t = aVar3.k(iIntValue);
                        return 0;
                    case 17:
                        this.f204068u = aVar3.k(iIntValue);
                        return 0;
                    case 18:
                        this.f204069v = aVar3.g(iIntValue);
                        return 0;
                    case 19:
                        this.f204070w = aVar3.k(iIntValue);
                        return 0;
                    case 20:
                        this.f204071x = aVar3.g(iIntValue);
                        return 0;
                    case 21:
                        this.f204073y = aVar3.k(iIntValue);
                        return 0;
                    case 22:
                        this.f204075z = aVar3.g(iIntValue);
                        return 0;
                    case 23:
                        this.A = aVar3.g(iIntValue);
                        return 0;
                    case 24:
                        this.B = aVar3.g(iIntValue);
                        return 0;
                    case 25:
                        this.C = aVar3.g(iIntValue);
                        return 0;
                    case 26:
                        this.D = aVar3.g(iIntValue);
                        return 0;
                    case 27:
                        this.E = aVar3.g(iIntValue);
                        return 0;
                    case 28:
                        this.F = aVar3.g(iIntValue);
                        return 0;
                    case 29:
                        this.G = aVar3.g(iIntValue);
                        return 0;
                    case 30:
                        this.H = aVar3.g(iIntValue);
                        return 0;
                    case 31:
                        this.I = aVar3.g(iIntValue);
                        return 0;
                    case 32:
                        this.f204050J = aVar3.i(iIntValue);
                        return 0;
                    case 33:
                        this.K = aVar3.g(iIntValue);
                        return 0;
                    default:
                        switch (iIntValue) {
                            case 50:
                                LinkedList linkedListJ = aVar3.j(iIntValue);
                                int size = linkedListJ.size();
                                for (int i17 = 0; i17 < size; i17++) {
                                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                                    u0 u0Var3 = new u0();
                                    if (bArr != null && bArr.length > 0) {
                                        u0Var3.parseFrom(bArr);
                                    }
                                    this.L = u0Var3;
                                }
                                return 0;
                            case 51:
                                this.M = aVar3.k(iIntValue);
                                return 0;
                            case 52:
                                this.N = aVar3.g(iIntValue);
                                return 0;
                            case 53:
                                this.P = aVar3.k(iIntValue);
                                return 0;
                            case 54:
                                this.Q = aVar3.k(iIntValue);
                                return 0;
                            case 55:
                                this.R = aVar3.g(iIntValue);
                                return 0;
                            case 56:
                                this.S = aVar3.g(iIntValue);
                                return 0;
                            case s1.CTRL_INDEX /* 57 */:
                                this.T = aVar3.k(iIntValue);
                                return 0;
                            case 58:
                                this.U = aVar3.k(iIntValue);
                                return 0;
                            case a9.CTRL_INDEX /* 59 */:
                                this.V = aVar3.g(iIntValue);
                                return 0;
                            case 60:
                                this.W = aVar3.k(iIntValue);
                                return 0;
                            default:
                                switch (iIntValue) {
                                    case 66:
                                        this.X = aVar3.i(iIntValue);
                                        return 0;
                                    case 67:
                                        this.Y = aVar3.g(iIntValue);
                                        return 0;
                                    case 68:
                                        this.Z = aVar3.g(iIntValue);
                                        return 0;
                                    case 69:
                                        this.f204062p0 = aVar3.c(iIntValue);
                                        return 0;
                                    case 70:
                                        LinkedList linkedListJ2 = aVar3.j(iIntValue);
                                        int size2 = linkedListJ2.size();
                                        for (int i18 = 0; i18 < size2; i18++) {
                                            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                                            s0 s0Var3 = new s0();
                                            if (bArr2 != null && bArr2.length > 0) {
                                                s0Var3.parseFrom(bArr2);
                                            }
                                            this.f204072x0 = s0Var3;
                                        }
                                        return 0;
                                    default:
                                        switch (iIntValue) {
                                            case com.tencent.mm.plugin.appbrand.jsapi.share.h.CTRL_INDEX /* 73 */:
                                                this.f204074y0 = aVar3.g(iIntValue);
                                                return 0;
                                            case 74:
                                                this.f204057l1 = aVar3.k(iIntValue);
                                                return 0;
                                            case 75:
                                                this.f204063p1 = aVar3.k(iIntValue);
                                                return 0;
                                            default:
                                                return -1;
                                        }
                                }
                        }
                }
        }
    }
}
