package gf5;

import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class jx extends com.tencent.mm.protobuf.f {

    /* renamed from: z1 */
    public static final jx f241423z1 = new jx();
    public boolean A;
    public int B;
    public String C;
    public o20 E;
    public xx G;
    public boolean H;
    public String I;

    /* renamed from: J */
    public int f241424J;
    public boolean K;
    public boolean L;
    public long M;
    public boolean N;
    public int P;
    public String Q;
    public boolean R;
    public int S;
    public a20 T;
    public boolean U;
    public long V;
    public boolean W;
    public boolean X;
    public boolean Y;
    public kx Z;

    /* renamed from: d */
    public String f241425d;

    /* renamed from: e */
    public String f241426e;

    /* renamed from: f */
    public String f241427f;

    /* renamed from: h */
    public String f241429h;

    /* renamed from: i */
    public String f241430i;

    /* renamed from: l1 */
    public a20 f241431l1;

    /* renamed from: m */
    public String f241432m;

    /* renamed from: n */
    public int f241433n;

    /* renamed from: o */
    public String f241434o;

    /* renamed from: p */
    public boolean f241435p;

    /* renamed from: p1 */
    public int f241437p1;

    /* renamed from: q */
    public int f241438q;

    /* renamed from: q1 */
    public boolean f241439q1;

    /* renamed from: r */
    public int f241440r;

    /* renamed from: r1 */
    public boolean f241441r1;

    /* renamed from: s */
    public int f241442s;

    /* renamed from: s1 */
    public String f241443s1;

    /* renamed from: t */
    public int f241444t;

    /* renamed from: t1 */
    public m20 f241445t1;

    /* renamed from: u */
    public boolean f241446u;

    /* renamed from: u1 */
    public oz f241447u1;

    /* renamed from: v */
    public long f241448v;

    /* renamed from: v1 */
    public g10 f241449v1;

    /* renamed from: w */
    public String f241450w;

    /* renamed from: w1 */
    public k00 f241451w1;

    /* renamed from: x */
    public String f241452x;

    /* renamed from: x0 */
    public m20 f241453x0;

    /* renamed from: x1 */
    public px f241454x1;

    /* renamed from: y */
    public a20 f241455y;

    /* renamed from: y0 */
    public boolean f241456y0;

    /* renamed from: z */
    public e30 f241458z;

    /* renamed from: g */
    public final LinkedList f241428g = new LinkedList();
    public final LinkedList D = new LinkedList();
    public final LinkedList F = new LinkedList();

    /* renamed from: p0 */
    public final LinkedList f241436p0 = new LinkedList();

    /* renamed from: y1 */
    public final boolean[] f241457y1 = new boolean[59];

    public e30 b() {
        return this.f241457y1[20] ? this.f241458z : new e30();
    }

    public String c() {
        return this.f241457y1[1] ? this.f241425d : "";
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof jx)) {
            return false;
        }
        jx jxVar = (jx) fVar;
        return oy0.f.a(this.f241425d, jxVar.f241425d) && oy0.f.a(this.f241426e, jxVar.f241426e) && oy0.f.a(this.f241427f, jxVar.f241427f) && oy0.f.a(this.f241428g, jxVar.f241428g) && oy0.f.a(this.f241429h, jxVar.f241429h) && oy0.f.a(this.f241430i, jxVar.f241430i) && oy0.f.a(this.f241432m, jxVar.f241432m) && oy0.f.a(Integer.valueOf(this.f241433n), Integer.valueOf(jxVar.f241433n)) && oy0.f.a(this.f241434o, jxVar.f241434o) && oy0.f.a(Boolean.valueOf(this.f241435p), Boolean.valueOf(jxVar.f241435p)) && oy0.f.a(Integer.valueOf(this.f241438q), Integer.valueOf(jxVar.f241438q)) && oy0.f.a(Integer.valueOf(this.f241440r), Integer.valueOf(jxVar.f241440r)) && oy0.f.a(Integer.valueOf(this.f241442s), Integer.valueOf(jxVar.f241442s)) && oy0.f.a(Integer.valueOf(this.f241444t), Integer.valueOf(jxVar.f241444t)) && oy0.f.a(Boolean.valueOf(this.f241446u), Boolean.valueOf(jxVar.f241446u)) && oy0.f.a(Long.valueOf(this.f241448v), Long.valueOf(jxVar.f241448v)) && oy0.f.a(this.f241450w, jxVar.f241450w) && oy0.f.a(this.f241452x, jxVar.f241452x) && oy0.f.a(this.f241455y, jxVar.f241455y) && oy0.f.a(this.f241458z, jxVar.f241458z) && oy0.f.a(Boolean.valueOf(this.A), Boolean.valueOf(jxVar.A)) && oy0.f.a(Integer.valueOf(this.B), Integer.valueOf(jxVar.B)) && oy0.f.a(this.C, jxVar.C) && oy0.f.a(this.D, jxVar.D) && oy0.f.a(this.E, jxVar.E) && oy0.f.a(this.F, jxVar.F) && oy0.f.a(this.G, jxVar.G) && oy0.f.a(Boolean.valueOf(this.H), Boolean.valueOf(jxVar.H)) && oy0.f.a(this.I, jxVar.I) && oy0.f.a(Integer.valueOf(this.f241424J), Integer.valueOf(jxVar.f241424J)) && oy0.f.a(Boolean.valueOf(this.K), Boolean.valueOf(jxVar.K)) && oy0.f.a(Boolean.valueOf(this.L), Boolean.valueOf(jxVar.L)) && oy0.f.a(Long.valueOf(this.M), Long.valueOf(jxVar.M)) && oy0.f.a(Boolean.valueOf(this.N), Boolean.valueOf(jxVar.N)) && oy0.f.a(Integer.valueOf(this.P), Integer.valueOf(jxVar.P)) && oy0.f.a(this.Q, jxVar.Q) && oy0.f.a(Boolean.valueOf(this.R), Boolean.valueOf(jxVar.R)) && oy0.f.a(Integer.valueOf(this.S), Integer.valueOf(jxVar.S)) && oy0.f.a(this.T, jxVar.T) && oy0.f.a(Boolean.valueOf(this.U), Boolean.valueOf(jxVar.U)) && oy0.f.a(Long.valueOf(this.V), Long.valueOf(jxVar.V)) && oy0.f.a(Boolean.valueOf(this.W), Boolean.valueOf(jxVar.W)) && oy0.f.a(Boolean.valueOf(this.X), Boolean.valueOf(jxVar.X)) && oy0.f.a(Boolean.valueOf(this.Y), Boolean.valueOf(jxVar.Y)) && oy0.f.a(this.Z, jxVar.Z) && oy0.f.a(this.f241436p0, jxVar.f241436p0) && oy0.f.a(this.f241453x0, jxVar.f241453x0) && oy0.f.a(Boolean.valueOf(this.f241456y0), Boolean.valueOf(jxVar.f241456y0)) && oy0.f.a(this.f241431l1, jxVar.f241431l1) && oy0.f.a(Integer.valueOf(this.f241437p1), Integer.valueOf(jxVar.f241437p1)) && oy0.f.a(Boolean.valueOf(this.f241439q1), Boolean.valueOf(jxVar.f241439q1)) && oy0.f.a(Boolean.valueOf(this.f241441r1), Boolean.valueOf(jxVar.f241441r1)) && oy0.f.a(this.f241443s1, jxVar.f241443s1) && oy0.f.a(this.f241445t1, jxVar.f241445t1) && oy0.f.a(this.f241447u1, jxVar.f241447u1) && oy0.f.a(this.f241449v1, jxVar.f241449v1) && oy0.f.a(this.f241451w1, jxVar.f241451w1) && oy0.f.a(this.f241454x1, jxVar.f241454x1);
    }

    public String d() {
        return this.f241457y1[5] ? this.f241429h : "";
    }

    public xx e() {
        return this.f241457y1[27] ? this.G : new xx();
    }

    public String f() {
        return this.f241457y1[2] ? this.f241426e : "";
    }

    public a20 g() {
        return this.f241457y1[19] ? this.f241455y : new a20();
    }

    public String getUrl() {
        return this.f241457y1[3] ? this.f241427f : "";
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: i */
    public jx parseFrom(byte[] bArr) {
        return (jx) super.parseFrom(bArr);
    }

    public jx j(String str) {
        this.f241425d = str;
        this.f241457y1[1] = true;
        return this;
    }

    public jx k(int i16) {
        this.S = i16;
        this.f241457y1[38] = true;
        return this;
    }

    public jx m(int i16) {
        this.f241433n = i16;
        this.f241457y1[8] = true;
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new jx();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.f241457y1;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f241425d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f241426e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f241427f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            aVar.g(4, 8, this.f241428g);
            String str4 = this.f241429h;
            if (str4 != null && zArr[5]) {
                aVar.j(5, str4);
            }
            String str5 = this.f241430i;
            if (str5 != null && zArr[6]) {
                aVar.j(6, str5);
            }
            String str6 = this.f241432m;
            if (str6 != null && zArr[7]) {
                aVar.j(7, str6);
            }
            if (zArr[8]) {
                aVar.f(8, this.f241433n);
            }
            String str7 = this.f241434o;
            if (str7 != null && zArr[9]) {
                aVar.j(9, str7);
            }
            if (zArr[10]) {
                aVar.a(10, this.f241435p);
            }
            if (zArr[11]) {
                aVar.f(11, this.f241438q);
            }
            if (zArr[12]) {
                aVar.f(12, this.f241440r);
            }
            if (zArr[13]) {
                aVar.f(13, this.f241442s);
            }
            if (zArr[14]) {
                aVar.f(14, this.f241444t);
            }
            if (zArr[15]) {
                aVar.a(15, this.f241446u);
            }
            if (zArr[16]) {
                aVar.h(16, this.f241448v);
            }
            String str8 = this.f241450w;
            if (str8 != null && zArr[17]) {
                aVar.j(17, str8);
            }
            String str9 = this.f241452x;
            if (str9 != null && zArr[18]) {
                aVar.j(18, str9);
            }
            a20 a20Var = this.f241455y;
            if (a20Var != null && zArr[19]) {
                aVar.i(19, a20Var.computeSize());
                this.f241455y.writeFields(aVar);
            }
            e30 e30Var = this.f241458z;
            if (e30Var != null && zArr[20]) {
                aVar.i(20, e30Var.computeSize());
                this.f241458z.writeFields(aVar);
            }
            if (zArr[21]) {
                aVar.a(21, this.A);
            }
            if (zArr[22]) {
                aVar.f(22, this.B);
            }
            String str10 = this.C;
            if (str10 != null && zArr[23]) {
                aVar.j(23, str10);
            }
            aVar.g(24, 8, this.D);
            o20 o20Var = this.E;
            if (o20Var != null && zArr[25]) {
                aVar.i(25, o20Var.computeSize());
                this.E.writeFields(aVar);
            }
            aVar.g(26, 1, this.F);
            xx xxVar = this.G;
            if (xxVar != null && zArr[27]) {
                aVar.i(27, xxVar.computeSize());
                this.G.writeFields(aVar);
            }
            if (zArr[28]) {
                aVar.a(28, this.H);
            }
            String str11 = this.I;
            if (str11 != null && zArr[29]) {
                aVar.j(29, str11);
            }
            if (zArr[30]) {
                aVar.f(30, this.f241424J);
            }
            if (zArr[31]) {
                aVar.a(31, this.K);
            }
            if (zArr[32]) {
                aVar.a(32, this.L);
            }
            if (zArr[33]) {
                aVar.h(33, this.M);
            }
            if (zArr[34]) {
                aVar.a(34, this.N);
            }
            if (zArr[35]) {
                aVar.f(35, this.P);
            }
            String str12 = this.Q;
            if (str12 != null && zArr[36]) {
                aVar.j(36, str12);
            }
            if (zArr[37]) {
                aVar.a(37, this.R);
            }
            if (zArr[38]) {
                aVar.f(38, this.S);
            }
            a20 a20Var2 = this.T;
            if (a20Var2 != null && zArr[39]) {
                aVar.i(39, a20Var2.computeSize());
                this.T.writeFields(aVar);
            }
            if (zArr[40]) {
                aVar.a(40, this.U);
            }
            if (zArr[41]) {
                aVar.h(41, this.V);
            }
            if (zArr[42]) {
                aVar.a(42, this.W);
            }
            if (zArr[43]) {
                aVar.a(43, this.X);
            }
            if (zArr[44]) {
                aVar.a(44, this.Y);
            }
            kx kxVar = this.Z;
            if (kxVar != null && zArr[45]) {
                aVar.i(45, kxVar.computeSize());
                this.Z.writeFields(aVar);
            }
            aVar.g(46, 8, this.f241436p0);
            m20 m20Var = this.f241453x0;
            if (m20Var != null && zArr[47]) {
                aVar.i(47, m20Var.computeSize());
                this.f241453x0.writeFields(aVar);
            }
            if (zArr[48]) {
                aVar.a(48, this.f241456y0);
            }
            a20 a20Var3 = this.f241431l1;
            if (a20Var3 != null && zArr[49]) {
                aVar.i(49, a20Var3.computeSize());
                this.f241431l1.writeFields(aVar);
            }
            if (zArr[50]) {
                aVar.f(50, this.f241437p1);
            }
            if (zArr[51]) {
                aVar.a(51, this.f241439q1);
            }
            if (zArr[52]) {
                aVar.a(52, this.f241441r1);
            }
            String str13 = this.f241443s1;
            if (str13 != null && zArr[53]) {
                aVar.j(53, str13);
            }
            m20 m20Var2 = this.f241445t1;
            if (m20Var2 != null && zArr[54]) {
                aVar.i(54, m20Var2.computeSize());
                this.f241445t1.writeFields(aVar);
            }
            oz ozVar = this.f241447u1;
            if (ozVar != null && zArr[55]) {
                aVar.i(55, ozVar.computeSize());
                this.f241447u1.writeFields(aVar);
            }
            g10 g10Var = this.f241449v1;
            if (g10Var != null && zArr[56]) {
                aVar.i(56, g10Var.computeSize());
                this.f241449v1.writeFields(aVar);
            }
            k00 k00Var = this.f241451w1;
            if (k00Var != null && zArr[57]) {
                aVar.i(57, k00Var.computeSize());
                this.f241451w1.writeFields(aVar);
            }
            px pxVar = this.f241454x1;
            if (pxVar != null && zArr[58]) {
                aVar.i(58, pxVar.computeSize());
                this.f241454x1.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str14 = this.f241425d;
            if (str14 != null && zArr[1]) {
                iJ = gl5.a.j(1, str14) + 0;
            }
            String str15 = this.f241426e;
            if (str15 != null && zArr[2]) {
                iJ += gl5.a.j(2, str15);
            }
            String str16 = this.f241427f;
            if (str16 != null && zArr[3]) {
                iJ += gl5.a.j(3, str16);
            }
            int iG = iJ + gl5.a.g(4, 8, this.f241428g);
            String str17 = this.f241429h;
            if (str17 != null && zArr[5]) {
                iG += gl5.a.j(5, str17);
            }
            String str18 = this.f241430i;
            if (str18 != null && zArr[6]) {
                iG += gl5.a.j(6, str18);
            }
            String str19 = this.f241432m;
            if (str19 != null && zArr[7]) {
                iG += gl5.a.j(7, str19);
            }
            if (zArr[8]) {
                iG += gl5.a.f(8, this.f241433n);
            }
            String str20 = this.f241434o;
            if (str20 != null && zArr[9]) {
                iG += gl5.a.j(9, str20);
            }
            if (zArr[10]) {
                iG += gl5.a.a(10, this.f241435p);
            }
            if (zArr[11]) {
                iG += gl5.a.f(11, this.f241438q);
            }
            if (zArr[12]) {
                iG += gl5.a.f(12, this.f241440r);
            }
            if (zArr[13]) {
                iG += gl5.a.f(13, this.f241442s);
            }
            if (zArr[14]) {
                iG += gl5.a.f(14, this.f241444t);
            }
            if (zArr[15]) {
                iG += gl5.a.a(15, this.f241446u);
            }
            if (zArr[16]) {
                iG += gl5.a.h(16, this.f241448v);
            }
            String str21 = this.f241450w;
            if (str21 != null && zArr[17]) {
                iG += gl5.a.j(17, str21);
            }
            String str22 = this.f241452x;
            if (str22 != null && zArr[18]) {
                iG += gl5.a.j(18, str22);
            }
            a20 a20Var4 = this.f241455y;
            if (a20Var4 != null && zArr[19]) {
                iG += gl5.a.i(19, a20Var4.computeSize());
            }
            e30 e30Var2 = this.f241458z;
            if (e30Var2 != null && zArr[20]) {
                iG += gl5.a.i(20, e30Var2.computeSize());
            }
            if (zArr[21]) {
                iG += gl5.a.a(21, this.A);
            }
            if (zArr[22]) {
                iG += gl5.a.f(22, this.B);
            }
            String str23 = this.C;
            if (str23 != null && zArr[23]) {
                iG += gl5.a.j(23, str23);
            }
            int iG2 = iG + gl5.a.g(24, 8, this.D);
            o20 o20Var2 = this.E;
            if (o20Var2 != null && zArr[25]) {
                iG2 += gl5.a.i(25, o20Var2.computeSize());
            }
            int iG3 = iG2 + gl5.a.g(26, 1, this.F);
            xx xxVar2 = this.G;
            if (xxVar2 != null && zArr[27]) {
                iG3 += gl5.a.i(27, xxVar2.computeSize());
            }
            if (zArr[28]) {
                iG3 += gl5.a.a(28, this.H);
            }
            String str24 = this.I;
            if (str24 != null && zArr[29]) {
                iG3 += gl5.a.j(29, str24);
            }
            if (zArr[30]) {
                iG3 += gl5.a.f(30, this.f241424J);
            }
            if (zArr[31]) {
                iG3 += gl5.a.a(31, this.K);
            }
            if (zArr[32]) {
                iG3 += gl5.a.a(32, this.L);
            }
            if (zArr[33]) {
                iG3 += gl5.a.h(33, this.M);
            }
            if (zArr[34]) {
                iG3 += gl5.a.a(34, this.N);
            }
            if (zArr[35]) {
                iG3 += gl5.a.f(35, this.P);
            }
            String str25 = this.Q;
            if (str25 != null && zArr[36]) {
                iG3 += gl5.a.j(36, str25);
            }
            if (zArr[37]) {
                iG3 += gl5.a.a(37, this.R);
            }
            if (zArr[38]) {
                iG3 += gl5.a.f(38, this.S);
            }
            a20 a20Var5 = this.T;
            if (a20Var5 != null && zArr[39]) {
                iG3 += gl5.a.i(39, a20Var5.computeSize());
            }
            if (zArr[40]) {
                iG3 += gl5.a.a(40, this.U);
            }
            if (zArr[41]) {
                iG3 += gl5.a.h(41, this.V);
            }
            if (zArr[42]) {
                iG3 += gl5.a.a(42, this.W);
            }
            if (zArr[43]) {
                iG3 += gl5.a.a(43, this.X);
            }
            if (zArr[44]) {
                iG3 += gl5.a.a(44, this.Y);
            }
            kx kxVar2 = this.Z;
            if (kxVar2 != null && zArr[45]) {
                iG3 += gl5.a.i(45, kxVar2.computeSize());
            }
            int iG4 = iG3 + gl5.a.g(46, 8, this.f241436p0);
            m20 m20Var3 = this.f241453x0;
            if (m20Var3 != null && zArr[47]) {
                iG4 += gl5.a.i(47, m20Var3.computeSize());
            }
            if (zArr[48]) {
                iG4 += gl5.a.a(48, this.f241456y0);
            }
            a20 a20Var6 = this.f241431l1;
            if (a20Var6 != null && zArr[49]) {
                iG4 += gl5.a.i(49, a20Var6.computeSize());
            }
            if (zArr[50]) {
                iG4 += gl5.a.f(50, this.f241437p1);
            }
            if (zArr[51]) {
                iG4 += gl5.a.a(51, this.f241439q1);
            }
            if (zArr[52]) {
                iG4 += gl5.a.a(52, this.f241441r1);
            }
            String str26 = this.f241443s1;
            if (str26 != null && zArr[53]) {
                iG4 += gl5.a.j(53, str26);
            }
            m20 m20Var4 = this.f241445t1;
            if (m20Var4 != null && zArr[54]) {
                iG4 += gl5.a.i(54, m20Var4.computeSize());
            }
            oz ozVar2 = this.f241447u1;
            if (ozVar2 != null && zArr[55]) {
                iG4 += gl5.a.i(55, ozVar2.computeSize());
            }
            g10 g10Var2 = this.f241449v1;
            if (g10Var2 != null && zArr[56]) {
                iG4 += gl5.a.i(56, g10Var2.computeSize());
            }
            k00 k00Var2 = this.f241451w1;
            if (k00Var2 != null && zArr[57]) {
                iG4 += gl5.a.i(57, k00Var2.computeSize());
            }
            px pxVar2 = this.f241454x1;
            return (pxVar2 == null || !zArr[58]) ? iG4 : iG4 + gl5.a.i(58, pxVar2.computeSize());
        }
        if (i16 == 2) {
            this.f241428g.clear();
            this.D.clear();
            this.F.clear();
            this.f241436p0.clear();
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
                this.f241425d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f241426e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f241427f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    t20 t20Var = new t20();
                    if (bArr != null && bArr.length > 0) {
                        t20Var.parseFrom(bArr);
                    }
                    this.f241428g.add(t20Var);
                }
                zArr[4] = true;
                return 0;
            case 5:
                this.f241429h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f241430i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f241432m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f241433n = aVar3.h(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f241434o = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f241435p = aVar3.c(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f241438q = aVar3.h(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f241440r = aVar3.h(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f241442s = aVar3.h(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f241444t = aVar3.h(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f241446u = aVar3.c(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                this.f241448v = aVar3.i(iIntValue);
                zArr[16] = true;
                return 0;
            case 17:
                this.f241450w = aVar3.k(iIntValue);
                zArr[17] = true;
                return 0;
            case 18:
                this.f241452x = aVar3.k(iIntValue);
                zArr[18] = true;
                return 0;
            case 19:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    a20 a20Var7 = new a20();
                    if (bArr2 != null && bArr2.length > 0) {
                        a20Var7.parseFrom(bArr2);
                    }
                    this.f241455y = a20Var7;
                }
                zArr[19] = true;
                return 0;
            case 20:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    e30 e30Var3 = new e30();
                    if (bArr3 != null && bArr3.length > 0) {
                        e30Var3.parseFrom(bArr3);
                    }
                    this.f241458z = e30Var3;
                }
                zArr[20] = true;
                return 0;
            case 21:
                this.A = aVar3.c(iIntValue);
                zArr[21] = true;
                return 0;
            case 22:
                this.B = aVar3.h(iIntValue);
                zArr[22] = true;
                return 0;
            case 23:
                this.C = aVar3.k(iIntValue);
                zArr[23] = true;
                return 0;
            case 24:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    e30 e30Var4 = new e30();
                    if (bArr4 != null && bArr4.length > 0) {
                        e30Var4.parseFrom(bArr4);
                    }
                    this.D.add(e30Var4);
                }
                zArr[24] = true;
                return 0;
            case 25:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    o20 o20Var3 = new o20();
                    if (bArr5 != null && bArr5.length > 0) {
                        o20Var3.parseFrom(bArr5);
                    }
                    this.E = o20Var3;
                }
                zArr[25] = true;
                return 0;
            case 26:
                this.F.add(aVar3.k(iIntValue));
                zArr[26] = true;
                return 0;
            case 27:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i28);
                    xx xxVar3 = new xx();
                    if (bArr6 != null && bArr6.length > 0) {
                        xxVar3.parseFrom(bArr6);
                    }
                    this.G = xxVar3;
                }
                zArr[27] = true;
                return 0;
            case 28:
                this.H = aVar3.c(iIntValue);
                zArr[28] = true;
                return 0;
            case 29:
                this.I = aVar3.k(iIntValue);
                zArr[29] = true;
                return 0;
            case 30:
                this.f241424J = aVar3.h(iIntValue);
                zArr[30] = true;
                return 0;
            case 31:
                this.K = aVar3.c(iIntValue);
                zArr[31] = true;
                return 0;
            case 32:
                this.L = aVar3.c(iIntValue);
                zArr[32] = true;
                return 0;
            case 33:
                this.M = aVar3.i(iIntValue);
                zArr[33] = true;
                return 0;
            case 34:
                this.N = aVar3.c(iIntValue);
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
                this.R = aVar3.c(iIntValue);
                zArr[37] = true;
                return 0;
            case 38:
                this.S = aVar3.h(iIntValue);
                zArr[38] = true;
                return 0;
            case 39:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i29);
                    a20 a20Var8 = new a20();
                    if (bArr7 != null && bArr7.length > 0) {
                        a20Var8.parseFrom(bArr7);
                    }
                    this.T = a20Var8;
                }
                zArr[39] = true;
                return 0;
            case 40:
                this.U = aVar3.c(iIntValue);
                zArr[40] = true;
                return 0;
            case 41:
                this.V = aVar3.i(iIntValue);
                zArr[41] = true;
                return 0;
            case 42:
                this.W = aVar3.c(iIntValue);
                zArr[42] = true;
                return 0;
            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
                this.X = aVar3.c(iIntValue);
                zArr[43] = true;
                return 0;
            case 44:
                this.Y = aVar3.c(iIntValue);
                zArr[44] = true;
                return 0;
            case 45:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i36 = 0; i36 < size8; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i36);
                    kx kxVar3 = new kx();
                    if (bArr8 != null && bArr8.length > 0) {
                        kxVar3.parseFrom(bArr8);
                    }
                    this.Z = kxVar3;
                }
                zArr[45] = true;
                return 0;
            case 46:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i37 = 0; i37 < size9; i37++) {
                    byte[] bArr9 = (byte[]) linkedListJ9.get(i37);
                    tz tzVar = new tz();
                    if (bArr9 != null && bArr9.length > 0) {
                        tzVar.parseFrom(bArr9);
                    }
                    this.f241436p0.add(tzVar);
                }
                zArr[46] = true;
                return 0;
            case 47:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i38 = 0; i38 < size10; i38++) {
                    byte[] bArr10 = (byte[]) linkedListJ10.get(i38);
                    m20 m20Var5 = new m20();
                    if (bArr10 != null && bArr10.length > 0) {
                        m20Var5.parseFrom(bArr10);
                    }
                    this.f241453x0 = m20Var5;
                }
                zArr[47] = true;
                return 0;
            case 48:
                this.f241456y0 = aVar3.c(iIntValue);
                zArr[48] = true;
                return 0;
            case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
                LinkedList linkedListJ11 = aVar3.j(iIntValue);
                int size11 = linkedListJ11.size();
                for (int i39 = 0; i39 < size11; i39++) {
                    byte[] bArr11 = (byte[]) linkedListJ11.get(i39);
                    a20 a20Var9 = new a20();
                    if (bArr11 != null && bArr11.length > 0) {
                        a20Var9.parseFrom(bArr11);
                    }
                    this.f241431l1 = a20Var9;
                }
                zArr[49] = true;
                return 0;
            case 50:
                this.f241437p1 = aVar3.h(iIntValue);
                zArr[50] = true;
                return 0;
            case 51:
                this.f241439q1 = aVar3.c(iIntValue);
                zArr[51] = true;
                return 0;
            case 52:
                this.f241441r1 = aVar3.c(iIntValue);
                zArr[52] = true;
                return 0;
            case 53:
                this.f241443s1 = aVar3.k(iIntValue);
                zArr[53] = true;
                return 0;
            case 54:
                LinkedList linkedListJ12 = aVar3.j(iIntValue);
                int size12 = linkedListJ12.size();
                for (int i46 = 0; i46 < size12; i46++) {
                    byte[] bArr12 = (byte[]) linkedListJ12.get(i46);
                    m20 m20Var6 = new m20();
                    if (bArr12 != null && bArr12.length > 0) {
                        m20Var6.parseFrom(bArr12);
                    }
                    this.f241445t1 = m20Var6;
                }
                zArr[54] = true;
                return 0;
            case 55:
                LinkedList linkedListJ13 = aVar3.j(iIntValue);
                int size13 = linkedListJ13.size();
                for (int i47 = 0; i47 < size13; i47++) {
                    byte[] bArr13 = (byte[]) linkedListJ13.get(i47);
                    oz ozVar3 = new oz();
                    if (bArr13 != null && bArr13.length > 0) {
                        ozVar3.parseFrom(bArr13);
                    }
                    this.f241447u1 = ozVar3;
                }
                zArr[55] = true;
                return 0;
            case 56:
                LinkedList linkedListJ14 = aVar3.j(iIntValue);
                int size14 = linkedListJ14.size();
                for (int i48 = 0; i48 < size14; i48++) {
                    byte[] bArr14 = (byte[]) linkedListJ14.get(i48);
                    g10 g10Var3 = new g10();
                    if (bArr14 != null && bArr14.length > 0) {
                        g10Var3.parseFrom(bArr14);
                    }
                    this.f241449v1 = g10Var3;
                }
                zArr[56] = true;
                return 0;
            case com.tencent.mm.plugin.appbrand.jsapi.pay.s1.CTRL_INDEX /* 57 */:
                LinkedList linkedListJ15 = aVar3.j(iIntValue);
                int size15 = linkedListJ15.size();
                for (int i49 = 0; i49 < size15; i49++) {
                    byte[] bArr15 = (byte[]) linkedListJ15.get(i49);
                    k00 k00Var3 = new k00();
                    if (bArr15 != null && bArr15.length > 0) {
                        k00Var3.parseFrom(bArr15);
                    }
                    this.f241451w1 = k00Var3;
                }
                zArr[57] = true;
                return 0;
            case 58:
                LinkedList linkedListJ16 = aVar3.j(iIntValue);
                int size16 = linkedListJ16.size();
                for (int i56 = 0; i56 < size16; i56++) {
                    byte[] bArr16 = (byte[]) linkedListJ16.get(i56);
                    px pxVar3 = new px();
                    if (bArr16 != null && bArr16.length > 0) {
                        pxVar3.parseFrom(bArr16);
                    }
                    this.f241454x1 = pxVar3;
                }
                zArr[58] = true;
                return 0;
            default:
                return -1;
        }
    }
}
