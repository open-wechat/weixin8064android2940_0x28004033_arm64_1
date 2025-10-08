package wq4;

import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.qqmusic.mediaplayer.PlayerException;
import com.tencent.thumbplayer.core.common.TPCodecParamers;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class ys extends com.tencent.mm.protobuf.f {
    public String A;
    public String A1;
    public String B;
    public String B1;
    public String C;
    public d25 C1;
    public String D;
    public String D1;
    public String E;
    public String E1;
    public String F;
    public String F1;
    public int G;
    public String H;
    public String H1;
    public String I;
    public String I1;

    /* renamed from: J */
    public String f415446J;
    public int J1;
    public String K;
    public String K1;
    public String L;
    public String M;
    public String N;
    public String P;
    public String Q;
    public String R;
    public String S;
    public String T;
    public String U;
    public String V;
    public String W;
    public String X;
    public int Y;
    public int Z;

    /* renamed from: d */
    public String f415447d;

    /* renamed from: e */
    public String f415448e;

    /* renamed from: f */
    public String f415449f;

    /* renamed from: g */
    public String f415450g;

    /* renamed from: h */
    public String f415451h;

    /* renamed from: i */
    public String f415452i;

    /* renamed from: l1 */
    public String f415453l1;

    /* renamed from: m */
    public String f415454m;

    /* renamed from: n */
    public String f415455n;

    /* renamed from: o */
    public String f415456o;

    /* renamed from: p */
    public String f415457p;

    /* renamed from: p0 */
    public String f415458p0;

    /* renamed from: p1 */
    public String f415459p1;

    /* renamed from: q */
    public String f415460q;

    /* renamed from: q1 */
    public String f415461q1;

    /* renamed from: r */
    public String f415462r;

    /* renamed from: r1 */
    public String f415463r1;

    /* renamed from: s */
    public String f415464s;

    /* renamed from: s1 */
    public String f415465s1;

    /* renamed from: t */
    public String f415466t;

    /* renamed from: t1 */
    public long f415467t1;

    /* renamed from: u */
    public String f415468u;

    /* renamed from: u1 */
    public String f415469u1;

    /* renamed from: v */
    public String f415470v;

    /* renamed from: v1 */
    public String f415471v1;

    /* renamed from: w */
    public String f415472w;

    /* renamed from: w1 */
    public int f415473w1;

    /* renamed from: x */
    public String f415474x;

    /* renamed from: x0 */
    public String f415475x0;

    /* renamed from: x1 */
    public int f415476x1;

    /* renamed from: y */
    public String f415477y;

    /* renamed from: y0 */
    public String f415478y0;

    /* renamed from: y1 */
    public int f415479y1;

    /* renamed from: z */
    public String f415480z;

    /* renamed from: z1 */
    public vv2 f415481z1;
    public final LinkedList G1 = new LinkedList();
    public final LinkedList L1 = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ys)) {
            return false;
        }
        ys ysVar = (ys) fVar;
        return oy0.f.a(this.f415447d, ysVar.f415447d) && oy0.f.a(this.f415448e, ysVar.f415448e) && oy0.f.a(this.f415449f, ysVar.f415449f) && oy0.f.a(this.f415450g, ysVar.f415450g) && oy0.f.a(this.f415451h, ysVar.f415451h) && oy0.f.a(this.f415452i, ysVar.f415452i) && oy0.f.a(this.f415454m, ysVar.f415454m) && oy0.f.a(this.f415455n, ysVar.f415455n) && oy0.f.a(this.f415456o, ysVar.f415456o) && oy0.f.a(this.f415457p, ysVar.f415457p) && oy0.f.a(this.f415460q, ysVar.f415460q) && oy0.f.a(this.f415462r, ysVar.f415462r) && oy0.f.a(this.f415464s, ysVar.f415464s) && oy0.f.a(this.f415466t, ysVar.f415466t) && oy0.f.a(this.f415468u, ysVar.f415468u) && oy0.f.a(this.f415470v, ysVar.f415470v) && oy0.f.a(this.f415472w, ysVar.f415472w) && oy0.f.a(this.f415474x, ysVar.f415474x) && oy0.f.a(this.f415477y, ysVar.f415477y) && oy0.f.a(this.f415480z, ysVar.f415480z) && oy0.f.a(this.A, ysVar.A) && oy0.f.a(this.B, ysVar.B) && oy0.f.a(this.C, ysVar.C) && oy0.f.a(this.D, ysVar.D) && oy0.f.a(this.E, ysVar.E) && oy0.f.a(this.F, ysVar.F) && oy0.f.a(Integer.valueOf(this.G), Integer.valueOf(ysVar.G)) && oy0.f.a(this.H, ysVar.H) && oy0.f.a(this.I, ysVar.I) && oy0.f.a(this.f415446J, ysVar.f415446J) && oy0.f.a(this.K, ysVar.K) && oy0.f.a(this.L, ysVar.L) && oy0.f.a(this.M, ysVar.M) && oy0.f.a(this.N, ysVar.N) && oy0.f.a(this.P, ysVar.P) && oy0.f.a(this.Q, ysVar.Q) && oy0.f.a(this.R, ysVar.R) && oy0.f.a(this.S, ysVar.S) && oy0.f.a(this.T, ysVar.T) && oy0.f.a(this.U, ysVar.U) && oy0.f.a(this.V, ysVar.V) && oy0.f.a(this.W, ysVar.W) && oy0.f.a(this.X, ysVar.X) && oy0.f.a(Integer.valueOf(this.Y), Integer.valueOf(ysVar.Y)) && oy0.f.a(Integer.valueOf(this.Z), Integer.valueOf(ysVar.Z)) && oy0.f.a(this.f415458p0, ysVar.f415458p0) && oy0.f.a(this.f415475x0, ysVar.f415475x0) && oy0.f.a(this.f415478y0, ysVar.f415478y0) && oy0.f.a(this.f415453l1, ysVar.f415453l1) && oy0.f.a(this.f415459p1, ysVar.f415459p1) && oy0.f.a(this.f415461q1, ysVar.f415461q1) && oy0.f.a(this.f415463r1, ysVar.f415463r1) && oy0.f.a(this.f415465s1, ysVar.f415465s1) && oy0.f.a(Long.valueOf(this.f415467t1), Long.valueOf(ysVar.f415467t1)) && oy0.f.a(this.f415469u1, ysVar.f415469u1) && oy0.f.a(this.f415471v1, ysVar.f415471v1) && oy0.f.a(Integer.valueOf(this.f415473w1), Integer.valueOf(ysVar.f415473w1)) && oy0.f.a(Integer.valueOf(this.f415476x1), Integer.valueOf(ysVar.f415476x1)) && oy0.f.a(Integer.valueOf(this.f415479y1), Integer.valueOf(ysVar.f415479y1)) && oy0.f.a(this.f415481z1, ysVar.f415481z1) && oy0.f.a(this.A1, ysVar.A1) && oy0.f.a(this.B1, ysVar.B1) && oy0.f.a(this.C1, ysVar.C1) && oy0.f.a(this.D1, ysVar.D1) && oy0.f.a(this.E1, ysVar.E1) && oy0.f.a(this.F1, ysVar.F1) && oy0.f.a(this.G1, ysVar.G1) && oy0.f.a(this.H1, ysVar.H1) && oy0.f.a(this.I1, ysVar.I1) && oy0.f.a(Integer.valueOf(this.J1), Integer.valueOf(ysVar.J1)) && oy0.f.a(this.K1, ysVar.K1) && oy0.f.a(this.L1, ysVar.L1);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.L1;
        LinkedList linkedList2 = this.G1;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f415447d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f415448e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f415449f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f415450g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f415451h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f415452i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            String str7 = this.f415454m;
            if (str7 != null) {
                aVar.j(7, str7);
            }
            String str8 = this.f415455n;
            if (str8 != null) {
                aVar.j(8, str8);
            }
            String str9 = this.f415456o;
            if (str9 != null) {
                aVar.j(9, str9);
            }
            String str10 = this.f415457p;
            if (str10 != null) {
                aVar.j(10, str10);
            }
            String str11 = this.f415460q;
            if (str11 != null) {
                aVar.j(11, str11);
            }
            String str12 = this.f415462r;
            if (str12 != null) {
                aVar.j(12, str12);
            }
            String str13 = this.f415464s;
            if (str13 != null) {
                aVar.j(13, str13);
            }
            String str14 = this.f415466t;
            if (str14 != null) {
                aVar.j(14, str14);
            }
            String str15 = this.f415468u;
            if (str15 != null) {
                aVar.j(15, str15);
            }
            String str16 = this.f415470v;
            if (str16 != null) {
                aVar.j(16, str16);
            }
            String str17 = this.f415472w;
            if (str17 != null) {
                aVar.j(17, str17);
            }
            String str18 = this.f415474x;
            if (str18 != null) {
                aVar.j(18, str18);
            }
            String str19 = this.f415477y;
            if (str19 != null) {
                aVar.j(19, str19);
            }
            String str20 = this.f415480z;
            if (str20 != null) {
                aVar.j(20, str20);
            }
            String str21 = this.A;
            if (str21 != null) {
                aVar.j(21, str21);
            }
            String str22 = this.B;
            if (str22 != null) {
                aVar.j(22, str22);
            }
            String str23 = this.C;
            if (str23 != null) {
                aVar.j(23, str23);
            }
            String str24 = this.D;
            if (str24 != null) {
                aVar.j(24, str24);
            }
            String str25 = this.E;
            if (str25 != null) {
                aVar.j(25, str25);
            }
            String str26 = this.F;
            if (str26 != null) {
                aVar.j(26, str26);
            }
            aVar.e(27, this.G);
            String str27 = this.H;
            if (str27 != null) {
                aVar.j(28, str27);
            }
            String str28 = this.I;
            if (str28 != null) {
                aVar.j(29, str28);
            }
            String str29 = this.f415446J;
            if (str29 != null) {
                aVar.j(30, str29);
            }
            String str30 = this.K;
            if (str30 != null) {
                aVar.j(31, str30);
            }
            String str31 = this.L;
            if (str31 != null) {
                aVar.j(32, str31);
            }
            String str32 = this.M;
            if (str32 != null) {
                aVar.j(33, str32);
            }
            String str33 = this.N;
            if (str33 != null) {
                aVar.j(34, str33);
            }
            String str34 = this.P;
            if (str34 != null) {
                aVar.j(35, str34);
            }
            String str35 = this.Q;
            if (str35 != null) {
                aVar.j(36, str35);
            }
            String str36 = this.R;
            if (str36 != null) {
                aVar.j(37, str36);
            }
            String str37 = this.S;
            if (str37 != null) {
                aVar.j(38, str37);
            }
            String str38 = this.T;
            if (str38 != null) {
                aVar.j(39, str38);
            }
            String str39 = this.U;
            if (str39 != null) {
                aVar.j(40, str39);
            }
            String str40 = this.V;
            if (str40 != null) {
                aVar.j(41, str40);
            }
            String str41 = this.W;
            if (str41 != null) {
                aVar.j(42, str41);
            }
            String str42 = this.X;
            if (str42 != null) {
                aVar.j(43, str42);
            }
            aVar.e(44, this.Y);
            aVar.e(45, this.Z);
            String str43 = this.f415458p0;
            if (str43 != null) {
                aVar.j(46, str43);
            }
            String str44 = this.f415475x0;
            if (str44 != null) {
                aVar.j(47, str44);
            }
            String str45 = this.f415478y0;
            if (str45 != null) {
                aVar.j(48, str45);
            }
            String str46 = this.f415453l1;
            if (str46 != null) {
                aVar.j(49, str46);
            }
            String str47 = this.f415459p1;
            if (str47 != null) {
                aVar.j(50, str47);
            }
            String str48 = this.f415461q1;
            if (str48 != null) {
                aVar.j(51, str48);
            }
            String str49 = this.f415463r1;
            if (str49 != null) {
                aVar.j(52, str49);
            }
            String str50 = this.f415465s1;
            if (str50 != null) {
                aVar.j(53, str50);
            }
            aVar.h(54, this.f415467t1);
            String str51 = this.f415469u1;
            if (str51 != null) {
                aVar.j(55, str51);
            }
            String str52 = this.f415471v1;
            if (str52 != null) {
                aVar.j(56, str52);
            }
            aVar.e(57, this.f415473w1);
            aVar.e(58, this.f415476x1);
            aVar.e(59, this.f415479y1);
            vv2 vv2Var = this.f415481z1;
            if (vv2Var != null) {
                aVar.i(68, vv2Var.computeSize());
                this.f415481z1.writeFields(aVar);
            }
            String str53 = this.A1;
            if (str53 != null) {
                aVar.j(69, str53);
            }
            String str54 = this.B1;
            if (str54 != null) {
                aVar.j(70, str54);
            }
            d25 d25Var = this.C1;
            if (d25Var != null) {
                aVar.i(73, d25Var.computeSize());
                this.C1.writeFields(aVar);
            }
            String str55 = this.D1;
            if (str55 != null) {
                aVar.j(77, str55);
            }
            String str56 = this.E1;
            if (str56 != null) {
                aVar.j(78, str56);
            }
            String str57 = this.F1;
            if (str57 != null) {
                aVar.j(79, str57);
            }
            aVar.g(80, 1, linkedList2);
            String str58 = this.H1;
            if (str58 != null) {
                aVar.j(81, str58);
            }
            String str59 = this.I1;
            if (str59 != null) {
                aVar.j(82, str59);
            }
            aVar.e(83, this.J1);
            String str60 = this.K1;
            if (str60 != null) {
                aVar.j(84, str60);
            }
            aVar.g(85, 1, linkedList);
            return 0;
        }
        if (i16 != 1) {
            if (i16 == 2) {
                byte[] bArr = (byte[]) objArr[0];
                linkedList2.clear();
                linkedList.clear();
                hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
            ys ysVar = (ys) objArr[1];
            int iIntValue = ((Integer) objArr[2]).intValue();
            if (iIntValue == 73) {
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    d25 d25Var2 = new d25();
                    if (bArr2 != null && bArr2.length > 0) {
                        d25Var2.parseFrom(bArr2);
                    }
                    ysVar.C1 = d25Var2;
                }
                return 0;
            }
            switch (iIntValue) {
                case 1:
                    ysVar.f415447d = aVar3.k(iIntValue);
                    return 0;
                case 2:
                    ysVar.f415448e = aVar3.k(iIntValue);
                    return 0;
                case 3:
                    ysVar.f415449f = aVar3.k(iIntValue);
                    return 0;
                case 4:
                    ysVar.f415450g = aVar3.k(iIntValue);
                    return 0;
                case 5:
                    ysVar.f415451h = aVar3.k(iIntValue);
                    return 0;
                case 6:
                    ysVar.f415452i = aVar3.k(iIntValue);
                    return 0;
                case 7:
                    ysVar.f415454m = aVar3.k(iIntValue);
                    return 0;
                case 8:
                    ysVar.f415455n = aVar3.k(iIntValue);
                    return 0;
                case 9:
                    ysVar.f415456o = aVar3.k(iIntValue);
                    return 0;
                case 10:
                    ysVar.f415457p = aVar3.k(iIntValue);
                    return 0;
                case 11:
                    ysVar.f415460q = aVar3.k(iIntValue);
                    return 0;
                case 12:
                    ysVar.f415462r = aVar3.k(iIntValue);
                    return 0;
                case 13:
                    ysVar.f415464s = aVar3.k(iIntValue);
                    return 0;
                case 14:
                    ysVar.f415466t = aVar3.k(iIntValue);
                    return 0;
                case 15:
                    ysVar.f415468u = aVar3.k(iIntValue);
                    return 0;
                case 16:
                    ysVar.f415470v = aVar3.k(iIntValue);
                    return 0;
                case 17:
                    ysVar.f415472w = aVar3.k(iIntValue);
                    return 0;
                case 18:
                    ysVar.f415474x = aVar3.k(iIntValue);
                    return 0;
                case 19:
                    ysVar.f415477y = aVar3.k(iIntValue);
                    return 0;
                case 20:
                    ysVar.f415480z = aVar3.k(iIntValue);
                    return 0;
                case 21:
                    ysVar.A = aVar3.k(iIntValue);
                    return 0;
                case 22:
                    ysVar.B = aVar3.k(iIntValue);
                    return 0;
                case 23:
                    ysVar.C = aVar3.k(iIntValue);
                    return 0;
                case 24:
                    ysVar.D = aVar3.k(iIntValue);
                    return 0;
                case 25:
                    ysVar.E = aVar3.k(iIntValue);
                    return 0;
                case 26:
                    ysVar.F = aVar3.k(iIntValue);
                    return 0;
                case 27:
                    ysVar.G = aVar3.g(iIntValue);
                    return 0;
                case 28:
                    ysVar.H = aVar3.k(iIntValue);
                    return 0;
                case 29:
                    ysVar.I = aVar3.k(iIntValue);
                    return 0;
                case 30:
                    ysVar.f415446J = aVar3.k(iIntValue);
                    return 0;
                case 31:
                    ysVar.K = aVar3.k(iIntValue);
                    return 0;
                case 32:
                    ysVar.L = aVar3.k(iIntValue);
                    return 0;
                case 33:
                    ysVar.M = aVar3.k(iIntValue);
                    return 0;
                case 34:
                    ysVar.N = aVar3.k(iIntValue);
                    return 0;
                case 35:
                    ysVar.P = aVar3.k(iIntValue);
                    return 0;
                case 36:
                    ysVar.Q = aVar3.k(iIntValue);
                    return 0;
                case 37:
                    ysVar.R = aVar3.k(iIntValue);
                    return 0;
                case 38:
                    ysVar.S = aVar3.k(iIntValue);
                    return 0;
                case 39:
                    ysVar.T = aVar3.k(iIntValue);
                    return 0;
                case 40:
                    ysVar.U = aVar3.k(iIntValue);
                    return 0;
                case 41:
                    ysVar.V = aVar3.k(iIntValue);
                    return 0;
                case 42:
                    ysVar.W = aVar3.k(iIntValue);
                    return 0;
                case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
                    ysVar.X = aVar3.k(iIntValue);
                    return 0;
                case 44:
                    ysVar.Y = aVar3.g(iIntValue);
                    return 0;
                case 45:
                    ysVar.Z = aVar3.g(iIntValue);
                    return 0;
                case 46:
                    ysVar.f415458p0 = aVar3.k(iIntValue);
                    return 0;
                case 47:
                    ysVar.f415475x0 = aVar3.k(iIntValue);
                    return 0;
                case 48:
                    ysVar.f415478y0 = aVar3.k(iIntValue);
                    return 0;
                case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
                    ysVar.f415453l1 = aVar3.k(iIntValue);
                    return 0;
                case 50:
                    ysVar.f415459p1 = aVar3.k(iIntValue);
                    return 0;
                case 51:
                    ysVar.f415461q1 = aVar3.k(iIntValue);
                    return 0;
                case 52:
                    ysVar.f415463r1 = aVar3.k(iIntValue);
                    return 0;
                case 53:
                    ysVar.f415465s1 = aVar3.k(iIntValue);
                    return 0;
                case 54:
                    ysVar.f415467t1 = aVar3.i(iIntValue);
                    return 0;
                case 55:
                    ysVar.f415469u1 = aVar3.k(iIntValue);
                    return 0;
                case 56:
                    ysVar.f415471v1 = aVar3.k(iIntValue);
                    return 0;
                case com.tencent.mm.plugin.appbrand.jsapi.pay.s1.CTRL_INDEX /* 57 */:
                    ysVar.f415473w1 = aVar3.g(iIntValue);
                    return 0;
                case 58:
                    ysVar.f415476x1 = aVar3.g(iIntValue);
                    return 0;
                case com.tencent.mm.plugin.appbrand.jsapi.a9.CTRL_INDEX /* 59 */:
                    ysVar.f415479y1 = aVar3.g(iIntValue);
                    return 0;
                default:
                    switch (iIntValue) {
                        case 68:
                            LinkedList linkedListJ2 = aVar3.j(iIntValue);
                            int size2 = linkedListJ2.size();
                            for (int i18 = 0; i18 < size2; i18++) {
                                byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                                vv2 vv2Var2 = new vv2();
                                if (bArr3 != null && bArr3.length > 0) {
                                    vv2Var2.parseFrom(bArr3);
                                }
                                ysVar.f415481z1 = vv2Var2;
                            }
                            return 0;
                        case 69:
                            ysVar.A1 = aVar3.k(iIntValue);
                            return 0;
                        case 70:
                            ysVar.B1 = aVar3.k(iIntValue);
                            return 0;
                        default:
                            switch (iIntValue) {
                                case TPCodecParamers.TP_PROFILE_H264_MAIN /* 77 */:
                                    ysVar.D1 = aVar3.k(iIntValue);
                                    return 0;
                                case m51.u.CTRL_INDEX /* 78 */:
                                    ysVar.E1 = aVar3.k(iIntValue);
                                    return 0;
                                case 79:
                                    ysVar.F1 = aVar3.k(iIntValue);
                                    return 0;
                                case 80:
                                    ysVar.G1.add(aVar3.k(iIntValue));
                                    return 0;
                                case 81:
                                    ysVar.H1 = aVar3.k(iIntValue);
                                    return 0;
                                case PlayerException.EXCEPTION_TYPE_ERROR_CREATE_JAVA_DATASOURCE /* 82 */:
                                    ysVar.I1 = aVar3.k(iIntValue);
                                    return 0;
                                case 83:
                                    ysVar.J1 = aVar3.g(iIntValue);
                                    return 0;
                                case com.tencent.mm.plugin.appbrand.jsapi.picker.l.CTRL_INDEX /* 84 */:
                                    ysVar.K1 = aVar3.k(iIntValue);
                                    return 0;
                                case com.tencent.mm.plugin.appbrand.jsapi.pay.k2.CTRL_INDEX /* 85 */:
                                    ysVar.L1.add(aVar3.k(iIntValue));
                                    return 0;
                                default:
                                    return -1;
                            }
                    }
            }
        }
        String str61 = this.f415447d;
        int iJ = str61 != null ? gl5.a.j(1, str61) + 0 : 0;
        String str62 = this.f415448e;
        if (str62 != null) {
            iJ += gl5.a.j(2, str62);
        }
        String str63 = this.f415449f;
        if (str63 != null) {
            iJ += gl5.a.j(3, str63);
        }
        String str64 = this.f415450g;
        if (str64 != null) {
            iJ += gl5.a.j(4, str64);
        }
        String str65 = this.f415451h;
        if (str65 != null) {
            iJ += gl5.a.j(5, str65);
        }
        String str66 = this.f415452i;
        if (str66 != null) {
            iJ += gl5.a.j(6, str66);
        }
        String str67 = this.f415454m;
        if (str67 != null) {
            iJ += gl5.a.j(7, str67);
        }
        String str68 = this.f415455n;
        if (str68 != null) {
            iJ += gl5.a.j(8, str68);
        }
        String str69 = this.f415456o;
        if (str69 != null) {
            iJ += gl5.a.j(9, str69);
        }
        String str70 = this.f415457p;
        if (str70 != null) {
            iJ += gl5.a.j(10, str70);
        }
        String str71 = this.f415460q;
        if (str71 != null) {
            iJ += gl5.a.j(11, str71);
        }
        String str72 = this.f415462r;
        if (str72 != null) {
            iJ += gl5.a.j(12, str72);
        }
        String str73 = this.f415464s;
        if (str73 != null) {
            iJ += gl5.a.j(13, str73);
        }
        String str74 = this.f415466t;
        if (str74 != null) {
            iJ += gl5.a.j(14, str74);
        }
        String str75 = this.f415468u;
        if (str75 != null) {
            iJ += gl5.a.j(15, str75);
        }
        String str76 = this.f415470v;
        if (str76 != null) {
            iJ += gl5.a.j(16, str76);
        }
        String str77 = this.f415472w;
        if (str77 != null) {
            iJ += gl5.a.j(17, str77);
        }
        String str78 = this.f415474x;
        if (str78 != null) {
            iJ += gl5.a.j(18, str78);
        }
        String str79 = this.f415477y;
        if (str79 != null) {
            iJ += gl5.a.j(19, str79);
        }
        String str80 = this.f415480z;
        if (str80 != null) {
            iJ += gl5.a.j(20, str80);
        }
        String str81 = this.A;
        if (str81 != null) {
            iJ += gl5.a.j(21, str81);
        }
        String str82 = this.B;
        if (str82 != null) {
            iJ += gl5.a.j(22, str82);
        }
        String str83 = this.C;
        if (str83 != null) {
            iJ += gl5.a.j(23, str83);
        }
        String str84 = this.D;
        if (str84 != null) {
            iJ += gl5.a.j(24, str84);
        }
        String str85 = this.E;
        if (str85 != null) {
            iJ += gl5.a.j(25, str85);
        }
        String str86 = this.F;
        if (str86 != null) {
            iJ += gl5.a.j(26, str86);
        }
        int iE = iJ + gl5.a.e(27, this.G);
        String str87 = this.H;
        if (str87 != null) {
            iE += gl5.a.j(28, str87);
        }
        String str88 = this.I;
        if (str88 != null) {
            iE += gl5.a.j(29, str88);
        }
        String str89 = this.f415446J;
        if (str89 != null) {
            iE += gl5.a.j(30, str89);
        }
        String str90 = this.K;
        if (str90 != null) {
            iE += gl5.a.j(31, str90);
        }
        String str91 = this.L;
        if (str91 != null) {
            iE += gl5.a.j(32, str91);
        }
        String str92 = this.M;
        if (str92 != null) {
            iE += gl5.a.j(33, str92);
        }
        String str93 = this.N;
        if (str93 != null) {
            iE += gl5.a.j(34, str93);
        }
        String str94 = this.P;
        if (str94 != null) {
            iE += gl5.a.j(35, str94);
        }
        String str95 = this.Q;
        if (str95 != null) {
            iE += gl5.a.j(36, str95);
        }
        String str96 = this.R;
        if (str96 != null) {
            iE += gl5.a.j(37, str96);
        }
        String str97 = this.S;
        if (str97 != null) {
            iE += gl5.a.j(38, str97);
        }
        String str98 = this.T;
        if (str98 != null) {
            iE += gl5.a.j(39, str98);
        }
        String str99 = this.U;
        if (str99 != null) {
            iE += gl5.a.j(40, str99);
        }
        String str100 = this.V;
        if (str100 != null) {
            iE += gl5.a.j(41, str100);
        }
        String str101 = this.W;
        if (str101 != null) {
            iE += gl5.a.j(42, str101);
        }
        String str102 = this.X;
        if (str102 != null) {
            iE += gl5.a.j(43, str102);
        }
        int iE2 = iE + gl5.a.e(44, this.Y) + gl5.a.e(45, this.Z);
        String str103 = this.f415458p0;
        if (str103 != null) {
            iE2 += gl5.a.j(46, str103);
        }
        String str104 = this.f415475x0;
        if (str104 != null) {
            iE2 += gl5.a.j(47, str104);
        }
        String str105 = this.f415478y0;
        if (str105 != null) {
            iE2 += gl5.a.j(48, str105);
        }
        String str106 = this.f415453l1;
        if (str106 != null) {
            iE2 += gl5.a.j(49, str106);
        }
        String str107 = this.f415459p1;
        if (str107 != null) {
            iE2 += gl5.a.j(50, str107);
        }
        String str108 = this.f415461q1;
        if (str108 != null) {
            iE2 += gl5.a.j(51, str108);
        }
        String str109 = this.f415463r1;
        if (str109 != null) {
            iE2 += gl5.a.j(52, str109);
        }
        String str110 = this.f415465s1;
        if (str110 != null) {
            iE2 += gl5.a.j(53, str110);
        }
        int iH = iE2 + gl5.a.h(54, this.f415467t1);
        String str111 = this.f415469u1;
        if (str111 != null) {
            iH += gl5.a.j(55, str111);
        }
        String str112 = this.f415471v1;
        if (str112 != null) {
            iH += gl5.a.j(56, str112);
        }
        int iE3 = iH + gl5.a.e(57, this.f415473w1) + gl5.a.e(58, this.f415476x1) + gl5.a.e(59, this.f415479y1);
        vv2 vv2Var3 = this.f415481z1;
        if (vv2Var3 != null) {
            iE3 += gl5.a.i(68, vv2Var3.computeSize());
        }
        String str113 = this.A1;
        if (str113 != null) {
            iE3 += gl5.a.j(69, str113);
        }
        String str114 = this.B1;
        if (str114 != null) {
            iE3 += gl5.a.j(70, str114);
        }
        d25 d25Var3 = this.C1;
        if (d25Var3 != null) {
            iE3 += gl5.a.i(73, d25Var3.computeSize());
        }
        String str115 = this.D1;
        if (str115 != null) {
            iE3 += gl5.a.j(77, str115);
        }
        String str116 = this.E1;
        if (str116 != null) {
            iE3 += gl5.a.j(78, str116);
        }
        String str117 = this.F1;
        if (str117 != null) {
            iE3 += gl5.a.j(79, str117);
        }
        int iG = iE3 + gl5.a.g(80, 1, linkedList2);
        String str118 = this.H1;
        if (str118 != null) {
            iG += gl5.a.j(81, str118);
        }
        String str119 = this.I1;
        if (str119 != null) {
            iG += gl5.a.j(82, str119);
        }
        int iE4 = iG + gl5.a.e(83, this.J1);
        String str120 = this.K1;
        if (str120 != null) {
            iE4 += gl5.a.j(84, str120);
        }
        return iE4 + gl5.a.g(85, 1, linkedList);
    }
}
