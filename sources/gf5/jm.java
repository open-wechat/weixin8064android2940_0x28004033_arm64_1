package gf5;

import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.qqmusic.mediaplayer.PlayerException;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class jm extends com.tencent.mm.protobuf.f {
    public ll A;
    public final boolean[] A1 = new boolean[68];
    public com.tencent.mm.protobuf.g B;
    public String C;
    public qm D;
    public String E;
    public String F;
    public int G;
    public gm H;
    public b4 I;

    /* renamed from: J, reason: collision with root package name */
    public fn f241352J;
    public int K;
    public long L;
    public v7 M;
    public rb N;
    public r9 P;
    public int Q;
    public String R;
    public wo S;
    public String T;
    public com.tencent.mm.protobuf.g U;
    public p9 V;
    public pn W;
    public int X;
    public dv Y;
    public yp Z;

    /* renamed from: d, reason: collision with root package name */
    public t8 f241353d;

    /* renamed from: e, reason: collision with root package name */
    public km f241354e;

    /* renamed from: f, reason: collision with root package name */
    public int f241355f;

    /* renamed from: g, reason: collision with root package name */
    public yn f241356g;

    /* renamed from: h, reason: collision with root package name */
    public ul f241357h;

    /* renamed from: i, reason: collision with root package name */
    public String f241358i;

    /* renamed from: l1, reason: collision with root package name */
    public String f241359l1;

    /* renamed from: m, reason: collision with root package name */
    public ra f241360m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f241361n;

    /* renamed from: o, reason: collision with root package name */
    public String f241362o;

    /* renamed from: p, reason: collision with root package name */
    public long f241363p;

    /* renamed from: p0, reason: collision with root package name */
    public bu f241364p0;

    /* renamed from: p1, reason: collision with root package name */
    public hv f241365p1;

    /* renamed from: q, reason: collision with root package name */
    public q9 f241366q;

    /* renamed from: q1, reason: collision with root package name */
    public ga f241367q1;

    /* renamed from: r, reason: collision with root package name */
    public rm f241368r;

    /* renamed from: r1, reason: collision with root package name */
    public in f241369r1;

    /* renamed from: s, reason: collision with root package name */
    public int f241370s;

    /* renamed from: s1, reason: collision with root package name */
    public fo f241371s1;

    /* renamed from: t, reason: collision with root package name */
    public pg f241372t;

    /* renamed from: t1, reason: collision with root package name */
    public cn f241373t1;

    /* renamed from: u, reason: collision with root package name */
    public zl f241374u;

    /* renamed from: u1, reason: collision with root package name */
    public int f241375u1;

    /* renamed from: v, reason: collision with root package name */
    public int f241376v;

    /* renamed from: v1, reason: collision with root package name */
    public en f241377v1;

    /* renamed from: w, reason: collision with root package name */
    public om f241378w;

    /* renamed from: w1, reason: collision with root package name */
    public io f241379w1;

    /* renamed from: x, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f241380x;

    /* renamed from: x0, reason: collision with root package name */
    public vv f241381x0;

    /* renamed from: x1, reason: collision with root package name */
    public am f241382x1;

    /* renamed from: y, reason: collision with root package name */
    public j50 f241383y;

    /* renamed from: y0, reason: collision with root package name */
    public bm f241384y0;

    /* renamed from: y1, reason: collision with root package name */
    public x9 f241385y1;

    /* renamed from: z, reason: collision with root package name */
    public int f241386z;

    /* renamed from: z1, reason: collision with root package name */
    public xl f241387z1;

    static {
        new jm();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public jm parseFrom(byte[] bArr) {
        return (jm) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof jm)) {
            return false;
        }
        jm jmVar = (jm) fVar;
        return oy0.f.a(this.f241353d, jmVar.f241353d) && oy0.f.a(this.f241354e, jmVar.f241354e) && oy0.f.a(Integer.valueOf(this.f241355f), Integer.valueOf(jmVar.f241355f)) && oy0.f.a(this.f241356g, jmVar.f241356g) && oy0.f.a(this.f241357h, jmVar.f241357h) && oy0.f.a(this.f241358i, jmVar.f241358i) && oy0.f.a(this.f241360m, jmVar.f241360m) && oy0.f.a(Boolean.valueOf(this.f241361n), Boolean.valueOf(jmVar.f241361n)) && oy0.f.a(this.f241362o, jmVar.f241362o) && oy0.f.a(Long.valueOf(this.f241363p), Long.valueOf(jmVar.f241363p)) && oy0.f.a(this.f241366q, jmVar.f241366q) && oy0.f.a(this.f241368r, jmVar.f241368r) && oy0.f.a(Integer.valueOf(this.f241370s), Integer.valueOf(jmVar.f241370s)) && oy0.f.a(this.f241372t, jmVar.f241372t) && oy0.f.a(this.f241374u, jmVar.f241374u) && oy0.f.a(Integer.valueOf(this.f241376v), Integer.valueOf(jmVar.f241376v)) && oy0.f.a(this.f241378w, jmVar.f241378w) && oy0.f.a(this.f241380x, jmVar.f241380x) && oy0.f.a(this.f241383y, jmVar.f241383y) && oy0.f.a(Integer.valueOf(this.f241386z), Integer.valueOf(jmVar.f241386z)) && oy0.f.a(this.A, jmVar.A) && oy0.f.a(this.B, jmVar.B) && oy0.f.a(this.C, jmVar.C) && oy0.f.a(this.D, jmVar.D) && oy0.f.a(this.E, jmVar.E) && oy0.f.a(this.F, jmVar.F) && oy0.f.a(Integer.valueOf(this.G), Integer.valueOf(jmVar.G)) && oy0.f.a(this.H, jmVar.H) && oy0.f.a(this.I, jmVar.I) && oy0.f.a(this.f241352J, jmVar.f241352J) && oy0.f.a(Integer.valueOf(this.K), Integer.valueOf(jmVar.K)) && oy0.f.a(Long.valueOf(this.L), Long.valueOf(jmVar.L)) && oy0.f.a(this.M, jmVar.M) && oy0.f.a(this.N, jmVar.N) && oy0.f.a(this.P, jmVar.P) && oy0.f.a(Integer.valueOf(this.Q), Integer.valueOf(jmVar.Q)) && oy0.f.a(this.R, jmVar.R) && oy0.f.a(this.S, jmVar.S) && oy0.f.a(this.T, jmVar.T) && oy0.f.a(this.U, jmVar.U) && oy0.f.a(this.V, jmVar.V) && oy0.f.a(this.W, jmVar.W) && oy0.f.a(Integer.valueOf(this.X), Integer.valueOf(jmVar.X)) && oy0.f.a(this.Y, jmVar.Y) && oy0.f.a(this.Z, jmVar.Z) && oy0.f.a(this.f241364p0, jmVar.f241364p0) && oy0.f.a(this.f241381x0, jmVar.f241381x0) && oy0.f.a(this.f241384y0, jmVar.f241384y0) && oy0.f.a(this.f241359l1, jmVar.f241359l1) && oy0.f.a(this.f241365p1, jmVar.f241365p1) && oy0.f.a(this.f241367q1, jmVar.f241367q1) && oy0.f.a(this.f241369r1, jmVar.f241369r1) && oy0.f.a(this.f241371s1, jmVar.f241371s1) && oy0.f.a(this.f241373t1, jmVar.f241373t1) && oy0.f.a(Integer.valueOf(this.f241375u1), Integer.valueOf(jmVar.f241375u1)) && oy0.f.a(this.f241377v1, jmVar.f241377v1) && oy0.f.a(this.f241379w1, jmVar.f241379w1) && oy0.f.a(this.f241382x1, jmVar.f241382x1) && oy0.f.a(this.f241385y1, jmVar.f241385y1) && oy0.f.a(this.f241387z1, jmVar.f241387z1);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new jm();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int i17 = 0;
        boolean[] zArr = this.A1;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            t8 t8Var = this.f241353d;
            if (t8Var != null && zArr[1]) {
                aVar.i(1, t8Var.computeSize());
                this.f241353d.writeFields(aVar);
            }
            km kmVar = this.f241354e;
            if (kmVar != null && zArr[2]) {
                aVar.i(2, kmVar.computeSize());
                this.f241354e.writeFields(aVar);
            }
            if (zArr[3]) {
                aVar.f(3, this.f241355f);
            }
            yn ynVar = this.f241356g;
            if (ynVar != null && zArr[5]) {
                aVar.i(5, ynVar.computeSize());
                this.f241356g.writeFields(aVar);
            }
            ul ulVar = this.f241357h;
            if (ulVar != null && zArr[6]) {
                aVar.i(6, ulVar.computeSize());
                this.f241357h.writeFields(aVar);
            }
            String str = this.f241358i;
            if (str != null && zArr[7]) {
                aVar.j(7, str);
            }
            ra raVar = this.f241360m;
            if (raVar != null && zArr[9]) {
                aVar.i(9, raVar.computeSize());
                this.f241360m.writeFields(aVar);
            }
            if (zArr[10]) {
                aVar.a(10, this.f241361n);
            }
            String str2 = this.f241362o;
            if (str2 != null && zArr[11]) {
                aVar.j(11, str2);
            }
            if (zArr[12]) {
                aVar.h(12, this.f241363p);
            }
            q9 q9Var = this.f241366q;
            if (q9Var != null && zArr[13]) {
                aVar.i(13, q9Var.computeSize());
                this.f241366q.writeFields(aVar);
            }
            rm rmVar = this.f241368r;
            if (rmVar != null && zArr[14]) {
                aVar.i(14, rmVar.computeSize());
                this.f241368r.writeFields(aVar);
            }
            if (zArr[15]) {
                aVar.f(15, this.f241370s);
            }
            pg pgVar = this.f241372t;
            if (pgVar != null && zArr[16]) {
                aVar.i(16, pgVar.computeSize());
                this.f241372t.writeFields(aVar);
            }
            zl zlVar = this.f241374u;
            if (zlVar != null && zArr[17]) {
                aVar.i(17, zlVar.computeSize());
                this.f241374u.writeFields(aVar);
            }
            if (zArr[18]) {
                aVar.f(18, this.f241376v);
            }
            om omVar = this.f241378w;
            if (omVar != null && zArr[19]) {
                aVar.i(19, omVar.computeSize());
                this.f241378w.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f241380x;
            if (gVar != null && zArr[20]) {
                aVar.b(20, gVar);
            }
            j50 j50Var = this.f241383y;
            if (j50Var != null && zArr[21]) {
                aVar.i(21, j50Var.computeSize());
                this.f241383y.writeFields(aVar);
            }
            if (zArr[22]) {
                aVar.f(22, this.f241386z);
            }
            ll llVar = this.A;
            if (llVar != null && zArr[23]) {
                aVar.i(23, llVar.computeSize());
                this.A.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.B;
            if (gVar2 != null && zArr[24]) {
                aVar.b(24, gVar2);
            }
            String str3 = this.C;
            if (str3 != null && zArr[25]) {
                aVar.j(25, str3);
            }
            qm qmVar = this.D;
            if (qmVar != null && zArr[26]) {
                aVar.i(26, qmVar.computeSize());
                this.D.writeFields(aVar);
            }
            String str4 = this.E;
            if (str4 != null && zArr[27]) {
                aVar.j(27, str4);
            }
            String str5 = this.F;
            if (str5 != null && zArr[28]) {
                aVar.j(28, str5);
            }
            if (zArr[30]) {
                aVar.f(30, this.G);
            }
            gm gmVar = this.H;
            if (gmVar != null && zArr[31]) {
                aVar.i(31, gmVar.computeSize());
                this.H.writeFields(aVar);
            }
            b4 b4Var = this.I;
            if (b4Var != null && zArr[32]) {
                aVar.i(32, b4Var.computeSize());
                this.I.writeFields(aVar);
            }
            fn fnVar = this.f241352J;
            if (fnVar != null && zArr[33]) {
                aVar.i(33, fnVar.computeSize());
                this.f241352J.writeFields(aVar);
            }
            if (zArr[34]) {
                aVar.f(34, this.K);
            }
            if (zArr[35]) {
                aVar.h(35, this.L);
            }
            v7 v7Var = this.M;
            if (v7Var != null && zArr[36]) {
                aVar.i(36, v7Var.computeSize());
                this.M.writeFields(aVar);
            }
            rb rbVar = this.N;
            if (rbVar != null && zArr[37]) {
                aVar.i(37, rbVar.computeSize());
                this.N.writeFields(aVar);
            }
            r9 r9Var = this.P;
            if (r9Var != null && zArr[38]) {
                aVar.i(38, r9Var.computeSize());
                this.P.writeFields(aVar);
            }
            if (zArr[39]) {
                aVar.f(39, this.Q);
            }
            String str6 = this.R;
            if (str6 != null && zArr[40]) {
                aVar.j(40, str6);
            }
            wo woVar = this.S;
            if (woVar != null && zArr[41]) {
                aVar.i(41, woVar.computeSize());
                this.S.writeFields(aVar);
            }
            String str7 = this.T;
            if (str7 != null && zArr[42]) {
                aVar.j(42, str7);
            }
            com.tencent.mm.protobuf.g gVar3 = this.U;
            if (gVar3 != null && zArr[43]) {
                aVar.b(43, gVar3);
            }
            p9 p9Var = this.V;
            if (p9Var != null && zArr[44]) {
                aVar.i(44, p9Var.computeSize());
                this.V.writeFields(aVar);
            }
            pn pnVar = this.W;
            if (pnVar != null && zArr[45]) {
                aVar.i(45, pnVar.computeSize());
                this.W.writeFields(aVar);
            }
            if (zArr[46]) {
                aVar.f(46, this.X);
            }
            dv dvVar = this.Y;
            if (dvVar != null && zArr[47]) {
                aVar.i(47, dvVar.computeSize());
                this.Y.writeFields(aVar);
            }
            yp ypVar = this.Z;
            if (ypVar != null && zArr[48]) {
                aVar.i(48, ypVar.computeSize());
                this.Z.writeFields(aVar);
            }
            bu buVar = this.f241364p0;
            if (buVar != null && zArr[49]) {
                aVar.i(49, buVar.computeSize());
                this.f241364p0.writeFields(aVar);
            }
            vv vvVar = this.f241381x0;
            if (vvVar != null && zArr[50]) {
                aVar.i(50, vvVar.computeSize());
                this.f241381x0.writeFields(aVar);
            }
            bm bmVar = this.f241384y0;
            if (bmVar != null && zArr[51]) {
                aVar.i(51, bmVar.computeSize());
                this.f241384y0.writeFields(aVar);
            }
            String str8 = this.f241359l1;
            if (str8 != null && zArr[53]) {
                aVar.j(53, str8);
            }
            hv hvVar = this.f241365p1;
            if (hvVar != null && zArr[54]) {
                aVar.i(54, hvVar.computeSize());
                this.f241365p1.writeFields(aVar);
            }
            ga gaVar = this.f241367q1;
            if (gaVar != null && zArr[55]) {
                aVar.i(55, gaVar.computeSize());
                this.f241367q1.writeFields(aVar);
            }
            in inVar = this.f241369r1;
            if (inVar != null && zArr[58]) {
                aVar.i(58, inVar.computeSize());
                this.f241369r1.writeFields(aVar);
            }
            fo foVar = this.f241371s1;
            if (foVar != null && zArr[59]) {
                aVar.i(59, foVar.computeSize());
                this.f241371s1.writeFields(aVar);
            }
            cn cnVar = this.f241373t1;
            if (cnVar != null && zArr[60]) {
                aVar.i(60, cnVar.computeSize());
                this.f241373t1.writeFields(aVar);
            }
            if (zArr[61]) {
                aVar.f(61, this.f241375u1);
            }
            en enVar = this.f241377v1;
            if (enVar != null && zArr[62]) {
                aVar.i(62, enVar.computeSize());
                this.f241377v1.writeFields(aVar);
            }
            io ioVar = this.f241379w1;
            if (ioVar != null && zArr[63]) {
                aVar.i(63, ioVar.computeSize());
                this.f241379w1.writeFields(aVar);
            }
            am amVar = this.f241382x1;
            if (amVar != null && zArr[64]) {
                aVar.i(64, amVar.computeSize());
                this.f241382x1.writeFields(aVar);
            }
            x9 x9Var = this.f241385y1;
            if (x9Var != null && zArr[66]) {
                aVar.i(66, x9Var.computeSize());
                this.f241385y1.writeFields(aVar);
            }
            xl xlVar = this.f241387z1;
            if (xlVar != null && zArr[67]) {
                aVar.i(67, xlVar.computeSize());
                this.f241387z1.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            t8 t8Var2 = this.f241353d;
            if (t8Var2 != null && zArr[1]) {
                i17 = gl5.a.i(1, t8Var2.computeSize()) + 0;
            }
            km kmVar2 = this.f241354e;
            if (kmVar2 != null && zArr[2]) {
                i17 += gl5.a.i(2, kmVar2.computeSize());
            }
            if (zArr[3]) {
                i17 += gl5.a.f(3, this.f241355f);
            }
            yn ynVar2 = this.f241356g;
            if (ynVar2 != null && zArr[5]) {
                i17 += gl5.a.i(5, ynVar2.computeSize());
            }
            ul ulVar2 = this.f241357h;
            if (ulVar2 != null && zArr[6]) {
                i17 += gl5.a.i(6, ulVar2.computeSize());
            }
            String str9 = this.f241358i;
            if (str9 != null && zArr[7]) {
                i17 += gl5.a.j(7, str9);
            }
            ra raVar2 = this.f241360m;
            if (raVar2 != null && zArr[9]) {
                i17 += gl5.a.i(9, raVar2.computeSize());
            }
            if (zArr[10]) {
                i17 += gl5.a.a(10, this.f241361n);
            }
            String str10 = this.f241362o;
            if (str10 != null && zArr[11]) {
                i17 += gl5.a.j(11, str10);
            }
            if (zArr[12]) {
                i17 += gl5.a.h(12, this.f241363p);
            }
            q9 q9Var2 = this.f241366q;
            if (q9Var2 != null && zArr[13]) {
                i17 += gl5.a.i(13, q9Var2.computeSize());
            }
            rm rmVar2 = this.f241368r;
            if (rmVar2 != null && zArr[14]) {
                i17 += gl5.a.i(14, rmVar2.computeSize());
            }
            if (zArr[15]) {
                i17 += gl5.a.f(15, this.f241370s);
            }
            pg pgVar2 = this.f241372t;
            if (pgVar2 != null && zArr[16]) {
                i17 += gl5.a.i(16, pgVar2.computeSize());
            }
            zl zlVar2 = this.f241374u;
            if (zlVar2 != null && zArr[17]) {
                i17 += gl5.a.i(17, zlVar2.computeSize());
            }
            if (zArr[18]) {
                i17 += gl5.a.f(18, this.f241376v);
            }
            om omVar2 = this.f241378w;
            if (omVar2 != null && zArr[19]) {
                i17 += gl5.a.i(19, omVar2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar4 = this.f241380x;
            if (gVar4 != null && zArr[20]) {
                i17 += gl5.a.b(20, gVar4);
            }
            j50 j50Var2 = this.f241383y;
            if (j50Var2 != null && zArr[21]) {
                i17 += gl5.a.i(21, j50Var2.computeSize());
            }
            if (zArr[22]) {
                i17 += gl5.a.f(22, this.f241386z);
            }
            ll llVar2 = this.A;
            if (llVar2 != null && zArr[23]) {
                i17 += gl5.a.i(23, llVar2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar5 = this.B;
            if (gVar5 != null && zArr[24]) {
                i17 += gl5.a.b(24, gVar5);
            }
            String str11 = this.C;
            if (str11 != null && zArr[25]) {
                i17 += gl5.a.j(25, str11);
            }
            qm qmVar2 = this.D;
            if (qmVar2 != null && zArr[26]) {
                i17 += gl5.a.i(26, qmVar2.computeSize());
            }
            String str12 = this.E;
            if (str12 != null && zArr[27]) {
                i17 += gl5.a.j(27, str12);
            }
            String str13 = this.F;
            if (str13 != null && zArr[28]) {
                i17 += gl5.a.j(28, str13);
            }
            if (zArr[30]) {
                i17 += gl5.a.f(30, this.G);
            }
            gm gmVar2 = this.H;
            if (gmVar2 != null && zArr[31]) {
                i17 += gl5.a.i(31, gmVar2.computeSize());
            }
            b4 b4Var2 = this.I;
            if (b4Var2 != null && zArr[32]) {
                i17 += gl5.a.i(32, b4Var2.computeSize());
            }
            fn fnVar2 = this.f241352J;
            if (fnVar2 != null && zArr[33]) {
                i17 += gl5.a.i(33, fnVar2.computeSize());
            }
            if (zArr[34]) {
                i17 += gl5.a.f(34, this.K);
            }
            if (zArr[35]) {
                i17 += gl5.a.h(35, this.L);
            }
            v7 v7Var2 = this.M;
            if (v7Var2 != null && zArr[36]) {
                i17 += gl5.a.i(36, v7Var2.computeSize());
            }
            rb rbVar2 = this.N;
            if (rbVar2 != null && zArr[37]) {
                i17 += gl5.a.i(37, rbVar2.computeSize());
            }
            r9 r9Var2 = this.P;
            if (r9Var2 != null && zArr[38]) {
                i17 += gl5.a.i(38, r9Var2.computeSize());
            }
            if (zArr[39]) {
                i17 += gl5.a.f(39, this.Q);
            }
            String str14 = this.R;
            if (str14 != null && zArr[40]) {
                i17 += gl5.a.j(40, str14);
            }
            wo woVar2 = this.S;
            if (woVar2 != null && zArr[41]) {
                i17 += gl5.a.i(41, woVar2.computeSize());
            }
            String str15 = this.T;
            if (str15 != null && zArr[42]) {
                i17 += gl5.a.j(42, str15);
            }
            com.tencent.mm.protobuf.g gVar6 = this.U;
            if (gVar6 != null && zArr[43]) {
                i17 += gl5.a.b(43, gVar6);
            }
            p9 p9Var2 = this.V;
            if (p9Var2 != null && zArr[44]) {
                i17 += gl5.a.i(44, p9Var2.computeSize());
            }
            pn pnVar2 = this.W;
            if (pnVar2 != null && zArr[45]) {
                i17 += gl5.a.i(45, pnVar2.computeSize());
            }
            if (zArr[46]) {
                i17 += gl5.a.f(46, this.X);
            }
            dv dvVar2 = this.Y;
            if (dvVar2 != null && zArr[47]) {
                i17 += gl5.a.i(47, dvVar2.computeSize());
            }
            yp ypVar2 = this.Z;
            if (ypVar2 != null && zArr[48]) {
                i17 += gl5.a.i(48, ypVar2.computeSize());
            }
            bu buVar2 = this.f241364p0;
            if (buVar2 != null && zArr[49]) {
                i17 += gl5.a.i(49, buVar2.computeSize());
            }
            vv vvVar2 = this.f241381x0;
            if (vvVar2 != null && zArr[50]) {
                i17 += gl5.a.i(50, vvVar2.computeSize());
            }
            bm bmVar2 = this.f241384y0;
            if (bmVar2 != null && zArr[51]) {
                i17 += gl5.a.i(51, bmVar2.computeSize());
            }
            String str16 = this.f241359l1;
            if (str16 != null && zArr[53]) {
                i17 += gl5.a.j(53, str16);
            }
            hv hvVar2 = this.f241365p1;
            if (hvVar2 != null && zArr[54]) {
                i17 += gl5.a.i(54, hvVar2.computeSize());
            }
            ga gaVar2 = this.f241367q1;
            if (gaVar2 != null && zArr[55]) {
                i17 += gl5.a.i(55, gaVar2.computeSize());
            }
            in inVar2 = this.f241369r1;
            if (inVar2 != null && zArr[58]) {
                i17 += gl5.a.i(58, inVar2.computeSize());
            }
            fo foVar2 = this.f241371s1;
            if (foVar2 != null && zArr[59]) {
                i17 += gl5.a.i(59, foVar2.computeSize());
            }
            cn cnVar2 = this.f241373t1;
            if (cnVar2 != null && zArr[60]) {
                i17 += gl5.a.i(60, cnVar2.computeSize());
            }
            if (zArr[61]) {
                i17 += gl5.a.f(61, this.f241375u1);
            }
            en enVar2 = this.f241377v1;
            if (enVar2 != null && zArr[62]) {
                i17 += gl5.a.i(62, enVar2.computeSize());
            }
            io ioVar2 = this.f241379w1;
            if (ioVar2 != null && zArr[63]) {
                i17 += gl5.a.i(63, ioVar2.computeSize());
            }
            am amVar2 = this.f241382x1;
            if (amVar2 != null && zArr[64]) {
                i17 += gl5.a.i(64, amVar2.computeSize());
            }
            x9 x9Var2 = this.f241385y1;
            if (x9Var2 != null && zArr[66]) {
                i17 += gl5.a.i(66, x9Var2.computeSize());
            }
            xl xlVar2 = this.f241387z1;
            return (xlVar2 == null || !zArr[67]) ? i17 : i17 + gl5.a.i(67, xlVar2.computeSize());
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
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    t8 t8Var3 = new t8();
                    if (bArr != null && bArr.length > 0) {
                        t8Var3.parseFrom(bArr);
                    }
                    this.f241353d = t8Var3;
                }
                zArr[1] = true;
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    km kmVar3 = new km();
                    if (bArr2 != null && bArr2.length > 0) {
                        kmVar3.parseFrom(bArr2);
                    }
                    this.f241354e = kmVar3;
                }
                zArr[2] = true;
                return 0;
            case 3:
                this.f241355f = aVar3.h(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
            case 8:
            case 29:
            case 52:
            case 56:
            case com.tencent.mm.plugin.appbrand.jsapi.pay.s1.CTRL_INDEX /* 57 */:
            case 65:
            default:
                return -1;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    yn ynVar3 = new yn();
                    if (bArr3 != null && bArr3.length > 0) {
                        ynVar3.parseFrom(bArr3);
                    }
                    this.f241356g = ynVar3;
                }
                zArr[5] = true;
                return 0;
            case 6:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    ul ulVar3 = new ul();
                    if (bArr4 != null && bArr4.length > 0) {
                        ulVar3.parseFrom(bArr4);
                    }
                    this.f241357h = ulVar3;
                }
                zArr[6] = true;
                return 0;
            case 7:
                this.f241358i = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 9:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    ra raVar3 = new ra();
                    if (bArr5 != null && bArr5.length > 0) {
                        raVar3.parseFrom(bArr5);
                    }
                    this.f241360m = raVar3;
                }
                zArr[9] = true;
                return 0;
            case 10:
                this.f241361n = aVar3.c(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f241362o = aVar3.k(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f241363p = aVar3.i(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    q9 q9Var3 = new q9();
                    if (bArr6 != null && bArr6.length > 0) {
                        q9Var3.parseFrom(bArr6);
                    }
                    this.f241366q = q9Var3;
                }
                zArr[13] = true;
                return 0;
            case 14:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i36);
                    rm rmVar3 = new rm();
                    if (bArr7 != null && bArr7.length > 0) {
                        rmVar3.parseFrom(bArr7);
                    }
                    this.f241368r = rmVar3;
                }
                zArr[14] = true;
                return 0;
            case 15:
                this.f241370s = aVar3.h(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i37);
                    pg pgVar3 = new pg();
                    if (bArr8 != null && bArr8.length > 0) {
                        pgVar3.parseFrom(bArr8);
                    }
                    this.f241372t = pgVar3;
                }
                zArr[16] = true;
                return 0;
            case 17:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i38 = 0; i38 < size9; i38++) {
                    byte[] bArr9 = (byte[]) linkedListJ9.get(i38);
                    zl zlVar3 = new zl();
                    if (bArr9 != null && bArr9.length > 0) {
                        zlVar3.parseFrom(bArr9);
                    }
                    this.f241374u = zlVar3;
                }
                zArr[17] = true;
                return 0;
            case 18:
                this.f241376v = aVar3.h(iIntValue);
                zArr[18] = true;
                return 0;
            case 19:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i39 = 0; i39 < size10; i39++) {
                    byte[] bArr10 = (byte[]) linkedListJ10.get(i39);
                    om omVar3 = new om();
                    if (bArr10 != null && bArr10.length > 0) {
                        omVar3.parseFrom(bArr10);
                    }
                    this.f241378w = omVar3;
                }
                zArr[19] = true;
                return 0;
            case 20:
                this.f241380x = aVar3.d(iIntValue);
                zArr[20] = true;
                return 0;
            case 21:
                LinkedList linkedListJ11 = aVar3.j(iIntValue);
                int size11 = linkedListJ11.size();
                for (int i46 = 0; i46 < size11; i46++) {
                    byte[] bArr11 = (byte[]) linkedListJ11.get(i46);
                    j50 j50Var3 = new j50();
                    if (bArr11 != null && bArr11.length > 0) {
                        j50Var3.parseFrom(bArr11);
                    }
                    this.f241383y = j50Var3;
                }
                zArr[21] = true;
                return 0;
            case 22:
                this.f241386z = aVar3.h(iIntValue);
                zArr[22] = true;
                return 0;
            case 23:
                LinkedList linkedListJ12 = aVar3.j(iIntValue);
                int size12 = linkedListJ12.size();
                for (int i47 = 0; i47 < size12; i47++) {
                    byte[] bArr12 = (byte[]) linkedListJ12.get(i47);
                    ll llVar3 = new ll();
                    if (bArr12 != null && bArr12.length > 0) {
                        llVar3.parseFrom(bArr12);
                    }
                    this.A = llVar3;
                }
                zArr[23] = true;
                return 0;
            case 24:
                this.B = aVar3.d(iIntValue);
                zArr[24] = true;
                return 0;
            case 25:
                this.C = aVar3.k(iIntValue);
                zArr[25] = true;
                return 0;
            case 26:
                LinkedList linkedListJ13 = aVar3.j(iIntValue);
                int size13 = linkedListJ13.size();
                for (int i48 = 0; i48 < size13; i48++) {
                    byte[] bArr13 = (byte[]) linkedListJ13.get(i48);
                    qm qmVar3 = new qm();
                    if (bArr13 != null && bArr13.length > 0) {
                        qmVar3.parseFrom(bArr13);
                    }
                    this.D = qmVar3;
                }
                zArr[26] = true;
                return 0;
            case 27:
                this.E = aVar3.k(iIntValue);
                zArr[27] = true;
                return 0;
            case 28:
                this.F = aVar3.k(iIntValue);
                zArr[28] = true;
                return 0;
            case 30:
                this.G = aVar3.h(iIntValue);
                zArr[30] = true;
                return 0;
            case 31:
                LinkedList linkedListJ14 = aVar3.j(iIntValue);
                int size14 = linkedListJ14.size();
                for (int i49 = 0; i49 < size14; i49++) {
                    byte[] bArr14 = (byte[]) linkedListJ14.get(i49);
                    gm gmVar3 = new gm();
                    if (bArr14 != null && bArr14.length > 0) {
                        gmVar3.parseFrom(bArr14);
                    }
                    this.H = gmVar3;
                }
                zArr[31] = true;
                return 0;
            case 32:
                LinkedList linkedListJ15 = aVar3.j(iIntValue);
                int size15 = linkedListJ15.size();
                for (int i56 = 0; i56 < size15; i56++) {
                    byte[] bArr15 = (byte[]) linkedListJ15.get(i56);
                    b4 b4Var3 = new b4();
                    if (bArr15 != null && bArr15.length > 0) {
                        b4Var3.parseFrom(bArr15);
                    }
                    this.I = b4Var3;
                }
                zArr[32] = true;
                return 0;
            case 33:
                LinkedList linkedListJ16 = aVar3.j(iIntValue);
                int size16 = linkedListJ16.size();
                for (int i57 = 0; i57 < size16; i57++) {
                    byte[] bArr16 = (byte[]) linkedListJ16.get(i57);
                    fn fnVar3 = new fn();
                    if (bArr16 != null && bArr16.length > 0) {
                        fnVar3.parseFrom(bArr16);
                    }
                    this.f241352J = fnVar3;
                }
                zArr[33] = true;
                return 0;
            case 34:
                this.K = aVar3.h(iIntValue);
                zArr[34] = true;
                return 0;
            case 35:
                this.L = aVar3.i(iIntValue);
                zArr[35] = true;
                return 0;
            case 36:
                LinkedList linkedListJ17 = aVar3.j(iIntValue);
                int size17 = linkedListJ17.size();
                for (int i58 = 0; i58 < size17; i58++) {
                    byte[] bArr17 = (byte[]) linkedListJ17.get(i58);
                    v7 v7Var3 = new v7();
                    if (bArr17 != null && bArr17.length > 0) {
                        v7Var3.parseFrom(bArr17);
                    }
                    this.M = v7Var3;
                }
                zArr[36] = true;
                return 0;
            case 37:
                LinkedList linkedListJ18 = aVar3.j(iIntValue);
                int size18 = linkedListJ18.size();
                for (int i59 = 0; i59 < size18; i59++) {
                    byte[] bArr18 = (byte[]) linkedListJ18.get(i59);
                    rb rbVar3 = new rb();
                    if (bArr18 != null && bArr18.length > 0) {
                        rbVar3.parseFrom(bArr18);
                    }
                    this.N = rbVar3;
                }
                zArr[37] = true;
                return 0;
            case 38:
                LinkedList linkedListJ19 = aVar3.j(iIntValue);
                int size19 = linkedListJ19.size();
                for (int i66 = 0; i66 < size19; i66++) {
                    byte[] bArr19 = (byte[]) linkedListJ19.get(i66);
                    r9 r9Var3 = new r9();
                    if (bArr19 != null && bArr19.length > 0) {
                        r9Var3.parseFrom(bArr19);
                    }
                    this.P = r9Var3;
                }
                zArr[38] = true;
                return 0;
            case 39:
                this.Q = aVar3.h(iIntValue);
                zArr[39] = true;
                return 0;
            case 40:
                this.R = aVar3.k(iIntValue);
                zArr[40] = true;
                return 0;
            case 41:
                LinkedList linkedListJ20 = aVar3.j(iIntValue);
                int size20 = linkedListJ20.size();
                for (int i67 = 0; i67 < size20; i67++) {
                    byte[] bArr20 = (byte[]) linkedListJ20.get(i67);
                    wo woVar3 = new wo();
                    if (bArr20 != null && bArr20.length > 0) {
                        woVar3.parseFrom(bArr20);
                    }
                    this.S = woVar3;
                }
                zArr[41] = true;
                return 0;
            case 42:
                this.T = aVar3.k(iIntValue);
                zArr[42] = true;
                return 0;
            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
                this.U = aVar3.d(iIntValue);
                zArr[43] = true;
                return 0;
            case 44:
                LinkedList linkedListJ21 = aVar3.j(iIntValue);
                int size21 = linkedListJ21.size();
                for (int i68 = 0; i68 < size21; i68++) {
                    byte[] bArr21 = (byte[]) linkedListJ21.get(i68);
                    p9 p9Var3 = new p9();
                    if (bArr21 != null && bArr21.length > 0) {
                        p9Var3.parseFrom(bArr21);
                    }
                    this.V = p9Var3;
                }
                zArr[44] = true;
                return 0;
            case 45:
                LinkedList linkedListJ22 = aVar3.j(iIntValue);
                int size22 = linkedListJ22.size();
                for (int i69 = 0; i69 < size22; i69++) {
                    byte[] bArr22 = (byte[]) linkedListJ22.get(i69);
                    pn pnVar3 = new pn();
                    if (bArr22 != null && bArr22.length > 0) {
                        pnVar3.parseFrom(bArr22);
                    }
                    this.W = pnVar3;
                }
                zArr[45] = true;
                return 0;
            case 46:
                this.X = aVar3.h(iIntValue);
                zArr[46] = true;
                return 0;
            case 47:
                LinkedList linkedListJ23 = aVar3.j(iIntValue);
                int size23 = linkedListJ23.size();
                for (int i76 = 0; i76 < size23; i76++) {
                    byte[] bArr23 = (byte[]) linkedListJ23.get(i76);
                    dv dvVar3 = new dv();
                    if (bArr23 != null && bArr23.length > 0) {
                        dvVar3.parseFrom(bArr23);
                    }
                    this.Y = dvVar3;
                }
                zArr[47] = true;
                return 0;
            case 48:
                LinkedList linkedListJ24 = aVar3.j(iIntValue);
                int size24 = linkedListJ24.size();
                for (int i77 = 0; i77 < size24; i77++) {
                    byte[] bArr24 = (byte[]) linkedListJ24.get(i77);
                    yp ypVar3 = new yp();
                    if (bArr24 != null && bArr24.length > 0) {
                        ypVar3.parseFrom(bArr24);
                    }
                    this.Z = ypVar3;
                }
                zArr[48] = true;
                return 0;
            case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
                LinkedList linkedListJ25 = aVar3.j(iIntValue);
                int size25 = linkedListJ25.size();
                for (int i78 = 0; i78 < size25; i78++) {
                    byte[] bArr25 = (byte[]) linkedListJ25.get(i78);
                    bu buVar3 = new bu();
                    if (bArr25 != null && bArr25.length > 0) {
                        buVar3.parseFrom(bArr25);
                    }
                    this.f241364p0 = buVar3;
                }
                zArr[49] = true;
                return 0;
            case 50:
                LinkedList linkedListJ26 = aVar3.j(iIntValue);
                int size26 = linkedListJ26.size();
                for (int i79 = 0; i79 < size26; i79++) {
                    byte[] bArr26 = (byte[]) linkedListJ26.get(i79);
                    vv vvVar3 = new vv();
                    if (bArr26 != null && bArr26.length > 0) {
                        vvVar3.parseFrom(bArr26);
                    }
                    this.f241381x0 = vvVar3;
                }
                zArr[50] = true;
                return 0;
            case 51:
                LinkedList linkedListJ27 = aVar3.j(iIntValue);
                int size27 = linkedListJ27.size();
                for (int i86 = 0; i86 < size27; i86++) {
                    byte[] bArr27 = (byte[]) linkedListJ27.get(i86);
                    bm bmVar3 = new bm();
                    if (bArr27 != null && bArr27.length > 0) {
                        bmVar3.parseFrom(bArr27);
                    }
                    this.f241384y0 = bmVar3;
                }
                zArr[51] = true;
                return 0;
            case 53:
                this.f241359l1 = aVar3.k(iIntValue);
                zArr[53] = true;
                return 0;
            case 54:
                LinkedList linkedListJ28 = aVar3.j(iIntValue);
                int size28 = linkedListJ28.size();
                for (int i87 = 0; i87 < size28; i87++) {
                    byte[] bArr28 = (byte[]) linkedListJ28.get(i87);
                    hv hvVar3 = new hv();
                    if (bArr28 != null && bArr28.length > 0) {
                        hvVar3.parseFrom(bArr28);
                    }
                    this.f241365p1 = hvVar3;
                }
                zArr[54] = true;
                return 0;
            case 55:
                LinkedList linkedListJ29 = aVar3.j(iIntValue);
                int size29 = linkedListJ29.size();
                for (int i88 = 0; i88 < size29; i88++) {
                    byte[] bArr29 = (byte[]) linkedListJ29.get(i88);
                    ga gaVar3 = new ga();
                    if (bArr29 != null && bArr29.length > 0) {
                        gaVar3.parseFrom(bArr29);
                    }
                    this.f241367q1 = gaVar3;
                }
                zArr[55] = true;
                return 0;
            case 58:
                LinkedList linkedListJ30 = aVar3.j(iIntValue);
                int size30 = linkedListJ30.size();
                for (int i89 = 0; i89 < size30; i89++) {
                    byte[] bArr30 = (byte[]) linkedListJ30.get(i89);
                    in inVar3 = new in();
                    if (bArr30 != null && bArr30.length > 0) {
                        inVar3.parseFrom(bArr30);
                    }
                    this.f241369r1 = inVar3;
                }
                zArr[58] = true;
                return 0;
            case com.tencent.mm.plugin.appbrand.jsapi.a9.CTRL_INDEX /* 59 */:
                LinkedList linkedListJ31 = aVar3.j(iIntValue);
                int size31 = linkedListJ31.size();
                for (int i96 = 0; i96 < size31; i96++) {
                    byte[] bArr31 = (byte[]) linkedListJ31.get(i96);
                    fo foVar3 = new fo();
                    if (bArr31 != null && bArr31.length > 0) {
                        foVar3.parseFrom(bArr31);
                    }
                    this.f241371s1 = foVar3;
                }
                zArr[59] = true;
                return 0;
            case 60:
                LinkedList linkedListJ32 = aVar3.j(iIntValue);
                int size32 = linkedListJ32.size();
                for (int i97 = 0; i97 < size32; i97++) {
                    byte[] bArr32 = (byte[]) linkedListJ32.get(i97);
                    cn cnVar3 = new cn();
                    if (bArr32 != null && bArr32.length > 0) {
                        cnVar3.parseFrom(bArr32);
                    }
                    this.f241373t1 = cnVar3;
                }
                zArr[60] = true;
                return 0;
            case PlayerException.EXCEPTION_TYPE_INITLIB /* 61 */:
                this.f241375u1 = aVar3.h(iIntValue);
                zArr[61] = true;
                return 0;
            case 62:
                LinkedList linkedListJ33 = aVar3.j(iIntValue);
                int size33 = linkedListJ33.size();
                for (int i98 = 0; i98 < size33; i98++) {
                    byte[] bArr33 = (byte[]) linkedListJ33.get(i98);
                    en enVar3 = new en();
                    if (bArr33 != null && bArr33.length > 0) {
                        enVar3.parseFrom(bArr33);
                    }
                    this.f241377v1 = enVar3;
                }
                zArr[62] = true;
                return 0;
            case 63:
                LinkedList linkedListJ34 = aVar3.j(iIntValue);
                int size34 = linkedListJ34.size();
                for (int i99 = 0; i99 < size34; i99++) {
                    byte[] bArr34 = (byte[]) linkedListJ34.get(i99);
                    io ioVar3 = new io();
                    if (bArr34 != null && bArr34.length > 0) {
                        ioVar3.parseFrom(bArr34);
                    }
                    this.f241379w1 = ioVar3;
                }
                zArr[63] = true;
                return 0;
            case 64:
                LinkedList linkedListJ35 = aVar3.j(iIntValue);
                int size35 = linkedListJ35.size();
                for (int i100 = 0; i100 < size35; i100++) {
                    byte[] bArr35 = (byte[]) linkedListJ35.get(i100);
                    am amVar3 = new am();
                    if (bArr35 != null && bArr35.length > 0) {
                        amVar3.parseFrom(bArr35);
                    }
                    this.f241382x1 = amVar3;
                }
                zArr[64] = true;
                return 0;
            case 66:
                LinkedList linkedListJ36 = aVar3.j(iIntValue);
                int size36 = linkedListJ36.size();
                for (int i101 = 0; i101 < size36; i101++) {
                    byte[] bArr36 = (byte[]) linkedListJ36.get(i101);
                    x9 x9Var3 = new x9();
                    if (bArr36 != null && bArr36.length > 0) {
                        x9Var3.parseFrom(bArr36);
                    }
                    this.f241385y1 = x9Var3;
                }
                zArr[66] = true;
                return 0;
            case 67:
                LinkedList linkedListJ37 = aVar3.j(iIntValue);
                int size37 = linkedListJ37.size();
                for (int i102 = 0; i102 < size37; i102++) {
                    byte[] bArr37 = (byte[]) linkedListJ37.get(i102);
                    xl xlVar3 = new xl();
                    if (bArr37 != null && bArr37.length > 0) {
                        xlVar3.parseFrom(bArr37);
                    }
                    this.f241387z1 = xlVar3;
                }
                zArr[67] = true;
                return 0;
        }
    }
}
