package gf5;

import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.qqmusic.mediaplayer.PlayerException;
import com.tencent.thumbplayer.core.common.TPCodecParamers;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class sl extends com.tencent.mm.protobuf.f {

    /* renamed from: l2 */
    public static final sl f244307l2 = new sl();
    public long A;
    public int A1;
    public f9 B;
    public int B1;
    public int C;
    public int C1;
    public int D;
    public String D1;
    public String E;
    public int E1;
    public String F;
    public int F1;
    public int G;
    public tl G1;
    public String H;
    public int I;
    public nm I1;

    /* renamed from: J */
    public int f244308J;
    public int J1;
    public String K;
    public kr K1;
    public int L;
    public yl L1;
    public lo M1;
    public String N;
    public com.tencent.mm.protobuf.g N1;
    public int O1;
    public int P;
    public com.tencent.mm.protobuf.g P1;
    public String Q;
    public int Q1;
    public og R;
    public String R1;
    public int S;
    public String S1;
    public int T;
    public int T1;
    public int U;
    public String U1;
    public pa V;
    public int V1;
    public int W;
    public int W1;
    public int X;
    public boolean X1;
    public int Y;
    public gn Y1;
    public String Z;
    public no Z1;

    /* renamed from: a2 */
    public f9 f244309a2;

    /* renamed from: b2 */
    public String f244310b2;

    /* renamed from: c2 */
    public long f244311c2;

    /* renamed from: d */
    public long f244312d;

    /* renamed from: d2 */
    public cl f244313d2;

    /* renamed from: e */
    public String f244314e;

    /* renamed from: e2 */
    public boolean f244315e2;

    /* renamed from: f */
    public String f244316f;

    /* renamed from: f2 */
    public rn f244317f2;

    /* renamed from: g */
    public dm f244318g;

    /* renamed from: g2 */
    public ko f244319g2;

    /* renamed from: h */
    public int f244320h;

    /* renamed from: h2 */
    public ja f244321h2;

    /* renamed from: i */
    public int f244322i;

    /* renamed from: i2 */
    public sb f244323i2;

    /* renamed from: j2 */
    public jm f244324j2;

    /* renamed from: l1 */
    public int f244326l1;

    /* renamed from: o */
    public int f244329o;

    /* renamed from: p */
    public f9 f244330p;

    /* renamed from: p0 */
    public int f244331p0;

    /* renamed from: p1 */
    public String f244332p1;

    /* renamed from: q */
    public String f244333q;

    /* renamed from: q1 */
    public com.tencent.mm.protobuf.g f244334q1;

    /* renamed from: r1 */
    public int f244336r1;

    /* renamed from: s */
    public long f244337s;

    /* renamed from: s1 */
    public ps f244338s1;

    /* renamed from: t */
    public int f244339t;

    /* renamed from: t1 */
    public int f244340t1;

    /* renamed from: u */
    public int f244341u;

    /* renamed from: u1 */
    public mm f244342u1;

    /* renamed from: v */
    public String f244343v;

    /* renamed from: v1 */
    public r7 f244344v1;

    /* renamed from: w */
    public int f244345w;

    /* renamed from: w1 */
    public int f244346w1;

    /* renamed from: x */
    public int f244347x;

    /* renamed from: x0 */
    public int f244348x0;

    /* renamed from: x1 */
    public cp f244349x1;

    /* renamed from: y */
    public int f244350y;

    /* renamed from: y0 */
    public String f244351y0;

    /* renamed from: y1 */
    public kn f244352y1;

    /* renamed from: z */
    public long f244353z;

    /* renamed from: z1 */
    public int f244354z1;

    /* renamed from: m */
    public final LinkedList f244327m = new LinkedList();

    /* renamed from: n */
    public final LinkedList f244328n = new LinkedList();

    /* renamed from: r */
    public final LinkedList f244335r = new LinkedList();
    public final LinkedList M = new LinkedList();
    public final LinkedList H1 = new LinkedList();

    /* renamed from: k2 */
    public final boolean[] f244325k2 = new boolean[99];

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public sl parseFrom(byte[] bArr) {
        return (sl) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sl)) {
            return false;
        }
        sl slVar = (sl) fVar;
        return oy0.f.a(Long.valueOf(this.f244312d), Long.valueOf(slVar.f244312d)) && oy0.f.a(this.f244314e, slVar.f244314e) && oy0.f.a(this.f244316f, slVar.f244316f) && oy0.f.a(this.f244318g, slVar.f244318g) && oy0.f.a(Integer.valueOf(this.f244320h), Integer.valueOf(slVar.f244320h)) && oy0.f.a(Integer.valueOf(this.f244322i), Integer.valueOf(slVar.f244322i)) && oy0.f.a(this.f244327m, slVar.f244327m) && oy0.f.a(this.f244328n, slVar.f244328n) && oy0.f.a(Integer.valueOf(this.f244329o), Integer.valueOf(slVar.f244329o)) && oy0.f.a(this.f244330p, slVar.f244330p) && oy0.f.a(this.f244333q, slVar.f244333q) && oy0.f.a(this.f244335r, slVar.f244335r) && oy0.f.a(Long.valueOf(this.f244337s), Long.valueOf(slVar.f244337s)) && oy0.f.a(Integer.valueOf(this.f244339t), Integer.valueOf(slVar.f244339t)) && oy0.f.a(Integer.valueOf(this.f244341u), Integer.valueOf(slVar.f244341u)) && oy0.f.a(this.f244343v, slVar.f244343v) && oy0.f.a(Integer.valueOf(this.f244345w), Integer.valueOf(slVar.f244345w)) && oy0.f.a(Integer.valueOf(this.f244347x), Integer.valueOf(slVar.f244347x)) && oy0.f.a(Integer.valueOf(this.f244350y), Integer.valueOf(slVar.f244350y)) && oy0.f.a(Long.valueOf(this.f244353z), Long.valueOf(slVar.f244353z)) && oy0.f.a(Long.valueOf(this.A), Long.valueOf(slVar.A)) && oy0.f.a(this.B, slVar.B) && oy0.f.a(Integer.valueOf(this.C), Integer.valueOf(slVar.C)) && oy0.f.a(Integer.valueOf(this.D), Integer.valueOf(slVar.D)) && oy0.f.a(this.E, slVar.E) && oy0.f.a(this.F, slVar.F) && oy0.f.a(Integer.valueOf(this.G), Integer.valueOf(slVar.G)) && oy0.f.a(this.H, slVar.H) && oy0.f.a(Integer.valueOf(this.I), Integer.valueOf(slVar.I)) && oy0.f.a(Integer.valueOf(this.f244308J), Integer.valueOf(slVar.f244308J)) && oy0.f.a(this.K, slVar.K) && oy0.f.a(Integer.valueOf(this.L), Integer.valueOf(slVar.L)) && oy0.f.a(this.M, slVar.M) && oy0.f.a(this.N, slVar.N) && oy0.f.a(Integer.valueOf(this.P), Integer.valueOf(slVar.P)) && oy0.f.a(this.Q, slVar.Q) && oy0.f.a(this.R, slVar.R) && oy0.f.a(Integer.valueOf(this.S), Integer.valueOf(slVar.S)) && oy0.f.a(Integer.valueOf(this.T), Integer.valueOf(slVar.T)) && oy0.f.a(Integer.valueOf(this.U), Integer.valueOf(slVar.U)) && oy0.f.a(this.V, slVar.V) && oy0.f.a(Integer.valueOf(this.W), Integer.valueOf(slVar.W)) && oy0.f.a(Integer.valueOf(this.X), Integer.valueOf(slVar.X)) && oy0.f.a(Integer.valueOf(this.Y), Integer.valueOf(slVar.Y)) && oy0.f.a(this.Z, slVar.Z) && oy0.f.a(Integer.valueOf(this.f244331p0), Integer.valueOf(slVar.f244331p0)) && oy0.f.a(Integer.valueOf(this.f244348x0), Integer.valueOf(slVar.f244348x0)) && oy0.f.a(this.f244351y0, slVar.f244351y0) && oy0.f.a(Integer.valueOf(this.f244326l1), Integer.valueOf(slVar.f244326l1)) && oy0.f.a(this.f244332p1, slVar.f244332p1) && oy0.f.a(this.f244334q1, slVar.f244334q1) && oy0.f.a(Integer.valueOf(this.f244336r1), Integer.valueOf(slVar.f244336r1)) && oy0.f.a(this.f244338s1, slVar.f244338s1) && oy0.f.a(Integer.valueOf(this.f244340t1), Integer.valueOf(slVar.f244340t1)) && oy0.f.a(this.f244342u1, slVar.f244342u1) && oy0.f.a(this.f244344v1, slVar.f244344v1) && oy0.f.a(Integer.valueOf(this.f244346w1), Integer.valueOf(slVar.f244346w1)) && oy0.f.a(this.f244349x1, slVar.f244349x1) && oy0.f.a(this.f244352y1, slVar.f244352y1) && oy0.f.a(Integer.valueOf(this.f244354z1), Integer.valueOf(slVar.f244354z1)) && oy0.f.a(Integer.valueOf(this.A1), Integer.valueOf(slVar.A1)) && oy0.f.a(Integer.valueOf(this.B1), Integer.valueOf(slVar.B1)) && oy0.f.a(Integer.valueOf(this.C1), Integer.valueOf(slVar.C1)) && oy0.f.a(this.D1, slVar.D1) && oy0.f.a(Integer.valueOf(this.E1), Integer.valueOf(slVar.E1)) && oy0.f.a(Integer.valueOf(this.F1), Integer.valueOf(slVar.F1)) && oy0.f.a(this.G1, slVar.G1) && oy0.f.a(this.H1, slVar.H1) && oy0.f.a(this.I1, slVar.I1) && oy0.f.a(Integer.valueOf(this.J1), Integer.valueOf(slVar.J1)) && oy0.f.a(this.K1, slVar.K1) && oy0.f.a(this.L1, slVar.L1) && oy0.f.a(this.M1, slVar.M1) && oy0.f.a(this.N1, slVar.N1) && oy0.f.a(Integer.valueOf(this.O1), Integer.valueOf(slVar.O1)) && oy0.f.a(this.P1, slVar.P1) && oy0.f.a(Integer.valueOf(this.Q1), Integer.valueOf(slVar.Q1)) && oy0.f.a(this.R1, slVar.R1) && oy0.f.a(this.S1, slVar.S1) && oy0.f.a(Integer.valueOf(this.T1), Integer.valueOf(slVar.T1)) && oy0.f.a(this.U1, slVar.U1) && oy0.f.a(Integer.valueOf(this.V1), Integer.valueOf(slVar.V1)) && oy0.f.a(Integer.valueOf(this.W1), Integer.valueOf(slVar.W1)) && oy0.f.a(Boolean.valueOf(this.X1), Boolean.valueOf(slVar.X1)) && oy0.f.a(this.Y1, slVar.Y1) && oy0.f.a(this.Z1, slVar.Z1) && oy0.f.a(this.f244309a2, slVar.f244309a2) && oy0.f.a(this.f244310b2, slVar.f244310b2) && oy0.f.a(Long.valueOf(this.f244311c2), Long.valueOf(slVar.f244311c2)) && oy0.f.a(this.f244313d2, slVar.f244313d2) && oy0.f.a(Boolean.valueOf(this.f244315e2), Boolean.valueOf(slVar.f244315e2)) && oy0.f.a(this.f244317f2, slVar.f244317f2) && oy0.f.a(this.f244319g2, slVar.f244319g2) && oy0.f.a(this.f244321h2, slVar.f244321h2) && oy0.f.a(this.f244323i2, slVar.f244323i2) && oy0.f.a(this.f244324j2, slVar.f244324j2);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new sl();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f244325k2;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f244312d);
            }
            String str = this.f244314e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            String str2 = this.f244316f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            dm dmVar = this.f244318g;
            if (dmVar != null && zArr[4]) {
                aVar.i(4, dmVar.computeSize());
                this.f244318g.writeFields(aVar);
            }
            if (zArr[5]) {
                aVar.f(5, this.f244320h);
            }
            if (zArr[6]) {
                aVar.f(6, this.f244322i);
            }
            aVar.g(7, 8, this.f244327m);
            aVar.g(8, 8, this.f244328n);
            if (zArr[9]) {
                aVar.f(9, this.f244329o);
            }
            f9 f9Var = this.f244330p;
            if (f9Var != null && zArr[10]) {
                aVar.i(10, f9Var.computeSize());
                this.f244330p.writeFields(aVar);
            }
            String str3 = this.f244333q;
            if (str3 != null && zArr[11]) {
                aVar.j(11, str3);
            }
            aVar.g(12, 1, this.f244335r);
            if (zArr[13]) {
                aVar.h(13, this.f244337s);
            }
            if (zArr[14]) {
                aVar.f(14, this.f244339t);
            }
            if (zArr[15]) {
                aVar.f(15, this.f244341u);
            }
            String str4 = this.f244343v;
            if (str4 != null && zArr[16]) {
                aVar.j(16, str4);
            }
            if (zArr[17]) {
                aVar.f(17, this.f244345w);
            }
            if (zArr[18]) {
                aVar.f(18, this.f244347x);
            }
            if (zArr[19]) {
                aVar.f(19, this.f244350y);
            }
            if (zArr[20]) {
                aVar.h(20, this.f244353z);
            }
            if (zArr[21]) {
                aVar.h(21, this.A);
            }
            f9 f9Var2 = this.B;
            if (f9Var2 != null && zArr[22]) {
                aVar.i(22, f9Var2.computeSize());
                this.B.writeFields(aVar);
            }
            if (zArr[23]) {
                aVar.f(23, this.C);
            }
            if (zArr[24]) {
                aVar.f(24, this.D);
            }
            String str5 = this.E;
            if (str5 != null && zArr[25]) {
                aVar.j(25, str5);
            }
            String str6 = this.F;
            if (str6 != null && zArr[26]) {
                aVar.j(26, str6);
            }
            if (zArr[27]) {
                aVar.f(27, this.G);
            }
            String str7 = this.H;
            if (str7 != null && zArr[28]) {
                aVar.j(28, str7);
            }
            if (zArr[29]) {
                aVar.f(29, this.I);
            }
            if (zArr[30]) {
                aVar.f(30, this.f244308J);
            }
            String str8 = this.K;
            if (str8 != null && zArr[31]) {
                aVar.j(31, str8);
            }
            if (zArr[32]) {
                aVar.f(32, this.L);
            }
            aVar.g(33, 8, this.M);
            String str9 = this.N;
            if (str9 != null && zArr[34]) {
                aVar.j(34, str9);
            }
            if (zArr[35]) {
                aVar.f(35, this.P);
            }
            String str10 = this.Q;
            if (str10 != null && zArr[36]) {
                aVar.j(36, str10);
            }
            og ogVar = this.R;
            if (ogVar != null && zArr[37]) {
                aVar.i(37, ogVar.computeSize());
                this.R.writeFields(aVar);
            }
            if (zArr[38]) {
                aVar.f(38, this.S);
            }
            if (zArr[39]) {
                aVar.f(39, this.T);
            }
            if (zArr[40]) {
                aVar.f(40, this.U);
            }
            pa paVar = this.V;
            if (paVar != null && zArr[41]) {
                aVar.i(41, paVar.computeSize());
                this.V.writeFields(aVar);
            }
            if (zArr[42]) {
                aVar.f(42, this.W);
            }
            if (zArr[43]) {
                aVar.f(43, this.X);
            }
            if (zArr[44]) {
                aVar.f(44, this.Y);
            }
            String str11 = this.Z;
            if (str11 != null && zArr[45]) {
                aVar.j(45, str11);
            }
            if (zArr[46]) {
                aVar.f(46, this.f244331p0);
            }
            if (zArr[47]) {
                aVar.f(47, this.f244348x0);
            }
            String str12 = this.f244351y0;
            if (str12 != null && zArr[48]) {
                aVar.j(48, str12);
            }
            if (zArr[49]) {
                aVar.f(49, this.f244326l1);
            }
            String str13 = this.f244332p1;
            if (str13 != null && zArr[50]) {
                aVar.j(50, str13);
            }
            com.tencent.mm.protobuf.g gVar = this.f244334q1;
            if (gVar != null && zArr[51]) {
                aVar.b(51, gVar);
            }
            if (zArr[52]) {
                aVar.f(52, this.f244336r1);
            }
            ps psVar = this.f244338s1;
            if (psVar != null && zArr[53]) {
                aVar.i(53, psVar.computeSize());
                this.f244338s1.writeFields(aVar);
            }
            if (zArr[54]) {
                aVar.f(54, this.f244340t1);
            }
            mm mmVar = this.f244342u1;
            if (mmVar != null && zArr[55]) {
                aVar.i(55, mmVar.computeSize());
                this.f244342u1.writeFields(aVar);
            }
            r7 r7Var = this.f244344v1;
            if (r7Var != null && zArr[56]) {
                aVar.i(56, r7Var.computeSize());
                this.f244344v1.writeFields(aVar);
            }
            if (zArr[57]) {
                aVar.f(57, this.f244346w1);
            }
            cp cpVar = this.f244349x1;
            if (cpVar != null && zArr[58]) {
                aVar.i(58, cpVar.computeSize());
                this.f244349x1.writeFields(aVar);
            }
            kn knVar = this.f244352y1;
            if (knVar != null && zArr[59]) {
                aVar.i(59, knVar.computeSize());
                this.f244352y1.writeFields(aVar);
            }
            if (zArr[60]) {
                aVar.f(60, this.f244354z1);
            }
            if (zArr[61]) {
                aVar.f(61, this.A1);
            }
            if (zArr[62]) {
                aVar.f(62, this.B1);
            }
            if (zArr[63]) {
                aVar.f(63, this.C1);
            }
            String str14 = this.D1;
            if (str14 != null && zArr[64]) {
                aVar.j(64, str14);
            }
            if (zArr[65]) {
                aVar.f(65, this.E1);
            }
            if (zArr[66]) {
                aVar.f(66, this.F1);
            }
            tl tlVar = this.G1;
            if (tlVar != null && zArr[67]) {
                aVar.i(67, tlVar.computeSize());
                this.G1.writeFields(aVar);
            }
            aVar.g(68, 8, this.H1);
            nm nmVar = this.I1;
            if (nmVar != null && zArr[69]) {
                aVar.i(69, nmVar.computeSize());
                this.I1.writeFields(aVar);
            }
            if (zArr[70]) {
                aVar.f(70, this.J1);
            }
            kr krVar = this.K1;
            if (krVar != null && zArr[71]) {
                aVar.i(71, krVar.computeSize());
                this.K1.writeFields(aVar);
            }
            yl ylVar = this.L1;
            if (ylVar != null && zArr[72]) {
                aVar.i(72, ylVar.computeSize());
                this.L1.writeFields(aVar);
            }
            lo loVar = this.M1;
            if (loVar != null && zArr[73]) {
                aVar.i(73, loVar.computeSize());
                this.M1.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.N1;
            if (gVar2 != null && zArr[74]) {
                aVar.b(74, gVar2);
            }
            if (zArr[75]) {
                aVar.f(75, this.O1);
            }
            com.tencent.mm.protobuf.g gVar3 = this.P1;
            if (gVar3 != null && zArr[76]) {
                aVar.b(76, gVar3);
            }
            if (zArr[77]) {
                aVar.f(77, this.Q1);
            }
            String str15 = this.R1;
            if (str15 != null && zArr[78]) {
                aVar.j(78, str15);
            }
            String str16 = this.S1;
            if (str16 != null && zArr[79]) {
                aVar.j(79, str16);
            }
            if (zArr[80]) {
                aVar.f(80, this.T1);
            }
            String str17 = this.U1;
            if (str17 != null && zArr[81]) {
                aVar.j(81, str17);
            }
            if (zArr[82]) {
                aVar.f(82, this.V1);
            }
            if (zArr[83]) {
                aVar.f(83, this.W1);
            }
            if (zArr[84]) {
                aVar.a(84, this.X1);
            }
            gn gnVar = this.Y1;
            if (gnVar != null && zArr[85]) {
                aVar.i(85, gnVar.computeSize());
                this.Y1.writeFields(aVar);
            }
            no noVar = this.Z1;
            if (noVar != null && zArr[86]) {
                aVar.i(86, noVar.computeSize());
                this.Z1.writeFields(aVar);
            }
            f9 f9Var3 = this.f244309a2;
            if (f9Var3 != null && zArr[87]) {
                aVar.i(87, f9Var3.computeSize());
                this.f244309a2.writeFields(aVar);
            }
            String str18 = this.f244310b2;
            if (str18 != null && zArr[90]) {
                aVar.j(90, str18);
            }
            if (zArr[91]) {
                aVar.h(91, this.f244311c2);
            }
            cl clVar = this.f244313d2;
            if (clVar != null && zArr[92]) {
                aVar.i(92, clVar.computeSize());
                this.f244313d2.writeFields(aVar);
            }
            if (zArr[93]) {
                aVar.a(93, this.f244315e2);
            }
            rn rnVar = this.f244317f2;
            if (rnVar != null && zArr[94]) {
                aVar.i(94, rnVar.computeSize());
                this.f244317f2.writeFields(aVar);
            }
            ko koVar = this.f244319g2;
            if (koVar != null && zArr[95]) {
                aVar.i(95, koVar.computeSize());
                this.f244319g2.writeFields(aVar);
            }
            ja jaVar = this.f244321h2;
            if (jaVar != null && zArr[96]) {
                aVar.i(96, jaVar.computeSize());
                this.f244321h2.writeFields(aVar);
            }
            sb sbVar = this.f244323i2;
            if (sbVar != null && zArr[97]) {
                aVar.i(97, sbVar.computeSize());
                this.f244323i2.writeFields(aVar);
            }
            jm jmVar = this.f244324j2;
            if (jmVar != null && zArr[98]) {
                aVar.i(98, jmVar.computeSize());
                this.f244324j2.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? gl5.a.h(1, this.f244312d) + 0 : 0;
            String str19 = this.f244314e;
            if (str19 != null && zArr[2]) {
                iH += gl5.a.j(2, str19);
            }
            String str20 = this.f244316f;
            if (str20 != null && zArr[3]) {
                iH += gl5.a.j(3, str20);
            }
            dm dmVar2 = this.f244318g;
            if (dmVar2 != null && zArr[4]) {
                iH += gl5.a.i(4, dmVar2.computeSize());
            }
            if (zArr[5]) {
                iH += gl5.a.f(5, this.f244320h);
            }
            if (zArr[6]) {
                iH += gl5.a.f(6, this.f244322i);
            }
            int iG = iH + gl5.a.g(7, 8, this.f244327m) + gl5.a.g(8, 8, this.f244328n);
            if (zArr[9]) {
                iG += gl5.a.f(9, this.f244329o);
            }
            f9 f9Var4 = this.f244330p;
            if (f9Var4 != null && zArr[10]) {
                iG += gl5.a.i(10, f9Var4.computeSize());
            }
            String str21 = this.f244333q;
            if (str21 != null && zArr[11]) {
                iG += gl5.a.j(11, str21);
            }
            int iG2 = iG + gl5.a.g(12, 1, this.f244335r);
            if (zArr[13]) {
                iG2 += gl5.a.h(13, this.f244337s);
            }
            if (zArr[14]) {
                iG2 += gl5.a.f(14, this.f244339t);
            }
            if (zArr[15]) {
                iG2 += gl5.a.f(15, this.f244341u);
            }
            String str22 = this.f244343v;
            if (str22 != null && zArr[16]) {
                iG2 += gl5.a.j(16, str22);
            }
            if (zArr[17]) {
                iG2 += gl5.a.f(17, this.f244345w);
            }
            if (zArr[18]) {
                iG2 += gl5.a.f(18, this.f244347x);
            }
            if (zArr[19]) {
                iG2 += gl5.a.f(19, this.f244350y);
            }
            if (zArr[20]) {
                iG2 += gl5.a.h(20, this.f244353z);
            }
            if (zArr[21]) {
                iG2 += gl5.a.h(21, this.A);
            }
            f9 f9Var5 = this.B;
            if (f9Var5 != null && zArr[22]) {
                iG2 += gl5.a.i(22, f9Var5.computeSize());
            }
            if (zArr[23]) {
                iG2 += gl5.a.f(23, this.C);
            }
            if (zArr[24]) {
                iG2 += gl5.a.f(24, this.D);
            }
            String str23 = this.E;
            if (str23 != null && zArr[25]) {
                iG2 += gl5.a.j(25, str23);
            }
            String str24 = this.F;
            if (str24 != null && zArr[26]) {
                iG2 += gl5.a.j(26, str24);
            }
            if (zArr[27]) {
                iG2 += gl5.a.f(27, this.G);
            }
            String str25 = this.H;
            if (str25 != null && zArr[28]) {
                iG2 += gl5.a.j(28, str25);
            }
            if (zArr[29]) {
                iG2 += gl5.a.f(29, this.I);
            }
            if (zArr[30]) {
                iG2 += gl5.a.f(30, this.f244308J);
            }
            String str26 = this.K;
            if (str26 != null && zArr[31]) {
                iG2 += gl5.a.j(31, str26);
            }
            if (zArr[32]) {
                iG2 += gl5.a.f(32, this.L);
            }
            int iG3 = iG2 + gl5.a.g(33, 8, this.M);
            String str27 = this.N;
            if (str27 != null && zArr[34]) {
                iG3 += gl5.a.j(34, str27);
            }
            if (zArr[35]) {
                iG3 += gl5.a.f(35, this.P);
            }
            String str28 = this.Q;
            if (str28 != null && zArr[36]) {
                iG3 += gl5.a.j(36, str28);
            }
            og ogVar2 = this.R;
            if (ogVar2 != null && zArr[37]) {
                iG3 += gl5.a.i(37, ogVar2.computeSize());
            }
            if (zArr[38]) {
                iG3 += gl5.a.f(38, this.S);
            }
            if (zArr[39]) {
                iG3 += gl5.a.f(39, this.T);
            }
            if (zArr[40]) {
                iG3 += gl5.a.f(40, this.U);
            }
            pa paVar2 = this.V;
            if (paVar2 != null && zArr[41]) {
                iG3 += gl5.a.i(41, paVar2.computeSize());
            }
            if (zArr[42]) {
                iG3 += gl5.a.f(42, this.W);
            }
            if (zArr[43]) {
                iG3 += gl5.a.f(43, this.X);
            }
            if (zArr[44]) {
                iG3 += gl5.a.f(44, this.Y);
            }
            String str29 = this.Z;
            if (str29 != null && zArr[45]) {
                iG3 += gl5.a.j(45, str29);
            }
            if (zArr[46]) {
                iG3 += gl5.a.f(46, this.f244331p0);
            }
            if (zArr[47]) {
                iG3 += gl5.a.f(47, this.f244348x0);
            }
            String str30 = this.f244351y0;
            if (str30 != null && zArr[48]) {
                iG3 += gl5.a.j(48, str30);
            }
            if (zArr[49]) {
                iG3 += gl5.a.f(49, this.f244326l1);
            }
            String str31 = this.f244332p1;
            if (str31 != null && zArr[50]) {
                iG3 += gl5.a.j(50, str31);
            }
            com.tencent.mm.protobuf.g gVar4 = this.f244334q1;
            if (gVar4 != null && zArr[51]) {
                iG3 += gl5.a.b(51, gVar4);
            }
            if (zArr[52]) {
                iG3 += gl5.a.f(52, this.f244336r1);
            }
            ps psVar2 = this.f244338s1;
            if (psVar2 != null && zArr[53]) {
                iG3 += gl5.a.i(53, psVar2.computeSize());
            }
            if (zArr[54]) {
                iG3 += gl5.a.f(54, this.f244340t1);
            }
            mm mmVar2 = this.f244342u1;
            if (mmVar2 != null && zArr[55]) {
                iG3 += gl5.a.i(55, mmVar2.computeSize());
            }
            r7 r7Var2 = this.f244344v1;
            if (r7Var2 != null && zArr[56]) {
                iG3 += gl5.a.i(56, r7Var2.computeSize());
            }
            if (zArr[57]) {
                iG3 += gl5.a.f(57, this.f244346w1);
            }
            cp cpVar2 = this.f244349x1;
            if (cpVar2 != null && zArr[58]) {
                iG3 += gl5.a.i(58, cpVar2.computeSize());
            }
            kn knVar2 = this.f244352y1;
            if (knVar2 != null && zArr[59]) {
                iG3 += gl5.a.i(59, knVar2.computeSize());
            }
            if (zArr[60]) {
                iG3 += gl5.a.f(60, this.f244354z1);
            }
            if (zArr[61]) {
                iG3 += gl5.a.f(61, this.A1);
            }
            if (zArr[62]) {
                iG3 += gl5.a.f(62, this.B1);
            }
            if (zArr[63]) {
                iG3 += gl5.a.f(63, this.C1);
            }
            String str32 = this.D1;
            if (str32 != null && zArr[64]) {
                iG3 += gl5.a.j(64, str32);
            }
            if (zArr[65]) {
                iG3 += gl5.a.f(65, this.E1);
            }
            if (zArr[66]) {
                iG3 += gl5.a.f(66, this.F1);
            }
            tl tlVar2 = this.G1;
            if (tlVar2 != null && zArr[67]) {
                iG3 += gl5.a.i(67, tlVar2.computeSize());
            }
            int iG4 = iG3 + gl5.a.g(68, 8, this.H1);
            nm nmVar2 = this.I1;
            if (nmVar2 != null && zArr[69]) {
                iG4 += gl5.a.i(69, nmVar2.computeSize());
            }
            if (zArr[70]) {
                iG4 += gl5.a.f(70, this.J1);
            }
            kr krVar2 = this.K1;
            if (krVar2 != null && zArr[71]) {
                iG4 += gl5.a.i(71, krVar2.computeSize());
            }
            yl ylVar2 = this.L1;
            if (ylVar2 != null && zArr[72]) {
                iG4 += gl5.a.i(72, ylVar2.computeSize());
            }
            lo loVar2 = this.M1;
            if (loVar2 != null && zArr[73]) {
                iG4 += gl5.a.i(73, loVar2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar5 = this.N1;
            if (gVar5 != null && zArr[74]) {
                iG4 += gl5.a.b(74, gVar5);
            }
            if (zArr[75]) {
                iG4 += gl5.a.f(75, this.O1);
            }
            com.tencent.mm.protobuf.g gVar6 = this.P1;
            if (gVar6 != null && zArr[76]) {
                iG4 += gl5.a.b(76, gVar6);
            }
            if (zArr[77]) {
                iG4 += gl5.a.f(77, this.Q1);
            }
            String str33 = this.R1;
            if (str33 != null && zArr[78]) {
                iG4 += gl5.a.j(78, str33);
            }
            String str34 = this.S1;
            if (str34 != null && zArr[79]) {
                iG4 += gl5.a.j(79, str34);
            }
            if (zArr[80]) {
                iG4 += gl5.a.f(80, this.T1);
            }
            String str35 = this.U1;
            if (str35 != null && zArr[81]) {
                iG4 += gl5.a.j(81, str35);
            }
            if (zArr[82]) {
                iG4 += gl5.a.f(82, this.V1);
            }
            if (zArr[83]) {
                iG4 += gl5.a.f(83, this.W1);
            }
            if (zArr[84]) {
                iG4 += gl5.a.a(84, this.X1);
            }
            gn gnVar2 = this.Y1;
            if (gnVar2 != null && zArr[85]) {
                iG4 += gl5.a.i(85, gnVar2.computeSize());
            }
            no noVar2 = this.Z1;
            if (noVar2 != null && zArr[86]) {
                iG4 += gl5.a.i(86, noVar2.computeSize());
            }
            f9 f9Var6 = this.f244309a2;
            if (f9Var6 != null && zArr[87]) {
                iG4 += gl5.a.i(87, f9Var6.computeSize());
            }
            String str36 = this.f244310b2;
            if (str36 != null && zArr[90]) {
                iG4 += gl5.a.j(90, str36);
            }
            if (zArr[91]) {
                iG4 += gl5.a.h(91, this.f244311c2);
            }
            cl clVar2 = this.f244313d2;
            if (clVar2 != null && zArr[92]) {
                iG4 += gl5.a.i(92, clVar2.computeSize());
            }
            if (zArr[93]) {
                iG4 += gl5.a.a(93, this.f244315e2);
            }
            rn rnVar2 = this.f244317f2;
            if (rnVar2 != null && zArr[94]) {
                iG4 += gl5.a.i(94, rnVar2.computeSize());
            }
            ko koVar2 = this.f244319g2;
            if (koVar2 != null && zArr[95]) {
                iG4 += gl5.a.i(95, koVar2.computeSize());
            }
            ja jaVar2 = this.f244321h2;
            if (jaVar2 != null && zArr[96]) {
                iG4 += gl5.a.i(96, jaVar2.computeSize());
            }
            sb sbVar2 = this.f244323i2;
            if (sbVar2 != null && zArr[97]) {
                iG4 += gl5.a.i(97, sbVar2.computeSize());
            }
            jm jmVar2 = this.f244324j2;
            return (jmVar2 == null || !zArr[98]) ? iG4 : iG4 + gl5.a.i(98, jmVar2.computeSize());
        }
        if (i16 == 2) {
            this.f244327m.clear();
            this.f244328n.clear();
            this.f244335r.clear();
            this.M.clear();
            this.H1.clear();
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
                this.f244312d = aVar3.i(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f244314e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f244316f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    dm dmVar3 = new dm();
                    if (bArr != null && bArr.length > 0) {
                        dmVar3.parseFrom(bArr);
                    }
                    this.f244318g = dmVar3;
                }
                zArr[4] = true;
                return 0;
            case 5:
                this.f244320h = aVar3.h(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f244322i = aVar3.h(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    a9 a9Var = new a9();
                    if (bArr2 != null && bArr2.length > 0) {
                        a9Var.parseFrom(bArr2);
                    }
                    this.f244327m.add(a9Var);
                }
                zArr[7] = true;
                return 0;
            case 8:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    a9 a9Var2 = new a9();
                    if (bArr3 != null && bArr3.length > 0) {
                        a9Var2.parseFrom(bArr3);
                    }
                    this.f244328n.add(a9Var2);
                }
                zArr[8] = true;
                return 0;
            case 9:
                this.f244329o = aVar3.h(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    f9 f9Var7 = new f9();
                    if (bArr4 != null && bArr4.length > 0) {
                        f9Var7.parseFrom(bArr4);
                    }
                    this.f244330p = f9Var7;
                }
                zArr[10] = true;
                return 0;
            case 11:
                this.f244333q = aVar3.k(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f244335r.add(aVar3.k(iIntValue));
                zArr[12] = true;
                return 0;
            case 13:
                this.f244337s = aVar3.i(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f244339t = aVar3.h(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f244341u = aVar3.h(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                this.f244343v = aVar3.k(iIntValue);
                zArr[16] = true;
                return 0;
            case 17:
                this.f244345w = aVar3.h(iIntValue);
                zArr[17] = true;
                return 0;
            case 18:
                this.f244347x = aVar3.h(iIntValue);
                zArr[18] = true;
                return 0;
            case 19:
                this.f244350y = aVar3.h(iIntValue);
                zArr[19] = true;
                return 0;
            case 20:
                this.f244353z = aVar3.i(iIntValue);
                zArr[20] = true;
                return 0;
            case 21:
                this.A = aVar3.i(iIntValue);
                zArr[21] = true;
                return 0;
            case 22:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    f9 f9Var8 = new f9();
                    if (bArr5 != null && bArr5.length > 0) {
                        f9Var8.parseFrom(bArr5);
                    }
                    this.B = f9Var8;
                }
                zArr[22] = true;
                return 0;
            case 23:
                this.C = aVar3.h(iIntValue);
                zArr[23] = true;
                return 0;
            case 24:
                this.D = aVar3.h(iIntValue);
                zArr[24] = true;
                return 0;
            case 25:
                this.E = aVar3.k(iIntValue);
                zArr[25] = true;
                return 0;
            case 26:
                this.F = aVar3.k(iIntValue);
                zArr[26] = true;
                return 0;
            case 27:
                this.G = aVar3.h(iIntValue);
                zArr[27] = true;
                return 0;
            case 28:
                this.H = aVar3.k(iIntValue);
                zArr[28] = true;
                return 0;
            case 29:
                this.I = aVar3.h(iIntValue);
                zArr[29] = true;
                return 0;
            case 30:
                this.f244308J = aVar3.h(iIntValue);
                zArr[30] = true;
                return 0;
            case 31:
                this.K = aVar3.k(iIntValue);
                zArr[31] = true;
                return 0;
            case 32:
                this.L = aVar3.h(iIntValue);
                zArr[32] = true;
                return 0;
            case 33:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i28);
                    f9 f9Var9 = new f9();
                    if (bArr6 != null && bArr6.length > 0) {
                        f9Var9.parseFrom(bArr6);
                    }
                    this.M.add(f9Var9);
                }
                zArr[33] = true;
                return 0;
            case 34:
                this.N = aVar3.k(iIntValue);
                zArr[34] = true;
                return 0;
            case 35:
                this.P = aVar3.h(iIntValue);
                zArr[35] = true;
                return 0;
            case 36:
                this.Q = aVar3.k(iIntValue);
                zArr[36] = true;
                return 0;
            case 37:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i29);
                    og ogVar3 = new og();
                    if (bArr7 != null && bArr7.length > 0) {
                        ogVar3.parseFrom(bArr7);
                    }
                    this.R = ogVar3;
                }
                zArr[37] = true;
                return 0;
            case 38:
                this.S = aVar3.h(iIntValue);
                zArr[38] = true;
                return 0;
            case 39:
                this.T = aVar3.h(iIntValue);
                zArr[39] = true;
                return 0;
            case 40:
                this.U = aVar3.h(iIntValue);
                zArr[40] = true;
                return 0;
            case 41:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i36 = 0; i36 < size8; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i36);
                    pa paVar3 = new pa();
                    if (bArr8 != null && bArr8.length > 0) {
                        paVar3.parseFrom(bArr8);
                    }
                    this.V = paVar3;
                }
                zArr[41] = true;
                return 0;
            case 42:
                this.W = aVar3.h(iIntValue);
                zArr[42] = true;
                return 0;
            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
                this.X = aVar3.h(iIntValue);
                zArr[43] = true;
                return 0;
            case 44:
                this.Y = aVar3.h(iIntValue);
                zArr[44] = true;
                return 0;
            case 45:
                this.Z = aVar3.k(iIntValue);
                zArr[45] = true;
                return 0;
            case 46:
                this.f244331p0 = aVar3.h(iIntValue);
                zArr[46] = true;
                return 0;
            case 47:
                this.f244348x0 = aVar3.h(iIntValue);
                zArr[47] = true;
                return 0;
            case 48:
                this.f244351y0 = aVar3.k(iIntValue);
                zArr[48] = true;
                return 0;
            case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
                this.f244326l1 = aVar3.h(iIntValue);
                zArr[49] = true;
                return 0;
            case 50:
                this.f244332p1 = aVar3.k(iIntValue);
                zArr[50] = true;
                return 0;
            case 51:
                this.f244334q1 = aVar3.d(iIntValue);
                zArr[51] = true;
                return 0;
            case 52:
                this.f244336r1 = aVar3.h(iIntValue);
                zArr[52] = true;
                return 0;
            case 53:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i37 = 0; i37 < size9; i37++) {
                    byte[] bArr9 = (byte[]) linkedListJ9.get(i37);
                    ps psVar3 = new ps();
                    if (bArr9 != null && bArr9.length > 0) {
                        psVar3.parseFrom(bArr9);
                    }
                    this.f244338s1 = psVar3;
                }
                zArr[53] = true;
                return 0;
            case 54:
                this.f244340t1 = aVar3.h(iIntValue);
                zArr[54] = true;
                return 0;
            case 55:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i38 = 0; i38 < size10; i38++) {
                    byte[] bArr10 = (byte[]) linkedListJ10.get(i38);
                    mm mmVar3 = new mm();
                    if (bArr10 != null && bArr10.length > 0) {
                        mmVar3.parseFrom(bArr10);
                    }
                    this.f244342u1 = mmVar3;
                }
                zArr[55] = true;
                return 0;
            case 56:
                LinkedList linkedListJ11 = aVar3.j(iIntValue);
                int size11 = linkedListJ11.size();
                for (int i39 = 0; i39 < size11; i39++) {
                    byte[] bArr11 = (byte[]) linkedListJ11.get(i39);
                    r7 r7Var3 = new r7();
                    if (bArr11 != null && bArr11.length > 0) {
                        r7Var3.parseFrom(bArr11);
                    }
                    this.f244344v1 = r7Var3;
                }
                zArr[56] = true;
                return 0;
            case com.tencent.mm.plugin.appbrand.jsapi.pay.s1.CTRL_INDEX /* 57 */:
                this.f244346w1 = aVar3.h(iIntValue);
                zArr[57] = true;
                return 0;
            case 58:
                LinkedList linkedListJ12 = aVar3.j(iIntValue);
                int size12 = linkedListJ12.size();
                for (int i46 = 0; i46 < size12; i46++) {
                    byte[] bArr12 = (byte[]) linkedListJ12.get(i46);
                    cp cpVar3 = new cp();
                    if (bArr12 != null && bArr12.length > 0) {
                        cpVar3.parseFrom(bArr12);
                    }
                    this.f244349x1 = cpVar3;
                }
                zArr[58] = true;
                return 0;
            case com.tencent.mm.plugin.appbrand.jsapi.a9.CTRL_INDEX /* 59 */:
                LinkedList linkedListJ13 = aVar3.j(iIntValue);
                int size13 = linkedListJ13.size();
                for (int i47 = 0; i47 < size13; i47++) {
                    byte[] bArr13 = (byte[]) linkedListJ13.get(i47);
                    kn knVar3 = new kn();
                    if (bArr13 != null && bArr13.length > 0) {
                        knVar3.parseFrom(bArr13);
                    }
                    this.f244352y1 = knVar3;
                }
                zArr[59] = true;
                return 0;
            case 60:
                this.f244354z1 = aVar3.h(iIntValue);
                zArr[60] = true;
                return 0;
            case PlayerException.EXCEPTION_TYPE_INITLIB /* 61 */:
                this.A1 = aVar3.h(iIntValue);
                zArr[61] = true;
                return 0;
            case 62:
                this.B1 = aVar3.h(iIntValue);
                zArr[62] = true;
                return 0;
            case 63:
                this.C1 = aVar3.h(iIntValue);
                zArr[63] = true;
                return 0;
            case 64:
                this.D1 = aVar3.k(iIntValue);
                zArr[64] = true;
                return 0;
            case 65:
                this.E1 = aVar3.h(iIntValue);
                zArr[65] = true;
                return 0;
            case 66:
                this.F1 = aVar3.h(iIntValue);
                zArr[66] = true;
                return 0;
            case 67:
                LinkedList linkedListJ14 = aVar3.j(iIntValue);
                int size14 = linkedListJ14.size();
                for (int i48 = 0; i48 < size14; i48++) {
                    byte[] bArr14 = (byte[]) linkedListJ14.get(i48);
                    tl tlVar3 = new tl();
                    if (bArr14 != null && bArr14.length > 0) {
                        tlVar3.parseFrom(bArr14);
                    }
                    this.G1 = tlVar3;
                }
                zArr[67] = true;
                return 0;
            case 68:
                LinkedList linkedListJ15 = aVar3.j(iIntValue);
                int size15 = linkedListJ15.size();
                for (int i49 = 0; i49 < size15; i49++) {
                    byte[] bArr15 = (byte[]) linkedListJ15.get(i49);
                    a9 a9Var3 = new a9();
                    if (bArr15 != null && bArr15.length > 0) {
                        a9Var3.parseFrom(bArr15);
                    }
                    this.H1.add(a9Var3);
                }
                zArr[68] = true;
                return 0;
            case 69:
                LinkedList linkedListJ16 = aVar3.j(iIntValue);
                int size16 = linkedListJ16.size();
                for (int i56 = 0; i56 < size16; i56++) {
                    byte[] bArr16 = (byte[]) linkedListJ16.get(i56);
                    nm nmVar3 = new nm();
                    if (bArr16 != null && bArr16.length > 0) {
                        nmVar3.parseFrom(bArr16);
                    }
                    this.I1 = nmVar3;
                }
                zArr[69] = true;
                return 0;
            case 70:
                this.J1 = aVar3.h(iIntValue);
                zArr[70] = true;
                return 0;
            case 71:
                LinkedList linkedListJ17 = aVar3.j(iIntValue);
                int size17 = linkedListJ17.size();
                for (int i57 = 0; i57 < size17; i57++) {
                    byte[] bArr17 = (byte[]) linkedListJ17.get(i57);
                    kr krVar3 = new kr();
                    if (bArr17 != null && bArr17.length > 0) {
                        krVar3.parseFrom(bArr17);
                    }
                    this.K1 = krVar3;
                }
                zArr[71] = true;
                return 0;
            case 72:
                LinkedList linkedListJ18 = aVar3.j(iIntValue);
                int size18 = linkedListJ18.size();
                for (int i58 = 0; i58 < size18; i58++) {
                    byte[] bArr18 = (byte[]) linkedListJ18.get(i58);
                    yl ylVar3 = new yl();
                    if (bArr18 != null && bArr18.length > 0) {
                        ylVar3.parseFrom(bArr18);
                    }
                    this.L1 = ylVar3;
                }
                zArr[72] = true;
                return 0;
            case com.tencent.mm.plugin.appbrand.jsapi.share.h.CTRL_INDEX /* 73 */:
                LinkedList linkedListJ19 = aVar3.j(iIntValue);
                int size19 = linkedListJ19.size();
                for (int i59 = 0; i59 < size19; i59++) {
                    byte[] bArr19 = (byte[]) linkedListJ19.get(i59);
                    lo loVar3 = new lo();
                    if (bArr19 != null && bArr19.length > 0) {
                        loVar3.parseFrom(bArr19);
                    }
                    this.M1 = loVar3;
                }
                zArr[73] = true;
                return 0;
            case 74:
                this.N1 = aVar3.d(iIntValue);
                zArr[74] = true;
                return 0;
            case 75:
                this.O1 = aVar3.h(iIntValue);
                zArr[75] = true;
                return 0;
            case WXMediaMessage.IMediaObject.TYPE_MUSIC_VIDEO /* 76 */:
                this.P1 = aVar3.d(iIntValue);
                zArr[76] = true;
                return 0;
            case TPCodecParamers.TP_PROFILE_H264_MAIN /* 77 */:
                this.Q1 = aVar3.h(iIntValue);
                zArr[77] = true;
                return 0;
            case m51.u.CTRL_INDEX /* 78 */:
                this.R1 = aVar3.k(iIntValue);
                zArr[78] = true;
                return 0;
            case 79:
                this.S1 = aVar3.k(iIntValue);
                zArr[79] = true;
                return 0;
            case 80:
                this.T1 = aVar3.h(iIntValue);
                zArr[80] = true;
                return 0;
            case 81:
                this.U1 = aVar3.k(iIntValue);
                zArr[81] = true;
                return 0;
            case PlayerException.EXCEPTION_TYPE_ERROR_CREATE_JAVA_DATASOURCE /* 82 */:
                this.V1 = aVar3.h(iIntValue);
                zArr[82] = true;
                return 0;
            case 83:
                this.W1 = aVar3.h(iIntValue);
                zArr[83] = true;
                return 0;
            case com.tencent.mm.plugin.appbrand.jsapi.picker.l.CTRL_INDEX /* 84 */:
                this.X1 = aVar3.c(iIntValue);
                zArr[84] = true;
                return 0;
            case com.tencent.mm.plugin.appbrand.jsapi.pay.k2.CTRL_INDEX /* 85 */:
                LinkedList linkedListJ20 = aVar3.j(iIntValue);
                int size20 = linkedListJ20.size();
                for (int i66 = 0; i66 < size20; i66++) {
                    byte[] bArr20 = (byte[]) linkedListJ20.get(i66);
                    gn gnVar3 = new gn();
                    if (bArr20 != null && bArr20.length > 0) {
                        gnVar3.parseFrom(bArr20);
                    }
                    this.Y1 = gnVar3;
                }
                zArr[85] = true;
                return 0;
            case com.tencent.mm.plugin.appbrand.jsapi.pay.l.CTRL_INDEX /* 86 */:
                LinkedList linkedListJ21 = aVar3.j(iIntValue);
                int size21 = linkedListJ21.size();
                for (int i67 = 0; i67 < size21; i67++) {
                    byte[] bArr21 = (byte[]) linkedListJ21.get(i67);
                    no noVar3 = new no();
                    if (bArr21 != null && bArr21.length > 0) {
                        noVar3.parseFrom(bArr21);
                    }
                    this.Z1 = noVar3;
                }
                zArr[86] = true;
                return 0;
            case 87:
                LinkedList linkedListJ22 = aVar3.j(iIntValue);
                int size22 = linkedListJ22.size();
                for (int i68 = 0; i68 < size22; i68++) {
                    byte[] bArr22 = (byte[]) linkedListJ22.get(i68);
                    f9 f9Var10 = new f9();
                    if (bArr22 != null && bArr22.length > 0) {
                        f9Var10.parseFrom(bArr22);
                    }
                    this.f244309a2 = f9Var10;
                }
                zArr[87] = true;
                return 0;
            case TPCodecParamers.TP_PROFILE_H264_EXTENDED /* 88 */:
            case PlayerException.EXCEPTION_IN_CHECK_STATE /* 89 */:
            default:
                return -1;
            case 90:
                this.f244310b2 = aVar3.k(iIntValue);
                zArr[90] = true;
                return 0;
            case PlayerException.EXCEPTION_IN_PREPARE /* 91 */:
                this.f244311c2 = aVar3.i(iIntValue);
                zArr[91] = true;
                return 0;
            case 92:
                LinkedList linkedListJ23 = aVar3.j(iIntValue);
                int size23 = linkedListJ23.size();
                for (int i69 = 0; i69 < size23; i69++) {
                    byte[] bArr23 = (byte[]) linkedListJ23.get(i69);
                    cl clVar3 = new cl();
                    if (bArr23 != null && bArr23.length > 0) {
                        clVar3.parseFrom(bArr23);
                    }
                    this.f244313d2 = clVar3;
                }
                zArr[92] = true;
                return 0;
            case PlayerException.EXCEPTION_IN_PAUSE /* 93 */:
                this.f244315e2 = aVar3.c(iIntValue);
                zArr[93] = true;
                return 0;
            case 94:
                LinkedList linkedListJ24 = aVar3.j(iIntValue);
                int size24 = linkedListJ24.size();
                for (int i76 = 0; i76 < size24; i76++) {
                    byte[] bArr24 = (byte[]) linkedListJ24.get(i76);
                    rn rnVar3 = new rn();
                    if (bArr24 != null && bArr24.length > 0) {
                        rnVar3.parseFrom(bArr24);
                    }
                    this.f244317f2 = rnVar3;
                }
                zArr[94] = true;
                return 0;
            case PlayerException.EXCEPTION_IN_SEEK /* 95 */:
                LinkedList linkedListJ25 = aVar3.j(iIntValue);
                int size25 = linkedListJ25.size();
                for (int i77 = 0; i77 < size25; i77++) {
                    byte[] bArr25 = (byte[]) linkedListJ25.get(i77);
                    ko koVar3 = new ko();
                    if (bArr25 != null && bArr25.length > 0) {
                        koVar3.parseFrom(bArr25);
                    }
                    this.f244319g2 = koVar3;
                }
                zArr[95] = true;
                return 0;
            case PlayerException.EXCEPTION_IN_SETAUDIOEFFECT /* 96 */:
                LinkedList linkedListJ26 = aVar3.j(iIntValue);
                int size26 = linkedListJ26.size();
                for (int i78 = 0; i78 < size26; i78++) {
                    byte[] bArr26 = (byte[]) linkedListJ26.get(i78);
                    ja jaVar3 = new ja();
                    if (bArr26 != null && bArr26.length > 0) {
                        jaVar3.parseFrom(bArr26);
                    }
                    this.f244321h2 = jaVar3;
                }
                zArr[96] = true;
                return 0;
            case PlayerException.EXCEPTION_IN_RELEASE /* 97 */:
                LinkedList linkedListJ27 = aVar3.j(iIntValue);
                int size27 = linkedListJ27.size();
                for (int i79 = 0; i79 < size27; i79++) {
                    byte[] bArr27 = (byte[]) linkedListJ27.get(i79);
                    sb sbVar3 = new sb();
                    if (bArr27 != null && bArr27.length > 0) {
                        sbVar3.parseFrom(bArr27);
                    }
                    this.f244323i2 = sbVar3;
                }
                zArr[97] = true;
                return 0;
            case 98:
                LinkedList linkedListJ28 = aVar3.j(iIntValue);
                int size28 = linkedListJ28.size();
                for (int i86 = 0; i86 < size28; i86++) {
                    byte[] bArr28 = (byte[]) linkedListJ28.get(i86);
                    jm jmVar3 = new jm();
                    if (bArr28 != null && bArr28.length > 0) {
                        jmVar3.parseFrom(bArr28);
                    }
                    this.f244324j2 = jmVar3;
                }
                zArr[98] = true;
                return 0;
        }
    }
}
