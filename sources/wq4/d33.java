package wq4;

import com.tencent.mm.opensdk.constants.ConstantsAPI;
import java.util.LinkedList;

/* loaded from: classes13.dex */
public class d33 extends yf5 {
    public String A;
    public String B;
    public int C;
    public String D;
    public String E;
    public String F;
    public String G;
    public String H;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public String f397013J;
    public String K;
    public String L;
    public int M;
    public String N;
    public String P;
    public String Q;
    public String R;
    public String S;
    public String T;
    public int U;
    public String V;
    public String W;
    public String X;
    public String Y;

    /* renamed from: d, reason: collision with root package name */
    public String f397014d;

    /* renamed from: e, reason: collision with root package name */
    public String f397015e;

    /* renamed from: f, reason: collision with root package name */
    public String f397016f;

    /* renamed from: g, reason: collision with root package name */
    public String f397017g;

    /* renamed from: h, reason: collision with root package name */
    public String f397018h;

    /* renamed from: i, reason: collision with root package name */
    public String f397019i;

    /* renamed from: m, reason: collision with root package name */
    public String f397020m;

    /* renamed from: n, reason: collision with root package name */
    public String f397021n;

    /* renamed from: o, reason: collision with root package name */
    public String f397022o;

    /* renamed from: p, reason: collision with root package name */
    public String f397023p;

    /* renamed from: q, reason: collision with root package name */
    public String f397024q;

    /* renamed from: r, reason: collision with root package name */
    public String f397025r;

    /* renamed from: s, reason: collision with root package name */
    public String f397026s;

    /* renamed from: t, reason: collision with root package name */
    public String f397027t;

    /* renamed from: u, reason: collision with root package name */
    public String f397028u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f397029v = false;

    /* renamed from: w, reason: collision with root package name */
    public int f397030w;

    /* renamed from: x, reason: collision with root package name */
    public int f397031x;

    /* renamed from: y, reason: collision with root package name */
    public int f397032y;

