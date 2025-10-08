package gf5;

import android.util.ArrayMap;
import com.tencent.thumbplayer.tplayer.plugins.ITPEventID;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class uc0 extends com.tencent.mm.protobuf.f {
    public String A;
    public String A1;
    public String B;
    public int B1;
    public String C;
    public String C1;
    public String D;
    public String D1;
    public int E;
    public String E1;
    public String F;
    public String F1;
    public int G;
    public int G1;
    public long H;
    public int H1;
    public int I;
    public String I1;

    /* renamed from: J */
    public int f244988J;
    public String J1;
    public int K;
    public String K1;
    public int L;
    public String L1;
    public int M;
    public String M1;
    public int N;
    public String N1;
    public String O1;
    public String P;
    public String P1;
    public long Q;
    public String Q1;
    public long R;
    public String R1;
    public int S;
    public long S1;
    public int T;
    public String T1;
    public int U;
    public String U1;
    public int V;
    public String V1;
    public int W;
    public m3 W1;
    public int X;
    public int X1;
    public String Y;
    public int Y1;
    public int Z;
    public final ArrayMap Z1 = new ArrayMap();

    /* renamed from: d */
    public long f244989d;

    /* renamed from: e */
    public int f244990e;

    /* renamed from: f */
    public long f244991f;

    /* renamed from: g */
    public long f244992g;

    /* renamed from: h */
    public String f244993h;

    /* renamed from: i */
    public long f244994i;

    /* renamed from: l1 */
    public String f244995l1;

    /* renamed from: m */
    public long f244996m;

    /* renamed from: n */
    public String f244997n;

    /* renamed from: o */
    public long f244998o;

    /* renamed from: p */
    public String f244999p;

    /* renamed from: p0 */
    public String f245000p0;

    /* renamed from: p1 */
    public String f245001p1;

    /* renamed from: q */
    public long f245002q;

    /* renamed from: q1 */
    public n3 f245003q1;

    /* renamed from: r */
    public long f245004r;

    /* renamed from: r1 */
    public int f245005r1;

    /* renamed from: s */
    public l7 f245006s;

    /* renamed from: s1 */
    public int f245007s1;

    /* renamed from: t */
    public String f245008t;

    /* renamed from: t1 */
    public String f245009t1;

    /* renamed from: u */
    public long f245010u;

    /* renamed from: u1 */
    public int f245011u1;

    /* renamed from: v */
    public String f245012v;

    /* renamed from: v1 */
    public int f245013v1;

    /* renamed from: w */
    public int f245014w;

    /* renamed from: w1 */
    public int f245015w1;

    /* renamed from: x */
    public String f245016x;

    /* renamed from: x0 */
    public String f245017x0;

    /* renamed from: x1 */
    public String f245018x1;

    /* renamed from: y */
    public long f245019y;

    /* renamed from: y0 */
    public String f245020y0;

    /* renamed from: y1 */
    public String f245021y1;

    /* renamed from: z */
    public String f245022z;

    /* renamed from: z1 */
    public String f245023z1;

    static {
        new uc0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public uc0 parseFrom(byte[] bArr) {
        return (uc0) super.parseFrom(bArr);
    }

    public uc0 c(long j16) {
        this.f244991f = j16;
        this.Z1.put(3, Boolean.TRUE);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof uc0)) {
            return false;
        }
        uc0 uc0Var = (uc0) fVar;
        return oy0.f.a(Long.valueOf(this.f244989d), Long.valueOf(uc0Var.f244989d)) && oy0.f.a(Integer.valueOf(this.f244990e), Integer.valueOf(uc0Var.f244990e)) && oy0.f.a(Long.valueOf(this.f244991f), Long.valueOf(uc0Var.f244991f)) && oy0.f.a(Long.valueOf(this.f244992g), Long.valueOf(uc0Var.f244992g)) && oy0.f.a(this.f244993h, uc0Var.f244993h) && oy0.f.a(Long.valueOf(this.f244994i), Long.valueOf(uc0Var.f244994i)) && oy0.f.a(Long.valueOf(this.f244996m), Long.valueOf(uc0Var.f244996m)) && oy0.f.a(this.f244997n, uc0Var.f244997n) && oy0.f.a(Long.valueOf(this.f244998o), Long.valueOf(uc0Var.f244998o)) && oy0.f.a(this.f244999p, uc0Var.f244999p) && oy0.f.a(Long.valueOf(this.f245002q), Long.valueOf(uc0Var.f245002q)) && oy0.f.a(Long.valueOf(this.f245004r), Long.valueOf(uc0Var.f245004r)) && oy0.f.a(this.f245006s, uc0Var.f245006s) && oy0.f.a(this.f245008t, uc0Var.f245008t) && oy0.f.a(Long.valueOf(this.f245010u), Long.valueOf(uc0Var.f245010u)) && oy0.f.a(this.f245012v, uc0Var.f245012v) && oy0.f.a(Integer.valueOf(this.f245014w), Integer.valueOf(uc0Var.f245014w)) && oy0.f.a(this.f245016x, uc0Var.f245016x) && oy0.f.a(Long.valueOf(this.f245019y), Long.valueOf(uc0Var.f245019y)) && oy0.f.a(this.f245022z, uc0Var.f245022z) && oy0.f.a(this.A, uc0Var.A) && oy0.f.a(this.B, uc0Var.B) && oy0.f.a(this.C, uc0Var.C) && oy0.f.a(this.D, uc0Var.D) && oy0.f.a(Integer.valueOf(this.E), Integer.valueOf(uc0Var.E)) && oy0.f.a(this.F, uc0Var.F) && oy0.f.a(Integer.valueOf(this.G), Integer.valueOf(uc0Var.G)) && oy0.f.a(Long.valueOf(this.H), Long.valueOf(uc0Var.H)) && oy0.f.a(Integer.valueOf(this.I), Integer.valueOf(uc0Var.I)) && oy0.f.a(Integer.valueOf(this.f244988J), Integer.valueOf(uc0Var.f244988J)) && oy0.f.a(Integer.valueOf(this.K), Integer.valueOf(uc0Var.K)) && oy0.f.a(Integer.valueOf(this.L), Integer.valueOf(uc0Var.L)) && oy0.f.a(Integer.valueOf(this.M), Integer.valueOf(uc0Var.M)) && oy0.f.a(Integer.valueOf(this.N), Integer.valueOf(uc0Var.N)) && oy0.f.a(this.P, uc0Var.P) && oy0.f.a(Long.valueOf(this.Q), Long.valueOf(uc0Var.Q)) && oy0.f.a(Long.valueOf(this.R), Long.valueOf(uc0Var.R)) && oy0.f.a(Integer.valueOf(this.S), Integer.valueOf(uc0Var.S)) && oy0.f.a(Integer.valueOf(this.T), Integer.valueOf(uc0Var.T)) && oy0.f.a(Integer.valueOf(this.U), Integer.valueOf(uc0Var.U)) && oy0.f.a(Integer.valueOf(this.V), Integer.valueOf(uc0Var.V)) && oy0.f.a(Integer.valueOf(this.W), Integer.valueOf(uc0Var.W)) && oy0.f.a(Integer.valueOf(this.X), Integer.valueOf(uc0Var.X)) && oy0.f.a(this.Y, uc0Var.Y) && oy0.f.a(Integer.valueOf(this.Z), Integer.valueOf(uc0Var.Z)) && oy0.f.a(this.f245000p0, uc0Var.f245000p0) && oy0.f.a(this.f245017x0, uc0Var.f245017x0) && oy0.f.a(this.f245020y0, uc0Var.f245020y0) && oy0.f.a(this.f244995l1, uc0Var.f244995l1) && oy0.f.a(this.f245001p1, uc0Var.f245001p1) && oy0.f.a(this.f245003q1, uc0Var.f245003q1) && oy0.f.a(Integer.valueOf(this.f245005r1), Integer.valueOf(uc0Var.f245005r1)) && oy0.f.a(Integer.valueOf(this.f245007s1), Integer.valueOf(uc0Var.f245007s1)) && oy0.f.a(this.f245009t1, uc0Var.f245009t1) && oy0.f.a(Integer.valueOf(this.f245011u1), Integer.valueOf(uc0Var.f245011u1)) && oy0.f.a(Integer.valueOf(this.f245013v1), Integer.valueOf(uc0Var.f245013v1)) && oy0.f.a(Integer.valueOf(this.f245015w1), Integer.valueOf(uc0Var.f245015w1)) && oy0.f.a(this.f245018x1, uc0Var.f245018x1) && oy0.f.a(this.f245021y1, uc0Var.f245021y1) && oy0.f.a(this.f245023z1, uc0Var.f245023z1) && oy0.f.a(this.A1, uc0Var.A1) && oy0.f.a(Integer.valueOf(this.B1), Integer.valueOf(uc0Var.B1)) && oy0.f.a(this.C1, uc0Var.C1) && oy0.f.a(this.D1, uc0Var.D1) && oy0.f.a(this.E1, uc0Var.E1) && oy0.f.a(this.F1, uc0Var.F1) && oy0.f.a(Integer.valueOf(this.G1), Integer.valueOf(uc0Var.G1)) && oy0.f.a(Integer.valueOf(this.H1), Integer.valueOf(uc0Var.H1)) && oy0.f.a(this.I1, uc0Var.I1) && oy0.f.a(this.J1, uc0Var.J1) && oy0.f.a(this.K1, uc0Var.K1) && oy0.f.a(this.L1, uc0Var.L1) && oy0.f.a(this.M1, uc0Var.M1) && oy0.f.a(this.N1, uc0Var.N1) && oy0.f.a(this.O1, uc0Var.O1) && oy0.f.a(this.P1, uc0Var.P1) && oy0.f.a(this.Q1, uc0Var.Q1) && oy0.f.a(this.R1, uc0Var.R1) && oy0.f.a(Long.valueOf(this.S1), Long.valueOf(uc0Var.S1)) && oy0.f.a(this.T1, uc0Var.T1) && oy0.f.a(this.U1, uc0Var.U1) && oy0.f.a(this.V1, uc0Var.V1) && oy0.f.a(this.W1, uc0Var.W1) && oy0.f.a(Integer.valueOf(this.X1), Integer.valueOf(uc0Var.X1)) && oy0.f.a(Integer.valueOf(this.Y1), Integer.valueOf(uc0Var.Y1));
    }

    public boolean hasFieldNumber(int i16) {
        return Boolean.TRUE.equals(this.Z1.get(Integer.valueOf(i16)));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new uc0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (hasFieldNumber(1)) {
                aVar.h(1, this.f244989d);
            }
            if (hasFieldNumber(2)) {
                aVar.f(2, this.f244990e);
            }
            if (hasFieldNumber(3)) {
                aVar.h(3, this.f244991f);
            }
            if (hasFieldNumber(4)) {
                aVar.h(4, this.f244992g);
            }
            if (this.f244993h != null && hasFieldNumber(101)) {
                aVar.j(101, this.f244993h);
            }
            if (hasFieldNumber(102)) {
                aVar.h(102, this.f244994i);
            }
            if (hasFieldNumber(103)) {
                aVar.h(103, this.f244996m);
            }
            if (this.f244997n != null && hasFieldNumber(104)) {
                aVar.j(104, this.f244997n);
            }
            if (hasFieldNumber(201)) {
                aVar.h(201, this.f244998o);
            }
            if (this.f244999p != null && hasFieldNumber(202)) {
                aVar.j(202, this.f244999p);
            }
            if (hasFieldNumber(203)) {
                aVar.h(203, this.f245002q);
            }
            if (hasFieldNumber(204)) {
                aVar.h(204, this.f245004r);
            }
            if (this.f245006s != null && hasFieldNumber(205)) {
                aVar.i(205, this.f245006s.computeSize());
                this.f245006s.writeFields(aVar);
            }
            if (this.f245008t != null && hasFieldNumber(301)) {
                aVar.j(301, this.f245008t);
            }
            if (hasFieldNumber(302)) {
                aVar.h(302, this.f245010u);
            }
            if (this.f245012v != null && hasFieldNumber(303)) {
                aVar.j(303, this.f245012v);
            }
            if (hasFieldNumber(304)) {
                aVar.f(304, this.f245014w);
            }
            if (this.f245016x != null && hasFieldNumber(305)) {
                aVar.j(305, this.f245016x);
            }
            if (hasFieldNumber(ITPEventID.RICH_MEDIA_SYNCHRONIZER_RESET)) {
                aVar.h(ITPEventID.RICH_MEDIA_SYNCHRONIZER_RESET, this.f245019y);
            }
            if (this.f245022z != null && hasFieldNumber(ITPEventID.RICH_MEDIA_SYNCHRONIZER_RELEASE)) {
                aVar.j(ITPEventID.RICH_MEDIA_SYNCHRONIZER_RELEASE, this.f245022z);
            }
            if (this.A != null && hasFieldNumber(ITPEventID.RICH_MEDIA_SYNCHRONIZER_ON_ERROR)) {
                aVar.j(ITPEventID.RICH_MEDIA_SYNCHRONIZER_ON_ERROR, this.A);
            }
            if (this.B != null && hasFieldNumber(ITPEventID.RICH_MEDIA_SYNCHRONIZER_SET_URL)) {
                aVar.j(ITPEventID.RICH_MEDIA_SYNCHRONIZER_SET_URL, this.B);
            }
            if (this.C != null && hasFieldNumber(310)) {
                aVar.j(310, this.C);
            }
            if (this.D != null && hasFieldNumber(311)) {
                aVar.j(311, this.D);
            }
            if (hasFieldNumber(312)) {
                aVar.f(312, this.E);
            }
            if (this.F != null && hasFieldNumber(313)) {
                aVar.j(313, this.F);
            }
            if (hasFieldNumber(314)) {
                aVar.f(314, this.G);
            }
            if (hasFieldNumber(e81.n.CTRL_INDEX)) {
                aVar.h(e81.n.CTRL_INDEX, this.H);
            }
            if (hasFieldNumber(e81.e.CTRL_INDEX)) {
                aVar.f(e81.e.CTRL_INDEX, this.I);
            }
            if (hasFieldNumber(e81.j.CTRL_INDEX)) {
                aVar.f(e81.j.CTRL_INDEX, this.f244988J);
            }
            if (hasFieldNumber(e81.f.CTRL_INDEX)) {
                aVar.f(e81.f.CTRL_INDEX, this.K);
            }
            if (hasFieldNumber(319)) {
                aVar.f(319, this.L);
            }
            if (hasFieldNumber(com.tencent.mapsdk.internal.km.f31538e)) {
                aVar.f(com.tencent.mapsdk.internal.km.f31538e, this.M);
            }
            if (hasFieldNumber(321)) {
                aVar.f(321, this.N);
            }
            if (this.P != null && hasFieldNumber(322)) {
                aVar.j(322, this.P);
            }
            if (hasFieldNumber(com.tencent.mm.plugin.appbrand.jsapi.ge.CTRL_INDEX)) {
                aVar.h(com.tencent.mm.plugin.appbrand.jsapi.ge.CTRL_INDEX, this.Q);
            }
            if (hasFieldNumber(com.tencent.mm.plugin.appbrand.jsapi.p3.CTRL_INDEX)) {
                aVar.h(com.tencent.mm.plugin.appbrand.jsapi.p3.CTRL_INDEX, this.R);
            }
            if (hasFieldNumber(325)) {
                aVar.f(325, this.S);
            }
            if (hasFieldNumber(326)) {
                aVar.f(326, this.T);
            }
            if (hasFieldNumber(327)) {
                aVar.f(327, this.U);
            }
            if (hasFieldNumber(328)) {
                aVar.f(328, this.V);
            }
            if (hasFieldNumber(329)) {
                aVar.f(329, this.W);
            }
            if (hasFieldNumber(330)) {
                aVar.f(330, this.X);
            }
            if (this.Y != null && hasFieldNumber(331)) {
                aVar.j(331, this.Y);
            }
            if (hasFieldNumber(332)) {
                aVar.f(332, this.Z);
            }
            if (this.f245000p0 != null && hasFieldNumber(333)) {
                aVar.j(333, this.f245000p0);
            }
            if (this.f245017x0 != null && hasFieldNumber(341)) {
                aVar.j(341, this.f245017x0);
            }
            if (this.f245020y0 != null && hasFieldNumber(com.tencent.mm.plugin.appbrand.jsapi.coverview.n.CTRL_INDEX)) {
                aVar.j(com.tencent.mm.plugin.appbrand.jsapi.coverview.n.CTRL_INDEX, this.f245020y0);
            }
            if (this.f244995l1 != null && hasFieldNumber(q51.t1.CTRL_INDEX)) {
                aVar.j(q51.t1.CTRL_INDEX, this.f244995l1);
            }
            if (this.f245001p1 != null && hasFieldNumber(344)) {
                aVar.j(344, this.f245001p1);
            }
            if (this.f245003q1 != null && hasFieldNumber(345)) {
                aVar.i(345, this.f245003q1.computeSize());
                this.f245003q1.writeFields(aVar);
            }
            if (hasFieldNumber(u51.q.CTRL_INDEX)) {
                aVar.f(u51.q.CTRL_INDEX, this.f245005r1);
            }
            if (hasFieldNumber(501)) {
                aVar.f(501, this.f245007s1);
            }
            if (this.f245009t1 != null && hasFieldNumber(502)) {
                aVar.j(502, this.f245009t1);
            }
            if (hasFieldNumber(601)) {
                aVar.f(601, this.f245011u1);
            }
            if (hasFieldNumber(602)) {
                aVar.f(602, this.f245013v1);
            }
            if (hasFieldNumber(701)) {
                aVar.f(701, this.f245015w1);
            }
            if (this.f245018x1 != null && hasFieldNumber(702)) {
                aVar.j(702, this.f245018x1);
            }
            if (this.f245021y1 != null && hasFieldNumber(704)) {
                aVar.j(704, this.f245021y1);
            }
            if (this.f245023z1 != null && hasFieldNumber(com.tencent.mm.plugin.appbrand.jsapi.share.o0.CTRL_INDEX)) {
                aVar.j(com.tencent.mm.plugin.appbrand.jsapi.share.o0.CTRL_INDEX, this.f245023z1);
            }
            if (this.A1 != null && hasFieldNumber(802)) {
                aVar.j(802, this.A1);
            }
            if (hasFieldNumber(803)) {
                aVar.f(803, this.B1);
            }
            if (this.C1 != null && hasFieldNumber(804)) {
                aVar.j(804, this.C1);
            }
            if (this.D1 != null && hasFieldNumber(805)) {
                aVar.j(805, this.D1);
            }
            if (this.E1 != null && hasFieldNumber(806)) {
                aVar.j(806, this.E1);
            }
            if (this.F1 != null && hasFieldNumber(807)) {
                aVar.j(807, this.F1);
            }
            if (hasFieldNumber(808)) {
                aVar.f(808, this.G1);
            }
            if (hasFieldNumber(809)) {
                aVar.f(809, this.H1);
            }
            if (this.I1 != null && hasFieldNumber(810)) {
                aVar.j(810, this.I1);
            }
            if (this.J1 != null && hasFieldNumber(811)) {
                aVar.j(811, this.J1);
            }
            if (this.K1 != null && hasFieldNumber(c61.l.CTRL_INDEX)) {
                aVar.j(c61.l.CTRL_INDEX, this.K1);
            }
            if (this.L1 != null && hasFieldNumber(c61.j.CTRL_INDEX)) {
                aVar.j(c61.j.CTRL_INDEX, this.L1);
            }
            if (this.M1 != null && hasFieldNumber(c61.u.CTRL_INDEX)) {
                aVar.j(c61.u.CTRL_INDEX, this.M1);
            }
            if (this.N1 != null && hasFieldNumber(e41.p.CTRL_INDEX)) {
                aVar.j(e41.p.CTRL_INDEX, this.N1);
            }
            if (this.O1 != null && hasFieldNumber(816)) {
                aVar.j(816, this.O1);
            }
            if (this.P1 != null && hasFieldNumber(817)) {
                aVar.j(817, this.P1);
            }
            if (this.Q1 != null && hasFieldNumber(818)) {
                aVar.j(818, this.Q1);
            }
            if (this.R1 != null && hasFieldNumber(819)) {
                aVar.j(819, this.R1);
            }
            if (hasFieldNumber(com.tencent.mm.plugin.appbrand.jsapi.pay.d1.CTRL_INDEX)) {
                aVar.h(com.tencent.mm.plugin.appbrand.jsapi.pay.d1.CTRL_INDEX, this.S1);
            }
            if (this.T1 != null && hasFieldNumber(c61.h.CTRL_INDEX)) {
                aVar.j(c61.h.CTRL_INDEX, this.T1);
            }
            if (this.U1 != null && hasFieldNumber(822)) {
                aVar.j(822, this.U1);
            }
            if (this.V1 != null && hasFieldNumber(823)) {
                aVar.j(823, this.V1);
            }
            if (this.W1 != null && hasFieldNumber(824)) {
                aVar.i(824, this.W1.computeSize());
                this.W1.writeFields(aVar);
            }
            if (hasFieldNumber(825)) {
                aVar.f(825, this.X1);
            }
            if (hasFieldNumber(826)) {
                aVar.f(826, this.Y1);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = hasFieldNumber(1) ? gl5.a.h(1, this.f244989d) + 0 : 0;
            if (hasFieldNumber(2)) {
                iH += gl5.a.f(2, this.f244990e);
            }
            if (hasFieldNumber(3)) {
                iH += gl5.a.h(3, this.f244991f);
            }
            if (hasFieldNumber(4)) {
                iH += gl5.a.h(4, this.f244992g);
            }
            if (this.f244993h != null && hasFieldNumber(101)) {
                iH += gl5.a.j(101, this.f244993h);
            }
            if (hasFieldNumber(102)) {
                iH += gl5.a.h(102, this.f244994i);
            }
            if (hasFieldNumber(103)) {
                iH += gl5.a.h(103, this.f244996m);
            }
            if (this.f244997n != null && hasFieldNumber(104)) {
                iH += gl5.a.j(104, this.f244997n);
            }
            if (hasFieldNumber(201)) {
                iH += gl5.a.h(201, this.f244998o);
            }
            if (this.f244999p != null && hasFieldNumber(202)) {
                iH += gl5.a.j(202, this.f244999p);
            }
            if (hasFieldNumber(203)) {
                iH += gl5.a.h(203, this.f245002q);
            }
            if (hasFieldNumber(204)) {
                iH += gl5.a.h(204, this.f245004r);
            }
            if (this.f245006s != null && hasFieldNumber(205)) {
                iH += gl5.a.i(205, this.f245006s.computeSize());
            }
            if (this.f245008t != null && hasFieldNumber(301)) {
                iH += gl5.a.j(301, this.f245008t);
            }
            if (hasFieldNumber(302)) {
                iH += gl5.a.h(302, this.f245010u);
            }
            if (this.f245012v != null && hasFieldNumber(303)) {
                iH += gl5.a.j(303, this.f245012v);
            }
            if (hasFieldNumber(304)) {
                iH += gl5.a.f(304, this.f245014w);
            }
            if (this.f245016x != null && hasFieldNumber(305)) {
                iH += gl5.a.j(305, this.f245016x);
            }
            if (hasFieldNumber(ITPEventID.RICH_MEDIA_SYNCHRONIZER_RESET)) {
                iH += gl5.a.h(ITPEventID.RICH_MEDIA_SYNCHRONIZER_RESET, this.f245019y);
            }
            if (this.f245022z != null && hasFieldNumber(ITPEventID.RICH_MEDIA_SYNCHRONIZER_RELEASE)) {
                iH += gl5.a.j(ITPEventID.RICH_MEDIA_SYNCHRONIZER_RELEASE, this.f245022z);
            }
            if (this.A != null && hasFieldNumber(ITPEventID.RICH_MEDIA_SYNCHRONIZER_ON_ERROR)) {
                iH += gl5.a.j(ITPEventID.RICH_MEDIA_SYNCHRONIZER_ON_ERROR, this.A);
            }
            if (this.B != null && hasFieldNumber(ITPEventID.RICH_MEDIA_SYNCHRONIZER_SET_URL)) {
                iH += gl5.a.j(ITPEventID.RICH_MEDIA_SYNCHRONIZER_SET_URL, this.B);
            }
            if (this.C != null && hasFieldNumber(310)) {
                iH += gl5.a.j(310, this.C);
            }
            if (this.D != null && hasFieldNumber(311)) {
                iH += gl5.a.j(311, this.D);
            }
            if (hasFieldNumber(312)) {
                iH += gl5.a.f(312, this.E);
            }
            if (this.F != null && hasFieldNumber(313)) {
                iH += gl5.a.j(313, this.F);
            }
            if (hasFieldNumber(314)) {
                iH += gl5.a.f(314, this.G);
            }
            if (hasFieldNumber(e81.n.CTRL_INDEX)) {
                iH += gl5.a.h(e81.n.CTRL_INDEX, this.H);
            }
            if (hasFieldNumber(e81.e.CTRL_INDEX)) {
                iH += gl5.a.f(e81.e.CTRL_INDEX, this.I);
            }
            if (hasFieldNumber(e81.j.CTRL_INDEX)) {
                iH += gl5.a.f(e81.j.CTRL_INDEX, this.f244988J);
            }
            if (hasFieldNumber(e81.f.CTRL_INDEX)) {
                iH += gl5.a.f(e81.f.CTRL_INDEX, this.K);
            }
            if (hasFieldNumber(319)) {
                iH += gl5.a.f(319, this.L);
            }
            if (hasFieldNumber(com.tencent.mapsdk.internal.km.f31538e)) {
                iH += gl5.a.f(com.tencent.mapsdk.internal.km.f31538e, this.M);
            }
            if (hasFieldNumber(321)) {
                iH += gl5.a.f(321, this.N);
            }
            if (this.P != null && hasFieldNumber(322)) {
                iH += gl5.a.j(322, this.P);
            }
            if (hasFieldNumber(com.tencent.mm.plugin.appbrand.jsapi.ge.CTRL_INDEX)) {
                iH += gl5.a.h(com.tencent.mm.plugin.appbrand.jsapi.ge.CTRL_INDEX, this.Q);
            }
            if (hasFieldNumber(com.tencent.mm.plugin.appbrand.jsapi.p3.CTRL_INDEX)) {
                iH += gl5.a.h(com.tencent.mm.plugin.appbrand.jsapi.p3.CTRL_INDEX, this.R);
            }
            if (hasFieldNumber(325)) {
                iH += gl5.a.f(325, this.S);
            }
            if (hasFieldNumber(326)) {
                iH += gl5.a.f(326, this.T);
            }
            if (hasFieldNumber(327)) {
                iH += gl5.a.f(327, this.U);
            }
            if (hasFieldNumber(328)) {
                iH += gl5.a.f(328, this.V);
            }
            if (hasFieldNumber(329)) {
                iH += gl5.a.f(329, this.W);
            }
            if (hasFieldNumber(330)) {
                iH += gl5.a.f(330, this.X);
            }
            if (this.Y != null && hasFieldNumber(331)) {
                iH += gl5.a.j(331, this.Y);
            }
            if (hasFieldNumber(332)) {
                iH += gl5.a.f(332, this.Z);
            }
            if (this.f245000p0 != null && hasFieldNumber(333)) {
                iH += gl5.a.j(333, this.f245000p0);
            }
            if (this.f245017x0 != null && hasFieldNumber(341)) {
                iH += gl5.a.j(341, this.f245017x0);
            }
            if (this.f245020y0 != null && hasFieldNumber(com.tencent.mm.plugin.appbrand.jsapi.coverview.n.CTRL_INDEX)) {
                iH += gl5.a.j(com.tencent.mm.plugin.appbrand.jsapi.coverview.n.CTRL_INDEX, this.f245020y0);
            }
            if (this.f244995l1 != null && hasFieldNumber(q51.t1.CTRL_INDEX)) {
                iH += gl5.a.j(q51.t1.CTRL_INDEX, this.f244995l1);
            }
            if (this.f245001p1 != null && hasFieldNumber(344)) {
                iH += gl5.a.j(344, this.f245001p1);
            }
            if (this.f245003q1 != null && hasFieldNumber(345)) {
                iH += gl5.a.i(345, this.f245003q1.computeSize());
            }
            if (hasFieldNumber(u51.q.CTRL_INDEX)) {
                iH += gl5.a.f(u51.q.CTRL_INDEX, this.f245005r1);
            }
            if (hasFieldNumber(501)) {
                iH += gl5.a.f(501, this.f245007s1);
            }
            if (this.f245009t1 != null && hasFieldNumber(502)) {
                iH += gl5.a.j(502, this.f245009t1);
            }
            if (hasFieldNumber(601)) {
                iH += gl5.a.f(601, this.f245011u1);
            }
            if (hasFieldNumber(602)) {
                iH += gl5.a.f(602, this.f245013v1);
            }
            if (hasFieldNumber(701)) {
                iH += gl5.a.f(701, this.f245015w1);
            }
            if (this.f245018x1 != null && hasFieldNumber(702)) {
                iH += gl5.a.j(702, this.f245018x1);
            }
            if (this.f245021y1 != null && hasFieldNumber(704)) {
                iH += gl5.a.j(704, this.f245021y1);
            }
            if (this.f245023z1 != null && hasFieldNumber(com.tencent.mm.plugin.appbrand.jsapi.share.o0.CTRL_INDEX)) {
                iH += gl5.a.j(com.tencent.mm.plugin.appbrand.jsapi.share.o0.CTRL_INDEX, this.f245023z1);
            }
            if (this.A1 != null && hasFieldNumber(802)) {
                iH += gl5.a.j(802, this.A1);
            }
            if (hasFieldNumber(803)) {
                iH += gl5.a.f(803, this.B1);
            }
            if (this.C1 != null && hasFieldNumber(804)) {
                iH += gl5.a.j(804, this.C1);
            }
            if (this.D1 != null && hasFieldNumber(805)) {
                iH += gl5.a.j(805, this.D1);
            }
            if (this.E1 != null && hasFieldNumber(806)) {
                iH += gl5.a.j(806, this.E1);
            }
            if (this.F1 != null && hasFieldNumber(807)) {
                iH += gl5.a.j(807, this.F1);
            }
            if (hasFieldNumber(808)) {
                iH += gl5.a.f(808, this.G1);
            }
            if (hasFieldNumber(809)) {
                iH += gl5.a.f(809, this.H1);
            }
            if (this.I1 != null && hasFieldNumber(810)) {
                iH += gl5.a.j(810, this.I1);
            }
            if (this.J1 != null && hasFieldNumber(811)) {
                iH += gl5.a.j(811, this.J1);
            }
            if (this.K1 != null && hasFieldNumber(c61.l.CTRL_INDEX)) {
                iH += gl5.a.j(c61.l.CTRL_INDEX, this.K1);
            }
            if (this.L1 != null && hasFieldNumber(c61.j.CTRL_INDEX)) {
                iH += gl5.a.j(c61.j.CTRL_INDEX, this.L1);
            }
            if (this.M1 != null && hasFieldNumber(c61.u.CTRL_INDEX)) {
                iH += gl5.a.j(c61.u.CTRL_INDEX, this.M1);
            }
            if (this.N1 != null && hasFieldNumber(e41.p.CTRL_INDEX)) {
                iH += gl5.a.j(e41.p.CTRL_INDEX, this.N1);
            }
            if (this.O1 != null && hasFieldNumber(816)) {
                iH += gl5.a.j(816, this.O1);
            }
            if (this.P1 != null && hasFieldNumber(817)) {
                iH += gl5.a.j(817, this.P1);
            }
            if (this.Q1 != null && hasFieldNumber(818)) {
                iH += gl5.a.j(818, this.Q1);
            }
            if (this.R1 != null && hasFieldNumber(819)) {
                iH += gl5.a.j(819, this.R1);
            }
            if (hasFieldNumber(com.tencent.mm.plugin.appbrand.jsapi.pay.d1.CTRL_INDEX)) {
                iH += gl5.a.h(com.tencent.mm.plugin.appbrand.jsapi.pay.d1.CTRL_INDEX, this.S1);
            }
            if (this.T1 != null && hasFieldNumber(c61.h.CTRL_INDEX)) {
                iH += gl5.a.j(c61.h.CTRL_INDEX, this.T1);
            }
            if (this.U1 != null && hasFieldNumber(822)) {
                iH += gl5.a.j(822, this.U1);
            }
            if (this.V1 != null && hasFieldNumber(823)) {
                iH += gl5.a.j(823, this.V1);
            }
            if (this.W1 != null && hasFieldNumber(824)) {
                iH += gl5.a.i(824, this.W1.computeSize());
            }
            if (hasFieldNumber(825)) {
                iH += gl5.a.f(825, this.X1);
            }
            return hasFieldNumber(826) ? iH + gl5.a.f(826, this.Y1) : iH;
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
        ArrayMap arrayMap = this.Z1;
        if (iIntValue == 1) {
            this.f244989d = aVar3.i(iIntValue);
            arrayMap.put(1, Boolean.TRUE);
            return 0;
        }
        if (iIntValue == 2) {
            this.f244990e = aVar3.h(iIntValue);
            arrayMap.put(2, Boolean.TRUE);
            return 0;
        }
        if (iIntValue == 3) {
            this.f244991f = aVar3.i(iIntValue);
            arrayMap.put(3, Boolean.TRUE);
            return 0;
        }
        if (iIntValue == 4) {
            this.f244992g = aVar3.i(iIntValue);
            arrayMap.put(4, Boolean.TRUE);
            return 0;
        }
        if (iIntValue == 501) {
            this.f245007s1 = aVar3.h(iIntValue);
            arrayMap.put(501, Boolean.TRUE);
            return 0;
        }
        if (iIntValue == 502) {
            this.f245009t1 = aVar3.k(iIntValue);
            arrayMap.put(502, Boolean.TRUE);
            return 0;
        }
        if (iIntValue == 601) {
            this.f245011u1 = aVar3.h(iIntValue);
            arrayMap.put(601, Boolean.TRUE);
            return 0;
        }
        if (iIntValue == 602) {
            this.f245013v1 = aVar3.h(iIntValue);
            arrayMap.put(602, Boolean.TRUE);
            return 0;
        }
        if (iIntValue == 701) {
            this.f245015w1 = aVar3.h(iIntValue);
            arrayMap.put(701, Boolean.TRUE);
            return 0;
        }
        if (iIntValue == 702) {
            this.f245018x1 = aVar3.k(iIntValue);
            arrayMap.put(702, Boolean.TRUE);
            return 0;
        }
        if (iIntValue == 704) {
            this.f245021y1 = aVar3.k(iIntValue);
            arrayMap.put(704, Boolean.TRUE);
            return 0;
        }
        switch (iIntValue) {
            case 101:
                this.f244993h = aVar3.k(iIntValue);
                arrayMap.put(101, Boolean.TRUE);
                return 0;
            case 102:
                this.f244994i = aVar3.i(iIntValue);
                arrayMap.put(102, Boolean.TRUE);
                return 0;
            case 103:
                this.f244996m = aVar3.i(iIntValue);
                arrayMap.put(103, Boolean.TRUE);
                return 0;
            case 104:
                this.f244997n = aVar3.k(iIntValue);
                arrayMap.put(104, Boolean.TRUE);
                return 0;
            default:
                switch (iIntValue) {
                    case 201:
                        this.f244998o = aVar3.i(iIntValue);
                        arrayMap.put(201, Boolean.TRUE);
                        return 0;
                    case 202:
                        this.f244999p = aVar3.k(iIntValue);
                        arrayMap.put(202, Boolean.TRUE);
                        return 0;
                    case 203:
                        this.f245002q = aVar3.i(iIntValue);
                        arrayMap.put(203, Boolean.TRUE);
                        return 0;
                    case 204:
                        this.f245004r = aVar3.i(iIntValue);
                        arrayMap.put(204, Boolean.TRUE);
                        return 0;
                    case 205:
                        LinkedList linkedListJ = aVar3.j(iIntValue);
                        int size = linkedListJ.size();
                        for (int i17 = 0; i17 < size; i17++) {
                            byte[] bArr = (byte[]) linkedListJ.get(i17);
                            l7 l7Var = new l7();
                            if (bArr != null && bArr.length > 0) {
                                l7Var.parseFrom(bArr);
                            }
                            this.f245006s = l7Var;
                        }
                        arrayMap.put(205, Boolean.TRUE);
                        return 0;
                    default:
                        switch (iIntValue) {
                            case 301:
                                this.f245008t = aVar3.k(iIntValue);
                                arrayMap.put(301, Boolean.TRUE);
                                return 0;
                            case 302:
                                this.f245010u = aVar3.i(iIntValue);
                                arrayMap.put(302, Boolean.TRUE);
                                return 0;
                            case 303:
                                this.f245012v = aVar3.k(iIntValue);
                                arrayMap.put(303, Boolean.TRUE);
                                return 0;
                            case 304:
                                this.f245014w = aVar3.h(iIntValue);
                                arrayMap.put(304, Boolean.TRUE);
                                return 0;
                            case 305:
                                this.f245016x = aVar3.k(iIntValue);
                                arrayMap.put(305, Boolean.TRUE);
                                return 0;
                            case ITPEventID.RICH_MEDIA_SYNCHRONIZER_RESET /* 306 */:
                                this.f245019y = aVar3.i(iIntValue);
                                arrayMap.put(Integer.valueOf(ITPEventID.RICH_MEDIA_SYNCHRONIZER_RESET), Boolean.TRUE);
                                return 0;
                            case ITPEventID.RICH_MEDIA_SYNCHRONIZER_RELEASE /* 307 */:
                                this.f245022z = aVar3.k(iIntValue);
                                arrayMap.put(Integer.valueOf(ITPEventID.RICH_MEDIA_SYNCHRONIZER_RELEASE), Boolean.TRUE);
                                return 0;
                            case ITPEventID.RICH_MEDIA_SYNCHRONIZER_ON_ERROR /* 308 */:
                                this.A = aVar3.k(iIntValue);
                                arrayMap.put(Integer.valueOf(ITPEventID.RICH_MEDIA_SYNCHRONIZER_ON_ERROR), Boolean.TRUE);
                                return 0;
                            case ITPEventID.RICH_MEDIA_SYNCHRONIZER_SET_URL /* 309 */:
                                this.B = aVar3.k(iIntValue);
                                arrayMap.put(Integer.valueOf(ITPEventID.RICH_MEDIA_SYNCHRONIZER_SET_URL), Boolean.TRUE);
                                return 0;
                            case 310:
                                this.C = aVar3.k(iIntValue);
                                arrayMap.put(310, Boolean.TRUE);
                                return 0;
                            case 311:
                                this.D = aVar3.k(iIntValue);
                                arrayMap.put(311, Boolean.TRUE);
                                return 0;
                            case 312:
                                this.E = aVar3.h(iIntValue);
                                arrayMap.put(312, Boolean.TRUE);
                                return 0;
                            case 313:
                                this.F = aVar3.k(iIntValue);
                                arrayMap.put(313, Boolean.TRUE);
                                return 0;
                            case 314:
                                this.G = aVar3.h(iIntValue);
                                arrayMap.put(314, Boolean.TRUE);
                                return 0;
                            case e81.n.CTRL_INDEX /* 315 */:
                                this.H = aVar3.i(iIntValue);
                                arrayMap.put(Integer.valueOf(e81.n.CTRL_INDEX), Boolean.TRUE);
                                return 0;
                            case e81.e.CTRL_INDEX /* 316 */:
                                this.I = aVar3.h(iIntValue);
                                arrayMap.put(Integer.valueOf(e81.e.CTRL_INDEX), Boolean.TRUE);
                                return 0;
                            case e81.j.CTRL_INDEX /* 317 */:
                                this.f244988J = aVar3.h(iIntValue);
                                arrayMap.put(Integer.valueOf(e81.j.CTRL_INDEX), Boolean.TRUE);
                                return 0;
                            case e81.f.CTRL_INDEX /* 318 */:
                                this.K = aVar3.h(iIntValue);
                                arrayMap.put(Integer.valueOf(e81.f.CTRL_INDEX), Boolean.TRUE);
                                return 0;
                            case 319:
                                this.L = aVar3.h(iIntValue);
                                arrayMap.put(319, Boolean.TRUE);
                                return 0;
                            case com.tencent.mapsdk.internal.km.f31538e /* 320 */:
                                this.M = aVar3.h(iIntValue);
                                arrayMap.put(Integer.valueOf(com.tencent.mapsdk.internal.km.f31538e), Boolean.TRUE);
                                return 0;
                            case 321:
                                this.N = aVar3.h(iIntValue);
                                arrayMap.put(321, Boolean.TRUE);
                                return 0;
                            case 322:
                                this.P = aVar3.k(iIntValue);
                                arrayMap.put(322, Boolean.TRUE);
                                return 0;
                            case com.tencent.mm.plugin.appbrand.jsapi.ge.CTRL_INDEX /* 323 */:
                                this.Q = aVar3.i(iIntValue);
                                arrayMap.put(Integer.valueOf(com.tencent.mm.plugin.appbrand.jsapi.ge.CTRL_INDEX), Boolean.TRUE);
                                return 0;
                            case com.tencent.mm.plugin.appbrand.jsapi.p3.CTRL_INDEX /* 324 */:
                                this.R = aVar3.i(iIntValue);
                                arrayMap.put(Integer.valueOf(com.tencent.mm.plugin.appbrand.jsapi.p3.CTRL_INDEX), Boolean.TRUE);
                                return 0;
                            case 325:
                                this.S = aVar3.h(iIntValue);
                                arrayMap.put(325, Boolean.TRUE);
                                return 0;
                            case 326:
                                this.T = aVar3.h(iIntValue);
                                arrayMap.put(326, Boolean.TRUE);
                                return 0;
                            case 327:
                                this.U = aVar3.h(iIntValue);
                                arrayMap.put(327, Boolean.TRUE);
                                return 0;
                            case 328:
                                this.V = aVar3.h(iIntValue);
                                arrayMap.put(328, Boolean.TRUE);
                                return 0;
                            case 329:
                                this.W = aVar3.h(iIntValue);
                                arrayMap.put(329, Boolean.TRUE);
                                return 0;
                            case 330:
                                this.X = aVar3.h(iIntValue);
                                arrayMap.put(330, Boolean.TRUE);
                                return 0;
                            case 331:
                                this.Y = aVar3.k(iIntValue);
                                arrayMap.put(331, Boolean.TRUE);
                                return 0;
                            case 332:
                                this.Z = aVar3.h(iIntValue);
                                arrayMap.put(332, Boolean.TRUE);
                                return 0;
                            case 333:
                                this.f245000p0 = aVar3.k(iIntValue);
                                arrayMap.put(333, Boolean.TRUE);
                                return 0;
                            default:
                                switch (iIntValue) {
                                    case 341:
                                        this.f245017x0 = aVar3.k(iIntValue);
                                        arrayMap.put(341, Boolean.TRUE);
                                        return 0;
                                    case com.tencent.mm.plugin.appbrand.jsapi.coverview.n.CTRL_INDEX /* 342 */:
                                        this.f245020y0 = aVar3.k(iIntValue);
                                        arrayMap.put(Integer.valueOf(com.tencent.mm.plugin.appbrand.jsapi.coverview.n.CTRL_INDEX), Boolean.TRUE);
                                        return 0;
                                    case q51.t1.CTRL_INDEX /* 343 */:
                                        this.f244995l1 = aVar3.k(iIntValue);
                                        arrayMap.put(Integer.valueOf(q51.t1.CTRL_INDEX), Boolean.TRUE);
                                        return 0;
                                    case 344:
                                        this.f245001p1 = aVar3.k(iIntValue);
                                        arrayMap.put(344, Boolean.TRUE);
                                        return 0;
                                    case 345:
                                        LinkedList linkedListJ2 = aVar3.j(iIntValue);
                                        int size2 = linkedListJ2.size();
                                        for (int i18 = 0; i18 < size2; i18++) {
                                            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                                            n3 n3Var = new n3();
                                            if (bArr2 != null && bArr2.length > 0) {
                                                n3Var.parseFrom(bArr2);
                                            }
                                            this.f245003q1 = n3Var;
                                        }
                                        arrayMap.put(345, Boolean.TRUE);
                                        return 0;
                                    case u51.q.CTRL_INDEX /* 346 */:
                                        this.f245005r1 = aVar3.h(iIntValue);
                                        arrayMap.put(Integer.valueOf(u51.q.CTRL_INDEX), Boolean.TRUE);
                                        return 0;
                                    default:
                                        switch (iIntValue) {
                                            case com.tencent.mm.plugin.appbrand.jsapi.share.o0.CTRL_INDEX /* 801 */:
                                                this.f245023z1 = aVar3.k(iIntValue);
                                                arrayMap.put(Integer.valueOf(com.tencent.mm.plugin.appbrand.jsapi.share.o0.CTRL_INDEX), Boolean.TRUE);
                                                return 0;
                                            case 802:
                                                this.A1 = aVar3.k(iIntValue);
                                                arrayMap.put(802, Boolean.TRUE);
                                                return 0;
                                            case 803:
                                                this.B1 = aVar3.h(iIntValue);
                                                arrayMap.put(803, Boolean.TRUE);
                                                return 0;
                                            case 804:
                                                this.C1 = aVar3.k(iIntValue);
                                                arrayMap.put(804, Boolean.TRUE);
                                                return 0;
                                            case 805:
                                                this.D1 = aVar3.k(iIntValue);
                                                arrayMap.put(805, Boolean.TRUE);
                                                return 0;
                                            case 806:
                                                this.E1 = aVar3.k(iIntValue);
                                                arrayMap.put(806, Boolean.TRUE);
                                                return 0;
                                            case 807:
                                                this.F1 = aVar3.k(iIntValue);
                                                arrayMap.put(807, Boolean.TRUE);
                                                return 0;
                                            case 808:
                                                this.G1 = aVar3.h(iIntValue);
                                                arrayMap.put(808, Boolean.TRUE);
                                                return 0;
                                            case 809:
                                                this.H1 = aVar3.h(iIntValue);
                                                arrayMap.put(809, Boolean.TRUE);
                                                return 0;
                                            case 810:
                                                this.I1 = aVar3.k(iIntValue);
                                                arrayMap.put(810, Boolean.TRUE);
                                                return 0;
                                            case 811:
                                                this.J1 = aVar3.k(iIntValue);
                                                arrayMap.put(811, Boolean.TRUE);
                                                return 0;
                                            case c61.l.CTRL_INDEX /* 812 */:
                                                this.K1 = aVar3.k(iIntValue);
                                                arrayMap.put(Integer.valueOf(c61.l.CTRL_INDEX), Boolean.TRUE);
                                                return 0;
                                            case c61.j.CTRL_INDEX /* 813 */:
                                                this.L1 = aVar3.k(iIntValue);
                                                arrayMap.put(Integer.valueOf(c61.j.CTRL_INDEX), Boolean.TRUE);
                                                return 0;
                                            case c61.u.CTRL_INDEX /* 814 */:
                                                this.M1 = aVar3.k(iIntValue);
                                                arrayMap.put(Integer.valueOf(c61.u.CTRL_INDEX), Boolean.TRUE);
                                                return 0;
                                            case e41.p.CTRL_INDEX /* 815 */:
                                                this.N1 = aVar3.k(iIntValue);
                                                arrayMap.put(Integer.valueOf(e41.p.CTRL_INDEX), Boolean.TRUE);
                                                return 0;
                                            case 816:
                                                this.O1 = aVar3.k(iIntValue);
                                                arrayMap.put(816, Boolean.TRUE);
                                                return 0;
                                            case 817:
                                                this.P1 = aVar3.k(iIntValue);
                                                arrayMap.put(817, Boolean.TRUE);
                                                return 0;
                                            case 818:
                                                this.Q1 = aVar3.k(iIntValue);
                                                arrayMap.put(818, Boolean.TRUE);
                                                return 0;
                                            case 819:
                                                this.R1 = aVar3.k(iIntValue);
                                                arrayMap.put(819, Boolean.TRUE);
                                                return 0;
                                            case com.tencent.mm.plugin.appbrand.jsapi.pay.d1.CTRL_INDEX /* 820 */:
                                                this.S1 = aVar3.i(iIntValue);
                                                arrayMap.put(Integer.valueOf(com.tencent.mm.plugin.appbrand.jsapi.pay.d1.CTRL_INDEX), Boolean.TRUE);
                                                return 0;
                                            case c61.h.CTRL_INDEX /* 821 */:
                                                this.T1 = aVar3.k(iIntValue);
                                                arrayMap.put(Integer.valueOf(c61.h.CTRL_INDEX), Boolean.TRUE);
                                                return 0;
                                            case 822:
                                                this.U1 = aVar3.k(iIntValue);
                                                arrayMap.put(822, Boolean.TRUE);
                                                return 0;
                                            case 823:
                                                this.V1 = aVar3.k(iIntValue);
                                                arrayMap.put(823, Boolean.TRUE);
                                                return 0;
                                            case 824:
                                                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                                                int size3 = linkedListJ3.size();
                                                for (int i19 = 0; i19 < size3; i19++) {
                                                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                                                    m3 m3Var = new m3();
                                                    if (bArr3 != null && bArr3.length > 0) {
                                                        m3Var.parseFrom(bArr3);
                                                    }
                                                    this.W1 = m3Var;
                                                }
                                                arrayMap.put(824, Boolean.TRUE);
                                                return 0;
                                            case 825:
                                                this.X1 = aVar3.h(iIntValue);
                                                arrayMap.put(825, Boolean.TRUE);
                                                return 0;
                                            case 826:
                                                this.Y1 = aVar3.h(iIntValue);
                                                arrayMap.put(826, Boolean.TRUE);
                                                return 0;
                                            default:
                                                return -1;
                                        }
                                }
                        }
                }
        }
    }
}
