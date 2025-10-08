package com.tencent.wechat.mm.biz;

import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.plugin.appbrand.jsapi.a9;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class u2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f203532d = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f203533e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f203534f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f203535g = "";

    /* renamed from: h, reason: collision with root package name */
    public int f203536h = 0;

    /* renamed from: i, reason: collision with root package name */
    public int f203537i = 0;

    /* renamed from: m, reason: collision with root package name */
    public int f203539m = 0;

    /* renamed from: n, reason: collision with root package name */
    public int f203540n = 0;

    /* renamed from: o, reason: collision with root package name */
    public String f203541o = "";

    /* renamed from: p, reason: collision with root package name */
    public String f203542p = "";

    /* renamed from: q, reason: collision with root package name */
    public String f203545q = "";

    /* renamed from: r, reason: collision with root package name */
    public String f203547r = "";

    /* renamed from: s, reason: collision with root package name */
    public String f203548s = "";

    /* renamed from: t, reason: collision with root package name */
    public String f203549t = "";

    /* renamed from: u, reason: collision with root package name */
    public String f203550u = "";

    /* renamed from: v, reason: collision with root package name */
    public int f203551v = 0;

    /* renamed from: w, reason: collision with root package name */
    public String f203552w = "";

    /* renamed from: x, reason: collision with root package name */
    public int f203553x = 0;

    /* renamed from: y, reason: collision with root package name */
    public String f203555y = "";

    /* renamed from: z, reason: collision with root package name */
    public int f203557z = 0;
    public int A = 0;
    public int B = 0;
    public int C = 0;
    public int D = 0;
    public int E = 0;
    public int F = 0;
    public int G = 0;
    public int H = 0;
    public int I = 0;

    /* renamed from: J, reason: collision with root package name */
    public long f203531J = 0;
    public int K = 0;
    public t2 L = t2.f203516f;
    public String M = "";
    public int N = 0;
    public String P = "";
    public String Q = "";
    public int R = 0;
    public int S = 0;
    public String T = "";
    public String U = "";
    public int V = 0;
    public String W = "";
    public long X = 0;
    public int Y = 0;
    public int Z = 0;

    /* renamed from: p0, reason: collision with root package name */
    public boolean f203543p0 = false;

    /* renamed from: x0, reason: collision with root package name */
    public r2 f203554x0 = r2.f203466e;

    /* renamed from: y0, reason: collision with root package name */
    public int f203556y0 = 0;

    /* renamed from: l1, reason: collision with root package name */
    public String f203538l1 = "";

    /* renamed from: p1, reason: collision with root package name */
    public String f203544p1 = "";

    /* renamed from: q1, reason: collision with root package name */
    public String f203546q1 = "";

    static {
        new u2();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public u2 parseFrom(byte[] bArr) {
        return (u2) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u2)) {
            return false;
        }
        u2 u2Var = (u2) fVar;
        return oy0.f.a(Integer.valueOf(this.f203532d), Integer.valueOf(u2Var.f203532d)) && oy0.f.a(this.f203533e, u2Var.f203533e) && oy0.f.a(this.f203534f, u2Var.f203534f) && oy0.f.a(this.f203535g, u2Var.f203535g) && oy0.f.a(Integer.valueOf(this.f203536h), Integer.valueOf(u2Var.f203536h)) && oy0.f.a(Integer.valueOf(this.f203537i), Integer.valueOf(u2Var.f203537i)) && oy0.f.a(Integer.valueOf(this.f203539m), Integer.valueOf(u2Var.f203539m)) && oy0.f.a(Integer.valueOf(this.f203540n), Integer.valueOf(u2Var.f203540n)) && oy0.f.a(this.f203541o, u2Var.f203541o) && oy0.f.a(this.f203542p, u2Var.f203542p) && oy0.f.a(this.f203545q, u2Var.f203545q) && oy0.f.a(this.f203547r, u2Var.f203547r) && oy0.f.a(this.f203548s, u2Var.f203548s) && oy0.f.a(this.f203549t, u2Var.f203549t) && oy0.f.a(this.f203550u, u2Var.f203550u) && oy0.f.a(Integer.valueOf(this.f203551v), Integer.valueOf(u2Var.f203551v)) && oy0.f.a(this.f203552w, u2Var.f203552w) && oy0.f.a(Integer.valueOf(this.f203553x), Integer.valueOf(u2Var.f203553x)) && oy0.f.a(this.f203555y, u2Var.f203555y) && oy0.f.a(Integer.valueOf(this.f203557z), Integer.valueOf(u2Var.f203557z)) && oy0.f.a(Integer.valueOf(this.A), Integer.valueOf(u2Var.A)) && oy0.f.a(Integer.valueOf(this.B), Integer.valueOf(u2Var.B)) && oy0.f.a(Integer.valueOf(this.C), Integer.valueOf(u2Var.C)) && oy0.f.a(Integer.valueOf(this.D), Integer.valueOf(u2Var.D)) && oy0.f.a(Integer.valueOf(this.E), Integer.valueOf(u2Var.E)) && oy0.f.a(Integer.valueOf(this.F), Integer.valueOf(u2Var.F)) && oy0.f.a(Integer.valueOf(this.G), Integer.valueOf(u2Var.G)) && oy0.f.a(Integer.valueOf(this.H), Integer.valueOf(u2Var.H)) && oy0.f.a(Integer.valueOf(this.I), Integer.valueOf(u2Var.I)) && oy0.f.a(Long.valueOf(this.f203531J), Long.valueOf(u2Var.f203531J)) && oy0.f.a(Integer.valueOf(this.K), Integer.valueOf(u2Var.K)) && oy0.f.a(this.L, u2Var.L) && oy0.f.a(this.M, u2Var.M) && oy0.f.a(Integer.valueOf(this.N), Integer.valueOf(u2Var.N)) && oy0.f.a(this.P, u2Var.P) && oy0.f.a(this.Q, u2Var.Q) && oy0.f.a(Integer.valueOf(this.R), Integer.valueOf(u2Var.R)) && oy0.f.a(Integer.valueOf(this.S), Integer.valueOf(u2Var.S)) && oy0.f.a(this.T, u2Var.T) && oy0.f.a(this.U, u2Var.U) && oy0.f.a(Integer.valueOf(this.V), Integer.valueOf(u2Var.V)) && oy0.f.a(this.W, u2Var.W) && oy0.f.a(Long.valueOf(this.X), Long.valueOf(u2Var.X)) && oy0.f.a(Integer.valueOf(this.Y), Integer.valueOf(u2Var.Y)) && oy0.f.a(Integer.valueOf(this.Z), Integer.valueOf(u2Var.Z)) && oy0.f.a(Boolean.valueOf(this.f203543p0), Boolean.valueOf(u2Var.f203543p0)) && oy0.f.a(this.f203554x0, u2Var.f203554x0) && oy0.f.a(Integer.valueOf(this.f203556y0), Integer.valueOf(u2Var.f203556y0)) && oy0.f.a(this.f203538l1, u2Var.f203538l1) && oy0.f.a(this.f203544p1, u2Var.f203544p1) && oy0.f.a(this.f203546q1, u2Var.f203546q1);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new u2();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f203532d);
            String str = this.f203533e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f203534f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f203535g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.e(5, this.f203536h);
            aVar.e(6, this.f203537i);
            aVar.e(7, this.f203539m);
            aVar.e(8, this.f203540n);
            String str4 = this.f203541o;
            if (str4 != null) {
                aVar.j(11, str4);
            }
            String str5 = this.f203542p;
            if (str5 != null) {
                aVar.j(12, str5);
            }
            String str6 = this.f203545q;
            if (str6 != null) {
                aVar.j(13, str6);
            }
            String str7 = this.f203547r;
            if (str7 != null) {
                aVar.j(14, str7);
            }
            String str8 = this.f203548s;
            if (str8 != null) {
                aVar.j(15, str8);
            }
            String str9 = this.f203549t;
            if (str9 != null) {
                aVar.j(16, str9);
            }
            String str10 = this.f203550u;
            if (str10 != null) {
                aVar.j(17, str10);
            }
            aVar.e(18, this.f203551v);
            String str11 = this.f203552w;
            if (str11 != null) {
                aVar.j(19, str11);
            }
            aVar.e(20, this.f203553x);
            String str12 = this.f203555y;
            if (str12 != null) {
                aVar.j(21, str12);
            }
            aVar.e(22, this.f203557z);
            aVar.e(23, this.A);
            aVar.e(24, this.B);
            aVar.e(25, this.C);
            aVar.e(26, this.D);
            aVar.e(27, this.E);
            aVar.e(28, this.F);
            aVar.e(29, this.G);
            aVar.e(30, this.H);
            aVar.e(31, this.I);
            aVar.h(32, this.f203531J);
            aVar.e(33, this.K);
            t2 t2Var = this.L;
            if (t2Var != null) {
                aVar.i(50, t2Var.computeSize());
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
            aVar.a(69, this.f203543p0);
            r2 r2Var = this.f203554x0;
            if (r2Var != null) {
                aVar.i(70, r2Var.computeSize());
                this.f203554x0.writeFields(aVar);
            }
            aVar.e(73, this.f203556y0);
            String str19 = this.f203538l1;
            if (str19 != null) {
                aVar.j(74, str19);
            }
            String str20 = this.f203544p1;
            if (str20 != null) {
                aVar.j(75, str20);
            }
            String str21 = this.f203546q1;
            if (str21 != null) {
                aVar.j(76, str21);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f203532d) + 0;
            String str22 = this.f203533e;
            if (str22 != null) {
                iE += gl5.a.j(2, str22);
            }
            String str23 = this.f203534f;
            if (str23 != null) {
                iE += gl5.a.j(3, str23);
            }
            String str24 = this.f203535g;
            if (str24 != null) {
                iE += gl5.a.j(4, str24);
            }
            int iE2 = iE + gl5.a.e(5, this.f203536h) + gl5.a.e(6, this.f203537i) + gl5.a.e(7, this.f203539m) + gl5.a.e(8, this.f203540n);
            String str25 = this.f203541o;
            if (str25 != null) {
                iE2 += gl5.a.j(11, str25);
            }
            String str26 = this.f203542p;
            if (str26 != null) {
                iE2 += gl5.a.j(12, str26);
            }
            String str27 = this.f203545q;
            if (str27 != null) {
                iE2 += gl5.a.j(13, str27);
            }
            String str28 = this.f203547r;
            if (str28 != null) {
                iE2 += gl5.a.j(14, str28);
            }
            String str29 = this.f203548s;
            if (str29 != null) {
                iE2 += gl5.a.j(15, str29);
            }
            String str30 = this.f203549t;
            if (str30 != null) {
                iE2 += gl5.a.j(16, str30);
            }
            String str31 = this.f203550u;
            if (str31 != null) {
                iE2 += gl5.a.j(17, str31);
            }
            int iE3 = iE2 + gl5.a.e(18, this.f203551v);
            String str32 = this.f203552w;
            if (str32 != null) {
                iE3 += gl5.a.j(19, str32);
            }
            int iE4 = iE3 + gl5.a.e(20, this.f203553x);
            String str33 = this.f203555y;
            if (str33 != null) {
                iE4 += gl5.a.j(21, str33);
            }
            int iE5 = iE4 + gl5.a.e(22, this.f203557z) + gl5.a.e(23, this.A) + gl5.a.e(24, this.B) + gl5.a.e(25, this.C) + gl5.a.e(26, this.D) + gl5.a.e(27, this.E) + gl5.a.e(28, this.F) + gl5.a.e(29, this.G) + gl5.a.e(30, this.H) + gl5.a.e(31, this.I) + gl5.a.h(32, this.f203531J) + gl5.a.e(33, this.K);
            t2 t2Var2 = this.L;
            if (t2Var2 != null) {
                iE5 += gl5.a.i(50, t2Var2.computeSize());
            }
            String str34 = this.M;
            if (str34 != null) {
                iE5 += gl5.a.j(51, str34);
            }
            int iE6 = iE5 + gl5.a.e(52, this.N);
            String str35 = this.P;
            if (str35 != null) {
                iE6 += gl5.a.j(53, str35);
            }
            String str36 = this.Q;
            if (str36 != null) {
                iE6 += gl5.a.j(54, str36);
            }
            int iE7 = iE6 + gl5.a.e(55, this.R) + gl5.a.e(56, this.S);
            String str37 = this.T;
            if (str37 != null) {
                iE7 += gl5.a.j(57, str37);
            }
            String str38 = this.U;
            if (str38 != null) {
                iE7 += gl5.a.j(58, str38);
            }
            int iE8 = iE7 + gl5.a.e(59, this.V);
            String str39 = this.W;
            if (str39 != null) {
                iE8 += gl5.a.j(60, str39);
            }
            int iH = iE8 + gl5.a.h(66, this.X) + gl5.a.e(67, this.Y) + gl5.a.e(68, this.Z) + gl5.a.a(69, this.f203543p0);
            r2 r2Var2 = this.f203554x0;
            if (r2Var2 != null) {
                iH += gl5.a.i(70, r2Var2.computeSize());
            }
            int iE9 = iH + gl5.a.e(73, this.f203556y0);
            String str40 = this.f203538l1;
            if (str40 != null) {
                iE9 += gl5.a.j(74, str40);
            }
            String str41 = this.f203544p1;
            if (str41 != null) {
                iE9 += gl5.a.j(75, str41);
            }
            String str42 = this.f203546q1;
            return str42 != null ? iE9 + gl5.a.j(76, str42) : iE9;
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
                this.f203532d = aVar3.g(iIntValue);
                return 0;
            case 2:
                this.f203533e = aVar3.k(iIntValue);
                return 0;
            case 3:
                this.f203534f = aVar3.k(iIntValue);
                return 0;
            case 4:
                this.f203535g = aVar3.k(iIntValue);
                return 0;
            case 5:
                this.f203536h = aVar3.g(iIntValue);
                return 0;
            case 6:
                this.f203537i = aVar3.g(iIntValue);
                return 0;
            case 7:
                this.f203539m = aVar3.g(iIntValue);
                return 0;
            case 8:
                this.f203540n = aVar3.g(iIntValue);
                return 0;
            default:
                switch (iIntValue) {
                    case 11:
                        this.f203541o = aVar3.k(iIntValue);
                        return 0;
                    case 12:
                        this.f203542p = aVar3.k(iIntValue);
                        return 0;
                    case 13:
                        this.f203545q = aVar3.k(iIntValue);
                        return 0;
                    case 14:
                        this.f203547r = aVar3.k(iIntValue);
                        return 0;
                    case 15:
                        this.f203548s = aVar3.k(iIntValue);
                        return 0;
                    case 16:
                        this.f203549t = aVar3.k(iIntValue);
                        return 0;
                    case 17:
                        this.f203550u = aVar3.k(iIntValue);
                        return 0;
                    case 18:
                        this.f203551v = aVar3.g(iIntValue);
                        return 0;
                    case 19:
                        this.f203552w = aVar3.k(iIntValue);
                        return 0;
                    case 20:
                        this.f203553x = aVar3.g(iIntValue);
                        return 0;
                    case 21:
                        this.f203555y = aVar3.k(iIntValue);
                        return 0;
                    case 22:
                        this.f203557z = aVar3.g(iIntValue);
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
                        this.f203531J = aVar3.i(iIntValue);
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
                                    t2 t2Var3 = new t2();
                                    if (bArr != null && bArr.length > 0) {
                                        t2Var3.parseFrom(bArr);
                                    }
                                    this.L = t2Var3;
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
                            case com.tencent.mm.plugin.appbrand.jsapi.pay.s1.CTRL_INDEX /* 57 */:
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
                                        this.f203543p0 = aVar3.c(iIntValue);
                                        return 0;
                                    case 70:
                                        LinkedList linkedListJ2 = aVar3.j(iIntValue);
                                        int size2 = linkedListJ2.size();
                                        for (int i18 = 0; i18 < size2; i18++) {
                                            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                                            r2 r2Var3 = new r2();
                                            if (bArr2 != null && bArr2.length > 0) {
                                                r2Var3.parseFrom(bArr2);
                                            }
                                            this.f203554x0 = r2Var3;
                                        }
                                        return 0;
                                    default:
                                        switch (iIntValue) {
                                            case com.tencent.mm.plugin.appbrand.jsapi.share.h.CTRL_INDEX /* 73 */:
                                                this.f203556y0 = aVar3.g(iIntValue);
                                                return 0;
                                            case 74:
                                                this.f203538l1 = aVar3.k(iIntValue);
                                                return 0;
                                            case 75:
                                                this.f203544p1 = aVar3.k(iIntValue);
                                                return 0;
                                            case WXMediaMessage.IMediaObject.TYPE_MUSIC_VIDEO /* 76 */:
                                                this.f203546q1 = aVar3.k(iIntValue);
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