    /* renamed from: z, reason: collision with root package name */
    public String f397033z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d33)) {
            return false;
        }
        d33 d33Var = (d33) fVar;
        return oy0.f.a(this.BaseResponse, d33Var.BaseResponse) && oy0.f.a(this.f397014d, d33Var.f397014d) && oy0.f.a(this.f397015e, d33Var.f397015e) && oy0.f.a(this.f397016f, d33Var.f397016f) && oy0.f.a(this.f397017g, d33Var.f397017g) && oy0.f.a(this.f397018h, d33Var.f397018h) && oy0.f.a(this.f397019i, d33Var.f397019i) && oy0.f.a(this.f397020m, d33Var.f397020m) && oy0.f.a(this.f397021n, d33Var.f397021n) && oy0.f.a(this.f397022o, d33Var.f397022o) && oy0.f.a(this.f397023p, d33Var.f397023p) && oy0.f.a(this.f397024q, d33Var.f397024q) && oy0.f.a(this.f397025r, d33Var.f397025r) && oy0.f.a(this.f397026s, d33Var.f397026s) && oy0.f.a(this.f397027t, d33Var.f397027t) && oy0.f.a(this.f397028u, d33Var.f397028u) && oy0.f.a(Boolean.valueOf(this.f397029v), Boolean.valueOf(d33Var.f397029v)) && oy0.f.a(Integer.valueOf(this.f397030w), Integer.valueOf(d33Var.f397030w)) && oy0.f.a(Integer.valueOf(this.f397031x), Integer.valueOf(d33Var.f397031x)) && oy0.f.a(Integer.valueOf(this.f397032y), Integer.valueOf(d33Var.f397032y)) && oy0.f.a(this.f397033z, d33Var.f397033z) && oy0.f.a(this.A, d33Var.A) && oy0.f.a(this.B, d33Var.B) && oy0.f.a(Integer.valueOf(this.C), Integer.valueOf(d33Var.C)) && oy0.f.a(this.D, d33Var.D) && oy0.f.a(this.E, d33Var.E) && oy0.f.a(this.F, d33Var.F) && oy0.f.a(this.G, d33Var.G) && oy0.f.a(this.H, d33Var.H) && oy0.f.a(this.I, d33Var.I) && oy0.f.a(this.f397013J, d33Var.f397013J) && oy0.f.a(this.K, d33Var.K) && oy0.f.a(this.L, d33Var.L) && oy0.f.a(Integer.valueOf(this.M), Integer.valueOf(d33Var.M)) && oy0.f.a(this.N, d33Var.N) && oy0.f.a(this.P, d33Var.P) && oy0.f.a(this.Q, d33Var.Q) && oy0.f.a(this.R, d33Var.R) && oy0.f.a(this.S, d33Var.S) && oy0.f.a(this.T, d33Var.T) && oy0.f.a(Integer.valueOf(this.U), Integer.valueOf(d33Var.U)) && oy0.f.a(this.V, d33Var.V) && oy0.f.a(this.W, d33Var.W) && oy0.f.a(this.X, d33Var.X) && oy0.f.a(this.Y, d33Var.Y);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            String str = this.f397014d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f397015e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f397016f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f397017g;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f397018h;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f397019i;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            String str7 = this.f397020m;
            if (str7 != null) {
                aVar.j(8, str7);
            }
            String str8 = this.f397021n;
            if (str8 != null) {
                aVar.j(9, str8);
            }
            String str9 = this.f397022o;
            if (str9 != null) {
                aVar.j(10, str9);
            }
            String str10 = this.f397023p;
            if (str10 != null) {
                aVar.j(11, str10);
            }
            String str11 = this.f397024q;
            if (str11 != null) {
                aVar.j(12, str11);
            }
            String str12 = this.f397025r;
            if (str12 != null) {
                aVar.j(13, str12);
            }
            String str13 = this.f397026s;
            if (str13 != null) {
                aVar.j(14, str13);
            }
            String str14 = this.f397027t;
            if (str14 != null) {
                aVar.j(15, str14);
            }
            String str15 = this.f397028u;
            if (str15 != null) {
                aVar.j(16, str15);
            }
            aVar.a(17, this.f397029v);
            aVar.e(18, this.f397030w);
            aVar.e(19, this.f397031x);
            aVar.e(20, this.f397032y);
            String str16 = this.f397033z;
            if (str16 != null) {
                aVar.j(21, str16);
            }
            String str17 = this.A;
            if (str17 != null) {
                aVar.j(22, str17);
            }
            String str18 = this.B;
            if (str18 != null) {
                aVar.j(23, str18);
            }
            aVar.e(24, this.C);
            String str19 = this.D;
            if (str19 != null) {
                aVar.j(25, str19);
            }
            String str20 = this.E;
            if (str20 != null) {
                aVar.j(26, str20);
            }
            String str21 = this.F;
            if (str21 != null) {
                aVar.j(27, str21);
            }
            String str22 = this.G;
            if (str22 != null) {
                aVar.j(28, str22);
            }
            String str23 = this.H;
            if (str23 != null) {
                aVar.j(29, str23);
            }
            String str24 = this.I;
            if (str24 != null) {
                aVar.j(30, str24);
            }
            String str25 = this.f397013J;
            if (str25 != null) {
                aVar.j(31, str25);
            }
            String str26 = this.K;
            if (str26 != null) {
                aVar.j(32, str26);
            }
            String str27 = this.L;
            if (str27 != null) {
                aVar.j(33, str27);
            }
            aVar.e(37, this.M);
            String str28 = this.N;
            if (str28 != null) {
                aVar.j(38, str28);
            }
            String str29 = this.P;
            if (str29 != null) {
                aVar.j(39, str29);
            }
            String str30 = this.Q;
            if (str30 != null) {
                aVar.j(40, str30);
            }
            String str31 = this.R;
            if (str31 != null) {
                aVar.j(41, str31);
            }
            String str32 = this.S;
            if (str32 != null) {
                aVar.j(42, str32);
            }
            String str33 = this.T;
            if (str33 != null) {
                aVar.j(43, str33);
            }
            aVar.e(44, this.U);
            String str34 = this.V;
            if (str34 != null) {
                aVar.j(45, str34);
            }
            String str35 = this.W;
            if (str35 != null) {
                aVar.j(46, str35);
            }
            String str36 = this.X;
            if (str36 != null) {
                aVar.j(47, str36);
            }
            String str37 = this.Y;
            if (str37 != null) {
                aVar.j(48, str37);
            }
            return 0;
        }
        if (i16 != 1) {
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
            d33 d33Var = (d33) objArr[1];
            int iIntValue = ((Integer) objArr[2]).intValue();
            switch (iIntValue) {
                case 1:
                    LinkedList linkedListJ = aVar3.j(iIntValue);
                    int size = linkedListJ.size();
                    for (int i17 = 0; i17 < size; i17++) {
                        byte[] bArr = (byte[]) linkedListJ.get(i17);
                        kd kdVar2 = new kd();
                        if (bArr != null && bArr.length > 0) {
                            kdVar2.parseFrom(bArr);
                        }
                        d33Var.BaseResponse = kdVar2;
                    }
                    return 0;
                case 2:
                    d33Var.f397014d = aVar3.k(iIntValue);
                    return 0;
                case 3:
                    d33Var.f397015e = aVar3.k(iIntValue);
                    return 0;
                case 4:
                    d33Var.f397016f = aVar3.k(iIntValue);
                    return 0;
                case 5:
                    d33Var.f397017g = aVar3.k(iIntValue);
                    return 0;
                case 6:
                    d33Var.f397018h = aVar3.k(iIntValue);
                    return 0;
                case 7:
                    d33Var.f397019i = aVar3.k(iIntValue);
                    return 0;
                case 8:
                    d33Var.f397020m = aVar3.k(iIntValue);
                    return 0;
                case 9:
                    d33Var.f397021n = aVar3.k(iIntValue);
                    return 0;
                case 10:
                    d33Var.f397022o = aVar3.k(iIntValue);
                    return 0;
                case 11:
                    d33Var.f397023p = aVar3.k(iIntValue);
                    return 0;
                case 12:
                    d33Var.f397024q = aVar3.k(iIntValue);
                    return 0;
                case 13:
                    d33Var.f397025r = aVar3.k(iIntValue);
                    return 0;
                case 14:
                    d33Var.f397026s = aVar3.k(iIntValue);
                    return 0;
                case 15:
                    d33Var.f397027t = aVar3.k(iIntValue);
                    return 0;
                case 16:
                    d33Var.f397028u = aVar3.k(iIntValue);
                    return 0;
                case 17:
                    d33Var.f397029v = aVar3.c(iIntValue);
                    return 0;
                case 18:
                    d33Var.f397030w = aVar3.g(iIntValue);
                    return 0;
                case 19:
                    d33Var.f397031x = aVar3.g(iIntValue);
                    return 0;
                case 20:
                    d33Var.f397032y = aVar3.g(iIntValue);
                    return 0;
                case 21:
                    d33Var.f397033z = aVar3.k(iIntValue);
                    return 0;
                case 22:
                    d33Var.A = aVar3.k(iIntValue);
                    return 0;
                case 23:
                    d33Var.B = aVar3.k(iIntValue);
                    return 0;
                case 24:
                    d33Var.C = aVar3.g(iIntValue);
                    return 0;
                case 25:
                    d33Var.D = aVar3.k(iIntValue);
                    return 0;
                case 26:
                    d33Var.E = aVar3.k(iIntValue);
                    return 0;
                case 27:
                    d33Var.F = aVar3.k(iIntValue);
                    return 0;
                case 28:
                    d33Var.G = aVar3.k(iIntValue);
                    return 0;
                case 29:
                    d33Var.H = aVar3.k(iIntValue);
                    return 0;
                case 30:
                    d33Var.I = aVar3.k(iIntValue);
                    return 0;
                case 31:
                    d33Var.f397013J = aVar3.k(iIntValue);
                    return 0;
                case 32:
                    d33Var.K = aVar3.k(iIntValue);
                    return 0;
                case 33:
                    d33Var.L = aVar3.k(iIntValue);
                    return 0;
                case 34:
                case 35:
                case 36:
                default:
                    return -1;
                case 37:
                    d33Var.M = aVar3.g(iIntValue);
                    return 0;
                case 38:
                    d33Var.N = aVar3.k(iIntValue);
                    return 0;
                case 39:
                    d33Var.P = aVar3.k(iIntValue);
                    return 0;
                case 40:
                    d33Var.Q = aVar3.k(iIntValue);
                    return 0;
                case 41:
                    d33Var.R = aVar3.k(iIntValue);
                    return 0;
                case 42:
                    d33Var.S = aVar3.k(iIntValue);
                    return 0;
                case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
                    d33Var.T = aVar3.k(iIntValue);
                    return 0;
                case 44:
                    d33Var.U = aVar3.g(iIntValue);
                    return 0;
                case 45:
                    d33Var.V = aVar3.k(iIntValue);
                    return 0;
                case 46:
                    d33Var.W = aVar3.k(iIntValue);
                    return 0;
                case 47:
                    d33Var.X = aVar3.k(iIntValue);
                    return 0;
                case 48:
                    d33Var.Y = aVar3.k(iIntValue);
                    return 0;
            }
        }
        kd kdVar3 = this.BaseResponse;
        int i18 = kdVar3 != null ? gl5.a.i(1, kdVar3.computeSize()) + 0 : 0;
        String str38 = this.f397014d;
        if (str38 != null) {
            i18 += gl5.a.j(2, str38);
        }
        String str39 = this.f397015e;
        if (str39 != null) {
            i18 += gl5.a.j(3, str39);
        }
        String str40 = this.f397016f;
        if (str40 != null) {
            i18 += gl5.a.j(4, str40);
        }
        String str41 = this.f397017g;
        if (str41 != null) {
            i18 += gl5.a.j(5, str41);
        }
        String str42 = this.f397018h;
        if (str42 != null) {
            i18 += gl5.a.j(6, str42);
        }
        String str43 = this.f397019i;
        if (str43 != null) {
            i18 += gl5.a.j(7, str43);
        }
        String str44 = this.f397020m;
        if (str44 != null) {
            i18 += gl5.a.j(8, str44);
        }
        String str45 = this.f397021n;
        if (str45 != null) {
            i18 += gl5.a.j(9, str45);
        }
        String str46 = this.f397022o;
        if (str46 != null) {
            i18 += gl5.a.j(10, str46);
        }
        String str47 = this.f397023p;
        if (str47 != null) {
            i18 += gl5.a.j(11, str47);
        }
        String str48 = this.f397024q;
        if (str48 != null) {
            i18 += gl5.a.j(12, str48);
        }
        String str49 = this.f397025r;
        if (str49 != null) {
            i18 += gl5.a.j(13, str49);
        }
        String str50 = this.f397026s;
        if (str50 != null) {
            i18 += gl5.a.j(14, str50);
        }
        String str51 = this.f397027t;
        if (str51 != null) {
            i18 += gl5.a.j(15, str51);
        }
        String str52 = this.f397028u;
        if (str52 != null) {
            i18 += gl5.a.j(16, str52);
        }
        int iA = i18 + gl5.a.a(17, this.f397029v) + gl5.a.e(18, this.f397030w) + gl5.a.e(19, this.f397031x) + gl5.a.e(20, this.f397032y);
        String str53 = this.f397033z;
        if (str53 != null) {
            iA += gl5.a.j(21, str53);
        }
        String str54 = this.A;
        if (str54 != null) {
            iA += gl5.a.j(22, str54);
        }
        String str55 = this.B;
        if (str55 != null) {
            iA += gl5.a.j(23, str55);
        }
        int iE = iA + gl5.a.e(24, this.C);
        String str56 = this.D;
        if (str56 != null) {
            iE += gl5.a.j(25, str56);
        }
        String str57 = this.E;
        if (str57 != null) {
            iE += gl5.a.j(26, str57);
        }
        String str58 = this.F;
        if (str58 != null) {
            iE += gl5.a.j(27, str58);
        }
        String str59 = this.G;
        if (str59 != null) {
            iE += gl5.a.j(28, str59);
        }
        String str60 = this.H;
        if (str60 != null) {
            iE += gl5.a.j(29, str60);
        }
        String str61 = this.I;
        if (str61 != null) {
            iE += gl5.a.j(30, str61);
        }
        String str62 = this.f397013J;
        if (str62 != null) {
            iE += gl5.a.j(31, str62);
        }
        String str63 = this.K;
        if (str63 != null) {
            iE += gl5.a.j(32, str63);
        }
        String str64 = this.L;
        if (str64 != null) {
            iE += gl5.a.j(33, str64);
        }
        int iE2 = iE + gl5.a.e(37, this.M);
        String str65 = this.N;
        if (str65 != null) {
            iE2 += gl5.a.j(38, str65);
        }
        String str66 = this.P;
        if (str66 != null) {
            iE2 += gl5.a.j(39, str66);
        }
        String str67 = this.Q;
        if (str67 != null) {
            iE2 += gl5.a.j(40, str67);
        }
        String str68 = this.R;
        if (str68 != null) {
            iE2 += gl5.a.j(41, str68);
        }
        String str69 = this.S;
        if (str69 != null) {
            iE2 += gl5.a.j(42, str69);
        }
        String str70 = this.T;
        if (str70 != null) {
            iE2 += gl5.a.j(43, str70);
        }
        int iE3 = iE2 + gl5.a.e(44, this.U);
        String str71 = this.V;
        if (str71 != null) {
            iE3 += gl5.a.j(45, str71);
        }
        String str72 = this.W;
        if (str72 != null) {
            iE3 += gl5.a.j(46, str72);
        }
        String str73 = this.X;
        if (str73 != null) {
            iE3 += gl5.a.j(47, str73);
        }
        String str74 = this.Y;
        return str74 != null ? iE3 + gl5.a.j(48, str74) : iE3;
    }
}
