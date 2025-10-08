package wq4;

import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.LinkedList;

/* loaded from: classes11.dex */
public class lk4 extends df5 {
    public String A;
    public String B;
    public String C;
    public String D;
    public String E;
    public String F;
    public lc0 G;
    public String H;
    public String I;

    /* renamed from: J */
    public String f404157J;
    public String K;
    public int L;
    public nh5 M;
    public int N;
    public String P;
    public String Q;
    public String R;
    public nh5 S;
    public String T;
    public String U;
    public String V;
    public z25 W;

    /* renamed from: d */
    public String f404158d;

    /* renamed from: e */
    public String f404159e;

    /* renamed from: f */
    public String f404160f;

    /* renamed from: g */
    public int f404161g;

    /* renamed from: h */
    public String f404162h;

    /* renamed from: i */
    public String f404163i;

    /* renamed from: m */
    public String f404164m;

    /* renamed from: n */
    public int f404165n;

    /* renamed from: o */
    public int f404166o;

    /* renamed from: p */
    public int f404167p;

    /* renamed from: q */
    public String f404168q;

    /* renamed from: r */
    public String f404169r;

    /* renamed from: s */
    public int f404170s;

    /* renamed from: t */
    public String f404171t;

    /* renamed from: u */
    public nh5 f404172u;

    /* renamed from: v */
    public String f404173v;

    /* renamed from: w */
    public String f404174w;

    /* renamed from: x */
    public String f404175x;

    /* renamed from: y */
    public int f404176y;

