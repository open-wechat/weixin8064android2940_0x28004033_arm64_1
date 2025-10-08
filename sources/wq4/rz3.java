package wq4;

import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.qqmusic.mediaplayer.PlayerException;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public class rz3 extends com.tencent.mm.protobuf.f {
    public int A;
    public oi4 A1;
    public int B;
    public int B1;
    public int C;
    public String C1;
    public int D;
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;

    /* renamed from: J */
    public int f409423J;
    public String K;
    public String L;
    public String M;
    public int N;
    public int P;
    public String Q;
    public int R;
    public int S;
    public String T;
    public String U;
    public int V;
    public int W;
    public String X;
    public int Y;
    public int Z;

    /* renamed from: d */
    public String f409424d;

    /* renamed from: e */
    public String f409425e;

    /* renamed from: f */
    public int f409426f;

    /* renamed from: g */
    public int f409427g;

    /* renamed from: h */
    public long f409428h;

    /* renamed from: i */
    public long f409429i;

    /* renamed from: l1 */
    public int f409430l1;

    /* renamed from: n */
    public int f409432n;

    /* renamed from: p */
    public String f409434p;

    /* renamed from: p0 */
    public int f409435p0;

    /* renamed from: p1 */
    public z45 f409436p1;

    /* renamed from: q */
    public int f409437q;

    /* renamed from: q1 */
    public int f409438q1;

    /* renamed from: r */
    public int f409439r;

    /* renamed from: r1 */
    public int f409440r1;

    /* renamed from: s */
    public int f409441s;

    /* renamed from: t */
    public int f409443t;

    /* renamed from: t1 */
    public int f409444t1;

    /* renamed from: u */
    public int f409445u;

    /* renamed from: u1 */
    public int f409446u1;

    /* renamed from: v */
    public int f409447v;

    /* renamed from: v1 */
    public int f409448v1;

    /* renamed from: w */
    public int f409449w;

    /* renamed from: w1 */
    public int f409450w1;

    /* renamed from: x */
    public int f409451x;

    /* renamed from: x0 */
    public int f409452x0;

    /* renamed from: x1 */
    public int f409453x1;

    /* renamed from: y */
    public String f409454y;

    /* renamed from: y0 */
    public int f409455y0;

    /* renamed from: y1 */
    public int f409456y1;

    /* renamed from: z */
    public String f409457z;

    /* renamed from: z1 */
    public r00 f409458z1;

    /* renamed from: m */
    public final LinkedList f409431m = new LinkedList();

    /* renamed from: o */
    public final LinkedList f409433o = new LinkedList();

    /* renamed from: s1 */
    public final LinkedList f409442s1 = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rz3)) {
            return false;
        }
        rz3 rz3Var = (rz3) fVar;
        return oy0.f.a(this.f409424d, rz3Var.f409424d) && oy0.f.a(this.f409425e, rz3Var.f409425e) && oy0.f.a(Integer.valueOf(this.f409426f), Integer.valueOf(rz3Var.f409426f)) && oy0.f.a(Integer.valueOf(this.f409427g), Integer.valueOf(rz3Var.f409427g)) && oy0.f.a(Long.valueOf(this.f409428h), Long.valueOf(rz3Var.f409428h)) && oy0.f.a(Long.valueOf(this.f409429i), Long.valueOf(rz3Var.f409429i)) && oy0.f.a(this.f409431m, rz3Var.f409431m) && oy0.f.a(Integer.valueOf(this.f409432n), Integer.valueOf(rz3Var.f409432n)) && oy0.f.a(this.f409433o, rz3Var.f409433o) && oy0.f.a(this.f409434p, rz3Var.f409434p) && oy0.f.a(Integer.valueOf(this.f409437q), Integer.valueOf(rz3Var.f409437q)) && oy0.f.a(Integer.valueOf(this.f409439r), Integer.valueOf(rz3Var.f409439r)) && oy0.f.a(Integer.valueOf(this.f409441s), Integer.valueOf(rz3Var.f409441s)) && oy0.f.a(Integer.valueOf(this.f409443t), Integer.valueOf(rz3Var.f409443t)) && oy0.f.a(Integer.valueOf(this.f409445u), Integer.valueOf(rz3Var.f409445u)) && oy0.f.a(Integer.valueOf(this.f409447v), Integer.valueOf(rz3Var.f409447v)) && oy0.f.a(Integer.valueOf(this.f409449w), Integer.valueOf(rz3Var.f409449w)) && oy0.f.a(Integer.valueOf(this.f409451x), Integer.valueOf(rz3Var.f409451x)) && oy0.f.a(this.f409454y, rz3Var.f409454y) && oy0.f.a(this.f409457z, rz3Var.f409457z) && oy0.f.a(Integer.valueOf(this.A), Integer.valueOf(rz3Var.A)) && oy0.f.a(Integer.valueOf(this.B), Integer.valueOf(rz3Var.B)) && oy0.f.a(Integer.valueOf(this.C), Integer.valueOf(rz3Var.C)) && oy0.f.a(Integer.valueOf(this.D), Integer.valueOf(rz3Var.D)) && oy0.f.a(Integer.valueOf(this.E), Integer.valueOf(rz3Var.E)) && oy0.f.a(Integer.valueOf(this.F), Integer.valueOf(rz3Var.F)) && oy0.f.a(Integer.valueOf(this.G), Integer.valueOf(rz3Var.G)) && oy0.f.a(Integer.valueOf(this.H), Integer.valueOf(rz3Var.H)) && oy0.f.a(Integer.valueOf(this.I), Integer.valueOf(rz3Var.I)) && oy0.f.a(Integer.valueOf(this.f409423J), Integer.valueOf(rz3Var.f409423J)) && oy0.f.a(this.K, rz3Var.K) && oy0.f.a(this.L, rz3Var.L) && oy0.f.a(this.M, rz3Var.M) && oy0.f.a(Integer.valueOf(this.N), Integer.valueOf(rz3Var.N)) && oy0.f.a(Integer.valueOf(this.P), Integer.valueOf(rz3Var.P)) && oy0.f.a(this.Q, rz3Var.Q) && oy0.f.a(Integer.valueOf(this.R), Integer.valueOf(rz3Var.R)) && oy0.f.a(Integer.valueOf(this.S), Integer.valueOf(rz3Var.S)) && oy0.f.a(this.T, rz3Var.T) && oy0.f.a(this.U, rz3Var.U) && oy0.f.a(Integer.valueOf(this.V), Integer.valueOf(rz3Var.V)) && oy0.f.a(Integer.valueOf(this.W), Integer.valueOf(rz3Var.W)) && oy0.f.a(this.X, rz3Var.X) && oy0.f.a(Integer.valueOf(this.Y), Integer.valueOf(rz3Var.Y)) && oy0.f.a(Integer.valueOf(this.Z), Integer.valueOf(rz3Var.Z)) && oy0.f.a(Integer.valueOf(this.f409435p0), Integer.valueOf(rz3Var.f409435p0)) && oy0.f.a(Integer.valueOf(this.f409452x0), Integer.valueOf(rz3Var.f409452x0)) && oy0.f.a(Integer.valueOf(this.f409455y0), Integer.valueOf(rz3Var.f409455y0)) && oy0.f.a(Integer.valueOf(this.f409430l1), Integer.valueOf(rz3Var.f409430l1)) && oy0.f.a(this.f409436p1, rz3Var.f409436p1) && oy0.f.a(Integer.valueOf(this.f409438q1), Integer.valueOf(rz3Var.f409438q1)) && oy0.f.a(Integer.valueOf(this.f409440r1), Integer.valueOf(rz3Var.f409440r1)) && oy0.f.a(this.f409442s1, rz3Var.f409442s1) && oy0.f.a(Integer.valueOf(this.f409444t1), Integer.valueOf(rz3Var.f409444t1)) && oy0.f.a(Integer.valueOf(this.f409446u1), Integer.valueOf(rz3Var.f409446u1)) && oy0.f.a(Integer.valueOf(this.f409448v1), Integer.valueOf(rz3Var.f409448v1)) && oy0.f.a(Integer.valueOf(this.f409450w1), Integer.valueOf(rz3Var.f409450w1)) && oy0.f.a(Integer.valueOf(this.f409453x1), Integer.valueOf(rz3Var.f409453x1)) && oy0.f.a(Integer.valueOf(this.f409456y1), Integer.valueOf(rz3Var.f409456y1)) && oy0.f.a(this.f409458z1, rz3Var.f409458z1) && oy0.f.a(this.A1, rz3Var.A1) && oy0.f.a(Integer.valueOf(this.B1), Integer.valueOf(rz3Var.B1)) && oy0.f.a(this.C1, rz3Var.C1);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f409442s1;
        LinkedList linkedList2 = this.f409433o;
        LinkedList linkedList3 = this.f409431m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f409424d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f409425e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f409426f);
            aVar.e(4, this.f409427g);
            aVar.h(5, this.f409428h);
            aVar.h(6, this.f409429i);
            aVar.g(7, 8, linkedList3);
            aVar.e(8, this.f409432n);
            aVar.g(9, 1, linkedList2);
            String str3 = this.f409434p;
            if (str3 != null) {
                aVar.j(10, str3);
            }
            aVar.e(11, this.f409437q);
            aVar.e(12, this.f409439r);
            aVar.e(13, this.f409441s);
            aVar.e(14, this.f409443t);
            aVar.e(15, this.f409445u);
            aVar.e(16, this.f409447v);
            aVar.e(17, this.f409449w);
            aVar.e(18, this.f409451x);
            String str4 = this.f409454y;
            if (str4 != null) {
                aVar.j(19, str4);
            }
            String str5 = this.f409457z;
            if (str5 != null) {
                aVar.j(20, str5);
            }
            aVar.e(21, this.A);
            aVar.e(22, this.B);
            aVar.e(23, this.C);
            aVar.e(24, this.D);
            aVar.e(25, this.E);
            aVar.e(26, this.F);
            aVar.e(27, this.G);
            aVar.e(28, this.H);
            aVar.e(29, this.I);
            aVar.e(30, this.f409423J);
            String str6 = this.K;
            if (str6 != null) {
                aVar.j(31, str6);
            }
            String str7 = this.L;
            if (str7 != null) {
                aVar.j(32, str7);
            }
            String str8 = this.M;
            if (str8 != null) {
                aVar.j(33, str8);
            }
            aVar.e(34, this.N);
            aVar.e(35, this.P);
            String str9 = this.Q;
            if (str9 != null) {
                aVar.j(36, str9);
            }
            aVar.e(37, this.R);
            aVar.e(38, this.S);
            String str10 = this.T;
            if (str10 != null) {
                aVar.j(39, str10);
            }
            String str11 = this.U;
            if (str11 != null) {
                aVar.j(40, str11);
            }
            aVar.e(41, this.V);
            aVar.e(42, this.W);
            String str12 = this.X;
            if (str12 != null) {
                aVar.j(43, str12);
            }
            aVar.e(44, this.Y);
            aVar.e(45, this.Z);
            aVar.e(46, this.f409435p0);
            aVar.e(47, this.f409452x0);
            aVar.e(48, this.f409455y0);
            aVar.e(49, this.f409430l1);
            z45 z45Var = this.f409436p1;
            if (z45Var != null) {
                aVar.i(50, z45Var.computeSize());
                this.f409436p1.writeFields(aVar);
            }
            aVar.e(51, this.f409438q1);
            aVar.e(52, this.f409440r1);
            aVar.g(53, 2, linkedList);
            aVar.e(54, this.f409444t1);
            aVar.e(55, this.f409446u1);
            aVar.e(56, this.f409448v1);
            aVar.e(57, this.f409450w1);
            aVar.e(58, this.f409453x1);
            aVar.e(59, this.f409456y1);
            r00 r00Var = this.f409458z1;
            if (r00Var != null) {
                aVar.i(60, r00Var.computeSize());
                this.f409458z1.writeFields(aVar);
            }
            oi4 oi4Var = this.A1;
            if (oi4Var != null) {
                aVar.i(61, oi4Var.computeSize());
                this.A1.writeFields(aVar);
            }
            aVar.e(62, this.B1);
            String str13 = this.C1;
            if (str13 != null) {
                aVar.j(63, str13);
            }
            return 0;
        }
        if (i16 == 1) {
            String str14 = this.f409424d;
            int iJ = str14 != null ? gl5.a.j(1, str14) + 0 : 0;
            String str15 = this.f409425e;
            if (str15 != null) {
                iJ += gl5.a.j(2, str15);
            }
            int iE = iJ + gl5.a.e(3, this.f409426f) + gl5.a.e(4, this.f409427g) + gl5.a.h(5, this.f409428h) + gl5.a.h(6, this.f409429i) + gl5.a.g(7, 8, linkedList3) + gl5.a.e(8, this.f409432n) + gl5.a.g(9, 1, linkedList2);
            String str16 = this.f409434p;
            if (str16 != null) {
                iE += gl5.a.j(10, str16);
            }
            int iE2 = iE + gl5.a.e(11, this.f409437q) + gl5.a.e(12, this.f409439r) + gl5.a.e(13, this.f409441s) + gl5.a.e(14, this.f409443t) + gl5.a.e(15, this.f409445u) + gl5.a.e(16, this.f409447v) + gl5.a.e(17, this.f409449w) + gl5.a.e(18, this.f409451x);
            String str17 = this.f409454y;
            if (str17 != null) {
                iE2 += gl5.a.j(19, str17);
            }
            String str18 = this.f409457z;
            if (str18 != null) {
                iE2 += gl5.a.j(20, str18);
            }
            int iE3 = iE2 + gl5.a.e(21, this.A) + gl5.a.e(22, this.B) + gl5.a.e(23, this.C) + gl5.a.e(24, this.D) + gl5.a.e(25, this.E) + gl5.a.e(26, this.F) + gl5.a.e(27, this.G) + gl5.a.e(28, this.H) + gl5.a.e(29, this.I) + gl5.a.e(30, this.f409423J);
            String str19 = this.K;
            if (str19 != null) {
                iE3 += gl5.a.j(31, str19);
            }
            String str20 = this.L;
            if (str20 != null) {
                iE3 += gl5.a.j(32, str20);
            }
            String str21 = this.M;
            if (str21 != null) {
                iE3 += gl5.a.j(33, str21);
            }
            int iE4 = iE3 + gl5.a.e(34, this.N) + gl5.a.e(35, this.P);
            String str22 = this.Q;
            if (str22 != null) {
                iE4 += gl5.a.j(36, str22);
            }
            int iE5 = iE4 + gl5.a.e(37, this.R) + gl5.a.e(38, this.S);
            String str23 = this.T;
            if (str23 != null) {
                iE5 += gl5.a.j(39, str23);
            }
            String str24 = this.U;
            if (str24 != null) {
                iE5 += gl5.a.j(40, str24);
            }
            int iE6 = iE5 + gl5.a.e(41, this.V) + gl5.a.e(42, this.W);
            String str25 = this.X;
            if (str25 != null) {
                iE6 += gl5.a.j(43, str25);
            }
            int iE7 = iE6 + gl5.a.e(44, this.Y) + gl5.a.e(45, this.Z) + gl5.a.e(46, this.f409435p0) + gl5.a.e(47, this.f409452x0) + gl5.a.e(48, this.f409455y0) + gl5.a.e(49, this.f409430l1);
            z45 z45Var2 = this.f409436p1;
            if (z45Var2 != null) {
                iE7 += gl5.a.i(50, z45Var2.computeSize());
            }
            int iE8 = iE7 + gl5.a.e(51, this.f409438q1) + gl5.a.e(52, this.f409440r1) + gl5.a.g(53, 2, linkedList) + gl5.a.e(54, this.f409444t1) + gl5.a.e(55, this.f409446u1) + gl5.a.e(56, this.f409448v1) + gl5.a.e(57, this.f409450w1) + gl5.a.e(58, this.f409453x1) + gl5.a.e(59, this.f409456y1);
            r00 r00Var2 = this.f409458z1;
            if (r00Var2 != null) {
                iE8 += gl5.a.i(60, r00Var2.computeSize());
            }
            oi4 oi4Var2 = this.A1;
            if (oi4Var2 != null) {
                iE8 += gl5.a.i(61, oi4Var2.computeSize());
            }
            int iE9 = iE8 + gl5.a.e(62, this.B1);
            String str26 = this.C1;
            return str26 != null ? iE9 + gl5.a.j(63, str26) : iE9;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList3.clear();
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
        rz3 rz3Var = (rz3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                rz3Var.f409424d = aVar3.k(iIntValue);
                return 0;
            case 2:
                rz3Var.f409425e = aVar3.k(iIntValue);
                return 0;
            case 3:
                rz3Var.f409426f = aVar3.g(iIntValue);
                return 0;
            case 4:
                rz3Var.f409427g = aVar3.g(iIntValue);
                return 0;
            case 5:
                rz3Var.f409428h = aVar3.i(iIntValue);
                return 0;
            case 6:
                rz3Var.f409429i = aVar3.i(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    ps psVar = new ps();
                    if (bArr2 != null && bArr2.length > 0) {
                        psVar.parseFrom(bArr2);
                    }
                    rz3Var.f409431m.add(psVar);
                }
                return 0;
            case 8:
                rz3Var.f409432n = aVar3.g(iIntValue);
                return 0;
            case 9:
                rz3Var.f409433o.add(aVar3.k(iIntValue));
                return 0;
            case 10:
                rz3Var.f409434p = aVar3.k(iIntValue);
                return 0;
            case 11:
                rz3Var.f409437q = aVar3.g(iIntValue);
                return 0;
            case 12:
                rz3Var.f409439r = aVar3.g(iIntValue);
                return 0;
            case 13:
                rz3Var.f409441s = aVar3.g(iIntValue);
                return 0;
            case 14:
                rz3Var.f409443t = aVar3.g(iIntValue);
                return 0;
            case 15:
                rz3Var.f409445u = aVar3.g(iIntValue);
                return 0;
            case 16:
                rz3Var.f409447v = aVar3.g(iIntValue);
                return 0;
            case 17:
                rz3Var.f409449w = aVar3.g(iIntValue);
                return 0;
            case 18:
                rz3Var.f409451x = aVar3.g(iIntValue);
                return 0;
            case 19:
                rz3Var.f409454y = aVar3.k(iIntValue);
                return 0;
            case 20:
                rz3Var.f409457z = aVar3.k(iIntValue);
                return 0;
            case 21:
                rz3Var.A = aVar3.g(iIntValue);
                return 0;
            case 22:
                rz3Var.B = aVar3.g(iIntValue);
                return 0;
            case 23:
                rz3Var.C = aVar3.g(iIntValue);
                return 0;
            case 24:
                rz3Var.D = aVar3.g(iIntValue);
                return 0;
            case 25:
                rz3Var.E = aVar3.g(iIntValue);
                return 0;
            case 26:
                rz3Var.F = aVar3.g(iIntValue);
                return 0;
            case 27:
                rz3Var.G = aVar3.g(iIntValue);
                return 0;
            case 28:
                rz3Var.H = aVar3.g(iIntValue);
                return 0;
            case 29:
                rz3Var.I = aVar3.g(iIntValue);
                return 0;
            case 30:
                rz3Var.f409423J = aVar3.g(iIntValue);
                return 0;
            case 31:
                rz3Var.K = aVar3.k(iIntValue);
                return 0;
            case 32:
                rz3Var.L = aVar3.k(iIntValue);
                return 0;
            case 33:
                rz3Var.M = aVar3.k(iIntValue);
                return 0;
            case 34:
                rz3Var.N = aVar3.g(iIntValue);
                return 0;
            case 35:
                rz3Var.P = aVar3.g(iIntValue);
                return 0;
            case 36:
                rz3Var.Q = aVar3.k(iIntValue);
                return 0;
            case 37:
                rz3Var.R = aVar3.g(iIntValue);
                return 0;
            case 38:
                rz3Var.S = aVar3.g(iIntValue);
                return 0;
            case 39:
                rz3Var.T = aVar3.k(iIntValue);
                return 0;
            case 40:
                rz3Var.U = aVar3.k(iIntValue);
                return 0;
            case 41:
                rz3Var.V = aVar3.g(iIntValue);
                return 0;
            case 42:
                rz3Var.W = aVar3.g(iIntValue);
                return 0;
            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
                rz3Var.X = aVar3.k(iIntValue);
                return 0;
            case 44:
                rz3Var.Y = aVar3.g(iIntValue);
                return 0;
            case 45:
                rz3Var.Z = aVar3.g(iIntValue);
                return 0;
            case 46:
                rz3Var.f409435p0 = aVar3.g(iIntValue);
                return 0;
            case 47:
                rz3Var.f409452x0 = aVar3.g(iIntValue);
                return 0;
            case 48:
                rz3Var.f409455y0 = aVar3.g(iIntValue);
                return 0;
            case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
                rz3Var.f409430l1 = aVar3.g(iIntValue);
                return 0;
            case 50:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    z45 z45Var3 = new z45();
                    if (bArr3 != null && bArr3.length > 0) {
                        z45Var3.parseFrom(bArr3);
                    }
                    rz3Var.f409436p1 = z45Var3;
                }
                return 0;
            case 51:
                rz3Var.f409438q1 = aVar3.g(iIntValue);
                return 0;
            case 52:
                rz3Var.f409440r1 = aVar3.g(iIntValue);
                return 0;
            case 53:
                rz3Var.f409442s1.add(Integer.valueOf(aVar3.g(iIntValue)));
                return 0;
            case 54:
                rz3Var.f409444t1 = aVar3.g(iIntValue);
                return 0;
            case 55:
                rz3Var.f409446u1 = aVar3.g(iIntValue);
                return 0;
            case 56:
                rz3Var.f409448v1 = aVar3.g(iIntValue);
                return 0;
            case com.tencent.mm.plugin.appbrand.jsapi.pay.s1.CTRL_INDEX /* 57 */:
                rz3Var.f409450w1 = aVar3.g(iIntValue);
                return 0;
            case 58:
                rz3Var.f409453x1 = aVar3.g(iIntValue);
                return 0;
            case com.tencent.mm.plugin.appbrand.jsapi.a9.CTRL_INDEX /* 59 */:
                rz3Var.f409456y1 = aVar3.g(iIntValue);
                return 0;
            case 60:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    r00 r00Var3 = new r00();
                    if (bArr4 != null && bArr4.length > 0) {
                        r00Var3.parseFrom(bArr4);
                    }
                    rz3Var.f409458z1 = r00Var3;
                }
                return 0;
            case PlayerException.EXCEPTION_TYPE_INITLIB /* 61 */:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
                    oi4 oi4Var3 = new oi4();
                    if (bArr5 != null && bArr5.length > 0) {
                        oi4Var3.parseFrom(bArr5);
                    }
                    rz3Var.A1 = oi4Var3;
                }
                return 0;
            case 62:
                rz3Var.B1 = aVar3.g(iIntValue);
                return 0;
            case 63:
                rz3Var.C1 = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
