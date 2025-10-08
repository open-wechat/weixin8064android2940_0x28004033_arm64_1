package gf5;

import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.qqmusic.mediaplayer.PlayerException;
import com.tencent.thumbplayer.core.common.TPCodecParamers;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class og extends com.tencent.mm.protobuf.f {
    public long A;
    public ai A1;
    public int B;
    public long B1;
    public String C;
    public long C1;
    public bw D;
    public long D1;
    public int E;
    public long E1;
    public rg F;
    public long F1;
    public int G;
    public long G1;
    public hj H;
    public long H1;
    public ci I;
    public pv I1;

    /* renamed from: J, reason: collision with root package name */
    public String f243034J;
    public oi J1;
    public zg K;
    public cg K1;
    public int L;
    public String L1;
    public long M;
    public jh M1;
    public uv N1;
    public re O1;
    public int P;
    public int P1;
    public int Q;
    public qg Q1;
    public int R;
    public int R1;
    public int S;
    public boolean S1;
    public int T;
    public long T1;
    public f8 U;
    public eh U1;
    public se V1;
    public int W;
    public int X;
    public xf Y;
    public ji Z;

    /* renamed from: d, reason: collision with root package name */
    public long f243035d;

    /* renamed from: e, reason: collision with root package name */
    public int f243036e;

    /* renamed from: f, reason: collision with root package name */
    public int f243037f;

    /* renamed from: g, reason: collision with root package name */
    public String f243038g;

    /* renamed from: h, reason: collision with root package name */
    public int f243039h;

    /* renamed from: i, reason: collision with root package name */
    public int f243040i;

    /* renamed from: l1, reason: collision with root package name */
    public mi f243041l1;

    /* renamed from: m, reason: collision with root package name */
    public int f243042m;

    /* renamed from: n, reason: collision with root package name */
    public bg f243043n;

    /* renamed from: o, reason: collision with root package name */
    public tg f243044o;

    /* renamed from: p, reason: collision with root package name */
    public pi f243045p;

    /* renamed from: p0, reason: collision with root package name */
    public ag f243046p0;

    /* renamed from: p1, reason: collision with root package name */
    public String f243047p1;

    /* renamed from: q, reason: collision with root package name */
    public int f243048q;

    /* renamed from: q1, reason: collision with root package name */
    public fv f243049q1;

    /* renamed from: r, reason: collision with root package name */
    public long f243050r;

    /* renamed from: r1, reason: collision with root package name */
    public long f243051r1;

    /* renamed from: s, reason: collision with root package name */
    public int f243052s;

    /* renamed from: t, reason: collision with root package name */
    public int f243054t;

    /* renamed from: t1, reason: collision with root package name */
    public int f243055t1;

    /* renamed from: u, reason: collision with root package name */
    public long f243056u;

    /* renamed from: u1, reason: collision with root package name */
    public aw f243057u1;

    /* renamed from: v, reason: collision with root package name */
    public fj f243058v;

    /* renamed from: v1, reason: collision with root package name */
    public int f243059v1;

    /* renamed from: w, reason: collision with root package name */
    public int f243060w;

    /* renamed from: w1, reason: collision with root package name */
    public si f243061w1;

    /* renamed from: x, reason: collision with root package name */
    public int f243062x;

    /* renamed from: x0, reason: collision with root package name */
    public String f243063x0;

    /* renamed from: x1, reason: collision with root package name */
    public af f243064x1;

    /* renamed from: y, reason: collision with root package name */
    public String f243065y;

    /* renamed from: y0, reason: collision with root package name */
    public nv f243066y0;

    /* renamed from: y1, reason: collision with root package name */
    public long f243067y1;

    /* renamed from: z, reason: collision with root package name */
    public long f243068z;

    /* renamed from: z1, reason: collision with root package name */
    public nk f243069z1;
    public final LinkedList N = new LinkedList();
    public final LinkedList V = new LinkedList();

    /* renamed from: s1, reason: collision with root package name */
    public final LinkedList f243053s1 = new LinkedList();
    public final boolean[] W1 = new boolean[90];

    static {
        new og();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public og parseFrom(byte[] bArr) {
        return (og) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof og)) {
            return false;
        }
        og ogVar = (og) fVar;
        return oy0.f.a(Long.valueOf(this.f243035d), Long.valueOf(ogVar.f243035d)) && oy0.f.a(Integer.valueOf(this.f243036e), Integer.valueOf(ogVar.f243036e)) && oy0.f.a(Integer.valueOf(this.f243037f), Integer.valueOf(ogVar.f243037f)) && oy0.f.a(this.f243038g, ogVar.f243038g) && oy0.f.a(Integer.valueOf(this.f243039h), Integer.valueOf(ogVar.f243039h)) && oy0.f.a(Integer.valueOf(this.f243040i), Integer.valueOf(ogVar.f243040i)) && oy0.f.a(Integer.valueOf(this.f243042m), Integer.valueOf(ogVar.f243042m)) && oy0.f.a(this.f243043n, ogVar.f243043n) && oy0.f.a(this.f243044o, ogVar.f243044o) && oy0.f.a(this.f243045p, ogVar.f243045p) && oy0.f.a(Integer.valueOf(this.f243048q), Integer.valueOf(ogVar.f243048q)) && oy0.f.a(Long.valueOf(this.f243050r), Long.valueOf(ogVar.f243050r)) && oy0.f.a(Integer.valueOf(this.f243052s), Integer.valueOf(ogVar.f243052s)) && oy0.f.a(Integer.valueOf(this.f243054t), Integer.valueOf(ogVar.f243054t)) && oy0.f.a(Long.valueOf(this.f243056u), Long.valueOf(ogVar.f243056u)) && oy0.f.a(this.f243058v, ogVar.f243058v) && oy0.f.a(Integer.valueOf(this.f243060w), Integer.valueOf(ogVar.f243060w)) && oy0.f.a(Integer.valueOf(this.f243062x), Integer.valueOf(ogVar.f243062x)) && oy0.f.a(this.f243065y, ogVar.f243065y) && oy0.f.a(Long.valueOf(this.f243068z), Long.valueOf(ogVar.f243068z)) && oy0.f.a(Long.valueOf(this.A), Long.valueOf(ogVar.A)) && oy0.f.a(Integer.valueOf(this.B), Integer.valueOf(ogVar.B)) && oy0.f.a(this.C, ogVar.C) && oy0.f.a(this.D, ogVar.D) && oy0.f.a(Integer.valueOf(this.E), Integer.valueOf(ogVar.E)) && oy0.f.a(this.F, ogVar.F) && oy0.f.a(Integer.valueOf(this.G), Integer.valueOf(ogVar.G)) && oy0.f.a(this.H, ogVar.H) && oy0.f.a(this.I, ogVar.I) && oy0.f.a(this.f243034J, ogVar.f243034J) && oy0.f.a(this.K, ogVar.K) && oy0.f.a(Integer.valueOf(this.L), Integer.valueOf(ogVar.L)) && oy0.f.a(Long.valueOf(this.M), Long.valueOf(ogVar.M)) && oy0.f.a(this.N, ogVar.N) && oy0.f.a(Integer.valueOf(this.P), Integer.valueOf(ogVar.P)) && oy0.f.a(Integer.valueOf(this.Q), Integer.valueOf(ogVar.Q)) && oy0.f.a(Integer.valueOf(this.R), Integer.valueOf(ogVar.R)) && oy0.f.a(Integer.valueOf(this.S), Integer.valueOf(ogVar.S)) && oy0.f.a(Integer.valueOf(this.T), Integer.valueOf(ogVar.T)) && oy0.f.a(this.U, ogVar.U) && oy0.f.a(this.V, ogVar.V) && oy0.f.a(Integer.valueOf(this.W), Integer.valueOf(ogVar.W)) && oy0.f.a(Integer.valueOf(this.X), Integer.valueOf(ogVar.X)) && oy0.f.a(this.Y, ogVar.Y) && oy0.f.a(this.Z, ogVar.Z) && oy0.f.a(this.f243046p0, ogVar.f243046p0) && oy0.f.a(this.f243063x0, ogVar.f243063x0) && oy0.f.a(this.f243066y0, ogVar.f243066y0) && oy0.f.a(this.f243041l1, ogVar.f243041l1) && oy0.f.a(this.f243047p1, ogVar.f243047p1) && oy0.f.a(this.f243049q1, ogVar.f243049q1) && oy0.f.a(Long.valueOf(this.f243051r1), Long.valueOf(ogVar.f243051r1)) && oy0.f.a(this.f243053s1, ogVar.f243053s1) && oy0.f.a(Integer.valueOf(this.f243055t1), Integer.valueOf(ogVar.f243055t1)) && oy0.f.a(this.f243057u1, ogVar.f243057u1) && oy0.f.a(Integer.valueOf(this.f243059v1), Integer.valueOf(ogVar.f243059v1)) && oy0.f.a(this.f243061w1, ogVar.f243061w1) && oy0.f.a(this.f243064x1, ogVar.f243064x1) && oy0.f.a(Long.valueOf(this.f243067y1), Long.valueOf(ogVar.f243067y1)) && oy0.f.a(this.f243069z1, ogVar.f243069z1) && oy0.f.a(this.A1, ogVar.A1) && oy0.f.a(Long.valueOf(this.B1), Long.valueOf(ogVar.B1)) && oy0.f.a(Long.valueOf(this.C1), Long.valueOf(ogVar.C1)) && oy0.f.a(Long.valueOf(this.D1), Long.valueOf(ogVar.D1)) && oy0.f.a(Long.valueOf(this.E1), Long.valueOf(ogVar.E1)) && oy0.f.a(Long.valueOf(this.F1), Long.valueOf(ogVar.F1)) && oy0.f.a(Long.valueOf(this.G1), Long.valueOf(ogVar.G1)) && oy0.f.a(Long.valueOf(this.H1), Long.valueOf(ogVar.H1)) && oy0.f.a(this.I1, ogVar.I1) && oy0.f.a(this.J1, ogVar.J1) && oy0.f.a(this.K1, ogVar.K1) && oy0.f.a(this.L1, ogVar.L1) && oy0.f.a(this.M1, ogVar.M1) && oy0.f.a(this.N1, ogVar.N1) && oy0.f.a(this.O1, ogVar.O1) && oy0.f.a(Integer.valueOf(this.P1), Integer.valueOf(ogVar.P1)) && oy0.f.a(this.Q1, ogVar.Q1) && oy0.f.a(Integer.valueOf(this.R1), Integer.valueOf(ogVar.R1)) && oy0.f.a(Boolean.valueOf(this.S1), Boolean.valueOf(ogVar.S1)) && oy0.f.a(Long.valueOf(this.T1), Long.valueOf(ogVar.T1)) && oy0.f.a(this.U1, ogVar.U1) && oy0.f.a(this.V1, ogVar.V1);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new og();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.W1;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f243035d);
            }
            if (zArr[2]) {
                aVar.f(2, this.f243036e);
            }
            if (zArr[3]) {
                aVar.f(3, this.f243037f);
            }
            String str = this.f243038g;
            if (str != null && zArr[4]) {
                aVar.j(4, str);
            }
            if (zArr[5]) {
                aVar.f(5, this.f243039h);
            }
            if (zArr[6]) {
                aVar.f(6, this.f243040i);
            }
            if (zArr[7]) {
                aVar.f(7, this.f243042m);
            }
            bg bgVar = this.f243043n;
            if (bgVar != null && zArr[8]) {
                aVar.i(8, bgVar.computeSize());
                this.f243043n.writeFields(aVar);
            }
            tg tgVar = this.f243044o;
            if (tgVar != null && zArr[9]) {
                aVar.i(9, tgVar.computeSize());
                this.f243044o.writeFields(aVar);
            }
            pi piVar = this.f243045p;
            if (piVar != null && zArr[10]) {
                aVar.i(10, piVar.computeSize());
                this.f243045p.writeFields(aVar);
            }
            if (zArr[11]) {
                aVar.f(11, this.f243048q);
            }
            if (zArr[12]) {
                aVar.h(12, this.f243050r);
            }
            if (zArr[13]) {
                aVar.f(13, this.f243052s);
            }
            if (zArr[14]) {
                aVar.f(14, this.f243054t);
            }
            if (zArr[15]) {
                aVar.h(15, this.f243056u);
            }
            fj fjVar = this.f243058v;
            if (fjVar != null && zArr[16]) {
                aVar.i(16, fjVar.computeSize());
                this.f243058v.writeFields(aVar);
            }
            if (zArr[17]) {
                aVar.f(17, this.f243060w);
            }
            if (zArr[18]) {
                aVar.f(18, this.f243062x);
            }
            String str2 = this.f243065y;
            if (str2 != null && zArr[19]) {
                aVar.j(19, str2);
            }
            if (zArr[20]) {
                aVar.h(20, this.f243068z);
            }
            if (zArr[21]) {
                aVar.h(21, this.A);
            }
            if (zArr[22]) {
                aVar.f(22, this.B);
            }
            String str3 = this.C;
            if (str3 != null && zArr[23]) {
                aVar.j(23, str3);
            }
            bw bwVar = this.D;
            if (bwVar != null && zArr[24]) {
                aVar.i(24, bwVar.computeSize());
                this.D.writeFields(aVar);
            }
            if (zArr[25]) {
                aVar.f(25, this.E);
            }
            rg rgVar = this.F;
            if (rgVar != null && zArr[26]) {
                aVar.i(26, rgVar.computeSize());
                this.F.writeFields(aVar);
            }
            if (zArr[27]) {
                aVar.f(27, this.G);
            }
            hj hjVar = this.H;
            if (hjVar != null && zArr[28]) {
                aVar.i(28, hjVar.computeSize());
                this.H.writeFields(aVar);
            }
            ci ciVar = this.I;
            if (ciVar != null && zArr[29]) {
                aVar.i(29, ciVar.computeSize());
                this.I.writeFields(aVar);
            }
            String str4 = this.f243034J;
            if (str4 != null && zArr[30]) {
                aVar.j(30, str4);
            }
            zg zgVar = this.K;
            if (zgVar != null && zArr[31]) {
                aVar.i(31, zgVar.computeSize());
                this.K.writeFields(aVar);
            }
            if (zArr[32]) {
                aVar.f(32, this.L);
            }
            if (zArr[33]) {
                aVar.h(33, this.M);
            }
            aVar.g(34, 2, this.N);
            if (zArr[35]) {
                aVar.f(35, this.P);
            }
            if (zArr[36]) {
                aVar.f(36, this.Q);
            }
            if (zArr[37]) {
                aVar.f(37, this.R);
            }
            if (zArr[38]) {
                aVar.f(38, this.S);
            }
            if (zArr[39]) {
                aVar.f(39, this.T);
            }
            f8 f8Var = this.U;
            if (f8Var != null && zArr[41]) {
                aVar.i(41, f8Var.computeSize());
                this.U.writeFields(aVar);
            }
            aVar.g(42, 1, this.V);
            if (zArr[43]) {
                aVar.f(43, this.W);
            }
            if (zArr[44]) {
                aVar.f(44, this.X);
            }
            xf xfVar = this.Y;
            if (xfVar != null && zArr[46]) {
                aVar.i(46, xfVar.computeSize());
                this.Y.writeFields(aVar);
            }
            ji jiVar = this.Z;
            if (jiVar != null && zArr[47]) {
                aVar.i(47, jiVar.computeSize());
                this.Z.writeFields(aVar);
            }
            ag agVar = this.f243046p0;
            if (agVar != null && zArr[48]) {
                aVar.i(48, agVar.computeSize());
                this.f243046p0.writeFields(aVar);
            }
            String str5 = this.f243063x0;
            if (str5 != null && zArr[49]) {
                aVar.j(49, str5);
            }
            nv nvVar = this.f243066y0;
            if (nvVar != null && zArr[50]) {
                aVar.i(50, nvVar.computeSize());
                this.f243066y0.writeFields(aVar);
            }
            mi miVar = this.f243041l1;
            if (miVar != null && zArr[51]) {
                aVar.i(51, miVar.computeSize());
                this.f243041l1.writeFields(aVar);
            }
            String str6 = this.f243047p1;
            if (str6 != null && zArr[52]) {
                aVar.j(52, str6);
            }
            fv fvVar = this.f243049q1;
            if (fvVar != null && zArr[53]) {
                aVar.i(53, fvVar.computeSize());
                this.f243049q1.writeFields(aVar);
            }
            if (zArr[54]) {
                aVar.h(54, this.f243051r1);
            }
            aVar.g(55, 8, this.f243053s1);
            if (zArr[56]) {
                aVar.f(56, this.f243055t1);
            }
            aw awVar = this.f243057u1;
            if (awVar != null && zArr[59]) {
                aVar.i(59, awVar.computeSize());
                this.f243057u1.writeFields(aVar);
            }
            if (zArr[60]) {
                aVar.f(60, this.f243059v1);
            }
            si siVar = this.f243061w1;
            if (siVar != null && zArr[61]) {
                aVar.i(61, siVar.computeSize());
                this.f243061w1.writeFields(aVar);
            }
            af afVar = this.f243064x1;
            if (afVar != null && zArr[62]) {
                aVar.i(62, afVar.computeSize());
                this.f243064x1.writeFields(aVar);
            }
            if (zArr[63]) {
                aVar.h(63, this.f243067y1);
            }
            nk nkVar = this.f243069z1;
            if (nkVar != null && zArr[65]) {
                aVar.i(65, nkVar.computeSize());
                this.f243069z1.writeFields(aVar);
            }
            ai aiVar = this.A1;
            if (aiVar != null && zArr[66]) {
                aVar.i(66, aiVar.computeSize());
                this.A1.writeFields(aVar);
            }
            if (zArr[67]) {
                aVar.h(67, this.B1);
            }
            if (zArr[68]) {
                aVar.h(68, this.C1);
            }
            if (zArr[69]) {
                aVar.h(69, this.D1);
            }
            if (zArr[70]) {
                aVar.h(70, this.E1);
            }
            if (zArr[71]) {
                aVar.h(71, this.F1);
            }
            if (zArr[72]) {
                aVar.h(72, this.G1);
            }
            if (zArr[73]) {
                aVar.h(73, this.H1);
            }
            pv pvVar = this.I1;
            if (pvVar != null && zArr[74]) {
                aVar.i(74, pvVar.computeSize());
                this.I1.writeFields(aVar);
            }
            oi oiVar = this.J1;
            if (oiVar != null && zArr[75]) {
                aVar.i(75, oiVar.computeSize());
                this.J1.writeFields(aVar);
            }
            cg cgVar = this.K1;
            if (cgVar != null && zArr[77]) {
                aVar.i(77, cgVar.computeSize());
                this.K1.writeFields(aVar);
            }
            String str7 = this.L1;
            if (str7 != null && zArr[78]) {
                aVar.j(78, str7);
            }
            jh jhVar = this.M1;
            if (jhVar != null && zArr[79]) {
                aVar.i(79, jhVar.computeSize());
                this.M1.writeFields(aVar);
            }
            uv uvVar = this.N1;
            if (uvVar != null && zArr[80]) {
                aVar.i(80, uvVar.computeSize());
                this.N1.writeFields(aVar);
            }
            re reVar = this.O1;
            if (reVar != null && zArr[81]) {
                aVar.i(81, reVar.computeSize());
                this.O1.writeFields(aVar);
            }
            if (zArr[82]) {
                aVar.f(82, this.P1);
            }
            qg qgVar = this.Q1;
            if (qgVar != null && zArr[83]) {
                aVar.i(83, qgVar.computeSize());
                this.Q1.writeFields(aVar);
            }
            if (zArr[84]) {
                aVar.f(84, this.R1);
            }
            if (zArr[85]) {
                aVar.a(85, this.S1);
            }
            if (zArr[86]) {
                aVar.h(86, this.T1);
            }
            eh ehVar = this.U1;
            if (ehVar != null && zArr[88]) {
                aVar.i(88, ehVar.computeSize());
                this.U1.writeFields(aVar);
            }
            se seVar = this.V1;
            if (seVar != null && zArr[89]) {
                aVar.i(89, seVar.computeSize());
                this.V1.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? gl5.a.h(1, this.f243035d) + 0 : 0;
            if (zArr[2]) {
                iH += gl5.a.f(2, this.f243036e);
            }
            if (zArr[3]) {
                iH += gl5.a.f(3, this.f243037f);
            }
            String str8 = this.f243038g;
            if (str8 != null && zArr[4]) {
                iH += gl5.a.j(4, str8);
            }
            if (zArr[5]) {
                iH += gl5.a.f(5, this.f243039h);
            }
            if (zArr[6]) {
                iH += gl5.a.f(6, this.f243040i);
            }
            if (zArr[7]) {
                iH += gl5.a.f(7, this.f243042m);
            }
            bg bgVar2 = this.f243043n;
            if (bgVar2 != null && zArr[8]) {
                iH += gl5.a.i(8, bgVar2.computeSize());
            }
            tg tgVar2 = this.f243044o;
            if (tgVar2 != null && zArr[9]) {
                iH += gl5.a.i(9, tgVar2.computeSize());
            }
            pi piVar2 = this.f243045p;
            if (piVar2 != null && zArr[10]) {
                iH += gl5.a.i(10, piVar2.computeSize());
            }
            if (zArr[11]) {
                iH += gl5.a.f(11, this.f243048q);
            }
            if (zArr[12]) {
                iH += gl5.a.h(12, this.f243050r);
            }
            if (zArr[13]) {
                iH += gl5.a.f(13, this.f243052s);
            }
            if (zArr[14]) {
                iH += gl5.a.f(14, this.f243054t);
            }
            if (zArr[15]) {
                iH += gl5.a.h(15, this.f243056u);
            }
            fj fjVar2 = this.f243058v;
            if (fjVar2 != null && zArr[16]) {
                iH += gl5.a.i(16, fjVar2.computeSize());
            }
            if (zArr[17]) {
                iH += gl5.a.f(17, this.f243060w);
            }
            if (zArr[18]) {
                iH += gl5.a.f(18, this.f243062x);
            }
            String str9 = this.f243065y;
            if (str9 != null && zArr[19]) {
                iH += gl5.a.j(19, str9);
            }
            if (zArr[20]) {
                iH += gl5.a.h(20, this.f243068z);
            }
            if (zArr[21]) {
                iH += gl5.a.h(21, this.A);
            }
            if (zArr[22]) {
                iH += gl5.a.f(22, this.B);
            }
            String str10 = this.C;
            if (str10 != null && zArr[23]) {
                iH += gl5.a.j(23, str10);
            }
            bw bwVar2 = this.D;
            if (bwVar2 != null && zArr[24]) {
                iH += gl5.a.i(24, bwVar2.computeSize());
            }
            if (zArr[25]) {
                iH += gl5.a.f(25, this.E);
            }
            rg rgVar2 = this.F;
            if (rgVar2 != null && zArr[26]) {
                iH += gl5.a.i(26, rgVar2.computeSize());
            }
            if (zArr[27]) {
                iH += gl5.a.f(27, this.G);
            }
            hj hjVar2 = this.H;
            if (hjVar2 != null && zArr[28]) {
                iH += gl5.a.i(28, hjVar2.computeSize());
            }
            ci ciVar2 = this.I;
            if (ciVar2 != null && zArr[29]) {
                iH += gl5.a.i(29, ciVar2.computeSize());
            }
            String str11 = this.f243034J;
            if (str11 != null && zArr[30]) {
                iH += gl5.a.j(30, str11);
            }
            zg zgVar2 = this.K;
            if (zgVar2 != null && zArr[31]) {
                iH += gl5.a.i(31, zgVar2.computeSize());
            }
            if (zArr[32]) {
                iH += gl5.a.f(32, this.L);
            }
            if (zArr[33]) {
                iH += gl5.a.h(33, this.M);
            }
            int iG = iH + gl5.a.g(34, 2, this.N);
            if (zArr[35]) {
                iG += gl5.a.f(35, this.P);
            }
            if (zArr[36]) {
                iG += gl5.a.f(36, this.Q);
            }
            if (zArr[37]) {
                iG += gl5.a.f(37, this.R);
            }
            if (zArr[38]) {
                iG += gl5.a.f(38, this.S);
            }
            if (zArr[39]) {
                iG += gl5.a.f(39, this.T);
            }
            f8 f8Var2 = this.U;
            if (f8Var2 != null && zArr[41]) {
                iG += gl5.a.i(41, f8Var2.computeSize());
            }
            int iG2 = iG + gl5.a.g(42, 1, this.V);
            if (zArr[43]) {
                iG2 += gl5.a.f(43, this.W);
            }
            if (zArr[44]) {
                iG2 += gl5.a.f(44, this.X);
            }
            xf xfVar2 = this.Y;
            if (xfVar2 != null && zArr[46]) {
                iG2 += gl5.a.i(46, xfVar2.computeSize());
            }
            ji jiVar2 = this.Z;
            if (jiVar2 != null && zArr[47]) {
                iG2 += gl5.a.i(47, jiVar2.computeSize());
            }
            ag agVar2 = this.f243046p0;
            if (agVar2 != null && zArr[48]) {
                iG2 += gl5.a.i(48, agVar2.computeSize());
            }
            String str12 = this.f243063x0;
            if (str12 != null && zArr[49]) {
                iG2 += gl5.a.j(49, str12);
            }
            nv nvVar2 = this.f243066y0;
            if (nvVar2 != null && zArr[50]) {
                iG2 += gl5.a.i(50, nvVar2.computeSize());
            }
            mi miVar2 = this.f243041l1;
            if (miVar2 != null && zArr[51]) {
                iG2 += gl5.a.i(51, miVar2.computeSize());
            }
            String str13 = this.f243047p1;
            if (str13 != null && zArr[52]) {
                iG2 += gl5.a.j(52, str13);
            }
            fv fvVar2 = this.f243049q1;
            if (fvVar2 != null && zArr[53]) {
                iG2 += gl5.a.i(53, fvVar2.computeSize());
            }
            if (zArr[54]) {
                iG2 += gl5.a.h(54, this.f243051r1);
            }
            int iG3 = iG2 + gl5.a.g(55, 8, this.f243053s1);
            if (zArr[56]) {
                iG3 += gl5.a.f(56, this.f243055t1);
            }
            aw awVar2 = this.f243057u1;
            if (awVar2 != null && zArr[59]) {
                iG3 += gl5.a.i(59, awVar2.computeSize());
            }
            if (zArr[60]) {
                iG3 += gl5.a.f(60, this.f243059v1);
            }
            si siVar2 = this.f243061w1;
            if (siVar2 != null && zArr[61]) {
                iG3 += gl5.a.i(61, siVar2.computeSize());
            }
            af afVar2 = this.f243064x1;
            if (afVar2 != null && zArr[62]) {
                iG3 += gl5.a.i(62, afVar2.computeSize());
            }
            if (zArr[63]) {
                iG3 += gl5.a.h(63, this.f243067y1);
            }
            nk nkVar2 = this.f243069z1;
            if (nkVar2 != null && zArr[65]) {
                iG3 += gl5.a.i(65, nkVar2.computeSize());
            }
            ai aiVar2 = this.A1;
            if (aiVar2 != null && zArr[66]) {
                iG3 += gl5.a.i(66, aiVar2.computeSize());
            }
            if (zArr[67]) {
                iG3 += gl5.a.h(67, this.B1);
            }
            if (zArr[68]) {
                iG3 += gl5.a.h(68, this.C1);
            }
            if (zArr[69]) {
                iG3 += gl5.a.h(69, this.D1);
            }
            if (zArr[70]) {
                iG3 += gl5.a.h(70, this.E1);
            }
            if (zArr[71]) {
                iG3 += gl5.a.h(71, this.F1);
            }
            if (zArr[72]) {
                iG3 += gl5.a.h(72, this.G1);
            }
            if (zArr[73]) {
                iG3 += gl5.a.h(73, this.H1);
            }
            pv pvVar2 = this.I1;
            if (pvVar2 != null && zArr[74]) {
                iG3 += gl5.a.i(74, pvVar2.computeSize());
            }
            oi oiVar2 = this.J1;
            if (oiVar2 != null && zArr[75]) {
                iG3 += gl5.a.i(75, oiVar2.computeSize());
            }
            cg cgVar2 = this.K1;
            if (cgVar2 != null && zArr[77]) {
                iG3 += gl5.a.i(77, cgVar2.computeSize());
            }
            String str14 = this.L1;
            if (str14 != null && zArr[78]) {
                iG3 += gl5.a.j(78, str14);
            }
            jh jhVar2 = this.M1;
            if (jhVar2 != null && zArr[79]) {
                iG3 += gl5.a.i(79, jhVar2.computeSize());
            }
            uv uvVar2 = this.N1;
            if (uvVar2 != null && zArr[80]) {
                iG3 += gl5.a.i(80, uvVar2.computeSize());
            }
            re reVar2 = this.O1;
            if (reVar2 != null && zArr[81]) {
                iG3 += gl5.a.i(81, reVar2.computeSize());
            }
            if (zArr[82]) {
                iG3 += gl5.a.f(82, this.P1);
            }
            qg qgVar2 = this.Q1;
            if (qgVar2 != null && zArr[83]) {
                iG3 += gl5.a.i(83, qgVar2.computeSize());
            }
            if (zArr[84]) {
                iG3 += gl5.a.f(84, this.R1);
            }
            if (zArr[85]) {
                iG3 += gl5.a.a(85, this.S1);
            }
            if (zArr[86]) {
                iG3 += gl5.a.h(86, this.T1);
            }
            eh ehVar2 = this.U1;
            if (ehVar2 != null && zArr[88]) {
                iG3 += gl5.a.i(88, ehVar2.computeSize());
            }
            se seVar2 = this.V1;
            return (seVar2 == null || !zArr[89]) ? iG3 : iG3 + gl5.a.i(89, seVar2.computeSize());
        }
        if (i16 == 2) {
            this.N.clear();
            this.V.clear();
            this.f243053s1.clear();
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
                this.f243035d = aVar3.i(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f243036e = aVar3.h(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f243037f = aVar3.h(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f243038g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f243039h = aVar3.h(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f243040i = aVar3.h(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f243042m = aVar3.h(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    bg bgVar3 = new bg();
                    if (bArr != null && bArr.length > 0) {
                        bgVar3.parseFrom(bArr);
                    }
                    this.f243043n = bgVar3;
                }
                zArr[8] = true;
                return 0;
            case 9:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    tg tgVar3 = new tg();
                    if (bArr2 != null && bArr2.length > 0) {
                        tgVar3.parseFrom(bArr2);
                    }
                    this.f243044o = tgVar3;
                }
                zArr[9] = true;
                return 0;
            case 10:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    pi piVar3 = new pi();
                    if (bArr3 != null && bArr3.length > 0) {
                        piVar3.parseFrom(bArr3);
                    }
                    this.f243045p = piVar3;
                }
                zArr[10] = true;
                return 0;
            case 11:
                this.f243048q = aVar3.h(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f243050r = aVar3.i(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f243052s = aVar3.h(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f243054t = aVar3.h(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f243056u = aVar3.i(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    fj fjVar3 = new fj();
                    if (bArr4 != null && bArr4.length > 0) {
                        fjVar3.parseFrom(bArr4);
                    }
                    this.f243058v = fjVar3;
                }
                zArr[16] = true;
                return 0;
            case 17:
                this.f243060w = aVar3.h(iIntValue);
                zArr[17] = true;
                return 0;
            case 18:
                this.f243062x = aVar3.h(iIntValue);
                zArr[18] = true;
                return 0;
            case 19:
                this.f243065y = aVar3.k(iIntValue);
                zArr[19] = true;
                return 0;
            case 20:
                this.f243068z = aVar3.i(iIntValue);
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
                this.C = aVar3.k(iIntValue);
                zArr[23] = true;
                return 0;
            case 24:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    bw bwVar3 = new bw();
                    if (bArr5 != null && bArr5.length > 0) {
                        bwVar3.parseFrom(bArr5);
                    }
                    this.D = bwVar3;
                }
                zArr[24] = true;
                return 0;
            case 25:
                this.E = aVar3.h(iIntValue);
                zArr[25] = true;
                return 0;
            case 26:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i28);
                    rg rgVar3 = new rg();
                    if (bArr6 != null && bArr6.length > 0) {
                        rgVar3.parseFrom(bArr6);
                    }
                    this.F = rgVar3;
                }
                zArr[26] = true;
                return 0;
            case 27:
                this.G = aVar3.h(iIntValue);
                zArr[27] = true;
                return 0;
            case 28:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i29);
                    hj hjVar3 = new hj();
                    if (bArr7 != null && bArr7.length > 0) {
                        hjVar3.parseFrom(bArr7);
                    }
                    this.H = hjVar3;
                }
                zArr[28] = true;
                return 0;
            case 29:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i36 = 0; i36 < size8; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i36);
                    ci ciVar3 = new ci();
                    if (bArr8 != null && bArr8.length > 0) {
                        ciVar3.parseFrom(bArr8);
                    }
                    this.I = ciVar3;
                }
                zArr[29] = true;
                return 0;
            case 30:
                this.f243034J = aVar3.k(iIntValue);
                zArr[30] = true;
                return 0;
            case 31:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i37 = 0; i37 < size9; i37++) {
                    byte[] bArr9 = (byte[]) linkedListJ9.get(i37);
                    zg zgVar3 = new zg();
                    if (bArr9 != null && bArr9.length > 0) {
                        zgVar3.parseFrom(bArr9);
                    }
                    this.K = zgVar3;
                }
                zArr[31] = true;
                return 0;
            case 32:
                this.L = aVar3.h(iIntValue);
                zArr[32] = true;
                return 0;
            case 33:
                this.M = aVar3.i(iIntValue);
                zArr[33] = true;
                return 0;
            case 34:
                this.N.add(Integer.valueOf(aVar3.h(iIntValue)));
                zArr[34] = true;
                return 0;
            case 35:
                this.P = aVar3.h(iIntValue);
                zArr[35] = true;
                return 0;
            case 36:
                this.Q = aVar3.h(iIntValue);
                zArr[36] = true;
                return 0;
            case 37:
                this.R = aVar3.h(iIntValue);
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
            case 45:
            case com.tencent.mm.plugin.appbrand.jsapi.pay.s1.CTRL_INDEX /* 57 */:
            case 58:
            case 64:
            case WXMediaMessage.IMediaObject.TYPE_MUSIC_VIDEO /* 76 */:
            case 87:
            default:
                return -1;
            case 41:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i38 = 0; i38 < size10; i38++) {
                    byte[] bArr10 = (byte[]) linkedListJ10.get(i38);
                    f8 f8Var3 = new f8();
                    if (bArr10 != null && bArr10.length > 0) {
                        f8Var3.parseFrom(bArr10);
                    }
                    this.U = f8Var3;
                }
                zArr[41] = true;
                return 0;
            case 42:
                this.V.add(aVar3.k(iIntValue));
                zArr[42] = true;
                return 0;
            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
                this.W = aVar3.h(iIntValue);
                zArr[43] = true;
                return 0;
            case 44:
                this.X = aVar3.h(iIntValue);
                zArr[44] = true;
                return 0;
            case 46:
                LinkedList linkedListJ11 = aVar3.j(iIntValue);
                int size11 = linkedListJ11.size();
                for (int i39 = 0; i39 < size11; i39++) {
                    byte[] bArr11 = (byte[]) linkedListJ11.get(i39);
                    xf xfVar3 = new xf();
                    if (bArr11 != null && bArr11.length > 0) {
                        xfVar3.parseFrom(bArr11);
                    }
                    this.Y = xfVar3;
                }
                zArr[46] = true;
                return 0;
            case 47:
                LinkedList linkedListJ12 = aVar3.j(iIntValue);
                int size12 = linkedListJ12.size();
                for (int i46 = 0; i46 < size12; i46++) {
                    byte[] bArr12 = (byte[]) linkedListJ12.get(i46);
                    ji jiVar3 = new ji();
                    if (bArr12 != null && bArr12.length > 0) {
                        jiVar3.parseFrom(bArr12);
                    }
                    this.Z = jiVar3;
                }
                zArr[47] = true;
                return 0;
            case 48:
                LinkedList linkedListJ13 = aVar3.j(iIntValue);
                int size13 = linkedListJ13.size();
                for (int i47 = 0; i47 < size13; i47++) {
                    byte[] bArr13 = (byte[]) linkedListJ13.get(i47);
                    ag agVar3 = new ag();
                    if (bArr13 != null && bArr13.length > 0) {
                        agVar3.parseFrom(bArr13);
                    }
                    this.f243046p0 = agVar3;
                }
                zArr[48] = true;
                return 0;
            case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
                this.f243063x0 = aVar3.k(iIntValue);
                zArr[49] = true;
                return 0;
            case 50:
                LinkedList linkedListJ14 = aVar3.j(iIntValue);
                int size14 = linkedListJ14.size();
                for (int i48 = 0; i48 < size14; i48++) {
                    byte[] bArr14 = (byte[]) linkedListJ14.get(i48);
                    nv nvVar3 = new nv();
                    if (bArr14 != null && bArr14.length > 0) {
                        nvVar3.parseFrom(bArr14);
                    }
                    this.f243066y0 = nvVar3;
                }
                zArr[50] = true;
                return 0;
            case 51:
                LinkedList linkedListJ15 = aVar3.j(iIntValue);
                int size15 = linkedListJ15.size();
                for (int i49 = 0; i49 < size15; i49++) {
                    byte[] bArr15 = (byte[]) linkedListJ15.get(i49);
                    mi miVar3 = new mi();
                    if (bArr15 != null && bArr15.length > 0) {
                        miVar3.parseFrom(bArr15);
                    }
                    this.f243041l1 = miVar3;
                }
                zArr[51] = true;
                return 0;
            case 52:
                this.f243047p1 = aVar3.k(iIntValue);
                zArr[52] = true;
                return 0;
            case 53:
                LinkedList linkedListJ16 = aVar3.j(iIntValue);
                int size16 = linkedListJ16.size();
                for (int i56 = 0; i56 < size16; i56++) {
                    byte[] bArr16 = (byte[]) linkedListJ16.get(i56);
                    fv fvVar3 = new fv();
                    if (bArr16 != null && bArr16.length > 0) {
                        fvVar3.parseFrom(bArr16);
                    }
                    this.f243049q1 = fvVar3;
                }
                zArr[53] = true;
                return 0;
            case 54:
                this.f243051r1 = aVar3.i(iIntValue);
                zArr[54] = true;
                return 0;
            case 55:
                LinkedList linkedListJ17 = aVar3.j(iIntValue);
                int size17 = linkedListJ17.size();
                for (int i57 = 0; i57 < size17; i57++) {
                    byte[] bArr17 = (byte[]) linkedListJ17.get(i57);
                    jj jjVar = new jj();
                    if (bArr17 != null && bArr17.length > 0) {
                        jjVar.parseFrom(bArr17);
                    }
                    this.f243053s1.add(jjVar);
                }
                zArr[55] = true;
                return 0;
            case 56:
                this.f243055t1 = aVar3.h(iIntValue);
                zArr[56] = true;
                return 0;
            case com.tencent.mm.plugin.appbrand.jsapi.a9.CTRL_INDEX /* 59 */:
                LinkedList linkedListJ18 = aVar3.j(iIntValue);
                int size18 = linkedListJ18.size();
                for (int i58 = 0; i58 < size18; i58++) {
                    byte[] bArr18 = (byte[]) linkedListJ18.get(i58);
                    aw awVar3 = new aw();
                    if (bArr18 != null && bArr18.length > 0) {
                        awVar3.parseFrom(bArr18);
                    }
                    this.f243057u1 = awVar3;
                }
                zArr[59] = true;
                return 0;
            case 60:
                this.f243059v1 = aVar3.h(iIntValue);
                zArr[60] = true;
                return 0;
            case PlayerException.EXCEPTION_TYPE_INITLIB /* 61 */:
                LinkedList linkedListJ19 = aVar3.j(iIntValue);
                int size19 = linkedListJ19.size();
                for (int i59 = 0; i59 < size19; i59++) {
                    byte[] bArr19 = (byte[]) linkedListJ19.get(i59);
                    si siVar3 = new si();
                    if (bArr19 != null && bArr19.length > 0) {
                        siVar3.parseFrom(bArr19);
                    }
                    this.f243061w1 = siVar3;
                }
                zArr[61] = true;
                return 0;
            case 62:
                LinkedList linkedListJ20 = aVar3.j(iIntValue);
                int size20 = linkedListJ20.size();
                for (int i66 = 0; i66 < size20; i66++) {
                    byte[] bArr20 = (byte[]) linkedListJ20.get(i66);
                    af afVar3 = new af();
                    if (bArr20 != null && bArr20.length > 0) {
                        afVar3.parseFrom(bArr20);
                    }
                    this.f243064x1 = afVar3;
                }
                zArr[62] = true;
                return 0;
            case 63:
                this.f243067y1 = aVar3.i(iIntValue);
                zArr[63] = true;
                return 0;
            case 65:
                LinkedList linkedListJ21 = aVar3.j(iIntValue);
                int size21 = linkedListJ21.size();
                for (int i67 = 0; i67 < size21; i67++) {
                    byte[] bArr21 = (byte[]) linkedListJ21.get(i67);
                    nk nkVar3 = new nk();
                    if (bArr21 != null && bArr21.length > 0) {
                        nkVar3.parseFrom(bArr21);
                    }
                    this.f243069z1 = nkVar3;
                }
                zArr[65] = true;
                return 0;
            case 66:
                LinkedList linkedListJ22 = aVar3.j(iIntValue);
                int size22 = linkedListJ22.size();
                for (int i68 = 0; i68 < size22; i68++) {
                    byte[] bArr22 = (byte[]) linkedListJ22.get(i68);
                    ai aiVar3 = new ai();
                    if (bArr22 != null && bArr22.length > 0) {
                        aiVar3.parseFrom(bArr22);
                    }
                    this.A1 = aiVar3;
                }
                zArr[66] = true;
                return 0;
            case 67:
                this.B1 = aVar3.i(iIntValue);
                zArr[67] = true;
                return 0;
            case 68:
                this.C1 = aVar3.i(iIntValue);
                zArr[68] = true;
                return 0;
            case 69:
                this.D1 = aVar3.i(iIntValue);
                zArr[69] = true;
                return 0;
            case 70:
                this.E1 = aVar3.i(iIntValue);
                zArr[70] = true;
                return 0;
            case 71:
                this.F1 = aVar3.i(iIntValue);
                zArr[71] = true;
                return 0;
            case 72:
                this.G1 = aVar3.i(iIntValue);
                zArr[72] = true;
                return 0;
            case com.tencent.mm.plugin.appbrand.jsapi.share.h.CTRL_INDEX /* 73 */:
                this.H1 = aVar3.i(iIntValue);
                zArr[73] = true;
                return 0;
            case 74:
                LinkedList linkedListJ23 = aVar3.j(iIntValue);
                int size23 = linkedListJ23.size();
                for (int i69 = 0; i69 < size23; i69++) {
                    byte[] bArr23 = (byte[]) linkedListJ23.get(i69);
                    pv pvVar3 = new pv();
                    if (bArr23 != null && bArr23.length > 0) {
                        pvVar3.parseFrom(bArr23);
                    }
                    this.I1 = pvVar3;
                }
                zArr[74] = true;
                return 0;
            case 75:
                LinkedList linkedListJ24 = aVar3.j(iIntValue);
                int size24 = linkedListJ24.size();
                for (int i76 = 0; i76 < size24; i76++) {
                    byte[] bArr24 = (byte[]) linkedListJ24.get(i76);
                    oi oiVar3 = new oi();
                    if (bArr24 != null && bArr24.length > 0) {
                        oiVar3.parseFrom(bArr24);
                    }
                    this.J1 = oiVar3;
                }
                zArr[75] = true;
                return 0;
            case TPCodecParamers.TP_PROFILE_H264_MAIN /* 77 */:
                LinkedList linkedListJ25 = aVar3.j(iIntValue);
                int size25 = linkedListJ25.size();
                for (int i77 = 0; i77 < size25; i77++) {
                    byte[] bArr25 = (byte[]) linkedListJ25.get(i77);
                    cg cgVar3 = new cg();
                    if (bArr25 != null && bArr25.length > 0) {
                        cgVar3.parseFrom(bArr25);
                    }
                    this.K1 = cgVar3;
                }
                zArr[77] = true;
                return 0;
            case m51.u.CTRL_INDEX /* 78 */:
                this.L1 = aVar3.k(iIntValue);
                zArr[78] = true;
                return 0;
            case 79:
                LinkedList linkedListJ26 = aVar3.j(iIntValue);
                int size26 = linkedListJ26.size();
                for (int i78 = 0; i78 < size26; i78++) {
                    byte[] bArr26 = (byte[]) linkedListJ26.get(i78);
                    jh jhVar3 = new jh();
                    if (bArr26 != null && bArr26.length > 0) {
                        jhVar3.parseFrom(bArr26);
                    }
                    this.M1 = jhVar3;
                }
                zArr[79] = true;
                return 0;
            case 80:
                LinkedList linkedListJ27 = aVar3.j(iIntValue);
                int size27 = linkedListJ27.size();
                for (int i79 = 0; i79 < size27; i79++) {
                    byte[] bArr27 = (byte[]) linkedListJ27.get(i79);
                    uv uvVar3 = new uv();
                    if (bArr27 != null && bArr27.length > 0) {
                        uvVar3.parseFrom(bArr27);
                    }
                    this.N1 = uvVar3;
                }
                zArr[80] = true;
                return 0;
            case 81:
                LinkedList linkedListJ28 = aVar3.j(iIntValue);
                int size28 = linkedListJ28.size();
                for (int i86 = 0; i86 < size28; i86++) {
                    byte[] bArr28 = (byte[]) linkedListJ28.get(i86);
                    re reVar3 = new re();
                    if (bArr28 != null && bArr28.length > 0) {
                        reVar3.parseFrom(bArr28);
                    }
                    this.O1 = reVar3;
                }
                zArr[81] = true;
                return 0;
            case PlayerException.EXCEPTION_TYPE_ERROR_CREATE_JAVA_DATASOURCE /* 82 */:
                this.P1 = aVar3.h(iIntValue);
                zArr[82] = true;
                return 0;
            case 83:
                LinkedList linkedListJ29 = aVar3.j(iIntValue);
                int size29 = linkedListJ29.size();
                for (int i87 = 0; i87 < size29; i87++) {
                    byte[] bArr29 = (byte[]) linkedListJ29.get(i87);
                    qg qgVar3 = new qg();
                    if (bArr29 != null && bArr29.length > 0) {
                        qgVar3.parseFrom(bArr29);
                    }
                    this.Q1 = qgVar3;
                }
                zArr[83] = true;
                return 0;
            case com.tencent.mm.plugin.appbrand.jsapi.picker.l.CTRL_INDEX /* 84 */:
                this.R1 = aVar3.h(iIntValue);
                zArr[84] = true;
                return 0;
            case com.tencent.mm.plugin.appbrand.jsapi.pay.k2.CTRL_INDEX /* 85 */:
                this.S1 = aVar3.c(iIntValue);
                zArr[85] = true;
                return 0;
            case com.tencent.mm.plugin.appbrand.jsapi.pay.l.CTRL_INDEX /* 86 */:
                this.T1 = aVar3.i(iIntValue);
                zArr[86] = true;
                return 0;
            case TPCodecParamers.TP_PROFILE_H264_EXTENDED /* 88 */:
                LinkedList linkedListJ30 = aVar3.j(iIntValue);
                int size30 = linkedListJ30.size();
                for (int i88 = 0; i88 < size30; i88++) {
                    byte[] bArr30 = (byte[]) linkedListJ30.get(i88);
                    eh ehVar3 = new eh();
                    if (bArr30 != null && bArr30.length > 0) {
                        ehVar3.parseFrom(bArr30);
                    }
                    this.U1 = ehVar3;
                }
                zArr[88] = true;
                return 0;
            case PlayerException.EXCEPTION_IN_CHECK_STATE /* 89 */:
                LinkedList linkedListJ31 = aVar3.j(iIntValue);
                int size31 = linkedListJ31.size();
                for (int i89 = 0; i89 < size31; i89++) {
                    byte[] bArr31 = (byte[]) linkedListJ31.get(i89);
                    se seVar3 = new se();
                    if (bArr31 != null && bArr31.length > 0) {
                        seVar3.parseFrom(bArr31);
                    }
                    this.V1 = seVar3;
                }
                zArr[89] = true;
                return 0;
        }
    }
}