    /* renamed from: z */
    public int f404177z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof lk4)) {
            return false;
        }
        lk4 lk4Var = (lk4) fVar;
        return oy0.f.a(this.BaseRequest, lk4Var.BaseRequest) && oy0.f.a(this.f404158d, lk4Var.f404158d) && oy0.f.a(this.f404159e, lk4Var.f404159e) && oy0.f.a(this.f404160f, lk4Var.f404160f) && oy0.f.a(Integer.valueOf(this.f404161g), Integer.valueOf(lk4Var.f404161g)) && oy0.f.a(this.f404162h, lk4Var.f404162h) && oy0.f.a(this.f404163i, lk4Var.f404163i) && oy0.f.a(this.f404164m, lk4Var.f404164m) && oy0.f.a(Integer.valueOf(this.f404165n), Integer.valueOf(lk4Var.f404165n)) && oy0.f.a(Integer.valueOf(this.f404166o), Integer.valueOf(lk4Var.f404166o)) && oy0.f.a(Integer.valueOf(this.f404167p), Integer.valueOf(lk4Var.f404167p)) && oy0.f.a(this.f404168q, lk4Var.f404168q) && oy0.f.a(this.f404169r, lk4Var.f404169r) && oy0.f.a(Integer.valueOf(this.f404170s), Integer.valueOf(lk4Var.f404170s)) && oy0.f.a(this.f404171t, lk4Var.f404171t) && oy0.f.a(this.f404172u, lk4Var.f404172u) && oy0.f.a(this.f404173v, lk4Var.f404173v) && oy0.f.a(this.f404174w, lk4Var.f404174w) && oy0.f.a(this.f404175x, lk4Var.f404175x) && oy0.f.a(Integer.valueOf(this.f404176y), Integer.valueOf(lk4Var.f404176y)) && oy0.f.a(Integer.valueOf(this.f404177z), Integer.valueOf(lk4Var.f404177z)) && oy0.f.a(this.A, lk4Var.A) && oy0.f.a(this.B, lk4Var.B) && oy0.f.a(this.C, lk4Var.C) && oy0.f.a(this.D, lk4Var.D) && oy0.f.a(this.E, lk4Var.E) && oy0.f.a(this.F, lk4Var.F) && oy0.f.a(this.G, lk4Var.G) && oy0.f.a(this.H, lk4Var.H) && oy0.f.a(this.I, lk4Var.I) && oy0.f.a(this.f404157J, lk4Var.f404157J) && oy0.f.a(this.K, lk4Var.K) && oy0.f.a(Integer.valueOf(this.L), Integer.valueOf(lk4Var.L)) && oy0.f.a(this.M, lk4Var.M) && oy0.f.a(Integer.valueOf(this.N), Integer.valueOf(lk4Var.N)) && oy0.f.a(this.P, lk4Var.P) && oy0.f.a(this.Q, lk4Var.Q) && oy0.f.a(this.R, lk4Var.R) && oy0.f.a(this.S, lk4Var.S) && oy0.f.a(this.T, lk4Var.T) && oy0.f.a(this.U, lk4Var.U) && oy0.f.a(this.V, lk4Var.V) && oy0.f.a(this.W, lk4Var.W);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            String str = this.f404158d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f404159e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f404160f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.e(5, this.f404161g);
            String str4 = this.f404162h;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f404163i;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            String str6 = this.f404164m;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            aVar.e(12, this.f404165n);
            aVar.e(13, this.f404166o);
            aVar.e(14, this.f404167p);
            String str7 = this.f404168q;
            if (str7 != null) {
                aVar.j(15, str7);
            }
            String str8 = this.f404169r;
            if (str8 != null) {
                aVar.j(16, str8);
            }
            aVar.e(17, this.f404170s);
            String str9 = this.f404171t;
            if (str9 != null) {
                aVar.j(18, str9);
            }
            nh5 nh5Var = this.f404172u;
            if (nh5Var != null) {
                aVar.i(19, nh5Var.computeSize());
                this.f404172u.writeFields(aVar);
            }
            String str10 = this.f404173v;
            if (str10 != null) {
                aVar.j(20, str10);
            }
            String str11 = this.f404174w;
            if (str11 != null) {
                aVar.j(21, str11);
            }
            String str12 = this.f404175x;
            if (str12 != null) {
                aVar.j(22, str12);
            }
            aVar.e(23, this.f404176y);
            aVar.e(24, this.f404177z);
            String str13 = this.A;
            if (str13 != null) {
                aVar.j(31, str13);
            }
            String str14 = this.B;
            if (str14 != null) {
                aVar.j(32, str14);
            }
            String str15 = this.C;
            if (str15 != null) {
                aVar.j(33, str15);
            }
            String str16 = this.D;
            if (str16 != null) {
                aVar.j(34, str16);
            }
            String str17 = this.E;
            if (str17 != null) {
                aVar.j(35, str17);
            }
            String str18 = this.F;
            if (str18 != null) {
                aVar.j(36, str18);
            }
            lc0 lc0Var = this.G;
            if (lc0Var != null) {
                aVar.i(37, lc0Var.computeSize());
                this.G.writeFields(aVar);
            }
            String str19 = this.H;
            if (str19 != null) {
                aVar.j(38, str19);
            }
            String str20 = this.I;
            if (str20 != null) {
                aVar.j(39, str20);
            }
            String str21 = this.f404157J;
            if (str21 != null) {
                aVar.j(40, str21);
            }
            String str22 = this.K;
            if (str22 != null) {
                aVar.j(41, str22);
            }
            aVar.e(42, this.L);
            nh5 nh5Var2 = this.M;
            if (nh5Var2 != null) {
                aVar.i(43, nh5Var2.computeSize());
                this.M.writeFields(aVar);
            }
            aVar.e(44, this.N);
            String str23 = this.P;
            if (str23 != null) {
                aVar.j(45, str23);
            }
            String str24 = this.Q;
            if (str24 != null) {
                aVar.j(46, str24);
            }
            String str25 = this.R;
            if (str25 != null) {
                aVar.j(47, str25);
            }
            nh5 nh5Var3 = this.S;
            if (nh5Var3 != null) {
                aVar.i(48, nh5Var3.computeSize());
                this.S.writeFields(aVar);
            }
            String str26 = this.T;
            if (str26 != null) {
                aVar.j(49, str26);
            }
            String str27 = this.U;
            if (str27 != null) {
                aVar.j(50, str27);
            }
            String str28 = this.V;
            if (str28 != null) {
                aVar.j(51, str28);
            }
            z25 z25Var = this.W;
            if (z25Var != null) {
                aVar.i(52, z25Var.computeSize());
                this.W.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? gl5.a.i(1, jdVar2.computeSize()) + 0 : 0;
            String str29 = this.f404158d;
            if (str29 != null) {
                i17 += gl5.a.j(2, str29);
            }
            String str30 = this.f404159e;
            if (str30 != null) {
                i17 += gl5.a.j(3, str30);
            }
            String str31 = this.f404160f;
            if (str31 != null) {
                i17 += gl5.a.j(4, str31);
            }
            int iE = i17 + gl5.a.e(5, this.f404161g);
            String str32 = this.f404162h;
            if (str32 != null) {
                iE += gl5.a.j(6, str32);
            }
            String str33 = this.f404163i;
            if (str33 != null) {
                iE += gl5.a.j(7, str33);
            }
            String str34 = this.f404164m;
            if (str34 != null) {
                iE += gl5.a.j(8, str34);
            }
            int iE2 = iE + gl5.a.e(12, this.f404165n) + gl5.a.e(13, this.f404166o) + gl5.a.e(14, this.f404167p);
            String str35 = this.f404168q;
            if (str35 != null) {
                iE2 += gl5.a.j(15, str35);
            }
            String str36 = this.f404169r;
            if (str36 != null) {
                iE2 += gl5.a.j(16, str36);
            }
            int iE3 = iE2 + gl5.a.e(17, this.f404170s);
            String str37 = this.f404171t;
            if (str37 != null) {
                iE3 += gl5.a.j(18, str37);
            }
            nh5 nh5Var4 = this.f404172u;
            if (nh5Var4 != null) {
                iE3 += gl5.a.i(19, nh5Var4.computeSize());
            }
            String str38 = this.f404173v;
            if (str38 != null) {
                iE3 += gl5.a.j(20, str38);
            }
            String str39 = this.f404174w;
            if (str39 != null) {
                iE3 += gl5.a.j(21, str39);
            }
            String str40 = this.f404175x;
            if (str40 != null) {
                iE3 += gl5.a.j(22, str40);
            }
            int iE4 = iE3 + gl5.a.e(23, this.f404176y) + gl5.a.e(24, this.f404177z);
            String str41 = this.A;
            if (str41 != null) {
                iE4 += gl5.a.j(31, str41);
            }
            String str42 = this.B;
            if (str42 != null) {
                iE4 += gl5.a.j(32, str42);
            }
            String str43 = this.C;
            if (str43 != null) {
                iE4 += gl5.a.j(33, str43);
            }
            String str44 = this.D;
            if (str44 != null) {
                iE4 += gl5.a.j(34, str44);
            }
            String str45 = this.E;
            if (str45 != null) {
                iE4 += gl5.a.j(35, str45);
            }
            String str46 = this.F;
            if (str46 != null) {
                iE4 += gl5.a.j(36, str46);
            }
            lc0 lc0Var2 = this.G;
            if (lc0Var2 != null) {
                iE4 += gl5.a.i(37, lc0Var2.computeSize());
            }
            String str47 = this.H;
            if (str47 != null) {
                iE4 += gl5.a.j(38, str47);
            }
            String str48 = this.I;
            if (str48 != null) {
                iE4 += gl5.a.j(39, str48);
            }
            String str49 = this.f404157J;
            if (str49 != null) {
                iE4 += gl5.a.j(40, str49);
            }
            String str50 = this.K;
            if (str50 != null) {
                iE4 += gl5.a.j(41, str50);
            }
            int iE5 = iE4 + gl5.a.e(42, this.L);
            nh5 nh5Var5 = this.M;
            if (nh5Var5 != null) {
                iE5 += gl5.a.i(43, nh5Var5.computeSize());
            }
            int iE6 = iE5 + gl5.a.e(44, this.N);
            String str51 = this.P;
            if (str51 != null) {
                iE6 += gl5.a.j(45, str51);
            }
            String str52 = this.Q;
            if (str52 != null) {
                iE6 += gl5.a.j(46, str52);
            }
            String str53 = this.R;
            if (str53 != null) {
                iE6 += gl5.a.j(47, str53);
            }
            nh5 nh5Var6 = this.S;
            if (nh5Var6 != null) {
                iE6 += gl5.a.i(48, nh5Var6.computeSize());
            }
            String str54 = this.T;
            if (str54 != null) {
                iE6 += gl5.a.j(49, str54);
            }
            String str55 = this.U;
            if (str55 != null) {
                iE6 += gl5.a.j(50, str55);
            }
            String str56 = this.V;
            if (str56 != null) {
                iE6 += gl5.a.j(51, str56);
            }
            z25 z25Var2 = this.W;
            return z25Var2 != null ? iE6 + gl5.a.i(52, z25Var2.computeSize()) : iE6;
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
        lk4 lk4Var = (lk4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr != null && bArr.length > 0) {
                        jdVar3.parseFrom(bArr);
                    }
                    lk4Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                lk4Var.f404158d = aVar3.k(iIntValue);
                return 0;
            case 3:
                lk4Var.f404159e = aVar3.k(iIntValue);
                return 0;
            case 4:
                lk4Var.f404160f = aVar3.k(iIntValue);
                return 0;
            case 5:
                lk4Var.f404161g = aVar3.g(iIntValue);
                return 0;
            case 6:
                lk4Var.f404162h = aVar3.k(iIntValue);
                return 0;
            case 7:
                lk4Var.f404163i = aVar3.k(iIntValue);
                return 0;
            case 8:
                lk4Var.f404164m = aVar3.k(iIntValue);
                return 0;
            default:
                switch (iIntValue) {
                    case 12:
                        lk4Var.f404165n = aVar3.g(iIntValue);
                        return 0;
                    case 13:
                        lk4Var.f404166o = aVar3.g(iIntValue);
                        return 0;
                    case 14:
                        lk4Var.f404167p = aVar3.g(iIntValue);
                        return 0;
                    case 15:
                        lk4Var.f404168q = aVar3.k(iIntValue);
                        return 0;
                    case 16:
                        lk4Var.f404169r = aVar3.k(iIntValue);
                        return 0;
                    case 17:
                        lk4Var.f404170s = aVar3.g(iIntValue);
                        return 0;
                    case 18:
                        lk4Var.f404171t = aVar3.k(iIntValue);
                        return 0;
                    case 19:
                        LinkedList linkedListJ2 = aVar3.j(iIntValue);
                        int size2 = linkedListJ2.size();
                        for (int i19 = 0; i19 < size2; i19++) {
                            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                            nh5 nh5Var7 = new nh5();
                            if (bArr2 != null && bArr2.length > 0) {
                                nh5Var7.b(bArr2);
                            }
                            lk4Var.f404172u = nh5Var7;
                        }
                        return 0;
                    case 20:
                        lk4Var.f404173v = aVar3.k(iIntValue);
                        return 0;
                    case 21:
                        lk4Var.f404174w = aVar3.k(iIntValue);
                        return 0;
                    case 22:
                        lk4Var.f404175x = aVar3.k(iIntValue);
                        return 0;
                    case 23:
                        lk4Var.f404176y = aVar3.g(iIntValue);
                        return 0;
                    case 24:
                        lk4Var.f404177z = aVar3.g(iIntValue);
                        return 0;
                    default:
                        switch (iIntValue) {
                            case 31:
                                lk4Var.A = aVar3.k(iIntValue);
                                return 0;
                            case 32:
                                lk4Var.B = aVar3.k(iIntValue);
                                return 0;
                            case 33:
                                lk4Var.C = aVar3.k(iIntValue);
                                return 0;
                            case 34:
                                lk4Var.D = aVar3.k(iIntValue);
                                return 0;
                            case 35:
                                lk4Var.E = aVar3.k(iIntValue);
                                return 0;
                            case 36:
                                lk4Var.F = aVar3.k(iIntValue);
                                return 0;
                            case 37:
                                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                                int size3 = linkedListJ3.size();
                                for (int i26 = 0; i26 < size3; i26++) {
                                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                                    lc0 lc0Var3 = new lc0();
                                    if (bArr3 != null && bArr3.length > 0) {
                                        lc0Var3.parseFrom(bArr3);
                                    }
                                    lk4Var.G = lc0Var3;
                                }
                                return 0;
                            case 38:
                                lk4Var.H = aVar3.k(iIntValue);
                                return 0;
                            case 39:
                                lk4Var.I = aVar3.k(iIntValue);
                                return 0;
                            case 40:
                                lk4Var.f404157J = aVar3.k(iIntValue);
                                return 0;
                            case 41:
                                lk4Var.K = aVar3.k(iIntValue);
                                return 0;
                            case 42:
                                lk4Var.L = aVar3.g(iIntValue);
                                return 0;
                            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
                                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                                int size4 = linkedListJ4.size();
                                for (int i27 = 0; i27 < size4; i27++) {
                                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                                    nh5 nh5Var8 = new nh5();
                                    if (bArr4 != null && bArr4.length > 0) {
                                        nh5Var8.b(bArr4);
                                    }
                                    lk4Var.M = nh5Var8;
                                }
                                return 0;
                            case 44:
                                lk4Var.N = aVar3.g(iIntValue);
                                return 0;
                            case 45:
                                lk4Var.P = aVar3.k(iIntValue);
                                return 0;
                            case 46:
                                lk4Var.Q = aVar3.k(iIntValue);
                                return 0;
                            case 47:
                                lk4Var.R = aVar3.k(iIntValue);
                                return 0;
                            case 48:
                                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                                int size5 = linkedListJ5.size();
                                for (int i28 = 0; i28 < size5; i28++) {
                                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                                    nh5 nh5Var9 = new nh5();
                                    if (bArr5 != null && bArr5.length > 0) {
                                        nh5Var9.b(bArr5);
                                    }
                                    lk4Var.S = nh5Var9;
                                }
                                return 0;
                            case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
                                lk4Var.T = aVar3.k(iIntValue);
                                return 0;
                            case 50:
                                lk4Var.U = aVar3.k(iIntValue);
                                return 0;
                            case 51:
                                lk4Var.V = aVar3.k(iIntValue);
                                return 0;
                            case 52:
                                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                                int size6 = linkedListJ6.size();
                                for (int i29 = 0; i29 < size6; i29++) {
                                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                                    z25 z25Var3 = new z25();
                                    if (bArr6 != null && bArr6.length > 0) {
                                        z25Var3.parseFrom(bArr6);
                                    }
                                    lk4Var.W = z25Var3;
                                }
                                return 0;
                            default:
                                return -1;
                        }
                }
        }
    }
}
