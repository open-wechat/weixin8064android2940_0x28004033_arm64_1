package wq4;

import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.qqmusic.mediaplayer.PlayerException;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class d5 extends com.tencent.mm.protobuf.f {
    public String A;
    public String B;
    public int C;
    public String D;
    public int E;
    public int F;
    public com.tencent.mm.protobuf.g G;
    public int H;
    public int I;

    /* renamed from: J */
    public int f397100J;
    public v5 K;
    public String L;
    public String M;
    public String N;
    public j5 P;
    public w5 Q;
    public o5 R;
    public int S;
    public int T;
    public String U;
    public String V;
    public String W;
    public int X;
    public String Y;
    public String Z;

    /* renamed from: d */
    public String f397101d;

    /* renamed from: e */
    public String f397102e;

    /* renamed from: f */
    public String f397103f;

    /* renamed from: g */
    public int f397104g;

    /* renamed from: h */
    public String f397105h;

    /* renamed from: i */
    public String f397106i;

    /* renamed from: l1 */
    public String f397107l1;

    /* renamed from: m */
    public String f397108m;

    /* renamed from: n */
    public String f397109n;

    /* renamed from: o */
    public String f397110o;

    /* renamed from: p */
    public int f397111p;

    /* renamed from: p0 */
    public com.tencent.mm.protobuf.g f397112p0;

    /* renamed from: p1 */
    public String f397113p1;

    /* renamed from: q */
    public String f397114q;

    /* renamed from: q1 */
    public c5 f397115q1;

    /* renamed from: r */
    public int f397116r;

    /* renamed from: s */
    public int f397117s;

    /* renamed from: t */
    public int f397118t;

    /* renamed from: u */
    public int f397119u;

    /* renamed from: v */
    public String f397120v;

    /* renamed from: w */
    public String f397121w;

    /* renamed from: x */
    public int f397122x;

    /* renamed from: x0 */
    public int f397123x0;

    /* renamed from: y */
    public int f397124y;

    /* renamed from: y0 */
    public int f397125y0;

    /* renamed from: z */
    public int f397126z;

    static {
        new d5();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public d5 parseFrom(byte[] bArr) {
        return (d5) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d5)) {
            return false;
        }
        d5 d5Var = (d5) fVar;
        return oy0.f.a(this.f397101d, d5Var.f397101d) && oy0.f.a(this.f397102e, d5Var.f397102e) && oy0.f.a(this.f397103f, d5Var.f397103f) && oy0.f.a(Integer.valueOf(this.f397104g), Integer.valueOf(d5Var.f397104g)) && oy0.f.a(this.f397105h, d5Var.f397105h) && oy0.f.a(this.f397106i, d5Var.f397106i) && oy0.f.a(this.f397108m, d5Var.f397108m) && oy0.f.a(this.f397109n, d5Var.f397109n) && oy0.f.a(this.f397110o, d5Var.f397110o) && oy0.f.a(Integer.valueOf(this.f397111p), Integer.valueOf(d5Var.f397111p)) && oy0.f.a(this.f397114q, d5Var.f397114q) && oy0.f.a(Integer.valueOf(this.f397116r), Integer.valueOf(d5Var.f397116r)) && oy0.f.a(Integer.valueOf(this.f397117s), Integer.valueOf(d5Var.f397117s)) && oy0.f.a(Integer.valueOf(this.f397118t), Integer.valueOf(d5Var.f397118t)) && oy0.f.a(Integer.valueOf(this.f397119u), Integer.valueOf(d5Var.f397119u)) && oy0.f.a(this.f397120v, d5Var.f397120v) && oy0.f.a(this.f397121w, d5Var.f397121w) && oy0.f.a(Integer.valueOf(this.f397122x), Integer.valueOf(d5Var.f397122x)) && oy0.f.a(Integer.valueOf(this.f397124y), Integer.valueOf(d5Var.f397124y)) && oy0.f.a(Integer.valueOf(this.f397126z), Integer.valueOf(d5Var.f397126z)) && oy0.f.a(this.A, d5Var.A) && oy0.f.a(this.B, d5Var.B) && oy0.f.a(Integer.valueOf(this.C), Integer.valueOf(d5Var.C)) && oy0.f.a(this.D, d5Var.D) && oy0.f.a(Integer.valueOf(this.E), Integer.valueOf(d5Var.E)) && oy0.f.a(Integer.valueOf(this.F), Integer.valueOf(d5Var.F)) && oy0.f.a(this.G, d5Var.G) && oy0.f.a(Integer.valueOf(this.H), Integer.valueOf(d5Var.H)) && oy0.f.a(Integer.valueOf(this.I), Integer.valueOf(d5Var.I)) && oy0.f.a(Integer.valueOf(this.f397100J), Integer.valueOf(d5Var.f397100J)) && oy0.f.a(this.K, d5Var.K) && oy0.f.a(this.L, d5Var.L) && oy0.f.a(this.M, d5Var.M) && oy0.f.a(this.N, d5Var.N) && oy0.f.a(this.P, d5Var.P) && oy0.f.a(this.Q, d5Var.Q) && oy0.f.a(this.R, d5Var.R) && oy0.f.a(Integer.valueOf(this.S), Integer.valueOf(d5Var.S)) && oy0.f.a(Integer.valueOf(this.T), Integer.valueOf(d5Var.T)) && oy0.f.a(this.U, d5Var.U) && oy0.f.a(this.V, d5Var.V) && oy0.f.a(this.W, d5Var.W) && oy0.f.a(Integer.valueOf(this.X), Integer.valueOf(d5Var.X)) && oy0.f.a(this.Y, d5Var.Y) && oy0.f.a(this.Z, d5Var.Z) && oy0.f.a(this.f397112p0, d5Var.f397112p0) && oy0.f.a(Integer.valueOf(this.f397123x0), Integer.valueOf(d5Var.f397123x0)) && oy0.f.a(Integer.valueOf(this.f397125y0), Integer.valueOf(d5Var.f397125y0)) && oy0.f.a(this.f397107l1, d5Var.f397107l1) && oy0.f.a(this.f397113p1, d5Var.f397113p1) && oy0.f.a(this.f397115q1, d5Var.f397115q1);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new d5();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f397101d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f397102e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f397103f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.e(4, this.f397104g);
            String str4 = this.f397105h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f397106i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f397108m;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            String str7 = this.f397109n;
            if (str7 != null) {
                aVar.j(8, str7);
            }
            String str8 = this.f397110o;
            if (str8 != null) {
                aVar.j(9, str8);
            }
            aVar.e(10, this.f397111p);
            String str9 = this.f397114q;
            if (str9 != null) {
                aVar.j(11, str9);
            }
            aVar.e(12, this.f397116r);
            aVar.e(13, this.f397117s);
            aVar.e(14, this.f397118t);
            aVar.e(15, this.f397119u);
            String str10 = this.f397120v;
            if (str10 != null) {
                aVar.j(16, str10);
            }
            String str11 = this.f397121w;
            if (str11 != null) {
                aVar.j(17, str11);
            }
            aVar.e(18, this.f397122x);
            aVar.e(19, this.f397124y);
            aVar.e(20, this.f397126z);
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
            aVar.e(30, this.f397100J);
            v5 v5Var = this.K;
            if (v5Var != null) {
                aVar.i(31, v5Var.computeSize());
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
            j5 j5Var = this.P;
            if (j5Var != null) {
                aVar.i(39, j5Var.computeSize());
                this.P.writeFields(aVar);
            }
            w5 w5Var = this.Q;
            if (w5Var != null) {
                aVar.i(40, w5Var.computeSize());
                this.Q.writeFields(aVar);
            }
            o5 o5Var = this.R;
            if (o5Var != null) {
                aVar.i(41, o5Var.computeSize());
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
            String str22 = this.Z;
            if (str22 != null) {
                aVar.j(52, str22);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f397112p0;
            if (gVar2 != null) {
                aVar.b(55, gVar2);
            }
            aVar.e(56, this.f397123x0);
            aVar.e(58, this.f397125y0);
            String str23 = this.f397107l1;
            if (str23 != null) {
                aVar.j(59, str23);
            }
            String str24 = this.f397113p1;
            if (str24 != null) {
                aVar.j(60, str24);
            }
            c5 c5Var = this.f397115q1;
            if (c5Var != null) {
                aVar.i(61, c5Var.computeSize());
                this.f397115q1.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str25 = this.f397101d;
            int iJ = str25 != null ? gl5.a.j(1, str25) + 0 : 0;
            String str26 = this.f397102e;
            if (str26 != null) {
                iJ += gl5.a.j(2, str26);
            }
            String str27 = this.f397103f;
            if (str27 != null) {
                iJ += gl5.a.j(3, str27);
            }
            int iE = iJ + gl5.a.e(4, this.f397104g);
            String str28 = this.f397105h;
            if (str28 != null) {
                iE += gl5.a.j(5, str28);
            }
            String str29 = this.f397106i;
            if (str29 != null) {
                iE += gl5.a.j(6, str29);
            }
            String str30 = this.f397108m;
            if (str30 != null) {
                iE += gl5.a.j(7, str30);
            }
            String str31 = this.f397109n;
            if (str31 != null) {
                iE += gl5.a.j(8, str31);
            }
            String str32 = this.f397110o;
            if (str32 != null) {
                iE += gl5.a.j(9, str32);
            }
            int iE2 = iE + gl5.a.e(10, this.f397111p);
            String str33 = this.f397114q;
            if (str33 != null) {
                iE2 += gl5.a.j(11, str33);
            }
            int iE3 = iE2 + gl5.a.e(12, this.f397116r) + gl5.a.e(13, this.f397117s) + gl5.a.e(14, this.f397118t) + gl5.a.e(15, this.f397119u);
            String str34 = this.f397120v;
            if (str34 != null) {
                iE3 += gl5.a.j(16, str34);
            }
            String str35 = this.f397121w;
            if (str35 != null) {
                iE3 += gl5.a.j(17, str35);
            }
            int iE4 = iE3 + gl5.a.e(18, this.f397122x) + gl5.a.e(19, this.f397124y) + gl5.a.e(20, this.f397126z);
            String str36 = this.A;
            if (str36 != null) {
                iE4 += gl5.a.j(21, str36);
            }
            String str37 = this.B;
            if (str37 != null) {
                iE4 += gl5.a.j(22, str37);
            }
            int iE5 = iE4 + gl5.a.e(23, this.C);
            String str38 = this.D;
            if (str38 != null) {
                iE5 += gl5.a.j(24, str38);
            }
            int iE6 = iE5 + gl5.a.e(25, this.E) + gl5.a.e(26, this.F);
            com.tencent.mm.protobuf.g gVar3 = this.G;
            if (gVar3 != null) {
                iE6 += gl5.a.b(27, gVar3);
            }
            int iE7 = iE6 + gl5.a.e(28, this.H) + gl5.a.e(29, this.I) + gl5.a.e(30, this.f397100J);
            v5 v5Var2 = this.K;
            if (v5Var2 != null) {
                iE7 += gl5.a.i(31, v5Var2.computeSize());
            }
            String str39 = this.L;
            if (str39 != null) {
                iE7 += gl5.a.j(32, str39);
            }
            String str40 = this.M;
            if (str40 != null) {
                iE7 += gl5.a.j(33, str40);
            }
            String str41 = this.N;
            if (str41 != null) {
                iE7 += gl5.a.j(36, str41);
            }
            j5 j5Var2 = this.P;
            if (j5Var2 != null) {
                iE7 += gl5.a.i(39, j5Var2.computeSize());
            }
            w5 w5Var2 = this.Q;
            if (w5Var2 != null) {
                iE7 += gl5.a.i(40, w5Var2.computeSize());
            }
            o5 o5Var2 = this.R;
            if (o5Var2 != null) {
                iE7 += gl5.a.i(41, o5Var2.computeSize());
            }
            int iE8 = iE7 + gl5.a.e(42, this.S) + gl5.a.e(43, this.T);
            String str42 = this.U;
            if (str42 != null) {
                iE8 += gl5.a.j(45, str42);
            }
            String str43 = this.V;
            if (str43 != null) {
                iE8 += gl5.a.j(46, str43);
            }
            String str44 = this.W;
            if (str44 != null) {
                iE8 += gl5.a.j(47, str44);
            }
            int iE9 = iE8 + gl5.a.e(48, this.X);
            String str45 = this.Y;
            if (str45 != null) {
                iE9 += gl5.a.j(51, str45);
            }
            String str46 = this.Z;
            if (str46 != null) {
                iE9 += gl5.a.j(52, str46);
            }
            com.tencent.mm.protobuf.g gVar4 = this.f397112p0;
            if (gVar4 != null) {
                iE9 += gl5.a.b(55, gVar4);
            }
            int iE10 = iE9 + gl5.a.e(56, this.f397123x0) + gl5.a.e(58, this.f397125y0);
            String str47 = this.f397107l1;
            if (str47 != null) {
                iE10 += gl5.a.j(59, str47);
            }
            String str48 = this.f397113p1;
            if (str48 != null) {
                iE10 += gl5.a.j(60, str48);
            }
            c5 c5Var2 = this.f397115q1;
            return c5Var2 != null ? iE10 + gl5.a.i(61, c5Var2.computeSize()) : iE10;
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
                this.f397101d = aVar3.k(iIntValue);
                return 0;
            case 2:
                this.f397102e = aVar3.k(iIntValue);
                return 0;
            case 3:
                this.f397103f = aVar3.k(iIntValue);
                return 0;
            case 4:
                this.f397104g = aVar3.g(iIntValue);
                return 0;
            case 5:
                this.f397105h = aVar3.k(iIntValue);
                return 0;
            case 6:
                this.f397106i = aVar3.k(iIntValue);
                return 0;
            case 7:
                this.f397108m = aVar3.k(iIntValue);
                return 0;
            case 8:
                this.f397109n = aVar3.k(iIntValue);
                return 0;
            case 9:
                this.f397110o = aVar3.k(iIntValue);
                return 0;
            case 10:
                this.f397111p = aVar3.g(iIntValue);
                return 0;
            case 11:
                this.f397114q = aVar3.k(iIntValue);
                return 0;
            case 12:
                this.f397116r = aVar3.g(iIntValue);
                return 0;
            case 13:
                this.f397117s = aVar3.g(iIntValue);
                return 0;
            case 14:
                this.f397118t = aVar3.g(iIntValue);
                return 0;
            case 15:
                this.f397119u = aVar3.g(iIntValue);
                return 0;
            case 16:
                this.f397120v = aVar3.k(iIntValue);
                return 0;
            case 17:
                this.f397121w = aVar3.k(iIntValue);
                return 0;
            case 18:
                this.f397122x = aVar3.g(iIntValue);
                return 0;
            case 19:
                this.f397124y = aVar3.g(iIntValue);
                return 0;
            case 20:
                this.f397126z = aVar3.g(iIntValue);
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
                this.f397100J = aVar3.g(iIntValue);
                return 0;
            case 31:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    v5 v5Var3 = new v5();
                    if (bArr != null && bArr.length > 0) {
                        v5Var3.parseFrom(bArr);
                    }
                    this.K = v5Var3;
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
            case 53:
            case 54:
            case com.tencent.mm.plugin.appbrand.jsapi.pay.s1.CTRL_INDEX /* 57 */:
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
                    j5 j5Var3 = new j5();
                    if (bArr2 != null && bArr2.length > 0) {
                        j5Var3.parseFrom(bArr2);
                    }
                    this.P = j5Var3;
                }
                return 0;
            case 40:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    w5 w5Var3 = new w5();
                    if (bArr3 != null && bArr3.length > 0) {
                        w5Var3.parseFrom(bArr3);
                    }
                    this.Q = w5Var3;
                }
                return 0;
            case 41:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    o5 o5Var3 = new o5();
                    if (bArr4 != null && bArr4.length > 0) {
                        o5Var3.parseFrom(bArr4);
                    }
                    this.R = o5Var3;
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
            case 52:
                this.Z = aVar3.k(iIntValue);
                return 0;
            case 55:
                this.f397112p0 = aVar3.d(iIntValue);
                return 0;
            case 56:
                this.f397123x0 = aVar3.g(iIntValue);
                return 0;
            case 58:
                this.f397125y0 = aVar3.g(iIntValue);
                return 0;
            case com.tencent.mm.plugin.appbrand.jsapi.a9.CTRL_INDEX /* 59 */:
                this.f397107l1 = aVar3.k(iIntValue);
                return 0;
            case 60:
                this.f397113p1 = aVar3.k(iIntValue);
                return 0;
            case PlayerException.EXCEPTION_TYPE_INITLIB /* 61 */:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    c5 c5Var3 = new c5();
                    if (bArr5 != null && bArr5.length > 0) {
                        c5Var3.parseFrom(bArr5);
                    }
                    this.f397115q1 = c5Var3;
                }
                return 0;
        }
    }
}
