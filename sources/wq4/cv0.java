package wq4;

import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.qqmusic.mediaplayer.PlayerException;
import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class cv0 extends yf5 {
    public oj1 A;
    public os0 B;
    public long C;
    public du0 D;
    public v52 E;
    public ez5 F;
    public a71 G;
    public tj1 H;
    public vx1 I;
    public dr4 K;
    public FinderJumpInfo M;
    public com.tencent.mm.protobuf.g N;
    public ux1 P;
    public q22 Q;
    public FinderJumpInfo S;
    public qt1 T;
    public FinderJumpInfo U;
    public com.tencent.mm.protobuf.g V;
    public FinderJumpInfo W;
    public aj1 X;
    public m22 Y;
    public n22 Z;

    /* renamed from: d */
    public ns1 f396790d;

    /* renamed from: e */
    public rv1 f396791e;

    /* renamed from: f */
    public int f396792f;

    /* renamed from: g */
    public int f396793g;

    /* renamed from: h */
    public gk2 f396794h;

    /* renamed from: i */
    public FinderObject f396795i;

    /* renamed from: l1 */
    public b82 f396796l1;

    /* renamed from: n */
    public k52 f396798n;

    /* renamed from: p */
    public int f396800p;

    /* renamed from: p1 */
    public lq1 f396802p1;

    /* renamed from: q */
    public int f396803q;

    /* renamed from: q1 */
    public mq1 f396804q1;

    /* renamed from: r */
    public int f396805r;

    /* renamed from: r1 */
    public rq1 f396806r1;

    /* renamed from: s */
    public int f396807s;

    /* renamed from: s1 */
    public pa1 f396808s1;

    /* renamed from: t */
    public oz5 f396809t;

    /* renamed from: t1 */
    public rp1 f396810t1;

    /* renamed from: u */
    public sf1 f396811u;

    /* renamed from: u1 */
    public int f396812u1;

    /* renamed from: v */
    public qy1 f396813v;

    /* renamed from: v1 */
    public is4 f396814v1;

    /* renamed from: w */
    public int f396815w;

    /* renamed from: w1 */
    public ik1 f396816w1;

    /* renamed from: x1 */
    public boolean f396819x1;

    /* renamed from: y */
    public String f396820y;

    /* renamed from: y0 */
    public cp1 f396821y0;

    /* renamed from: y1 */
    public nv1 f396822y1;

    /* renamed from: z */
    public int f396823z;

    /* renamed from: m */
    public final LinkedList f396797m = new LinkedList();

    /* renamed from: o */
    public LinkedList f396799o = new LinkedList();

    /* renamed from: x */
    public final LinkedList f396817x = new LinkedList();

    /* renamed from: J */
    public final LinkedList f396789J = new LinkedList();
    public final LinkedList L = new LinkedList();
    public final LinkedList R = new LinkedList();

    /* renamed from: p0 */
    public final LinkedList f396801p0 = new LinkedList();

    /* renamed from: x0 */
    public final LinkedList f396818x0 = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cv0)) {
            return false;
        }
        cv0 cv0Var = (cv0) fVar;
        return oy0.f.a(this.BaseResponse, cv0Var.BaseResponse) && oy0.f.a(this.f396790d, cv0Var.f396790d) && oy0.f.a(this.f396791e, cv0Var.f396791e) && oy0.f.a(Integer.valueOf(this.f396792f), Integer.valueOf(cv0Var.f396792f)) && oy0.f.a(Integer.valueOf(this.f396793g), Integer.valueOf(cv0Var.f396793g)) && oy0.f.a(this.f396794h, cv0Var.f396794h) && oy0.f.a(this.f396795i, cv0Var.f396795i) && oy0.f.a(this.f396797m, cv0Var.f396797m) && oy0.f.a(this.f396798n, cv0Var.f396798n) && oy0.f.a(this.f396799o, cv0Var.f396799o) && oy0.f.a(Integer.valueOf(this.f396800p), Integer.valueOf(cv0Var.f396800p)) && oy0.f.a(Integer.valueOf(this.f396803q), Integer.valueOf(cv0Var.f396803q)) && oy0.f.a(Integer.valueOf(this.f396805r), Integer.valueOf(cv0Var.f396805r)) && oy0.f.a(Integer.valueOf(this.f396807s), Integer.valueOf(cv0Var.f396807s)) && oy0.f.a(this.f396809t, cv0Var.f396809t) && oy0.f.a(this.f396811u, cv0Var.f396811u) && oy0.f.a(this.f396813v, cv0Var.f396813v) && oy0.f.a(Integer.valueOf(this.f396815w), Integer.valueOf(cv0Var.f396815w)) && oy0.f.a(this.f396817x, cv0Var.f396817x) && oy0.f.a(this.f396820y, cv0Var.f396820y) && oy0.f.a(Integer.valueOf(this.f396823z), Integer.valueOf(cv0Var.f396823z)) && oy0.f.a(this.A, cv0Var.A) && oy0.f.a(this.B, cv0Var.B) && oy0.f.a(Long.valueOf(this.C), Long.valueOf(cv0Var.C)) && oy0.f.a(this.D, cv0Var.D) && oy0.f.a(this.E, cv0Var.E) && oy0.f.a(this.F, cv0Var.F) && oy0.f.a(this.G, cv0Var.G) && oy0.f.a(this.H, cv0Var.H) && oy0.f.a(this.I, cv0Var.I) && oy0.f.a(this.f396789J, cv0Var.f396789J) && oy0.f.a(this.K, cv0Var.K) && oy0.f.a(this.L, cv0Var.L) && oy0.f.a(this.M, cv0Var.M) && oy0.f.a(this.N, cv0Var.N) && oy0.f.a(this.P, cv0Var.P) && oy0.f.a(this.Q, cv0Var.Q) && oy0.f.a(this.R, cv0Var.R) && oy0.f.a(this.S, cv0Var.S) && oy0.f.a(this.T, cv0Var.T) && oy0.f.a(this.U, cv0Var.U) && oy0.f.a(this.V, cv0Var.V) && oy0.f.a(this.W, cv0Var.W) && oy0.f.a(this.X, cv0Var.X) && oy0.f.a(this.Y, cv0Var.Y) && oy0.f.a(this.Z, cv0Var.Z) && oy0.f.a(this.f396801p0, cv0Var.f396801p0) && oy0.f.a(this.f396818x0, cv0Var.f396818x0) && oy0.f.a(this.f396821y0, cv0Var.f396821y0) && oy0.f.a(this.f396796l1, cv0Var.f396796l1) && oy0.f.a(this.f396802p1, cv0Var.f396802p1) && oy0.f.a(this.f396804q1, cv0Var.f396804q1) && oy0.f.a(this.f396806r1, cv0Var.f396806r1) && oy0.f.a(this.f396808s1, cv0Var.f396808s1) && oy0.f.a(this.f396810t1, cv0Var.f396810t1) && oy0.f.a(Integer.valueOf(this.f396812u1), Integer.valueOf(cv0Var.f396812u1)) && oy0.f.a(this.f396814v1, cv0Var.f396814v1) && oy0.f.a(this.f396816w1, cv0Var.f396816w1) && oy0.f.a(Boolean.valueOf(this.f396819x1), Boolean.valueOf(cv0Var.f396819x1)) && oy0.f.a(this.f396822y1, cv0Var.f396822y1);
    }

    /* JADX WARN: Removed duplicated region for block: B:827:0x02e6  */
    @Override // com.tencent.mm.protobuf.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.protobuf.f fromJson(java.lang.String r7) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2798
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.cv0.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f396818x0;
        LinkedList linkedList2 = this.f396801p0;
        LinkedList linkedList3 = this.R;
        LinkedList linkedList4 = this.L;
        LinkedList linkedList5 = this.f396789J;
        LinkedList linkedList6 = this.f396817x;
        LinkedList linkedList7 = this.f396797m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            ns1 ns1Var = this.f396790d;
            if (ns1Var != null) {
                aVar.i(2, ns1Var.computeSize());
                this.f396790d.writeFields(aVar);
            }
            rv1 rv1Var = this.f396791e;
            if (rv1Var != null) {
                aVar.i(3, rv1Var.computeSize());
                this.f396791e.writeFields(aVar);
            }
            aVar.f(4, this.f396792f);
            aVar.f(5, this.f396793g);
            gk2 gk2Var = this.f396794h;
            if (gk2Var != null) {
                aVar.i(6, gk2Var.computeSize());
                this.f396794h.writeFields(aVar);
            }
            FinderObject finderObject = this.f396795i;
            if (finderObject != null) {
                aVar.i(7, finderObject.computeSize());
                this.f396795i.writeFields(aVar);
            }
            aVar.g(8, 8, linkedList7);
            k52 k52Var = this.f396798n;
            if (k52Var != null) {
                aVar.i(9, k52Var.computeSize());
                this.f396798n.writeFields(aVar);
            }
            aVar.g(10, 8, this.f396799o);
            aVar.f(11, this.f396800p);
            aVar.f(12, this.f396803q);
            aVar.f(13, this.f396805r);
            aVar.f(14, this.f396807s);
            oz5 oz5Var = this.f396809t;
            if (oz5Var != null) {
                aVar.i(15, oz5Var.computeSize());
                this.f396809t.writeFields(aVar);
            }
            sf1 sf1Var = this.f396811u;
            if (sf1Var != null) {
                aVar.i(18, sf1Var.computeSize());
                this.f396811u.writeFields(aVar);
            }
            qy1 qy1Var = this.f396813v;
            if (qy1Var != null) {
                aVar.i(19, qy1Var.computeSize());
                this.f396813v.writeFields(aVar);
            }
            aVar.f(20, this.f396815w);
            aVar.g(21, 8, linkedList6);
            String str = this.f396820y;
            if (str != null) {
                aVar.j(22, str);
            }
            aVar.f(23, this.f396823z);
            oj1 oj1Var = this.A;
            if (oj1Var != null) {
                aVar.i(24, oj1Var.computeSize());
                this.A.writeFields(aVar);
            }
            os0 os0Var = this.B;
            if (os0Var != null) {
                aVar.i(25, os0Var.computeSize());
                this.B.writeFields(aVar);
            }
            aVar.h(26, this.C);
            du0 du0Var = this.D;
            if (du0Var != null) {
                aVar.i(27, du0Var.computeSize());
                this.D.writeFields(aVar);
            }
            v52 v52Var = this.E;
            if (v52Var != null) {
                aVar.i(28, v52Var.computeSize());
                this.E.writeFields(aVar);
            }
            ez5 ez5Var = this.F;
            if (ez5Var != null) {
                aVar.i(29, ez5Var.computeSize());
                this.F.writeFields(aVar);
            }
            a71 a71Var = this.G;
            if (a71Var != null) {
                aVar.i(31, a71Var.computeSize());
                this.G.writeFields(aVar);
            }
            tj1 tj1Var = this.H;
            if (tj1Var != null) {
                aVar.i(33, tj1Var.computeSize());
                this.H.writeFields(aVar);
            }
            vx1 vx1Var = this.I;
            if (vx1Var != null) {
                aVar.i(34, vx1Var.computeSize());
                this.I.writeFields(aVar);
            }
            aVar.g(35, 8, linkedList5);
            dr4 dr4Var = this.K;
            if (dr4Var != null) {
                aVar.i(36, dr4Var.computeSize());
                this.K.writeFields(aVar);
            }
            aVar.g(37, 2, linkedList4);
            FinderJumpInfo finderJumpInfo = this.M;
            if (finderJumpInfo != null) {
                aVar.i(39, finderJumpInfo.computeSize());
                this.M.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.N;
            if (gVar != null) {
                aVar.b(40, gVar);
            }
            ux1 ux1Var = this.P;
            if (ux1Var != null) {
                aVar.i(41, ux1Var.computeSize());
                this.P.writeFields(aVar);
            }
            q22 q22Var = this.Q;
            if (q22Var != null) {
                aVar.i(42, q22Var.computeSize());
                this.Q.writeFields(aVar);
            }
            aVar.g(43, 8, linkedList3);
            FinderJumpInfo finderJumpInfo2 = this.S;
            if (finderJumpInfo2 != null) {
                aVar.i(44, finderJumpInfo2.computeSize());
                this.S.writeFields(aVar);
            }
            qt1 qt1Var = this.T;
            if (qt1Var != null) {
                aVar.i(45, qt1Var.computeSize());
                this.T.writeFields(aVar);
            }
            FinderJumpInfo finderJumpInfo3 = this.U;
            if (finderJumpInfo3 != null) {
                aVar.i(46, finderJumpInfo3.computeSize());
                this.U.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.V;
            if (gVar2 != null) {
                aVar.b(47, gVar2);
            }
            FinderJumpInfo finderJumpInfo4 = this.W;
            if (finderJumpInfo4 != null) {
                aVar.i(48, finderJumpInfo4.computeSize());
                this.W.writeFields(aVar);
            }
            aj1 aj1Var = this.X;
            if (aj1Var != null) {
                aVar.i(49, aj1Var.computeSize());
                this.X.writeFields(aVar);
            }
            m22 m22Var = this.Y;
            if (m22Var != null) {
                aVar.i(50, m22Var.computeSize());
                this.Y.writeFields(aVar);
            }
            n22 n22Var = this.Z;
            if (n22Var != null) {
                aVar.i(51, n22Var.computeSize());
                this.Z.writeFields(aVar);
            }
            aVar.g(52, 8, linkedList2);
            aVar.g(53, 8, linkedList);
            cp1 cp1Var = this.f396821y0;
            if (cp1Var != null) {
                aVar.i(54, cp1Var.computeSize());
                this.f396821y0.writeFields(aVar);
            }
            b82 b82Var = this.f396796l1;
            if (b82Var != null) {
                aVar.i(55, b82Var.computeSize());
                this.f396796l1.writeFields(aVar);
            }
            lq1 lq1Var = this.f396802p1;
            if (lq1Var != null) {
                aVar.i(56, lq1Var.computeSize());
                this.f396802p1.writeFields(aVar);
            }
            mq1 mq1Var = this.f396804q1;
            if (mq1Var != null) {
                aVar.i(57, mq1Var.computeSize());
                this.f396804q1.writeFields(aVar);
            }
            rq1 rq1Var = this.f396806r1;
            if (rq1Var != null) {
                aVar.i(58, rq1Var.computeSize());
                this.f396806r1.writeFields(aVar);
            }
            pa1 pa1Var = this.f396808s1;
            if (pa1Var != null) {
                aVar.i(59, pa1Var.computeSize());
                this.f396808s1.writeFields(aVar);
            }
            rp1 rp1Var = this.f396810t1;
            if (rp1Var != null) {
                aVar.i(60, rp1Var.computeSize());
                this.f396810t1.writeFields(aVar);
            }
            aVar.f(61, this.f396812u1);
            is4 is4Var = this.f396814v1;
            if (is4Var != null) {
                aVar.i(62, is4Var.computeSize());
                this.f396814v1.writeFields(aVar);
            }
            ik1 ik1Var = this.f396816w1;
            if (ik1Var != null) {
                aVar.i(63, ik1Var.computeSize());
                this.f396816w1.writeFields(aVar);
            }
            aVar.a(64, this.f396819x1);
            nv1 nv1Var = this.f396822y1;
            if (nv1Var != null) {
                aVar.i(65, nv1Var.computeSize());
                this.f396822y1.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0;
            ns1 ns1Var2 = this.f396790d;
            if (ns1Var2 != null) {
                i17 += gl5.a.i(2, ns1Var2.computeSize());
            }
            rv1 rv1Var2 = this.f396791e;
            if (rv1Var2 != null) {
                i17 += gl5.a.i(3, rv1Var2.computeSize());
            }
            int iF = i17 + gl5.a.f(4, this.f396792f) + gl5.a.f(5, this.f396793g);
            gk2 gk2Var2 = this.f396794h;
            if (gk2Var2 != null) {
                iF += gl5.a.i(6, gk2Var2.computeSize());
            }
            FinderObject finderObject2 = this.f396795i;
            if (finderObject2 != null) {
                iF += gl5.a.i(7, finderObject2.computeSize());
            }
            int iG = iF + gl5.a.g(8, 8, linkedList7);
            k52 k52Var2 = this.f396798n;
            if (k52Var2 != null) {
                iG += gl5.a.i(9, k52Var2.computeSize());
            }
            int iG2 = iG + gl5.a.g(10, 8, this.f396799o) + gl5.a.f(11, this.f396800p) + gl5.a.f(12, this.f396803q) + gl5.a.f(13, this.f396805r) + gl5.a.f(14, this.f396807s);
            oz5 oz5Var2 = this.f396809t;
            if (oz5Var2 != null) {
                iG2 += gl5.a.i(15, oz5Var2.computeSize());
            }
            sf1 sf1Var2 = this.f396811u;
            if (sf1Var2 != null) {
                iG2 += gl5.a.i(18, sf1Var2.computeSize());
            }
            qy1 qy1Var2 = this.f396813v;
            if (qy1Var2 != null) {
                iG2 += gl5.a.i(19, qy1Var2.computeSize());
            }
            int iF2 = iG2 + gl5.a.f(20, this.f396815w) + gl5.a.g(21, 8, linkedList6);
            String str2 = this.f396820y;
            if (str2 != null) {
                iF2 += gl5.a.j(22, str2);
            }
            int iF3 = iF2 + gl5.a.f(23, this.f396823z);
            oj1 oj1Var2 = this.A;
            if (oj1Var2 != null) {
                iF3 += gl5.a.i(24, oj1Var2.computeSize());
            }
            os0 os0Var2 = this.B;
            if (os0Var2 != null) {
                iF3 += gl5.a.i(25, os0Var2.computeSize());
            }
            int iH = iF3 + gl5.a.h(26, this.C);
            du0 du0Var2 = this.D;
            if (du0Var2 != null) {
                iH += gl5.a.i(27, du0Var2.computeSize());
            }
            v52 v52Var2 = this.E;
            if (v52Var2 != null) {
                iH += gl5.a.i(28, v52Var2.computeSize());
            }
            ez5 ez5Var2 = this.F;
            if (ez5Var2 != null) {
                iH += gl5.a.i(29, ez5Var2.computeSize());
            }
            a71 a71Var2 = this.G;
            if (a71Var2 != null) {
                iH += gl5.a.i(31, a71Var2.computeSize());
            }
            tj1 tj1Var2 = this.H;
            if (tj1Var2 != null) {
                iH += gl5.a.i(33, tj1Var2.computeSize());
            }
            vx1 vx1Var2 = this.I;
            if (vx1Var2 != null) {
                iH += gl5.a.i(34, vx1Var2.computeSize());
            }
            int iG3 = iH + gl5.a.g(35, 8, linkedList5);
            dr4 dr4Var2 = this.K;
            if (dr4Var2 != null) {
                iG3 += gl5.a.i(36, dr4Var2.computeSize());
            }
            int iG4 = iG3 + gl5.a.g(37, 2, linkedList4);
            FinderJumpInfo finderJumpInfo5 = this.M;
            if (finderJumpInfo5 != null) {
                iG4 += gl5.a.i(39, finderJumpInfo5.computeSize());
            }
            com.tencent.mm.protobuf.g gVar3 = this.N;
            if (gVar3 != null) {
                iG4 += gl5.a.b(40, gVar3);
            }
            ux1 ux1Var2 = this.P;
            if (ux1Var2 != null) {
                iG4 += gl5.a.i(41, ux1Var2.computeSize());
            }
            q22 q22Var2 = this.Q;
            if (q22Var2 != null) {
                iG4 += gl5.a.i(42, q22Var2.computeSize());
            }
            int iG5 = iG4 + gl5.a.g(43, 8, linkedList3);
            FinderJumpInfo finderJumpInfo6 = this.S;
            if (finderJumpInfo6 != null) {
                iG5 += gl5.a.i(44, finderJumpInfo6.computeSize());
            }
            qt1 qt1Var2 = this.T;
            if (qt1Var2 != null) {
                iG5 += gl5.a.i(45, qt1Var2.computeSize());
            }
            FinderJumpInfo finderJumpInfo7 = this.U;
            if (finderJumpInfo7 != null) {
                iG5 += gl5.a.i(46, finderJumpInfo7.computeSize());
            }
            com.tencent.mm.protobuf.g gVar4 = this.V;
            if (gVar4 != null) {
                iG5 += gl5.a.b(47, gVar4);
            }
            FinderJumpInfo finderJumpInfo8 = this.W;
            if (finderJumpInfo8 != null) {
                iG5 += gl5.a.i(48, finderJumpInfo8.computeSize());
            }
            aj1 aj1Var2 = this.X;
            if (aj1Var2 != null) {
                iG5 += gl5.a.i(49, aj1Var2.computeSize());
            }
            m22 m22Var2 = this.Y;
            if (m22Var2 != null) {
                iG5 += gl5.a.i(50, m22Var2.computeSize());
            }
            n22 n22Var2 = this.Z;
            if (n22Var2 != null) {
                iG5 += gl5.a.i(51, n22Var2.computeSize());
            }
            int iG6 = iG5 + gl5.a.g(52, 8, linkedList2) + gl5.a.g(53, 8, linkedList);
            cp1 cp1Var2 = this.f396821y0;
            if (cp1Var2 != null) {
                iG6 += gl5.a.i(54, cp1Var2.computeSize());
            }
            b82 b82Var2 = this.f396796l1;
            if (b82Var2 != null) {
                iG6 += gl5.a.i(55, b82Var2.computeSize());
            }
            lq1 lq1Var2 = this.f396802p1;
            if (lq1Var2 != null) {
                iG6 += gl5.a.i(56, lq1Var2.computeSize());
            }
            mq1 mq1Var2 = this.f396804q1;
            if (mq1Var2 != null) {
                iG6 += gl5.a.i(57, mq1Var2.computeSize());
            }
            rq1 rq1Var2 = this.f396806r1;
            if (rq1Var2 != null) {
                iG6 += gl5.a.i(58, rq1Var2.computeSize());
            }
            pa1 pa1Var2 = this.f396808s1;
            if (pa1Var2 != null) {
                iG6 += gl5.a.i(59, pa1Var2.computeSize());
            }
            rp1 rp1Var2 = this.f396810t1;
            if (rp1Var2 != null) {
                iG6 += gl5.a.i(60, rp1Var2.computeSize());
            }
            int iF4 = iG6 + gl5.a.f(61, this.f396812u1);
            is4 is4Var2 = this.f396814v1;
            if (is4Var2 != null) {
                iF4 += gl5.a.i(62, is4Var2.computeSize());
            }
            ik1 ik1Var2 = this.f396816w1;
            if (ik1Var2 != null) {
                iF4 += gl5.a.i(63, ik1Var2.computeSize());
            }
            int iA = iF4 + gl5.a.a(64, this.f396819x1);
            nv1 nv1Var2 = this.f396822y1;
            return nv1Var2 != null ? iA + gl5.a.i(65, nv1Var2.computeSize()) : iA;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList7.clear();
            this.f396799o.clear();
            linkedList6.clear();
            linkedList5.clear();
            linkedList4.clear();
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
        cv0 cv0Var = (cv0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr2 != null && bArr2.length > 0) {
                        kdVar3.parseFrom(bArr2);
                    }
                    cv0Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    ns1 ns1Var3 = new ns1();
                    if (bArr3 != null && bArr3.length > 0) {
                        ns1Var3.parseFrom(bArr3);
                    }
                    cv0Var.f396790d = ns1Var3;
                }
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    rv1 rv1Var3 = new rv1();
                    if (bArr4 != null && bArr4.length > 0) {
                        rv1Var3.parseFrom(bArr4);
                    }
                    cv0Var.f396791e = rv1Var3;
                }
                return 0;
            case 4:
                cv0Var.f396792f = aVar3.h(iIntValue);
                return 0;
            case 5:
                cv0Var.f396793g = aVar3.h(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    gk2 gk2Var3 = new gk2();
                    if (bArr5 != null && bArr5.length > 0) {
                        gk2Var3.parseFrom(bArr5);
                    }
                    cv0Var.f396794h = gk2Var3;
                }
                return 0;
            case 7:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    FinderObject finderObject3 = new FinderObject();
                    if (bArr6 != null && bArr6.length > 0) {
                        finderObject3.parseFrom(bArr6);
                    }
                    cv0Var.f396795i = finderObject3;
                }
                return 0;
            case 8:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i29);
                    k52 k52Var3 = new k52();
                    if (bArr7 != null && bArr7.length > 0) {
                        k52Var3.parseFrom(bArr7);
                    }
                    cv0Var.f396797m.add(k52Var3);
                }
                return 0;
            case 9:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ7.get(i36);
                    k52 k52Var4 = new k52();
                    if (bArr8 != null && bArr8.length > 0) {
                        k52Var4.parseFrom(bArr8);
                    }
                    cv0Var.f396798n = k52Var4;
                }
                return 0;
            case 10:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr9 = (byte[]) linkedListJ8.get(i37);
                    df1 df1Var = new df1();
                    if (bArr9 != null && bArr9.length > 0) {
                        df1Var.parseFrom(bArr9);
                    }
                    cv0Var.f396799o.add(df1Var);
                }
                return 0;
            case 11:
                cv0Var.f396800p = aVar3.h(iIntValue);
                return 0;
            case 12:
                cv0Var.f396803q = aVar3.h(iIntValue);
                return 0;
            case 13:
                cv0Var.f396805r = aVar3.h(iIntValue);
                return 0;
            case 14:
                cv0Var.f396807s = aVar3.h(iIntValue);
                return 0;
            case 15:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i38 = 0; i38 < size9; i38++) {
                    byte[] bArr10 = (byte[]) linkedListJ9.get(i38);
                    oz5 oz5Var3 = new oz5();
                    if (bArr10 != null && bArr10.length > 0) {
                        oz5Var3.parseFrom(bArr10);
                    }
                    cv0Var.f396809t = oz5Var3;
                }
                return 0;
            case 16:
            case 17:
            case 30:
            case 32:
            case 38:
            default:
                return -1;
            case 18:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i39 = 0; i39 < size10; i39++) {
                    byte[] bArr11 = (byte[]) linkedListJ10.get(i39);
                    sf1 sf1Var3 = new sf1();
                    if (bArr11 != null && bArr11.length > 0) {
                        sf1Var3.parseFrom(bArr11);
                    }
                    cv0Var.f396811u = sf1Var3;
                }
                return 0;
            case 19:
                LinkedList linkedListJ11 = aVar3.j(iIntValue);
                int size11 = linkedListJ11.size();
                for (int i46 = 0; i46 < size11; i46++) {
                    byte[] bArr12 = (byte[]) linkedListJ11.get(i46);
                    qy1 qy1Var3 = new qy1();
                    if (bArr12 != null && bArr12.length > 0) {
                        qy1Var3.parseFrom(bArr12);
                    }
                    cv0Var.f396813v = qy1Var3;
                }
                return 0;
            case 20:
                cv0Var.f396815w = aVar3.h(iIntValue);
                return 0;
            case 21:
                LinkedList linkedListJ12 = aVar3.j(iIntValue);
                int size12 = linkedListJ12.size();
                for (int i47 = 0; i47 < size12; i47++) {
                    byte[] bArr13 = (byte[]) linkedListJ12.get(i47);
                    ky1 ky1Var = new ky1();
                    if (bArr13 != null && bArr13.length > 0) {
                        ky1Var.parseFrom(bArr13);
                    }
                    cv0Var.f396817x.add(ky1Var);
                }
                return 0;
            case 22:
                cv0Var.f396820y = aVar3.k(iIntValue);
                return 0;
            case 23:
                cv0Var.f396823z = aVar3.h(iIntValue);
                return 0;
            case 24:
                LinkedList linkedListJ13 = aVar3.j(iIntValue);
                int size13 = linkedListJ13.size();
                for (int i48 = 0; i48 < size13; i48++) {
                    byte[] bArr14 = (byte[]) linkedListJ13.get(i48);
                    oj1 oj1Var3 = new oj1();
                    if (bArr14 != null && bArr14.length > 0) {
                        oj1Var3.parseFrom(bArr14);
                    }
                    cv0Var.A = oj1Var3;
                }
                return 0;
            case 25:
                LinkedList linkedListJ14 = aVar3.j(iIntValue);
                int size14 = linkedListJ14.size();
                for (int i49 = 0; i49 < size14; i49++) {
                    byte[] bArr15 = (byte[]) linkedListJ14.get(i49);
                    os0 os0Var3 = new os0();
                    if (bArr15 != null && bArr15.length > 0) {
                        os0Var3.parseFrom(bArr15);
                    }
                    cv0Var.B = os0Var3;
                }
                return 0;
            case 26:
                cv0Var.C = aVar3.i(iIntValue);
                return 0;
            case 27:
                LinkedList linkedListJ15 = aVar3.j(iIntValue);
                int size15 = linkedListJ15.size();
                for (int i56 = 0; i56 < size15; i56++) {
                    byte[] bArr16 = (byte[]) linkedListJ15.get(i56);
                    du0 du0Var3 = new du0();
                    if (bArr16 != null && bArr16.length > 0) {
                        du0Var3.parseFrom(bArr16);
                    }
                    cv0Var.D = du0Var3;
                }
                return 0;
            case 28:
                LinkedList linkedListJ16 = aVar3.j(iIntValue);
                int size16 = linkedListJ16.size();
                for (int i57 = 0; i57 < size16; i57++) {
                    byte[] bArr17 = (byte[]) linkedListJ16.get(i57);
                    v52 v52Var3 = new v52();
                    if (bArr17 != null && bArr17.length > 0) {
                        v52Var3.parseFrom(bArr17);
                    }
                    cv0Var.E = v52Var3;
                }
                return 0;
            case 29:
                LinkedList linkedListJ17 = aVar3.j(iIntValue);
                int size17 = linkedListJ17.size();
                for (int i58 = 0; i58 < size17; i58++) {
                    byte[] bArr18 = (byte[]) linkedListJ17.get(i58);
                    ez5 ez5Var3 = new ez5();
                    if (bArr18 != null && bArr18.length > 0) {
                        ez5Var3.parseFrom(bArr18);
                    }
                    cv0Var.F = ez5Var3;
                }
                return 0;
            case 31:
                LinkedList linkedListJ18 = aVar3.j(iIntValue);
                int size18 = linkedListJ18.size();
                for (int i59 = 0; i59 < size18; i59++) {
                    byte[] bArr19 = (byte[]) linkedListJ18.get(i59);
                    a71 a71Var3 = new a71();
                    if (bArr19 != null && bArr19.length > 0) {
                        a71Var3.parseFrom(bArr19);
                    }
                    cv0Var.G = a71Var3;
                }
                return 0;
            case 33:
                LinkedList linkedListJ19 = aVar3.j(iIntValue);
                int size19 = linkedListJ19.size();
                for (int i66 = 0; i66 < size19; i66++) {
                    byte[] bArr20 = (byte[]) linkedListJ19.get(i66);
                    tj1 tj1Var3 = new tj1();
                    if (bArr20 != null && bArr20.length > 0) {
                        tj1Var3.parseFrom(bArr20);
                    }
                    cv0Var.H = tj1Var3;
                }
                return 0;
            case 34:
                LinkedList linkedListJ20 = aVar3.j(iIntValue);
                int size20 = linkedListJ20.size();
                for (int i67 = 0; i67 < size20; i67++) {
                    byte[] bArr21 = (byte[]) linkedListJ20.get(i67);
                    vx1 vx1Var3 = new vx1();
                    if (bArr21 != null && bArr21.length > 0) {
                        vx1Var3.parseFrom(bArr21);
                    }
                    cv0Var.I = vx1Var3;
                }
                return 0;
            case 35:
                LinkedList linkedListJ21 = aVar3.j(iIntValue);
                int size21 = linkedListJ21.size();
                for (int i68 = 0; i68 < size21; i68++) {
                    byte[] bArr22 = (byte[]) linkedListJ21.get(i68);
                    rk1 rk1Var = new rk1();
                    if (bArr22 != null && bArr22.length > 0) {
                        rk1Var.parseFrom(bArr22);
                    }
                    cv0Var.f396789J.add(rk1Var);
                }
                return 0;
            case 36:
                LinkedList linkedListJ22 = aVar3.j(iIntValue);
                int size22 = linkedListJ22.size();
                for (int i69 = 0; i69 < size22; i69++) {
                    byte[] bArr23 = (byte[]) linkedListJ22.get(i69);
                    dr4 dr4Var3 = new dr4();
                    if (bArr23 != null && bArr23.length > 0) {
                        dr4Var3.parseFrom(bArr23);
                    }
                    cv0Var.K = dr4Var3;
                }
                return 0;
            case 37:
                cv0Var.L.add(Integer.valueOf(aVar3.h(iIntValue)));
                return 0;
            case 39:
                LinkedList linkedListJ23 = aVar3.j(iIntValue);
                int size23 = linkedListJ23.size();
                for (int i76 = 0; i76 < size23; i76++) {
                    byte[] bArr24 = (byte[]) linkedListJ23.get(i76);
                    FinderJumpInfo finderJumpInfo9 = new FinderJumpInfo();
                    if (bArr24 != null && bArr24.length > 0) {
                        finderJumpInfo9.parseFrom(bArr24);
                    }
                    cv0Var.M = finderJumpInfo9;
                }
                return 0;
            case 40:
                cv0Var.N = aVar3.d(iIntValue);
                return 0;
            case 41:
                LinkedList linkedListJ24 = aVar3.j(iIntValue);
                int size24 = linkedListJ24.size();
                for (int i77 = 0; i77 < size24; i77++) {
                    byte[] bArr25 = (byte[]) linkedListJ24.get(i77);
                    ux1 ux1Var3 = new ux1();
                    if (bArr25 != null && bArr25.length > 0) {
                        ux1Var3.parseFrom(bArr25);
                    }
                    cv0Var.P = ux1Var3;
                }
                return 0;
            case 42:
                LinkedList linkedListJ25 = aVar3.j(iIntValue);
                int size25 = linkedListJ25.size();
                for (int i78 = 0; i78 < size25; i78++) {
                    byte[] bArr26 = (byte[]) linkedListJ25.get(i78);
                    q22 q22Var3 = new q22();
                    if (bArr26 != null && bArr26.length > 0) {
                        q22Var3.parseFrom(bArr26);
                    }
                    cv0Var.Q = q22Var3;
                }
                return 0;
            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
                LinkedList linkedListJ26 = aVar3.j(iIntValue);
                int size26 = linkedListJ26.size();
                for (int i79 = 0; i79 < size26; i79++) {
                    byte[] bArr27 = (byte[]) linkedListJ26.get(i79);
                    sv1 sv1Var = new sv1();
                    if (bArr27 != null && bArr27.length > 0) {
                        sv1Var.parseFrom(bArr27);
                    }
                    cv0Var.R.add(sv1Var);
                }
                return 0;
            case 44:
                LinkedList linkedListJ27 = aVar3.j(iIntValue);
                int size27 = linkedListJ27.size();
                for (int i86 = 0; i86 < size27; i86++) {
                    byte[] bArr28 = (byte[]) linkedListJ27.get(i86);
                    FinderJumpInfo finderJumpInfo10 = new FinderJumpInfo();
                    if (bArr28 != null && bArr28.length > 0) {
                        finderJumpInfo10.parseFrom(bArr28);
                    }
                    cv0Var.S = finderJumpInfo10;
                }
                return 0;
            case 45:
                LinkedList linkedListJ28 = aVar3.j(iIntValue);
                int size28 = linkedListJ28.size();
                for (int i87 = 0; i87 < size28; i87++) {
                    byte[] bArr29 = (byte[]) linkedListJ28.get(i87);
                    qt1 qt1Var3 = new qt1();
                    if (bArr29 != null && bArr29.length > 0) {
                        qt1Var3.parseFrom(bArr29);
                    }
                    cv0Var.T = qt1Var3;
                }
                return 0;
            case 46:
                LinkedList linkedListJ29 = aVar3.j(iIntValue);
                int size29 = linkedListJ29.size();
                for (int i88 = 0; i88 < size29; i88++) {
                    byte[] bArr30 = (byte[]) linkedListJ29.get(i88);
                    FinderJumpInfo finderJumpInfo11 = new FinderJumpInfo();
                    if (bArr30 != null && bArr30.length > 0) {
                        finderJumpInfo11.parseFrom(bArr30);
                    }
                    cv0Var.U = finderJumpInfo11;
                }
                return 0;
            case 47:
                cv0Var.V = aVar3.d(iIntValue);
                return 0;
            case 48:
                LinkedList linkedListJ30 = aVar3.j(iIntValue);
                int size30 = linkedListJ30.size();
                for (int i89 = 0; i89 < size30; i89++) {
                    byte[] bArr31 = (byte[]) linkedListJ30.get(i89);
                    FinderJumpInfo finderJumpInfo12 = new FinderJumpInfo();
                    if (bArr31 != null && bArr31.length > 0) {
                        finderJumpInfo12.parseFrom(bArr31);
                    }
                    cv0Var.W = finderJumpInfo12;
                }
                return 0;
            case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
                LinkedList linkedListJ31 = aVar3.j(iIntValue);
                int size31 = linkedListJ31.size();
                for (int i96 = 0; i96 < size31; i96++) {
                    byte[] bArr32 = (byte[]) linkedListJ31.get(i96);
                    aj1 aj1Var3 = new aj1();
                    if (bArr32 != null && bArr32.length > 0) {
                        aj1Var3.parseFrom(bArr32);
                    }
                    cv0Var.X = aj1Var3;
                }
                return 0;
            case 50:
                LinkedList linkedListJ32 = aVar3.j(iIntValue);
                int size32 = linkedListJ32.size();
                for (int i97 = 0; i97 < size32; i97++) {
                    byte[] bArr33 = (byte[]) linkedListJ32.get(i97);
                    m22 m22Var3 = new m22();
                    if (bArr33 != null && bArr33.length > 0) {
                        m22Var3.parseFrom(bArr33);
                    }
                    cv0Var.Y = m22Var3;
                }
                return 0;
            case 51:
                LinkedList linkedListJ33 = aVar3.j(iIntValue);
                int size33 = linkedListJ33.size();
                for (int i98 = 0; i98 < size33; i98++) {
                    byte[] bArr34 = (byte[]) linkedListJ33.get(i98);
                    n22 n22Var3 = new n22();
                    if (bArr34 != null && bArr34.length > 0) {
                        n22Var3.parseFrom(bArr34);
                    }
                    cv0Var.Z = n22Var3;
                }
                return 0;
            case 52:
                LinkedList linkedListJ34 = aVar3.j(iIntValue);
                int size34 = linkedListJ34.size();
                for (int i99 = 0; i99 < size34; i99++) {
                    byte[] bArr35 = (byte[]) linkedListJ34.get(i99);
                    e02 e02Var = new e02();
                    if (bArr35 != null && bArr35.length > 0) {
                        e02Var.parseFrom(bArr35);
                    }
                    cv0Var.f396801p0.add(e02Var);
                }
                return 0;
            case 53:
                LinkedList linkedListJ35 = aVar3.j(iIntValue);
                int size35 = linkedListJ35.size();
                for (int i100 = 0; i100 < size35; i100++) {
                    byte[] bArr36 = (byte[]) linkedListJ35.get(i100);
                    gu1 gu1Var = new gu1();
                    if (bArr36 != null && bArr36.length > 0) {
                        gu1Var.parseFrom(bArr36);
                    }
                    cv0Var.f396818x0.add(gu1Var);
                }
                return 0;
            case 54:
                LinkedList linkedListJ36 = aVar3.j(iIntValue);
                int size36 = linkedListJ36.size();
                for (int i101 = 0; i101 < size36; i101++) {
                    byte[] bArr37 = (byte[]) linkedListJ36.get(i101);
                    cp1 cp1Var3 = new cp1();
                    if (bArr37 != null && bArr37.length > 0) {
                        cp1Var3.parseFrom(bArr37);
                    }
                    cv0Var.f396821y0 = cp1Var3;
                }
                return 0;
            case 55:
                LinkedList linkedListJ37 = aVar3.j(iIntValue);
                int size37 = linkedListJ37.size();
                for (int i102 = 0; i102 < size37; i102++) {
                    byte[] bArr38 = (byte[]) linkedListJ37.get(i102);
                    b82 b82Var3 = new b82();
                    if (bArr38 != null && bArr38.length > 0) {
                        b82Var3.parseFrom(bArr38);
                    }
                    cv0Var.f396796l1 = b82Var3;
                }
                return 0;
            case 56:
                LinkedList linkedListJ38 = aVar3.j(iIntValue);
                int size38 = linkedListJ38.size();
                for (int i103 = 0; i103 < size38; i103++) {
                    byte[] bArr39 = (byte[]) linkedListJ38.get(i103);
                    lq1 lq1Var3 = new lq1();
                    if (bArr39 != null && bArr39.length > 0) {
                        lq1Var3.parseFrom(bArr39);
                    }
                    cv0Var.f396802p1 = lq1Var3;
                }
                return 0;
            case com.tencent.mm.plugin.appbrand.jsapi.pay.s1.CTRL_INDEX /* 57 */:
                LinkedList linkedListJ39 = aVar3.j(iIntValue);
                int size39 = linkedListJ39.size();
                for (int i104 = 0; i104 < size39; i104++) {
                    byte[] bArr40 = (byte[]) linkedListJ39.get(i104);
                    mq1 mq1Var3 = new mq1();
                    if (bArr40 != null && bArr40.length > 0) {
                        mq1Var3.parseFrom(bArr40);
                    }
                    cv0Var.f396804q1 = mq1Var3;
                }
                return 0;
            case 58:
                LinkedList linkedListJ40 = aVar3.j(iIntValue);
                int size40 = linkedListJ40.size();
                for (int i105 = 0; i105 < size40; i105++) {
                    byte[] bArr41 = (byte[]) linkedListJ40.get(i105);
                    rq1 rq1Var3 = new rq1();
                    if (bArr41 != null && bArr41.length > 0) {
                        rq1Var3.parseFrom(bArr41);
                    }
                    cv0Var.f396806r1 = rq1Var3;
                }
                return 0;
            case com.tencent.mm.plugin.appbrand.jsapi.a9.CTRL_INDEX /* 59 */:
                LinkedList linkedListJ41 = aVar3.j(iIntValue);
                int size41 = linkedListJ41.size();
                for (int i106 = 0; i106 < size41; i106++) {
                    byte[] bArr42 = (byte[]) linkedListJ41.get(i106);
                    pa1 pa1Var3 = new pa1();
                    if (bArr42 != null && bArr42.length > 0) {
                        pa1Var3.parseFrom(bArr42);
                    }
                    cv0Var.f396808s1 = pa1Var3;
                }
                return 0;
            case 60:
                LinkedList linkedListJ42 = aVar3.j(iIntValue);
                int size42 = linkedListJ42.size();
                for (int i107 = 0; i107 < size42; i107++) {
                    byte[] bArr43 = (byte[]) linkedListJ42.get(i107);
                    rp1 rp1Var3 = new rp1();
                    if (bArr43 != null && bArr43.length > 0) {
                        rp1Var3.parseFrom(bArr43);
                    }
                    cv0Var.f396810t1 = rp1Var3;
                }
                return 0;
            case PlayerException.EXCEPTION_TYPE_INITLIB /* 61 */:
                cv0Var.f396812u1 = aVar3.h(iIntValue);
                return 0;
            case 62:
                LinkedList linkedListJ43 = aVar3.j(iIntValue);
                int size43 = linkedListJ43.size();
                for (int i108 = 0; i108 < size43; i108++) {
                    byte[] bArr44 = (byte[]) linkedListJ43.get(i108);
                    is4 is4Var3 = new is4();
                    if (bArr44 != null && bArr44.length > 0) {
                        is4Var3.parseFrom(bArr44);
                    }
                    cv0Var.f396814v1 = is4Var3;
                }
                return 0;
            case 63:
                LinkedList linkedListJ44 = aVar3.j(iIntValue);
                int size44 = linkedListJ44.size();
                for (int i109 = 0; i109 < size44; i109++) {
                    byte[] bArr45 = (byte[]) linkedListJ44.get(i109);
                    ik1 ik1Var3 = new ik1();
                    if (bArr45 != null && bArr45.length > 0) {
                        ik1Var3.parseFrom(bArr45);
                    }
                    cv0Var.f396816w1 = ik1Var3;
                }
                return 0;
            case 64:
                cv0Var.f396819x1 = aVar3.c(iIntValue);
                return 0;
            case 65:
                LinkedList linkedListJ45 = aVar3.j(iIntValue);
                int size45 = linkedListJ45.size();
                for (int i110 = 0; i110 < size45; i110++) {
                    byte[] bArr46 = (byte[]) linkedListJ45.get(i110);
                    nv1 nv1Var3 = new nv1();
                    if (bArr46 != null && bArr46.length > 0) {
                        nv1Var3.parseFrom(bArr46);
                    }
                    cv0Var.f396822y1 = nv1Var3;
                }
                return 0;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            kd kdVar = this.BaseResponse;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "BaseResponse", kdVar, true);
            eVar.d(jSONObject, "live_mic_info", this.f396790d, true);
            eVar.d(jSONObject, "live_notice_info", this.f396791e, true);
            eVar.d(jSONObject, "user_flag", Integer.valueOf(this.f396792f), true);
            eVar.d(jSONObject, "live_global_flag", Integer.valueOf(this.f396793g), true);
            eVar.d(jSONObject, "recover_live_info", this.f396794h, true);
            eVar.d(jSONObject, "recover_live_object", this.f396795i, true);
            eVar.d(jSONObject, "full_tag_info", this.f396797m, true);
            eVar.d(jSONObject, "last_tag_info", this.f396798n, true);
            eVar.d(jSONObject, "visibility_file_list", this.f396799o, true);
            eVar.d(jSONObject, "max_visible_chatroom_count", Integer.valueOf(this.f396800p), true);
            eVar.d(jSONObject, "max_redpacket_chatroom_count", Integer.valueOf(this.f396803q), true);
            eVar.d(jSONObject, "redpacket_chatroom_select_status", Integer.valueOf(this.f396805r), true);
            eVar.d(jSONObject, "max_visible_user_count", Integer.valueOf(this.f396807s), true);
            eVar.d(jSONObject, "spam_risk_info", this.f396809t, true);
            eVar.d(jSONObject, "bg_music_info", this.f396811u, true);
            eVar.d(jSONObject, "quest_entrance_info", this.f396813v, true);
            eVar.d(jSONObject, "shopping_not_available", Integer.valueOf(this.f396815w), true);
            eVar.d(jSONObject, "quest_activities", this.f396817x, true);
            eVar.d(jSONObject, "thirdparty_finder_username", this.f396820y, true);
            eVar.d(jSONObject, "random_mic_match_interval", Integer.valueOf(this.f396823z), true);
            eVar.d(jSONObject, "fan_club_info", this.A, true);
            eVar.d(jSONObject, "cocert_reward_info", this.B, true);
            eVar.d(jSONObject, "live_function_switch_flags", Long.valueOf(this.C), true);
            eVar.d(jSONObject, "contact_live_info", this.D, true);
            eVar.d(jSONObject, "user_setting", this.E, true);
            eVar.d(jSONObject, "song_list_info", this.F, true);
            eVar.d(jSONObject, "promotion_miniapp_info", this.G, true);
            eVar.d(jSONObject, "feedback_entrance_info", this.H, true);
            eVar.d(jSONObject, "prompt_info", this.I, true);
            eVar.d(jSONObject, "gesture_list", this.f396789J, true);
            eVar.d(jSONObject, "other_config_items", this.K, true);
            eVar.d(jSONObject, "gesture_open_tag_id_list", this.L, true);
            eVar.d(jSONObject, "op_promotion_miniapp_info", this.M, true);
            eVar.d(jSONObject, "create_liveroom_prepare_info", this.N, true);
            eVar.d(jSONObject, "promotion_entrance", this.P, true);
            eVar.d(jSONObject, "stream_decor", this.Q, true);
            eVar.d(jSONObject, "new_live_notice_list_info", this.R, true);
            eVar.d(jSONObject, "creator_center_entrance", this.S, true);
            eVar.d(jSONObject, "live_cover_img_modify_info", this.T, true);
            eVar.d(jSONObject, "apply_eligibility_jump_info", this.U, true);
            eVar.d(jSONObject, "createlive_token", this.V, true);
            eVar.d(jSONObject, "creator_center_entrance_v2", this.W, true);
            eVar.d(jSONObject, "error_page", this.X, true);
            eVar.d(jSONObject, "sticker_bubble", this.Y, true);
            eVar.d(jSONObject, "sticker_font", this.Z, true);
            eVar.d(jSONObject, "package_list", this.f396801p0, true);
            eVar.d(jSONObject, "live_mode_control_info", this.f396818x0, true);
            eVar.d(jSONObject, "guide_info", this.f396821y0, true);
            eVar.d(jSONObject, "member_info", this.f396796l1, true);
            eVar.d(jSONObject, "ktv_resource_ab", this.f396802p1, true);
            eVar.d(jSONObject, "ktv_resource_rb", this.f396804q1, true);
            eVar.d(jSONObject, "ktv_settings_info", this.f396806r1, true);
            eVar.d(jSONObject, "anchor_quest_entrance", this.f396808s1, true);
            eVar.d(jSONObject, "ktv_ext_info", this.f396810t1, true);
            eVar.d(jSONObject, "create_live_page_mode", Integer.valueOf(this.f396812u1), true);
            eVar.d(jSONObject, "page_mode_poi_topic_control_info", this.f396814v1, true);
            eVar.d(jSONObject, "game_play_together_entrance_info", this.f396816w1, true);
            eVar.d(jSONObject, "can_use_create_live_page_simple_mode", Boolean.valueOf(this.f396819x1), true);
            eVar.d(jSONObject, "next_live_notification_info", this.f396822y1, true);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
