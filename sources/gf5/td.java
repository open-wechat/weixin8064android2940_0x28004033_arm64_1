package gf5;

import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.qqmusic.mediaplayer.PlayerException;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class td extends com.tencent.mm.protobuf.f {
    public bc A;
    public rd B;
    public int C;
    public yb D;
    public ed E;
    public dd F;
    public gc G;
    public ad H;
    public vd I;

    /* renamed from: J, reason: collision with root package name */
    public yc f244633J;
    public vb K;
    public boolean L;
    public fc M;
    public wc N;
    public hc P;
    public lc Q;
    public wb R;
    public cc S;
    public dc T;
    public nc U;
    public int V;
    public int W;
    public vc X;
    public xc Y;
    public int Z;

    /* renamed from: d, reason: collision with root package name */
    public int f244634d;

    /* renamed from: e, reason: collision with root package name */
    public int f244635e;

    /* renamed from: f, reason: collision with root package name */
    public int f244636f;

    /* renamed from: g, reason: collision with root package name */
    public kd f244637g;

    /* renamed from: h, reason: collision with root package name */
    public tc f244638h;

    /* renamed from: i, reason: collision with root package name */
    public bd f244639i;

    /* renamed from: l1, reason: collision with root package name */
    public y60 f244640l1;

    /* renamed from: m, reason: collision with root package name */
    public ac f244641m;

    /* renamed from: n, reason: collision with root package name */
    public gd f244642n;

    /* renamed from: o, reason: collision with root package name */
    public ec f244643o;

    /* renamed from: p, reason: collision with root package name */
    public ec f244644p;

    /* renamed from: p0, reason: collision with root package name */
    public kc f244645p0;

    /* renamed from: p1, reason: collision with root package name */
    public md f244646p1;

    /* renamed from: q, reason: collision with root package name */
    public jc f244647q;

    /* renamed from: q1, reason: collision with root package name */
    public wd f244648q1;

    /* renamed from: r, reason: collision with root package name */
    public int f244649r;

    /* renamed from: r1, reason: collision with root package name */
    public w50 f244650r1;

    /* renamed from: s, reason: collision with root package name */
    public int f244651s;

    /* renamed from: s1, reason: collision with root package name */
    public int f244652s1;

    /* renamed from: t, reason: collision with root package name */
    public zb f244653t;

    /* renamed from: t1, reason: collision with root package name */
    public int f244654t1;

    /* renamed from: u, reason: collision with root package name */
    public sc f244655u;

    /* renamed from: u1, reason: collision with root package name */
    public rv f244656u1;

    /* renamed from: v, reason: collision with root package name */
    public ub f244657v;

    /* renamed from: v1, reason: collision with root package name */
    public ic f244658v1;

    /* renamed from: w, reason: collision with root package name */
    public int f244659w;

    /* renamed from: w1, reason: collision with root package name */
    public pc f244660w1;

    /* renamed from: x, reason: collision with root package name */
    public int f244661x;

    /* renamed from: x0, reason: collision with root package name */
    public k7 f244662x0;

    /* renamed from: x1, reason: collision with root package name */
    public final boolean[] f244663x1 = new boolean[65];

    /* renamed from: y, reason: collision with root package name */
    public int f244664y;

    /* renamed from: y0, reason: collision with root package name */
    public ts f244665y0;

    /* renamed from: z, reason: collision with root package name */
    public fd f244666z;

    static {
        new td();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public td parseFrom(byte[] bArr) {
        return (td) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof td)) {
            return false;
        }
        td tdVar = (td) fVar;
        return oy0.f.a(Integer.valueOf(this.f244634d), Integer.valueOf(tdVar.f244634d)) && oy0.f.a(Integer.valueOf(this.f244635e), Integer.valueOf(tdVar.f244635e)) && oy0.f.a(Integer.valueOf(this.f244636f), Integer.valueOf(tdVar.f244636f)) && oy0.f.a(this.f244637g, tdVar.f244637g) && oy0.f.a(this.f244638h, tdVar.f244638h) && oy0.f.a(this.f244639i, tdVar.f244639i) && oy0.f.a(this.f244641m, tdVar.f244641m) && oy0.f.a(this.f244642n, tdVar.f244642n) && oy0.f.a(this.f244643o, tdVar.f244643o) && oy0.f.a(this.f244644p, tdVar.f244644p) && oy0.f.a(this.f244647q, tdVar.f244647q) && oy0.f.a(Integer.valueOf(this.f244649r), Integer.valueOf(tdVar.f244649r)) && oy0.f.a(Integer.valueOf(this.f244651s), Integer.valueOf(tdVar.f244651s)) && oy0.f.a(this.f244653t, tdVar.f244653t) && oy0.f.a(this.f244655u, tdVar.f244655u) && oy0.f.a(this.f244657v, tdVar.f244657v) && oy0.f.a(Integer.valueOf(this.f244659w), Integer.valueOf(tdVar.f244659w)) && oy0.f.a(Integer.valueOf(this.f244661x), Integer.valueOf(tdVar.f244661x)) && oy0.f.a(Integer.valueOf(this.f244664y), Integer.valueOf(tdVar.f244664y)) && oy0.f.a(this.f244666z, tdVar.f244666z) && oy0.f.a(this.A, tdVar.A) && oy0.f.a(this.B, tdVar.B) && oy0.f.a(Integer.valueOf(this.C), Integer.valueOf(tdVar.C)) && oy0.f.a(this.D, tdVar.D) && oy0.f.a(this.E, tdVar.E) && oy0.f.a(this.F, tdVar.F) && oy0.f.a(this.G, tdVar.G) && oy0.f.a(this.H, tdVar.H) && oy0.f.a(this.I, tdVar.I) && oy0.f.a(this.f244633J, tdVar.f244633J) && oy0.f.a(this.K, tdVar.K) && oy0.f.a(Boolean.valueOf(this.L), Boolean.valueOf(tdVar.L)) && oy0.f.a(this.M, tdVar.M) && oy0.f.a(this.N, tdVar.N) && oy0.f.a(this.P, tdVar.P) && oy0.f.a(this.Q, tdVar.Q) && oy0.f.a(this.R, tdVar.R) && oy0.f.a(this.S, tdVar.S) && oy0.f.a(this.T, tdVar.T) && oy0.f.a(this.U, tdVar.U) && oy0.f.a(Integer.valueOf(this.V), Integer.valueOf(tdVar.V)) && oy0.f.a(Integer.valueOf(this.W), Integer.valueOf(tdVar.W)) && oy0.f.a(this.X, tdVar.X) && oy0.f.a(this.Y, tdVar.Y) && oy0.f.a(Integer.valueOf(this.Z), Integer.valueOf(tdVar.Z)) && oy0.f.a(this.f244645p0, tdVar.f244645p0) && oy0.f.a(this.f244662x0, tdVar.f244662x0) && oy0.f.a(this.f244665y0, tdVar.f244665y0) && oy0.f.a(this.f244640l1, tdVar.f244640l1) && oy0.f.a(this.f244646p1, tdVar.f244646p1) && oy0.f.a(this.f244648q1, tdVar.f244648q1) && oy0.f.a(this.f244650r1, tdVar.f244650r1) && oy0.f.a(Integer.valueOf(this.f244652s1), Integer.valueOf(tdVar.f244652s1)) && oy0.f.a(Integer.valueOf(this.f244654t1), Integer.valueOf(tdVar.f244654t1)) && oy0.f.a(this.f244656u1, tdVar.f244656u1) && oy0.f.a(this.f244658v1, tdVar.f244658v1) && oy0.f.a(this.f244660w1, tdVar.f244660w1);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new td();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f244663x1;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.f(1, this.f244634d);
            }
            if (zArr[2]) {
                aVar.f(2, this.f244635e);
            }
            if (zArr[3]) {
                aVar.f(3, this.f244636f);
            }
            kd kdVar = this.f244637g;
            if (kdVar != null && zArr[4]) {
                aVar.i(4, kdVar.computeSize());
                this.f244637g.writeFields(aVar);
            }
            tc tcVar = this.f244638h;
            if (tcVar != null && zArr[5]) {
                aVar.i(5, tcVar.computeSize());
                this.f244638h.writeFields(aVar);
            }
            bd bdVar = this.f244639i;
            if (bdVar != null && zArr[6]) {
                aVar.i(6, bdVar.computeSize());
                this.f244639i.writeFields(aVar);
            }
            ac acVar = this.f244641m;
            if (acVar != null && zArr[7]) {
                aVar.i(7, acVar.computeSize());
                this.f244641m.writeFields(aVar);
            }
            gd gdVar = this.f244642n;
            if (gdVar != null && zArr[8]) {
                aVar.i(8, gdVar.computeSize());
                this.f244642n.writeFields(aVar);
            }
            ec ecVar = this.f244643o;
            if (ecVar != null && zArr[9]) {
                aVar.i(9, ecVar.computeSize());
                this.f244643o.writeFields(aVar);
            }
            ec ecVar2 = this.f244644p;
            if (ecVar2 != null && zArr[10]) {
                aVar.i(10, ecVar2.computeSize());
                this.f244644p.writeFields(aVar);
            }
            jc jcVar = this.f244647q;
            if (jcVar != null && zArr[11]) {
                aVar.i(11, jcVar.computeSize());
                this.f244647q.writeFields(aVar);
            }
            if (zArr[12]) {
                aVar.f(12, this.f244649r);
            }
            if (zArr[13]) {
                aVar.f(13, this.f244651s);
            }
            zb zbVar = this.f244653t;
            if (zbVar != null && zArr[14]) {
                aVar.i(14, zbVar.computeSize());
                this.f244653t.writeFields(aVar);
            }
            sc scVar = this.f244655u;
            if (scVar != null && zArr[15]) {
                aVar.i(15, scVar.computeSize());
                this.f244655u.writeFields(aVar);
            }
            ub ubVar = this.f244657v;
            if (ubVar != null && zArr[16]) {
                aVar.i(16, ubVar.computeSize());
                this.f244657v.writeFields(aVar);
            }
            if (zArr[17]) {
                aVar.f(17, this.f244659w);
            }
            if (zArr[18]) {
                aVar.f(18, this.f244661x);
            }
            if (zArr[19]) {
                aVar.f(19, this.f244664y);
            }
            fd fdVar = this.f244666z;
            if (fdVar != null && zArr[20]) {
                aVar.i(20, fdVar.computeSize());
                this.f244666z.writeFields(aVar);
            }
            bc bcVar = this.A;
            if (bcVar != null && zArr[21]) {
                aVar.i(21, bcVar.computeSize());
                this.A.writeFields(aVar);
            }
            rd rdVar = this.B;
            if (rdVar != null && zArr[22]) {
                aVar.i(22, rdVar.computeSize());
                this.B.writeFields(aVar);
            }
            if (zArr[23]) {
                aVar.f(23, this.C);
            }
            yb ybVar = this.D;
            if (ybVar != null && zArr[24]) {
                aVar.i(24, ybVar.computeSize());
                this.D.writeFields(aVar);
            }
            ed edVar = this.E;
            if (edVar != null && zArr[25]) {
                aVar.i(25, edVar.computeSize());
                this.E.writeFields(aVar);
            }
            dd ddVar = this.F;
            if (ddVar != null && zArr[26]) {
                aVar.i(26, ddVar.computeSize());
                this.F.writeFields(aVar);
            }
            gc gcVar = this.G;
            if (gcVar != null && zArr[27]) {
                aVar.i(27, gcVar.computeSize());
                this.G.writeFields(aVar);
            }
            ad adVar = this.H;
            if (adVar != null && zArr[28]) {
                aVar.i(28, adVar.computeSize());
                this.H.writeFields(aVar);
            }
            vd vdVar = this.I;
            if (vdVar != null && zArr[29]) {
                aVar.i(29, vdVar.computeSize());
                this.I.writeFields(aVar);
            }
            yc ycVar = this.f244633J;
            if (ycVar != null && zArr[30]) {
                aVar.i(30, ycVar.computeSize());
                this.f244633J.writeFields(aVar);
            }
            vb vbVar = this.K;
            if (vbVar != null && zArr[31]) {
                aVar.i(31, vbVar.computeSize());
                this.K.writeFields(aVar);
            }
            if (zArr[32]) {
                aVar.a(32, this.L);
            }
            fc fcVar = this.M;
            if (fcVar != null && zArr[33]) {
                aVar.i(33, fcVar.computeSize());
                this.M.writeFields(aVar);
            }
            wc wcVar = this.N;
            if (wcVar != null && zArr[34]) {
                aVar.i(34, wcVar.computeSize());
                this.N.writeFields(aVar);
            }
            hc hcVar = this.P;
            if (hcVar != null && zArr[35]) {
                aVar.i(35, hcVar.computeSize());
                this.P.writeFields(aVar);
            }
            lc lcVar = this.Q;
            if (lcVar != null && zArr[36]) {
                aVar.i(36, lcVar.computeSize());
                this.Q.writeFields(aVar);
            }
            wb wbVar = this.R;
            if (wbVar != null && zArr[37]) {
                aVar.i(37, wbVar.computeSize());
                this.R.writeFields(aVar);
            }
            cc ccVar = this.S;
            if (ccVar != null && zArr[38]) {
                aVar.i(38, ccVar.computeSize());
                this.S.writeFields(aVar);
            }
            dc dcVar = this.T;
            if (dcVar != null && zArr[39]) {
                aVar.i(39, dcVar.computeSize());
                this.T.writeFields(aVar);
            }
            nc ncVar = this.U;
            if (ncVar != null && zArr[40]) {
                aVar.i(40, ncVar.computeSize());
                this.U.writeFields(aVar);
            }
            if (zArr[41]) {
                aVar.f(41, this.V);
            }
            if (zArr[42]) {
                aVar.f(42, this.W);
            }
            vc vcVar = this.X;
            if (vcVar != null && zArr[43]) {
                aVar.i(43, vcVar.computeSize());
                this.X.writeFields(aVar);
            }
            xc xcVar = this.Y;
            if (xcVar != null && zArr[44]) {
                aVar.i(44, xcVar.computeSize());
                this.Y.writeFields(aVar);
            }
            if (zArr[45]) {
                aVar.f(45, this.Z);
            }
            kc kcVar = this.f244645p0;
            if (kcVar != null && zArr[46]) {
                aVar.i(46, kcVar.computeSize());
                this.f244645p0.writeFields(aVar);
            }
            k7 k7Var = this.f244662x0;
            if (k7Var != null && zArr[47]) {
                aVar.i(47, k7Var.computeSize());
                this.f244662x0.writeFields(aVar);
            }
            ts tsVar = this.f244665y0;
            if (tsVar != null && zArr[48]) {
                aVar.i(48, tsVar.computeSize());
                this.f244665y0.writeFields(aVar);
            }
            y60 y60Var = this.f244640l1;
            if (y60Var != null && zArr[49]) {
                aVar.i(49, y60Var.computeSize());
                this.f244640l1.writeFields(aVar);
            }
            md mdVar = this.f244646p1;
            if (mdVar != null && zArr[50]) {
                aVar.i(50, mdVar.computeSize());
                this.f244646p1.writeFields(aVar);
            }
            wd wdVar = this.f244648q1;
            if (wdVar != null && zArr[51]) {
                aVar.i(51, wdVar.computeSize());
                this.f244648q1.writeFields(aVar);
            }
            w50 w50Var = this.f244650r1;
            if (w50Var != null && zArr[52]) {
                aVar.i(52, w50Var.computeSize());
                this.f244650r1.writeFields(aVar);
            }
            if (zArr[56]) {
                aVar.f(56, this.f244652s1);
            }
            if (zArr[61]) {
                aVar.f(61, this.f244654t1);
            }
            rv rvVar = this.f244656u1;
            if (rvVar != null && zArr[62]) {
                aVar.i(62, rvVar.computeSize());
                this.f244656u1.writeFields(aVar);
            }
            ic icVar = this.f244658v1;
            if (icVar != null && zArr[63]) {
                aVar.i(63, icVar.computeSize());
                this.f244658v1.writeFields(aVar);
            }
            pc pcVar = this.f244660w1;
            if (pcVar != null && zArr[64]) {
                aVar.i(64, pcVar.computeSize());
                this.f244660w1.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iF = zArr[1] ? gl5.a.f(1, this.f244634d) + 0 : 0;
            if (zArr[2]) {
                iF += gl5.a.f(2, this.f244635e);
            }
            if (zArr[3]) {
                iF += gl5.a.f(3, this.f244636f);
            }
            kd kdVar2 = this.f244637g;
            if (kdVar2 != null && zArr[4]) {
                iF += gl5.a.i(4, kdVar2.computeSize());
            }
            tc tcVar2 = this.f244638h;
            if (tcVar2 != null && zArr[5]) {
                iF += gl5.a.i(5, tcVar2.computeSize());
            }
            bd bdVar2 = this.f244639i;
            if (bdVar2 != null && zArr[6]) {
                iF += gl5.a.i(6, bdVar2.computeSize());
            }
            ac acVar2 = this.f244641m;
            if (acVar2 != null && zArr[7]) {
                iF += gl5.a.i(7, acVar2.computeSize());
            }
            gd gdVar2 = this.f244642n;
            if (gdVar2 != null && zArr[8]) {
                iF += gl5.a.i(8, gdVar2.computeSize());
            }
            ec ecVar3 = this.f244643o;
            if (ecVar3 != null && zArr[9]) {
                iF += gl5.a.i(9, ecVar3.computeSize());
            }
            ec ecVar4 = this.f244644p;
            if (ecVar4 != null && zArr[10]) {
                iF += gl5.a.i(10, ecVar4.computeSize());
            }
            jc jcVar2 = this.f244647q;
            if (jcVar2 != null && zArr[11]) {
                iF += gl5.a.i(11, jcVar2.computeSize());
            }
            if (zArr[12]) {
                iF += gl5.a.f(12, this.f244649r);
            }
            if (zArr[13]) {
                iF += gl5.a.f(13, this.f244651s);
            }
            zb zbVar2 = this.f244653t;
            if (zbVar2 != null && zArr[14]) {
                iF += gl5.a.i(14, zbVar2.computeSize());
            }
            sc scVar2 = this.f244655u;
            if (scVar2 != null && zArr[15]) {
                iF += gl5.a.i(15, scVar2.computeSize());
            }
            ub ubVar2 = this.f244657v;
            if (ubVar2 != null && zArr[16]) {
                iF += gl5.a.i(16, ubVar2.computeSize());
            }
            if (zArr[17]) {
                iF += gl5.a.f(17, this.f244659w);
            }
            if (zArr[18]) {
                iF += gl5.a.f(18, this.f244661x);
            }
            if (zArr[19]) {
                iF += gl5.a.f(19, this.f244664y);
            }
            fd fdVar2 = this.f244666z;
            if (fdVar2 != null && zArr[20]) {
                iF += gl5.a.i(20, fdVar2.computeSize());
            }
            bc bcVar2 = this.A;
            if (bcVar2 != null && zArr[21]) {
                iF += gl5.a.i(21, bcVar2.computeSize());
            }
            rd rdVar2 = this.B;
            if (rdVar2 != null && zArr[22]) {
                iF += gl5.a.i(22, rdVar2.computeSize());
            }
            if (zArr[23]) {
                iF += gl5.a.f(23, this.C);
            }
            yb ybVar2 = this.D;
            if (ybVar2 != null && zArr[24]) {
                iF += gl5.a.i(24, ybVar2.computeSize());
            }
            ed edVar2 = this.E;
            if (edVar2 != null && zArr[25]) {
                iF += gl5.a.i(25, edVar2.computeSize());
            }
            dd ddVar2 = this.F;
            if (ddVar2 != null && zArr[26]) {
                iF += gl5.a.i(26, ddVar2.computeSize());
            }
            gc gcVar2 = this.G;
            if (gcVar2 != null && zArr[27]) {
                iF += gl5.a.i(27, gcVar2.computeSize());
            }
            ad adVar2 = this.H;
            if (adVar2 != null && zArr[28]) {
                iF += gl5.a.i(28, adVar2.computeSize());
            }
            vd vdVar2 = this.I;
            if (vdVar2 != null && zArr[29]) {
                iF += gl5.a.i(29, vdVar2.computeSize());
            }
            yc ycVar2 = this.f244633J;
            if (ycVar2 != null && zArr[30]) {
                iF += gl5.a.i(30, ycVar2.computeSize());
            }
            vb vbVar2 = this.K;
            if (vbVar2 != null && zArr[31]) {
                iF += gl5.a.i(31, vbVar2.computeSize());
            }
            if (zArr[32]) {
                iF += gl5.a.a(32, this.L);
            }
            fc fcVar2 = this.M;
            if (fcVar2 != null && zArr[33]) {
                iF += gl5.a.i(33, fcVar2.computeSize());
            }
            wc wcVar2 = this.N;
            if (wcVar2 != null && zArr[34]) {
                iF += gl5.a.i(34, wcVar2.computeSize());
            }
            hc hcVar2 = this.P;
            if (hcVar2 != null && zArr[35]) {
                iF += gl5.a.i(35, hcVar2.computeSize());
            }
            lc lcVar2 = this.Q;
            if (lcVar2 != null && zArr[36]) {
                iF += gl5.a.i(36, lcVar2.computeSize());
            }
            wb wbVar2 = this.R;
            if (wbVar2 != null && zArr[37]) {
                iF += gl5.a.i(37, wbVar2.computeSize());
            }
            cc ccVar2 = this.S;
            if (ccVar2 != null && zArr[38]) {
                iF += gl5.a.i(38, ccVar2.computeSize());
            }
            dc dcVar2 = this.T;
            if (dcVar2 != null && zArr[39]) {
                iF += gl5.a.i(39, dcVar2.computeSize());
            }
            nc ncVar2 = this.U;
            if (ncVar2 != null && zArr[40]) {
                iF += gl5.a.i(40, ncVar2.computeSize());
            }
            if (zArr[41]) {
                iF += gl5.a.f(41, this.V);
            }
            if (zArr[42]) {
                iF += gl5.a.f(42, this.W);
            }
            vc vcVar2 = this.X;
            if (vcVar2 != null && zArr[43]) {
                iF += gl5.a.i(43, vcVar2.computeSize());
            }
            xc xcVar2 = this.Y;
            if (xcVar2 != null && zArr[44]) {
                iF += gl5.a.i(44, xcVar2.computeSize());
            }
            if (zArr[45]) {
                iF += gl5.a.f(45, this.Z);
            }
            kc kcVar2 = this.f244645p0;
            if (kcVar2 != null && zArr[46]) {
                iF += gl5.a.i(46, kcVar2.computeSize());
            }
            k7 k7Var2 = this.f244662x0;
            if (k7Var2 != null && zArr[47]) {
                iF += gl5.a.i(47, k7Var2.computeSize());
            }
            ts tsVar2 = this.f244665y0;
            if (tsVar2 != null && zArr[48]) {
                iF += gl5.a.i(48, tsVar2.computeSize());
            }
            y60 y60Var2 = this.f244640l1;
            if (y60Var2 != null && zArr[49]) {
                iF += gl5.a.i(49, y60Var2.computeSize());
            }
            md mdVar2 = this.f244646p1;
            if (mdVar2 != null && zArr[50]) {
                iF += gl5.a.i(50, mdVar2.computeSize());
            }
            wd wdVar2 = this.f244648q1;
            if (wdVar2 != null && zArr[51]) {
                iF += gl5.a.i(51, wdVar2.computeSize());
            }
            w50 w50Var2 = this.f244650r1;
            if (w50Var2 != null && zArr[52]) {
                iF += gl5.a.i(52, w50Var2.computeSize());
            }
            if (zArr[56]) {
                iF += gl5.a.f(56, this.f244652s1);
            }
            if (zArr[61]) {
                iF += gl5.a.f(61, this.f244654t1);
            }
            rv rvVar2 = this.f244656u1;
            if (rvVar2 != null && zArr[62]) {
                iF += gl5.a.i(62, rvVar2.computeSize());
            }
            ic icVar2 = this.f244658v1;
            if (icVar2 != null && zArr[63]) {
                iF += gl5.a.i(63, icVar2.computeSize());
            }
            pc pcVar2 = this.f244660w1;
            return (pcVar2 == null || !zArr[64]) ? iF : iF + gl5.a.i(64, pcVar2.computeSize());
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
        if (iIntValue == 56) {
            this.f244652s1 = aVar3.h(iIntValue);
            zArr[56] = true;
            return 0;
        }
        switch (iIntValue) {
            case 1:
                this.f244634d = aVar3.h(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f244635e = aVar3.h(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f244636f = aVar3.h(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    kd kdVar3 = new kd();
                    if (bArr != null && bArr.length > 0) {
                        kdVar3.parseFrom(bArr);
                    }
                    this.f244637g = kdVar3;
                }
                zArr[4] = true;
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    tc tcVar3 = new tc();
                    if (bArr2 != null && bArr2.length > 0) {
                        tcVar3.parseFrom(bArr2);
                    }
                    this.f244638h = tcVar3;
                }
                zArr[5] = true;
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    bd bdVar3 = new bd();
                    if (bArr3 != null && bArr3.length > 0) {
                        bdVar3.parseFrom(bArr3);
                    }
                    this.f244639i = bdVar3;
                }
                zArr[6] = true;
                return 0;
            case 7:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    ac acVar3 = new ac();
                    if (bArr4 != null && bArr4.length > 0) {
                        acVar3.parseFrom(bArr4);
                    }
                    this.f244641m = acVar3;
                }
                zArr[7] = true;
                return 0;
            case 8:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    gd gdVar3 = new gd();
                    if (bArr5 != null && bArr5.length > 0) {
                        gdVar3.parseFrom(bArr5);
                    }
                    this.f244642n = gdVar3;
                }
                zArr[8] = true;
                return 0;
            case 9:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i28);
                    ec ecVar5 = new ec();
                    if (bArr6 != null && bArr6.length > 0) {
                        ecVar5.parseFrom(bArr6);
                    }
                    this.f244643o = ecVar5;
                }
                zArr[9] = true;
                return 0;
            case 10:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i29);
                    ec ecVar6 = new ec();
                    if (bArr7 != null && bArr7.length > 0) {
                        ecVar6.parseFrom(bArr7);
                    }
                    this.f244644p = ecVar6;
                }
                zArr[10] = true;
                return 0;
            case 11:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i36 = 0; i36 < size8; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i36);
                    jc jcVar3 = new jc();
                    if (bArr8 != null && bArr8.length > 0) {
                        jcVar3.parseFrom(bArr8);
                    }
                    this.f244647q = jcVar3;
                }
                zArr[11] = true;
                return 0;
            case 12:
                this.f244649r = aVar3.h(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f244651s = aVar3.h(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i37 = 0; i37 < size9; i37++) {
                    byte[] bArr9 = (byte[]) linkedListJ9.get(i37);
                    zb zbVar3 = new zb();
                    if (bArr9 != null && bArr9.length > 0) {
                        zbVar3.parseFrom(bArr9);
                    }
                    this.f244653t = zbVar3;
                }
                zArr[14] = true;
                return 0;
            case 15:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i38 = 0; i38 < size10; i38++) {
                    byte[] bArr10 = (byte[]) linkedListJ10.get(i38);
                    sc scVar3 = new sc();
                    if (bArr10 != null && bArr10.length > 0) {
                        scVar3.parseFrom(bArr10);
                    }
                    this.f244655u = scVar3;
                }
                zArr[15] = true;
                return 0;
            case 16:
                LinkedList linkedListJ11 = aVar3.j(iIntValue);
                int size11 = linkedListJ11.size();
                for (int i39 = 0; i39 < size11; i39++) {
                    byte[] bArr11 = (byte[]) linkedListJ11.get(i39);
                    ub ubVar3 = new ub();
                    if (bArr11 != null && bArr11.length > 0) {
                        ubVar3.parseFrom(bArr11);
                    }
                    this.f244657v = ubVar3;
                }
                zArr[16] = true;
                return 0;
            case 17:
                this.f244659w = aVar3.h(iIntValue);
                zArr[17] = true;
                return 0;
            case 18:
                this.f244661x = aVar3.h(iIntValue);
                zArr[18] = true;
                return 0;
            case 19:
                this.f244664y = aVar3.h(iIntValue);
                zArr[19] = true;
                return 0;
            case 20:
                LinkedList linkedListJ12 = aVar3.j(iIntValue);
                int size12 = linkedListJ12.size();
                for (int i46 = 0; i46 < size12; i46++) {
                    byte[] bArr12 = (byte[]) linkedListJ12.get(i46);
                    fd fdVar3 = new fd();
                    if (bArr12 != null && bArr12.length > 0) {
                        fdVar3.parseFrom(bArr12);
                    }
                    this.f244666z = fdVar3;
                }
                zArr[20] = true;
                return 0;
            case 21:
                LinkedList linkedListJ13 = aVar3.j(iIntValue);
                int size13 = linkedListJ13.size();
                for (int i47 = 0; i47 < size13; i47++) {
                    byte[] bArr13 = (byte[]) linkedListJ13.get(i47);
                    bc bcVar3 = new bc();
                    if (bArr13 != null && bArr13.length > 0) {
                        bcVar3.parseFrom(bArr13);
                    }
                    this.A = bcVar3;
                }
                zArr[21] = true;
                return 0;
            case 22:
                LinkedList linkedListJ14 = aVar3.j(iIntValue);
                int size14 = linkedListJ14.size();
                for (int i48 = 0; i48 < size14; i48++) {
                    byte[] bArr14 = (byte[]) linkedListJ14.get(i48);
                    rd rdVar3 = new rd();
                    if (bArr14 != null && bArr14.length > 0) {
                        rdVar3.parseFrom(bArr14);
                    }
                    this.B = rdVar3;
                }
                zArr[22] = true;
                return 0;
            case 23:
                this.C = aVar3.h(iIntValue);
                zArr[23] = true;
                return 0;
            case 24:
                LinkedList linkedListJ15 = aVar3.j(iIntValue);
                int size15 = linkedListJ15.size();
                for (int i49 = 0; i49 < size15; i49++) {
                    byte[] bArr15 = (byte[]) linkedListJ15.get(i49);
                    yb ybVar3 = new yb();
                    if (bArr15 != null && bArr15.length > 0) {
                        ybVar3.parseFrom(bArr15);
                    }
                    this.D = ybVar3;
                }
                zArr[24] = true;
                return 0;
            case 25:
                LinkedList linkedListJ16 = aVar3.j(iIntValue);
                int size16 = linkedListJ16.size();
                for (int i56 = 0; i56 < size16; i56++) {
                    byte[] bArr16 = (byte[]) linkedListJ16.get(i56);
                    ed edVar3 = new ed();
                    if (bArr16 != null && bArr16.length > 0) {
                        edVar3.parseFrom(bArr16);
                    }
                    this.E = edVar3;
                }
                zArr[25] = true;
                return 0;
            case 26:
                LinkedList linkedListJ17 = aVar3.j(iIntValue);
                int size17 = linkedListJ17.size();
                for (int i57 = 0; i57 < size17; i57++) {
                    byte[] bArr17 = (byte[]) linkedListJ17.get(i57);
                    dd ddVar3 = new dd();
                    if (bArr17 != null && bArr17.length > 0) {
                        ddVar3.parseFrom(bArr17);
                    }
                    this.F = ddVar3;
                }
                zArr[26] = true;
                return 0;
            case 27:
                LinkedList linkedListJ18 = aVar3.j(iIntValue);
                int size18 = linkedListJ18.size();
                for (int i58 = 0; i58 < size18; i58++) {
                    byte[] bArr18 = (byte[]) linkedListJ18.get(i58);
                    gc gcVar3 = new gc();
                    if (bArr18 != null && bArr18.length > 0) {
                        gcVar3.parseFrom(bArr18);
                    }
                    this.G = gcVar3;
                }
                zArr[27] = true;
                return 0;
            case 28:
                LinkedList linkedListJ19 = aVar3.j(iIntValue);
                int size19 = linkedListJ19.size();
                for (int i59 = 0; i59 < size19; i59++) {
                    byte[] bArr19 = (byte[]) linkedListJ19.get(i59);
                    ad adVar3 = new ad();
                    if (bArr19 != null && bArr19.length > 0) {
                        adVar3.parseFrom(bArr19);
                    }
                    this.H = adVar3;
                }
                zArr[28] = true;
                return 0;
            case 29:
                LinkedList linkedListJ20 = aVar3.j(iIntValue);
                int size20 = linkedListJ20.size();
                for (int i66 = 0; i66 < size20; i66++) {
                    byte[] bArr20 = (byte[]) linkedListJ20.get(i66);
                    vd vdVar3 = new vd();
                    if (bArr20 != null && bArr20.length > 0) {
                        vdVar3.parseFrom(bArr20);
                    }
                    this.I = vdVar3;
                }
                zArr[29] = true;
                return 0;
            case 30:
                LinkedList linkedListJ21 = aVar3.j(iIntValue);
                int size21 = linkedListJ21.size();
                for (int i67 = 0; i67 < size21; i67++) {
                    byte[] bArr21 = (byte[]) linkedListJ21.get(i67);
                    yc ycVar3 = new yc();
                    if (bArr21 != null && bArr21.length > 0) {
                        ycVar3.parseFrom(bArr21);
                    }
                    this.f244633J = ycVar3;
                }
                zArr[30] = true;
                return 0;
            case 31:
                LinkedList linkedListJ22 = aVar3.j(iIntValue);
                int size22 = linkedListJ22.size();
                for (int i68 = 0; i68 < size22; i68++) {
                    byte[] bArr22 = (byte[]) linkedListJ22.get(i68);
                    vb vbVar3 = new vb();
                    if (bArr22 != null && bArr22.length > 0) {
                        vbVar3.parseFrom(bArr22);
                    }
                    this.K = vbVar3;
                }
                zArr[31] = true;
                return 0;
            case 32:
                this.L = aVar3.c(iIntValue);
                zArr[32] = true;
                return 0;
            case 33:
                LinkedList linkedListJ23 = aVar3.j(iIntValue);
                int size23 = linkedListJ23.size();
                for (int i69 = 0; i69 < size23; i69++) {
                    byte[] bArr23 = (byte[]) linkedListJ23.get(i69);
                    fc fcVar3 = new fc();
                    if (bArr23 != null && bArr23.length > 0) {
                        fcVar3.parseFrom(bArr23);
                    }
                    this.M = fcVar3;
                }
                zArr[33] = true;
                return 0;
            case 34:
                LinkedList linkedListJ24 = aVar3.j(iIntValue);
                int size24 = linkedListJ24.size();
                for (int i76 = 0; i76 < size24; i76++) {
                    byte[] bArr24 = (byte[]) linkedListJ24.get(i76);
                    wc wcVar3 = new wc();
                    if (bArr24 != null && bArr24.length > 0) {
                        wcVar3.parseFrom(bArr24);
                    }
                    this.N = wcVar3;
                }
                zArr[34] = true;
                return 0;
            case 35:
                LinkedList linkedListJ25 = aVar3.j(iIntValue);
                int size25 = linkedListJ25.size();
                for (int i77 = 0; i77 < size25; i77++) {
                    byte[] bArr25 = (byte[]) linkedListJ25.get(i77);
                    hc hcVar3 = new hc();
                    if (bArr25 != null && bArr25.length > 0) {
                        hcVar3.parseFrom(bArr25);
                    }
                    this.P = hcVar3;
                }
                zArr[35] = true;
                return 0;
            case 36:
                LinkedList linkedListJ26 = aVar3.j(iIntValue);
                int size26 = linkedListJ26.size();
                for (int i78 = 0; i78 < size26; i78++) {
                    byte[] bArr26 = (byte[]) linkedListJ26.get(i78);
                    lc lcVar3 = new lc();
                    if (bArr26 != null && bArr26.length > 0) {
                        lcVar3.parseFrom(bArr26);
                    }
                    this.Q = lcVar3;
                }
                zArr[36] = true;
                return 0;
            case 37:
                LinkedList linkedListJ27 = aVar3.j(iIntValue);
                int size27 = linkedListJ27.size();
                for (int i79 = 0; i79 < size27; i79++) {
                    byte[] bArr27 = (byte[]) linkedListJ27.get(i79);
                    wb wbVar3 = new wb();
                    if (bArr27 != null && bArr27.length > 0) {
                        wbVar3.parseFrom(bArr27);
                    }
                    this.R = wbVar3;
                }
                zArr[37] = true;
                return 0;
            case 38:
                LinkedList linkedListJ28 = aVar3.j(iIntValue);
                int size28 = linkedListJ28.size();
                for (int i86 = 0; i86 < size28; i86++) {
                    byte[] bArr28 = (byte[]) linkedListJ28.get(i86);
                    cc ccVar3 = new cc();
                    if (bArr28 != null && bArr28.length > 0) {
                        ccVar3.parseFrom(bArr28);
                    }
                    this.S = ccVar3;
                }
                zArr[38] = true;
                return 0;
            case 39:
                LinkedList linkedListJ29 = aVar3.j(iIntValue);
                int size29 = linkedListJ29.size();
                for (int i87 = 0; i87 < size29; i87++) {
                    byte[] bArr29 = (byte[]) linkedListJ29.get(i87);
                    dc dcVar3 = new dc();
                    if (bArr29 != null && bArr29.length > 0) {
                        dcVar3.parseFrom(bArr29);
                    }
                    this.T = dcVar3;
                }
                zArr[39] = true;
                return 0;
            case 40:
                LinkedList linkedListJ30 = aVar3.j(iIntValue);
                int size30 = linkedListJ30.size();
                for (int i88 = 0; i88 < size30; i88++) {
                    byte[] bArr30 = (byte[]) linkedListJ30.get(i88);
                    nc ncVar3 = new nc();
                    if (bArr30 != null && bArr30.length > 0) {
                        ncVar3.parseFrom(bArr30);
                    }
                    this.U = ncVar3;
                }
                zArr[40] = true;
                return 0;
            case 41:
                this.V = aVar3.h(iIntValue);
                zArr[41] = true;
                return 0;
            case 42:
                this.W = aVar3.h(iIntValue);
                zArr[42] = true;
                return 0;
            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
                LinkedList linkedListJ31 = aVar3.j(iIntValue);
                int size31 = linkedListJ31.size();
                for (int i89 = 0; i89 < size31; i89++) {
                    byte[] bArr31 = (byte[]) linkedListJ31.get(i89);
                    vc vcVar3 = new vc();
                    if (bArr31 != null && bArr31.length > 0) {
                        vcVar3.parseFrom(bArr31);
                    }
                    this.X = vcVar3;
                }
                zArr[43] = true;
                return 0;
            case 44:
                LinkedList linkedListJ32 = aVar3.j(iIntValue);
                int size32 = linkedListJ32.size();
                for (int i96 = 0; i96 < size32; i96++) {
                    byte[] bArr32 = (byte[]) linkedListJ32.get(i96);
                    xc xcVar3 = new xc();
                    if (bArr32 != null && bArr32.length > 0) {
                        xcVar3.parseFrom(bArr32);
                    }
                    this.Y = xcVar3;
                }
                zArr[44] = true;
                return 0;
            case 45:
                this.Z = aVar3.h(iIntValue);
                zArr[45] = true;
                return 0;
            case 46:
                LinkedList linkedListJ33 = aVar3.j(iIntValue);
                int size33 = linkedListJ33.size();
                for (int i97 = 0; i97 < size33; i97++) {
                    byte[] bArr33 = (byte[]) linkedListJ33.get(i97);
                    kc kcVar3 = new kc();
                    if (bArr33 != null && bArr33.length > 0) {
                        kcVar3.parseFrom(bArr33);
                    }
                    this.f244645p0 = kcVar3;
                }
                zArr[46] = true;
                return 0;
            case 47:
                LinkedList linkedListJ34 = aVar3.j(iIntValue);
                int size34 = linkedListJ34.size();
                for (int i98 = 0; i98 < size34; i98++) {
                    byte[] bArr34 = (byte[]) linkedListJ34.get(i98);
                    k7 k7Var3 = new k7();
                    if (bArr34 != null && bArr34.length > 0) {
                        k7Var3.parseFrom(bArr34);
                    }
                    this.f244662x0 = k7Var3;
                }
                zArr[47] = true;
                return 0;
            case 48:
                LinkedList linkedListJ35 = aVar3.j(iIntValue);
                int size35 = linkedListJ35.size();
                for (int i99 = 0; i99 < size35; i99++) {
                    byte[] bArr35 = (byte[]) linkedListJ35.get(i99);
                    ts tsVar3 = new ts();
                    if (bArr35 != null && bArr35.length > 0) {
                        tsVar3.parseFrom(bArr35);
                    }
                    this.f244665y0 = tsVar3;
                }
                zArr[48] = true;
                return 0;
            case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
                LinkedList linkedListJ36 = aVar3.j(iIntValue);
                int size36 = linkedListJ36.size();
                for (int i100 = 0; i100 < size36; i100++) {
                    byte[] bArr36 = (byte[]) linkedListJ36.get(i100);
                    y60 y60Var3 = new y60();
                    if (bArr36 != null && bArr36.length > 0) {
                        y60Var3.parseFrom(bArr36);
                    }
                    this.f244640l1 = y60Var3;
                }
                zArr[49] = true;
                return 0;
            case 50:
                LinkedList linkedListJ37 = aVar3.j(iIntValue);
                int size37 = linkedListJ37.size();
                for (int i101 = 0; i101 < size37; i101++) {
                    byte[] bArr37 = (byte[]) linkedListJ37.get(i101);
                    md mdVar3 = new md();
                    if (bArr37 != null && bArr37.length > 0) {
                        mdVar3.parseFrom(bArr37);
                    }
                    this.f244646p1 = mdVar3;
                }
                zArr[50] = true;
                return 0;
            case 51:
                LinkedList linkedListJ38 = aVar3.j(iIntValue);
                int size38 = linkedListJ38.size();
                for (int i102 = 0; i102 < size38; i102++) {
                    byte[] bArr38 = (byte[]) linkedListJ38.get(i102);
                    wd wdVar3 = new wd();
                    if (bArr38 != null && bArr38.length > 0) {
                        wdVar3.parseFrom(bArr38);
                    }
                    this.f244648q1 = wdVar3;
                }
                zArr[51] = true;
                return 0;
            case 52:
                LinkedList linkedListJ39 = aVar3.j(iIntValue);
                int size39 = linkedListJ39.size();
                for (int i103 = 0; i103 < size39; i103++) {
                    byte[] bArr39 = (byte[]) linkedListJ39.get(i103);
                    w50 w50Var3 = new w50();
                    if (bArr39 != null && bArr39.length > 0) {
                        w50Var3.parseFrom(bArr39);
                    }
                    this.f244650r1 = w50Var3;
                }
                zArr[52] = true;
                return 0;
            default:
                switch (iIntValue) {
                    case PlayerException.EXCEPTION_TYPE_INITLIB /* 61 */:
                        this.f244654t1 = aVar3.h(iIntValue);
                        zArr[61] = true;
                        return 0;
                    case 62:
                        LinkedList linkedListJ40 = aVar3.j(iIntValue);
                        int size40 = linkedListJ40.size();
                        for (int i104 = 0; i104 < size40; i104++) {
                            byte[] bArr40 = (byte[]) linkedListJ40.get(i104);
                            rv rvVar3 = new rv();
                            if (bArr40 != null && bArr40.length > 0) {
                                rvVar3.parseFrom(bArr40);
                            }
                            this.f244656u1 = rvVar3;
                        }
                        zArr[62] = true;
                        return 0;
                    case 63:
                        LinkedList linkedListJ41 = aVar3.j(iIntValue);
                        int size41 = linkedListJ41.size();
                        for (int i105 = 0; i105 < size41; i105++) {
                            byte[] bArr41 = (byte[]) linkedListJ41.get(i105);
                            ic icVar3 = new ic();
                            if (bArr41 != null && bArr41.length > 0) {
                                icVar3.parseFrom(bArr41);
                            }
                            this.f244658v1 = icVar3;
                        }
                        zArr[63] = true;
                        return 0;
                    case 64:
                        LinkedList linkedListJ42 = aVar3.j(iIntValue);
                        int size42 = linkedListJ42.size();
                        for (int i106 = 0; i106 < size42; i106++) {
                            byte[] bArr42 = (byte[]) linkedListJ42.get(i106);
                            pc pcVar3 = new pc();
                            if (bArr42 != null && bArr42.length > 0) {
                                pcVar3.parseFrom(bArr42);
                            }
                            this.f244660w1 = pcVar3;
                        }
                        zArr[64] = true;
                        return 0;
                    default:
                        return -1;
                }
        }
    }
}
