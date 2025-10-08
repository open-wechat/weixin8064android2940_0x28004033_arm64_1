package gf5;

import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.qqmusic.mediaplayer.PlayerException;
import com.tencent.thumbplayer.core.common.TPCodecParamers;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class wt extends com.tencent.mm.protobuf.f {
    public long A;
    public jt A1;
    public int B;
    public boolean B1;
    public com.tencent.mm.protobuf.g C;
    public String C1;
    public ht D;
    public String D1;
    public long E;
    public nt E1;
    public int F;
    public mj F1;
    public String G;
    public kt G1;
    public ot H;
    public lt H1;
    public String I;
    public lt I1;

    /* renamed from: J, reason: collision with root package name */
    public String f245880J;
    public b70 J1;
    public String K;
    public qt K1;
    public z60 L1;
    public int M;
    public a70 M1;
    public String N;
    public pt N1;
    public int P;
    public fd0 Q;
    public mt S;
    public int T;
    public int U;
    public int V;
    public e W;
    public gt X;
    public ut Y;
    public int Z;

    /* renamed from: d, reason: collision with root package name */
    public long f245881d;

    /* renamed from: e, reason: collision with root package name */
    public String f245882e;

    /* renamed from: g, reason: collision with root package name */
    public int f245884g;

    /* renamed from: h, reason: collision with root package name */
    public int f245885h;

    /* renamed from: i, reason: collision with root package name */
    public int f245886i;

    /* renamed from: l1, reason: collision with root package name */
    public xd f245887l1;

    /* renamed from: m, reason: collision with root package name */
    public vt f245888m;

    /* renamed from: n, reason: collision with root package name */
    public String f245889n;

    /* renamed from: o, reason: collision with root package name */
    public gt f245890o;

    /* renamed from: p, reason: collision with root package name */
    public gt f245891p;

    /* renamed from: p0, reason: collision with root package name */
    public String f245892p0;

    /* renamed from: q, reason: collision with root package name */
    public int f245894q;

    /* renamed from: q1, reason: collision with root package name */
    public String f245895q1;

    /* renamed from: r, reason: collision with root package name */
    public int f245896r;

    /* renamed from: r1, reason: collision with root package name */
    public int f245897r1;

    /* renamed from: s, reason: collision with root package name */
    public int f245898s;

    /* renamed from: s1, reason: collision with root package name */
    public bi f245899s1;

    /* renamed from: t, reason: collision with root package name */
    public String f245900t;

    /* renamed from: t1, reason: collision with root package name */
    public dt f245901t1;

    /* renamed from: u, reason: collision with root package name */
    public String f245902u;

    /* renamed from: v, reason: collision with root package name */
    public String f245904v;

    /* renamed from: v1, reason: collision with root package name */
    public int f245905v1;

    /* renamed from: w, reason: collision with root package name */
    public ri f245906w;

    /* renamed from: w1, reason: collision with root package name */
    public boolean f245907w1;

    /* renamed from: x, reason: collision with root package name */
    public String f245908x;

    /* renamed from: x0, reason: collision with root package name */
    public nu f245909x0;

    /* renamed from: x1, reason: collision with root package name */
    public boolean f245910x1;

    /* renamed from: y, reason: collision with root package name */
    public int f245911y;

    /* renamed from: y0, reason: collision with root package name */
    public qv f245912y0;

    /* renamed from: y1, reason: collision with root package name */
    public int f245913y1;

    /* renamed from: z1, reason: collision with root package name */
    public et f245915z1;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f245883f = new LinkedList();

    /* renamed from: z, reason: collision with root package name */
    public final LinkedList f245914z = new LinkedList();
    public final LinkedList L = new LinkedList();
    public final LinkedList R = new LinkedList();

    /* renamed from: p1, reason: collision with root package name */
    public final LinkedList f245893p1 = new LinkedList();

    /* renamed from: u1, reason: collision with root package name */
    public final LinkedList f245903u1 = new LinkedList();
    public final boolean[] O1 = new boolean[89];

    static {
        new wt();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public wt parseFrom(byte[] bArr) {
        return (wt) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wt)) {
            return false;
        }
        wt wtVar = (wt) fVar;
        return oy0.f.a(Long.valueOf(this.f245881d), Long.valueOf(wtVar.f245881d)) && oy0.f.a(this.f245882e, wtVar.f245882e) && oy0.f.a(this.f245883f, wtVar.f245883f) && oy0.f.a(Integer.valueOf(this.f245884g), Integer.valueOf(wtVar.f245884g)) && oy0.f.a(Integer.valueOf(this.f245885h), Integer.valueOf(wtVar.f245885h)) && oy0.f.a(Integer.valueOf(this.f245886i), Integer.valueOf(wtVar.f245886i)) && oy0.f.a(this.f245888m, wtVar.f245888m) && oy0.f.a(this.f245889n, wtVar.f245889n) && oy0.f.a(this.f245890o, wtVar.f245890o) && oy0.f.a(this.f245891p, wtVar.f245891p) && oy0.f.a(Integer.valueOf(this.f245894q), Integer.valueOf(wtVar.f245894q)) && oy0.f.a(Integer.valueOf(this.f245896r), Integer.valueOf(wtVar.f245896r)) && oy0.f.a(Integer.valueOf(this.f245898s), Integer.valueOf(wtVar.f245898s)) && oy0.f.a(this.f245900t, wtVar.f245900t) && oy0.f.a(this.f245902u, wtVar.f245902u) && oy0.f.a(this.f245904v, wtVar.f245904v) && oy0.f.a(this.f245906w, wtVar.f245906w) && oy0.f.a(this.f245908x, wtVar.f245908x) && oy0.f.a(Integer.valueOf(this.f245911y), Integer.valueOf(wtVar.f245911y)) && oy0.f.a(this.f245914z, wtVar.f245914z) && oy0.f.a(Long.valueOf(this.A), Long.valueOf(wtVar.A)) && oy0.f.a(Integer.valueOf(this.B), Integer.valueOf(wtVar.B)) && oy0.f.a(this.C, wtVar.C) && oy0.f.a(this.D, wtVar.D) && oy0.f.a(Long.valueOf(this.E), Long.valueOf(wtVar.E)) && oy0.f.a(Integer.valueOf(this.F), Integer.valueOf(wtVar.F)) && oy0.f.a(this.G, wtVar.G) && oy0.f.a(this.H, wtVar.H) && oy0.f.a(this.I, wtVar.I) && oy0.f.a(this.f245880J, wtVar.f245880J) && oy0.f.a(this.K, wtVar.K) && oy0.f.a(this.L, wtVar.L) && oy0.f.a(Integer.valueOf(this.M), Integer.valueOf(wtVar.M)) && oy0.f.a(this.N, wtVar.N) && oy0.f.a(Integer.valueOf(this.P), Integer.valueOf(wtVar.P)) && oy0.f.a(this.Q, wtVar.Q) && oy0.f.a(this.R, wtVar.R) && oy0.f.a(this.S, wtVar.S) && oy0.f.a(Integer.valueOf(this.T), Integer.valueOf(wtVar.T)) && oy0.f.a(Integer.valueOf(this.U), Integer.valueOf(wtVar.U)) && oy0.f.a(Integer.valueOf(this.V), Integer.valueOf(wtVar.V)) && oy0.f.a(this.W, wtVar.W) && oy0.f.a(this.X, wtVar.X) && oy0.f.a(this.Y, wtVar.Y) && oy0.f.a(Integer.valueOf(this.Z), Integer.valueOf(wtVar.Z)) && oy0.f.a(this.f245892p0, wtVar.f245892p0) && oy0.f.a(this.f245909x0, wtVar.f245909x0) && oy0.f.a(this.f245912y0, wtVar.f245912y0) && oy0.f.a(this.f245887l1, wtVar.f245887l1) && oy0.f.a(this.f245893p1, wtVar.f245893p1) && oy0.f.a(this.f245895q1, wtVar.f245895q1) && oy0.f.a(Integer.valueOf(this.f245897r1), Integer.valueOf(wtVar.f245897r1)) && oy0.f.a(this.f245899s1, wtVar.f245899s1) && oy0.f.a(this.f245901t1, wtVar.f245901t1) && oy0.f.a(this.f245903u1, wtVar.f245903u1) && oy0.f.a(Integer.valueOf(this.f245905v1), Integer.valueOf(wtVar.f245905v1)) && oy0.f.a(Boolean.valueOf(this.f245907w1), Boolean.valueOf(wtVar.f245907w1)) && oy0.f.a(Boolean.valueOf(this.f245910x1), Boolean.valueOf(wtVar.f245910x1)) && oy0.f.a(Integer.valueOf(this.f245913y1), Integer.valueOf(wtVar.f245913y1)) && oy0.f.a(this.f245915z1, wtVar.f245915z1) && oy0.f.a(this.A1, wtVar.A1) && oy0.f.a(Boolean.valueOf(this.B1), Boolean.valueOf(wtVar.B1)) && oy0.f.a(this.C1, wtVar.C1) && oy0.f.a(this.D1, wtVar.D1) && oy0.f.a(this.E1, wtVar.E1) && oy0.f.a(this.F1, wtVar.F1) && oy0.f.a(this.G1, wtVar.G1) && oy0.f.a(this.H1, wtVar.H1) && oy0.f.a(this.I1, wtVar.I1) && oy0.f.a(this.J1, wtVar.J1) && oy0.f.a(this.K1, wtVar.K1) && oy0.f.a(this.L1, wtVar.L1) && oy0.f.a(this.M1, wtVar.M1) && oy0.f.a(this.N1, wtVar.N1);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new wt();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.O1;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f245881d);
            }
            String str = this.f245882e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            aVar.g(3, 1, this.f245883f);
            if (zArr[4]) {
                aVar.f(4, this.f245884g);
            }
            if (zArr[5]) {
                aVar.f(5, this.f245885h);
            }
            if (zArr[6]) {
                aVar.f(6, this.f245886i);
            }
            vt vtVar = this.f245888m;
            if (vtVar != null && zArr[7]) {
                aVar.f(7, vtVar.f245609d);
            }
            String str2 = this.f245889n;
            if (str2 != null && zArr[8]) {
                aVar.j(8, str2);
            }
            gt gtVar = this.f245890o;
            if (gtVar != null && zArr[9]) {
                aVar.i(9, gtVar.computeSize());
                this.f245890o.writeFields(aVar);
            }
            gt gtVar2 = this.f245891p;
            if (gtVar2 != null && zArr[10]) {
                aVar.i(10, gtVar2.computeSize());
                this.f245891p.writeFields(aVar);
            }
            if (zArr[11]) {
                aVar.f(11, this.f245894q);
            }
            if (zArr[12]) {
                aVar.f(12, this.f245896r);
            }
            if (zArr[13]) {
                aVar.f(13, this.f245898s);
            }
            String str3 = this.f245900t;
            if (str3 != null && zArr[14]) {
                aVar.j(14, str3);
            }
            String str4 = this.f245902u;
            if (str4 != null && zArr[15]) {
                aVar.j(15, str4);
            }
            String str5 = this.f245904v;
            if (str5 != null && zArr[16]) {
                aVar.j(16, str5);
            }
            ri riVar = this.f245906w;
            if (riVar != null && zArr[17]) {
                aVar.i(17, riVar.computeSize());
                this.f245906w.writeFields(aVar);
            }
            String str6 = this.f245908x;
            if (str6 != null && zArr[18]) {
                aVar.j(18, str6);
            }
            if (zArr[19]) {
                aVar.f(19, this.f245911y);
            }
            aVar.g(20, 8, this.f245914z);
            if (zArr[21]) {
                aVar.h(21, this.A);
            }
            if (zArr[22]) {
                aVar.f(22, this.B);
            }
            com.tencent.mm.protobuf.g gVar = this.C;
            if (gVar != null && zArr[23]) {
                aVar.b(23, gVar);
            }
            ht htVar = this.D;
            if (htVar != null && zArr[24]) {
                aVar.i(24, htVar.computeSize());
                this.D.writeFields(aVar);
            }
            if (zArr[25]) {
                aVar.h(25, this.E);
            }
            if (zArr[26]) {
                aVar.f(26, this.F);
            }
            String str7 = this.G;
            if (str7 != null && zArr[27]) {
                aVar.j(27, str7);
            }
            ot otVar = this.H;
            if (otVar != null && zArr[28]) {
                aVar.i(28, otVar.computeSize());
                this.H.writeFields(aVar);
            }
            String str8 = this.I;
            if (str8 != null && zArr[29]) {
                aVar.j(29, str8);
            }
            String str9 = this.f245880J;
            if (str9 != null && zArr[30]) {
                aVar.j(30, str9);
            }
            String str10 = this.K;
            if (str10 != null && zArr[32]) {
                aVar.j(32, str10);
            }
            aVar.g(34, 8, this.L);
            if (zArr[35]) {
                aVar.f(35, this.M);
            }
            String str11 = this.N;
            if (str11 != null && zArr[36]) {
                aVar.j(36, str11);
            }
            if (zArr[37]) {
                aVar.f(37, this.P);
            }
            fd0 fd0Var = this.Q;
            if (fd0Var != null && zArr[38]) {
                aVar.i(38, fd0Var.computeSize());
                this.Q.writeFields(aVar);
            }
            aVar.g(40, 1, this.R);
            mt mtVar = this.S;
            if (mtVar != null && zArr[41]) {
                aVar.f(41, mtVar.f242528d);
            }
            if (zArr[42]) {
                aVar.f(42, this.T);
            }
            if (zArr[43]) {
                aVar.f(43, this.U);
            }
            if (zArr[44]) {
                aVar.f(44, this.V);
            }
            e eVar = this.W;
            if (eVar != null && zArr[45]) {
                aVar.f(45, eVar.f239455d);
            }
            gt gtVar3 = this.X;
            if (gtVar3 != null && zArr[46]) {
                aVar.i(46, gtVar3.computeSize());
                this.X.writeFields(aVar);
            }
            ut utVar = this.Y;
            if (utVar != null && zArr[47]) {
                aVar.i(47, utVar.computeSize());
                this.Y.writeFields(aVar);
            }
            if (zArr[48]) {
                aVar.f(48, this.Z);
            }
            String str12 = this.f245892p0;
            if (str12 != null && zArr[49]) {
                aVar.j(49, str12);
            }
            nu nuVar = this.f245909x0;
            if (nuVar != null && zArr[50]) {
                aVar.i(50, nuVar.computeSize());
                this.f245909x0.writeFields(aVar);
            }
            qv qvVar = this.f245912y0;
            if (qvVar != null && zArr[51]) {
                aVar.i(51, qvVar.computeSize());
                this.f245912y0.writeFields(aVar);
            }
            xd xdVar = this.f245887l1;
            if (xdVar != null && zArr[54]) {
                aVar.i(54, xdVar.computeSize());
                this.f245887l1.writeFields(aVar);
            }
            aVar.g(55, 8, this.f245893p1);
            String str13 = this.f245895q1;
            if (str13 != null && zArr[56]) {
                aVar.j(56, str13);
            }
            if (zArr[57]) {
                aVar.f(57, this.f245897r1);
            }
            bi biVar = this.f245899s1;
            if (biVar != null && zArr[58]) {
                aVar.i(58, biVar.computeSize());
                this.f245899s1.writeFields(aVar);
            }
            dt dtVar = this.f245901t1;
            if (dtVar != null && zArr[59]) {
                aVar.i(59, dtVar.computeSize());
                this.f245901t1.writeFields(aVar);
            }
            aVar.g(60, 8, this.f245903u1);
            if (zArr[61]) {
                aVar.f(61, this.f245905v1);
            }
            if (zArr[62]) {
                aVar.a(62, this.f245907w1);
            }
            if (zArr[63]) {
                aVar.a(63, this.f245910x1);
            }
            if (zArr[64]) {
                aVar.f(64, this.f245913y1);
            }
            et etVar = this.f245915z1;
            if (etVar != null && zArr[65]) {
                aVar.i(65, etVar.computeSize());
                this.f245915z1.writeFields(aVar);
            }
            jt jtVar = this.A1;
            if (jtVar != null && zArr[67]) {
                aVar.i(67, jtVar.computeSize());
                this.A1.writeFields(aVar);
            }
            if (zArr[69]) {
                aVar.a(69, this.B1);
            }
            String str14 = this.C1;
            if (str14 != null && zArr[70]) {
                aVar.j(70, str14);
            }
            String str15 = this.D1;
            if (str15 != null && zArr[71]) {
                aVar.j(71, str15);
            }
            nt ntVar = this.E1;
            if (ntVar != null && zArr[73]) {
                aVar.i(73, ntVar.computeSize());
                this.E1.writeFields(aVar);
            }
            mj mjVar = this.F1;
            if (mjVar != null && zArr[74]) {
                aVar.i(74, mjVar.computeSize());
                this.F1.writeFields(aVar);
            }
            kt ktVar = this.G1;
            if (ktVar != null && zArr[75]) {
                aVar.i(75, ktVar.computeSize());
                this.G1.writeFields(aVar);
            }
            lt ltVar = this.H1;
            if (ltVar != null && zArr[77]) {
                aVar.i(77, ltVar.computeSize());
                this.H1.writeFields(aVar);
            }
            lt ltVar2 = this.I1;
            if (ltVar2 != null && zArr[78]) {
                aVar.i(78, ltVar2.computeSize());
                this.I1.writeFields(aVar);
            }
            b70 b70Var = this.J1;
            if (b70Var != null && zArr[79]) {
                aVar.f(79, b70Var.f238510d);
            }
            qt qtVar = this.K1;
            if (qtVar != null && zArr[80]) {
                aVar.i(80, qtVar.computeSize());
                this.K1.writeFields(aVar);
            }
            z60 z60Var = this.L1;
            if (z60Var != null && zArr[81]) {
                aVar.i(81, z60Var.computeSize());
                this.L1.writeFields(aVar);
            }
            a70 a70Var = this.M1;
            if (a70Var != null && zArr[82]) {
                aVar.i(82, a70Var.computeSize());
                this.M1.writeFields(aVar);
            }
            pt ptVar = this.N1;
            if (ptVar != null && zArr[88]) {
                aVar.i(88, ptVar.computeSize());
                this.N1.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? gl5.a.h(1, this.f245881d) + 0 : 0;
            String str16 = this.f245882e;
            if (str16 != null && zArr[2]) {
                iH += gl5.a.j(2, str16);
            }
            int iG = iH + gl5.a.g(3, 1, this.f245883f);
            if (zArr[4]) {
                iG += gl5.a.f(4, this.f245884g);
            }
            if (zArr[5]) {
                iG += gl5.a.f(5, this.f245885h);
            }
            if (zArr[6]) {
                iG += gl5.a.f(6, this.f245886i);
            }
            vt vtVar2 = this.f245888m;
            if (vtVar2 != null && zArr[7]) {
                iG += gl5.a.f(7, vtVar2.f245609d);
            }
            String str17 = this.f245889n;
            if (str17 != null && zArr[8]) {
                iG += gl5.a.j(8, str17);
            }
            gt gtVar4 = this.f245890o;
            if (gtVar4 != null && zArr[9]) {
                iG += gl5.a.i(9, gtVar4.computeSize());
            }
            gt gtVar5 = this.f245891p;
            if (gtVar5 != null && zArr[10]) {
                iG += gl5.a.i(10, gtVar5.computeSize());
            }
            if (zArr[11]) {
                iG += gl5.a.f(11, this.f245894q);
            }
            if (zArr[12]) {
                iG += gl5.a.f(12, this.f245896r);
            }
            if (zArr[13]) {
                iG += gl5.a.f(13, this.f245898s);
            }
            String str18 = this.f245900t;
            if (str18 != null && zArr[14]) {
                iG += gl5.a.j(14, str18);
            }
            String str19 = this.f245902u;
            if (str19 != null && zArr[15]) {
                iG += gl5.a.j(15, str19);
            }
            String str20 = this.f245904v;
            if (str20 != null && zArr[16]) {
                iG += gl5.a.j(16, str20);
            }
            ri riVar2 = this.f245906w;
            if (riVar2 != null && zArr[17]) {
                iG += gl5.a.i(17, riVar2.computeSize());
            }
            String str21 = this.f245908x;
            if (str21 != null && zArr[18]) {
                iG += gl5.a.j(18, str21);
            }
            if (zArr[19]) {
                iG += gl5.a.f(19, this.f245911y);
            }
            int iG2 = iG + gl5.a.g(20, 8, this.f245914z);
            if (zArr[21]) {
                iG2 += gl5.a.h(21, this.A);
            }
            if (zArr[22]) {
                iG2 += gl5.a.f(22, this.B);
            }
            com.tencent.mm.protobuf.g gVar2 = this.C;
            if (gVar2 != null && zArr[23]) {
                iG2 += gl5.a.b(23, gVar2);
            }
            ht htVar2 = this.D;
            if (htVar2 != null && zArr[24]) {
                iG2 += gl5.a.i(24, htVar2.computeSize());
            }
            if (zArr[25]) {
                iG2 += gl5.a.h(25, this.E);
            }
            if (zArr[26]) {
                iG2 += gl5.a.f(26, this.F);
            }
            String str22 = this.G;
            if (str22 != null && zArr[27]) {
                iG2 += gl5.a.j(27, str22);
            }
            ot otVar2 = this.H;
            if (otVar2 != null && zArr[28]) {
                iG2 += gl5.a.i(28, otVar2.computeSize());
            }
            String str23 = this.I;
            if (str23 != null && zArr[29]) {
                iG2 += gl5.a.j(29, str23);
            }
            String str24 = this.f245880J;
            if (str24 != null && zArr[30]) {
                iG2 += gl5.a.j(30, str24);
            }
            String str25 = this.K;
            if (str25 != null && zArr[32]) {
                iG2 += gl5.a.j(32, str25);
            }
            int iG3 = iG2 + gl5.a.g(34, 8, this.L);
            if (zArr[35]) {
                iG3 += gl5.a.f(35, this.M);
            }
            String str26 = this.N;
            if (str26 != null && zArr[36]) {
                iG3 += gl5.a.j(36, str26);
            }
            if (zArr[37]) {
                iG3 += gl5.a.f(37, this.P);
            }
            fd0 fd0Var2 = this.Q;
            if (fd0Var2 != null && zArr[38]) {
                iG3 += gl5.a.i(38, fd0Var2.computeSize());
            }
            int iG4 = iG3 + gl5.a.g(40, 1, this.R);
            mt mtVar2 = this.S;
            if (mtVar2 != null && zArr[41]) {
                iG4 += gl5.a.f(41, mtVar2.f242528d);
            }
            if (zArr[42]) {
                iG4 += gl5.a.f(42, this.T);
            }
            if (zArr[43]) {
                iG4 += gl5.a.f(43, this.U);
            }
            if (zArr[44]) {
                iG4 += gl5.a.f(44, this.V);
            }
            e eVar2 = this.W;
            if (eVar2 != null && zArr[45]) {
                iG4 += gl5.a.f(45, eVar2.f239455d);
            }
            gt gtVar6 = this.X;
            if (gtVar6 != null && zArr[46]) {
                iG4 += gl5.a.i(46, gtVar6.computeSize());
            }
            ut utVar2 = this.Y;
            if (utVar2 != null && zArr[47]) {
                iG4 += gl5.a.i(47, utVar2.computeSize());
            }
            if (zArr[48]) {
                iG4 += gl5.a.f(48, this.Z);
            }
            String str27 = this.f245892p0;
            if (str27 != null && zArr[49]) {
                iG4 += gl5.a.j(49, str27);
            }
            nu nuVar2 = this.f245909x0;
            if (nuVar2 != null && zArr[50]) {
                iG4 += gl5.a.i(50, nuVar2.computeSize());
            }
            qv qvVar2 = this.f245912y0;
            if (qvVar2 != null && zArr[51]) {
                iG4 += gl5.a.i(51, qvVar2.computeSize());
            }
            xd xdVar2 = this.f245887l1;
            if (xdVar2 != null && zArr[54]) {
                iG4 += gl5.a.i(54, xdVar2.computeSize());
            }
            int iG5 = iG4 + gl5.a.g(55, 8, this.f245893p1);
            String str28 = this.f245895q1;
            if (str28 != null && zArr[56]) {
                iG5 += gl5.a.j(56, str28);
            }
            if (zArr[57]) {
                iG5 += gl5.a.f(57, this.f245897r1);
            }
            bi biVar2 = this.f245899s1;
            if (biVar2 != null && zArr[58]) {
                iG5 += gl5.a.i(58, biVar2.computeSize());
            }
            dt dtVar2 = this.f245901t1;
            if (dtVar2 != null && zArr[59]) {
                iG5 += gl5.a.i(59, dtVar2.computeSize());
            }
            int iG6 = iG5 + gl5.a.g(60, 8, this.f245903u1);
            if (zArr[61]) {
                iG6 += gl5.a.f(61, this.f245905v1);
            }
            if (zArr[62]) {
                iG6 += gl5.a.a(62, this.f245907w1);
            }
            if (zArr[63]) {
                iG6 += gl5.a.a(63, this.f245910x1);
            }
            if (zArr[64]) {
                iG6 += gl5.a.f(64, this.f245913y1);
            }
            et etVar2 = this.f245915z1;
            if (etVar2 != null && zArr[65]) {
                iG6 += gl5.a.i(65, etVar2.computeSize());
            }
            jt jtVar2 = this.A1;
            if (jtVar2 != null && zArr[67]) {
                iG6 += gl5.a.i(67, jtVar2.computeSize());
            }
            if (zArr[69]) {
                iG6 += gl5.a.a(69, this.B1);
            }
            String str29 = this.C1;
            if (str29 != null && zArr[70]) {
                iG6 += gl5.a.j(70, str29);
            }
            String str30 = this.D1;
            if (str30 != null && zArr[71]) {
                iG6 += gl5.a.j(71, str30);
            }
            nt ntVar2 = this.E1;
            if (ntVar2 != null && zArr[73]) {
                iG6 += gl5.a.i(73, ntVar2.computeSize());
            }
            mj mjVar2 = this.F1;
            if (mjVar2 != null && zArr[74]) {
                iG6 += gl5.a.i(74, mjVar2.computeSize());
            }
            kt ktVar2 = this.G1;
            if (ktVar2 != null && zArr[75]) {
                iG6 += gl5.a.i(75, ktVar2.computeSize());
            }
            lt ltVar3 = this.H1;
            if (ltVar3 != null && zArr[77]) {
                iG6 += gl5.a.i(77, ltVar3.computeSize());
            }
            lt ltVar4 = this.I1;
            if (ltVar4 != null && zArr[78]) {
                iG6 += gl5.a.i(78, ltVar4.computeSize());
            }
            b70 b70Var2 = this.J1;
            if (b70Var2 != null && zArr[79]) {
                iG6 += gl5.a.f(79, b70Var2.f238510d);
            }
            qt qtVar2 = this.K1;
            if (qtVar2 != null && zArr[80]) {
                iG6 += gl5.a.i(80, qtVar2.computeSize());
            }
            z60 z60Var2 = this.L1;
            if (z60Var2 != null && zArr[81]) {
                iG6 += gl5.a.i(81, z60Var2.computeSize());
            }
            a70 a70Var2 = this.M1;
            if (a70Var2 != null && zArr[82]) {
                iG6 += gl5.a.i(82, a70Var2.computeSize());
            }
            pt ptVar2 = this.N1;
            return (ptVar2 == null || !zArr[88]) ? iG6 : iG6 + gl5.a.i(88, ptVar2.computeSize());
        }
        if (i16 == 2) {
            this.f245883f.clear();
            this.f245914z.clear();
            this.L.clear();
            this.R.clear();
            this.f245893p1.clear();
            this.f245903u1.clear();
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
                this.f245881d = aVar3.i(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f245882e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f245883f.add(aVar3.k(iIntValue));
                zArr[3] = true;
                return 0;
            case 4:
                this.f245884g = aVar3.h(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f245885h = aVar3.h(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f245886i = aVar3.h(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f245888m = vt.a(aVar3.h(iIntValue));
                zArr[7] = true;
                return 0;
            case 8:
                this.f245889n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    gt gtVar7 = new gt();
                    if (bArr != null && bArr.length > 0) {
                        gtVar7.parseFrom(bArr);
                    }
                    this.f245890o = gtVar7;
                }
                zArr[9] = true;
                return 0;
            case 10:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    gt gtVar8 = new gt();
                    if (bArr2 != null && bArr2.length > 0) {
                        gtVar8.parseFrom(bArr2);
                    }
                    this.f245891p = gtVar8;
                }
                zArr[10] = true;
                return 0;
            case 11:
                this.f245894q = aVar3.h(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f245896r = aVar3.h(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f245898s = aVar3.h(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f245900t = aVar3.k(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f245902u = aVar3.k(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                this.f245904v = aVar3.k(iIntValue);
                zArr[16] = true;
                return 0;
            case 17:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    ri riVar3 = new ri();
                    if (bArr3 != null && bArr3.length > 0) {
                        riVar3.parseFrom(bArr3);
                    }
                    this.f245906w = riVar3;
                }
                zArr[17] = true;
                return 0;
            case 18:
                this.f245908x = aVar3.k(iIntValue);
                zArr[18] = true;
                return 0;
            case 19:
                this.f245911y = aVar3.h(iIntValue);
                zArr[19] = true;
                return 0;
            case 20:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    ft ftVar = new ft();
                    if (bArr4 != null && bArr4.length > 0) {
                        ftVar.parseFrom(bArr4);
                    }
                    this.f245914z.add(ftVar);
                }
                zArr[20] = true;
                return 0;
            case 21:
                this.A = aVar3.i(iIntValue);
                zArr[21] = true;
                return 0;
            case 22:
                this.B = aVar3.h(iIntValue);
                zArr[22] = true;
                return 0;
            case 23:
                this.C = aVar3.d(iIntValue);
                zArr[23] = true;
                return 0;
            case 24:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    ht htVar3 = new ht();
                    if (bArr5 != null && bArr5.length > 0) {
                        htVar3.parseFrom(bArr5);
                    }
                    this.D = htVar3;
                }
                zArr[24] = true;
                return 0;
            case 25:
                this.E = aVar3.i(iIntValue);
                zArr[25] = true;
                return 0;
            case 26:
                this.F = aVar3.h(iIntValue);
                zArr[26] = true;
                return 0;
            case 27:
                this.G = aVar3.k(iIntValue);
                zArr[27] = true;
                return 0;
            case 28:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i28);
                    ot otVar3 = new ot();
                    if (bArr6 != null && bArr6.length > 0) {
                        otVar3.parseFrom(bArr6);
                    }
                    this.H = otVar3;
                }
                zArr[28] = true;
                return 0;
            case 29:
                this.I = aVar3.k(iIntValue);
                zArr[29] = true;
                return 0;
            case 30:
                this.f245880J = aVar3.k(iIntValue);
                zArr[30] = true;
                return 0;
            case 31:
            case 33:
            case 39:
            case 52:
            case 53:
            case 66:
            case 68:
            case 72:
            case WXMediaMessage.IMediaObject.TYPE_MUSIC_VIDEO /* 76 */:
            case 83:
            case com.tencent.mm.plugin.appbrand.jsapi.picker.l.CTRL_INDEX /* 84 */:
            case com.tencent.mm.plugin.appbrand.jsapi.pay.k2.CTRL_INDEX /* 85 */:
            case com.tencent.mm.plugin.appbrand.jsapi.pay.l.CTRL_INDEX /* 86 */:
            case 87:
            default:
                return -1;
            case 32:
                this.K = aVar3.k(iIntValue);
                zArr[32] = true;
                return 0;
            case 34:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i29);
                    rt rtVar = new rt();
                    if (bArr7 != null && bArr7.length > 0) {
                        rtVar.parseFrom(bArr7);
                    }
                    this.L.add(rtVar);
                }
                zArr[34] = true;
                return 0;
            case 35:
                this.M = aVar3.h(iIntValue);
                zArr[35] = true;
                return 0;
            case 36:
                this.N = aVar3.k(iIntValue);
                zArr[36] = true;
                return 0;
            case 37:
                this.P = aVar3.h(iIntValue);
                zArr[37] = true;
                return 0;
            case 38:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i36 = 0; i36 < size8; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i36);
                    fd0 fd0Var3 = new fd0();
                    if (bArr8 != null && bArr8.length > 0) {
                        fd0Var3.parseFrom(bArr8);
                    }
                    this.Q = fd0Var3;
                }
                zArr[38] = true;
                return 0;
            case 40:
                this.R.add(aVar3.k(iIntValue));
                zArr[40] = true;
                return 0;
            case 41:
                this.S = mt.a(aVar3.h(iIntValue));
                zArr[41] = true;
                return 0;
            case 42:
                this.T = aVar3.h(iIntValue);
                zArr[42] = true;
                return 0;
            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
                this.U = aVar3.h(iIntValue);
                zArr[43] = true;
                return 0;
            case 44:
                this.V = aVar3.h(iIntValue);
                zArr[44] = true;
                return 0;
            case 45:
                int iH2 = aVar3.h(iIntValue);
                this.W = iH2 != 0 ? iH2 != 1 ? iH2 != 2 ? iH2 != 3 ? null : e.ADD_PRODUCT_SHOP_BAG_TYPE_SALE_OUT : e.ADD_PRODUCT_SHOP_BAG_TYPE_SELECT_SKU_PAGE : e.ADD_PRODUCT_SHOP_BAG_TYPE_DIRECT : e.ADD_PRODUCT_SHOP_BAG_TYPE_DISABLE;
                zArr[45] = true;
                return 0;
            case 46:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i37 = 0; i37 < size9; i37++) {
                    byte[] bArr9 = (byte[]) linkedListJ9.get(i37);
                    gt gtVar9 = new gt();
                    if (bArr9 != null && bArr9.length > 0) {
                        gtVar9.parseFrom(bArr9);
                    }
                    this.X = gtVar9;
                }
                zArr[46] = true;
                return 0;
            case 47:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i38 = 0; i38 < size10; i38++) {
                    byte[] bArr10 = (byte[]) linkedListJ10.get(i38);
                    ut utVar3 = new ut();
                    if (bArr10 != null && bArr10.length > 0) {
                        utVar3.parseFrom(bArr10);
                    }
                    this.Y = utVar3;
                }
                zArr[47] = true;
                return 0;
            case 48:
                this.Z = aVar3.h(iIntValue);
                zArr[48] = true;
                return 0;
            case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
                this.f245892p0 = aVar3.k(iIntValue);
                zArr[49] = true;
                return 0;
            case 50:
                LinkedList linkedListJ11 = aVar3.j(iIntValue);
                int size11 = linkedListJ11.size();
                for (int i39 = 0; i39 < size11; i39++) {
                    byte[] bArr11 = (byte[]) linkedListJ11.get(i39);
                    nu nuVar3 = new nu();
                    if (bArr11 != null && bArr11.length > 0) {
                        nuVar3.parseFrom(bArr11);
                    }
                    this.f245909x0 = nuVar3;
                }
                zArr[50] = true;
                return 0;
            case 51:
                LinkedList linkedListJ12 = aVar3.j(iIntValue);
                int size12 = linkedListJ12.size();
                for (int i46 = 0; i46 < size12; i46++) {
                    byte[] bArr12 = (byte[]) linkedListJ12.get(i46);
                    qv qvVar3 = new qv();
                    if (bArr12 != null && bArr12.length > 0) {
                        qvVar3.parseFrom(bArr12);
                    }
                    this.f245912y0 = qvVar3;
                }
                zArr[51] = true;
                return 0;
            case 54:
                LinkedList linkedListJ13 = aVar3.j(iIntValue);
                int size13 = linkedListJ13.size();
                for (int i47 = 0; i47 < size13; i47++) {
                    byte[] bArr13 = (byte[]) linkedListJ13.get(i47);
                    xd xdVar3 = new xd();
                    if (bArr13 != null && bArr13.length > 0) {
                        xdVar3.parseFrom(bArr13);
                    }
                    this.f245887l1 = xdVar3;
                }
                zArr[54] = true;
                return 0;
            case 55:
                LinkedList linkedListJ14 = aVar3.j(iIntValue);
                int size14 = linkedListJ14.size();
                for (int i48 = 0; i48 < size14; i48++) {
                    byte[] bArr14 = (byte[]) linkedListJ14.get(i48);
                    rt rtVar2 = new rt();
                    if (bArr14 != null && bArr14.length > 0) {
                        rtVar2.parseFrom(bArr14);
                    }
                    this.f245893p1.add(rtVar2);
                }
                zArr[55] = true;
                return 0;
            case 56:
                this.f245895q1 = aVar3.k(iIntValue);
                zArr[56] = true;
                return 0;
            case com.tencent.mm.plugin.appbrand.jsapi.pay.s1.CTRL_INDEX /* 57 */:
                this.f245897r1 = aVar3.h(iIntValue);
                zArr[57] = true;
                return 0;
            case 58:
                LinkedList linkedListJ15 = aVar3.j(iIntValue);
                int size15 = linkedListJ15.size();
                for (int i49 = 0; i49 < size15; i49++) {
                    byte[] bArr15 = (byte[]) linkedListJ15.get(i49);
                    bi biVar3 = new bi();
                    if (bArr15 != null && bArr15.length > 0) {
                        biVar3.parseFrom(bArr15);
                    }
                    this.f245899s1 = biVar3;
                }
                zArr[58] = true;
                return 0;
            case com.tencent.mm.plugin.appbrand.jsapi.a9.CTRL_INDEX /* 59 */:
                LinkedList linkedListJ16 = aVar3.j(iIntValue);
                int size16 = linkedListJ16.size();
                for (int i56 = 0; i56 < size16; i56++) {
                    byte[] bArr16 = (byte[]) linkedListJ16.get(i56);
                    dt dtVar3 = new dt();
                    if (bArr16 != null && bArr16.length > 0) {
                        dtVar3.parseFrom(bArr16);
                    }
                    this.f245901t1 = dtVar3;
                }
                zArr[59] = true;
                return 0;
            case 60:
                LinkedList linkedListJ17 = aVar3.j(iIntValue);
                int size17 = linkedListJ17.size();
                for (int i57 = 0; i57 < size17; i57++) {
                    byte[] bArr17 = (byte[]) linkedListJ17.get(i57);
                    st stVar = new st();
                    if (bArr17 != null && bArr17.length > 0) {
                        stVar.parseFrom(bArr17);
                    }
                    this.f245903u1.add(stVar);
                }
                zArr[60] = true;
                return 0;
            case PlayerException.EXCEPTION_TYPE_INITLIB /* 61 */:
                this.f245905v1 = aVar3.h(iIntValue);
                zArr[61] = true;
                return 0;
            case 62:
                this.f245907w1 = aVar3.c(iIntValue);
                zArr[62] = true;
                return 0;
            case 63:
                this.f245910x1 = aVar3.c(iIntValue);
                zArr[63] = true;
                return 0;
            case 64:
                this.f245913y1 = aVar3.h(iIntValue);
                zArr[64] = true;
                return 0;
            case 65:
                LinkedList linkedListJ18 = aVar3.j(iIntValue);
                int size18 = linkedListJ18.size();
                for (int i58 = 0; i58 < size18; i58++) {
                    byte[] bArr18 = (byte[]) linkedListJ18.get(i58);
                    et etVar3 = new et();
                    if (bArr18 != null && bArr18.length > 0) {
                        etVar3.parseFrom(bArr18);
                    }
                    this.f245915z1 = etVar3;
                }
                zArr[65] = true;
                return 0;
            case 67:
                LinkedList linkedListJ19 = aVar3.j(iIntValue);
                int size19 = linkedListJ19.size();
                for (int i59 = 0; i59 < size19; i59++) {
                    byte[] bArr19 = (byte[]) linkedListJ19.get(i59);
                    jt jtVar3 = new jt();
                    if (bArr19 != null && bArr19.length > 0) {
                        jtVar3.parseFrom(bArr19);
                    }
                    this.A1 = jtVar3;
                }
                zArr[67] = true;
                return 0;
            case 69:
                this.B1 = aVar3.c(iIntValue);
                zArr[69] = true;
                return 0;
            case 70:
                this.C1 = aVar3.k(iIntValue);
                zArr[70] = true;
                return 0;
            case 71:
                this.D1 = aVar3.k(iIntValue);
                zArr[71] = true;
                return 0;
            case com.tencent.mm.plugin.appbrand.jsapi.share.h.CTRL_INDEX /* 73 */:
                LinkedList linkedListJ20 = aVar3.j(iIntValue);
                int size20 = linkedListJ20.size();
                for (int i66 = 0; i66 < size20; i66++) {
                    byte[] bArr20 = (byte[]) linkedListJ20.get(i66);
                    nt ntVar3 = new nt();
                    if (bArr20 != null && bArr20.length > 0) {
                        ntVar3.parseFrom(bArr20);
                    }
                    this.E1 = ntVar3;
                }
                zArr[73] = true;
                return 0;
            case 74:
                LinkedList linkedListJ21 = aVar3.j(iIntValue);
                int size21 = linkedListJ21.size();
                for (int i67 = 0; i67 < size21; i67++) {
                    byte[] bArr21 = (byte[]) linkedListJ21.get(i67);
                    mj mjVar3 = new mj();
                    if (bArr21 != null && bArr21.length > 0) {
                        mjVar3.parseFrom(bArr21);
                    }
                    this.F1 = mjVar3;
                }
                zArr[74] = true;
                return 0;
            case 75:
                LinkedList linkedListJ22 = aVar3.j(iIntValue);
                int size22 = linkedListJ22.size();
                for (int i68 = 0; i68 < size22; i68++) {
                    byte[] bArr22 = (byte[]) linkedListJ22.get(i68);
                    kt ktVar3 = new kt();
                    if (bArr22 != null && bArr22.length > 0) {
                        ktVar3.parseFrom(bArr22);
                    }
                    this.G1 = ktVar3;
                }
                zArr[75] = true;
                return 0;
            case TPCodecParamers.TP_PROFILE_H264_MAIN /* 77 */:
                LinkedList linkedListJ23 = aVar3.j(iIntValue);
                int size23 = linkedListJ23.size();
                for (int i69 = 0; i69 < size23; i69++) {
                    byte[] bArr23 = (byte[]) linkedListJ23.get(i69);
                    lt ltVar5 = new lt();
                    if (bArr23 != null && bArr23.length > 0) {
                        ltVar5.parseFrom(bArr23);
                    }
                    this.H1 = ltVar5;
                }
                zArr[77] = true;
                return 0;
            case m51.u.CTRL_INDEX /* 78 */:
                LinkedList linkedListJ24 = aVar3.j(iIntValue);
                int size24 = linkedListJ24.size();
                for (int i76 = 0; i76 < size24; i76++) {
                    byte[] bArr24 = (byte[]) linkedListJ24.get(i76);
                    lt ltVar6 = new lt();
                    if (bArr24 != null && bArr24.length > 0) {
                        ltVar6.parseFrom(bArr24);
                    }
                    this.I1 = ltVar6;
                }
                zArr[78] = true;
                return 0;
            case 79:
                this.J1 = b70.a(aVar3.h(iIntValue));
                zArr[79] = true;
                return 0;
            case 80:
                LinkedList linkedListJ25 = aVar3.j(iIntValue);
                int size25 = linkedListJ25.size();
                for (int i77 = 0; i77 < size25; i77++) {
                    byte[] bArr25 = (byte[]) linkedListJ25.get(i77);
                    qt qtVar3 = new qt();
                    if (bArr25 != null && bArr25.length > 0) {
                        qtVar3.parseFrom(bArr25);
                    }
                    this.K1 = qtVar3;
                }
                zArr[80] = true;
                return 0;
            case 81:
                LinkedList linkedListJ26 = aVar3.j(iIntValue);
                int size26 = linkedListJ26.size();
                for (int i78 = 0; i78 < size26; i78++) {
                    byte[] bArr26 = (byte[]) linkedListJ26.get(i78);
                    z60 z60Var3 = new z60();
                    if (bArr26 != null && bArr26.length > 0) {
                        z60Var3.parseFrom(bArr26);
                    }
                    this.L1 = z60Var3;
                }
                zArr[81] = true;
                return 0;
            case PlayerException.EXCEPTION_TYPE_ERROR_CREATE_JAVA_DATASOURCE /* 82 */:
                LinkedList linkedListJ27 = aVar3.j(iIntValue);
                int size27 = linkedListJ27.size();
                for (int i79 = 0; i79 < size27; i79++) {
                    byte[] bArr27 = (byte[]) linkedListJ27.get(i79);
                    a70 a70Var3 = new a70();
                    if (bArr27 != null && bArr27.length > 0) {
                        a70Var3.parseFrom(bArr27);
                    }
                    this.M1 = a70Var3;
                }
                zArr[82] = true;
                return 0;
            case TPCodecParamers.TP_PROFILE_H264_EXTENDED /* 88 */:
                LinkedList linkedListJ28 = aVar3.j(iIntValue);
                int size28 = linkedListJ28.size();
                for (int i86 = 0; i86 < size28; i86++) {
                    byte[] bArr28 = (byte[]) linkedListJ28.get(i86);
                    pt ptVar3 = new pt();
                    if (bArr28 != null && bArr28.length > 0) {
                        ptVar3.parseFrom(bArr28);
                    }
                    this.N1 = ptVar3;
                }
                zArr[88] = true;
                return 0;
        }
    }
}
