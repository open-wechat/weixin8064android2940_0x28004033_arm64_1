package gf5;

import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class fk extends com.tencent.mm.protobuf.f {
    public String A;
    public String B;
    public String C;
    public float D;
    public float E;
    public String F;
    public int G;
    public int H;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public String f240019J;
    public String K;
    public kb L;
    public hn N;
    public int P;
    public int Q;
    public int R;
    public long S;
    public gk U;
    public long V;
    public String W;
    public s9 X;
    public ik Y;
    public z7 Z;

    /* renamed from: d, reason: collision with root package name */
    public String f240020d;

    /* renamed from: e, reason: collision with root package name */
    public String f240021e;

    /* renamed from: f, reason: collision with root package name */
    public int f240022f;

    /* renamed from: g, reason: collision with root package name */
    public int f240023g;

    /* renamed from: h, reason: collision with root package name */
    public float f240024h;

    /* renamed from: i, reason: collision with root package name */
    public float f240025i;

    /* renamed from: l1, reason: collision with root package name */
    public vh f240026l1;

    /* renamed from: m, reason: collision with root package name */
    public String f240027m;

    /* renamed from: n, reason: collision with root package name */
    public int f240028n;

    /* renamed from: o, reason: collision with root package name */
    public int f240029o;

    /* renamed from: p0, reason: collision with root package name */
    public String f240031p0;

    /* renamed from: p1, reason: collision with root package name */
    public String f240032p1;

    /* renamed from: q, reason: collision with root package name */
    public String f240033q;

    /* renamed from: q1, reason: collision with root package name */
    public String f240034q1;

    /* renamed from: r, reason: collision with root package name */
    public String f240035r;

    /* renamed from: r1, reason: collision with root package name */
    public String f240036r1;

    /* renamed from: s, reason: collision with root package name */
    public String f240037s;

    /* renamed from: s1, reason: collision with root package name */
    public String f240038s1;

    /* renamed from: t, reason: collision with root package name */
    public String f240039t;

    /* renamed from: t1, reason: collision with root package name */
    public int f240040t1;

    /* renamed from: u, reason: collision with root package name */
    public String f240041u;

    /* renamed from: u1, reason: collision with root package name */
    public long f240042u1;

    /* renamed from: v, reason: collision with root package name */
    public hk f240043v;

    /* renamed from: v1, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f240044v1;

    /* renamed from: w, reason: collision with root package name */
    public tg f240045w;

    /* renamed from: w1, reason: collision with root package name */
    public oj f240046w1;

    /* renamed from: x, reason: collision with root package name */
    public nb f240047x;

    /* renamed from: x0, reason: collision with root package name */
    public String f240048x0;

    /* renamed from: x1, reason: collision with root package name */
    public go f240049x1;

    /* renamed from: y, reason: collision with root package name */
    public int f240050y;

    /* renamed from: y0, reason: collision with root package name */
    public String f240051y0;

    /* renamed from: z, reason: collision with root package name */
    public jb f240053z;

    /* renamed from: p, reason: collision with root package name */
    public final LinkedList f240030p = new LinkedList();
    public final LinkedList M = new LinkedList();
    public final LinkedList T = new LinkedList();

    /* renamed from: y1, reason: collision with root package name */
    public final boolean[] f240052y1 = new boolean[59];

    static {
        new fk();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public fk parseFrom(byte[] bArr) {
        return (fk) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fk)) {
            return false;
        }
        fk fkVar = (fk) fVar;
        return oy0.f.a(this.f240020d, fkVar.f240020d) && oy0.f.a(this.f240021e, fkVar.f240021e) && oy0.f.a(Integer.valueOf(this.f240022f), Integer.valueOf(fkVar.f240022f)) && oy0.f.a(Integer.valueOf(this.f240023g), Integer.valueOf(fkVar.f240023g)) && oy0.f.a(Float.valueOf(this.f240024h), Float.valueOf(fkVar.f240024h)) && oy0.f.a(Float.valueOf(this.f240025i), Float.valueOf(fkVar.f240025i)) && oy0.f.a(this.f240027m, fkVar.f240027m) && oy0.f.a(Integer.valueOf(this.f240028n), Integer.valueOf(fkVar.f240028n)) && oy0.f.a(Integer.valueOf(this.f240029o), Integer.valueOf(fkVar.f240029o)) && oy0.f.a(this.f240030p, fkVar.f240030p) && oy0.f.a(this.f240033q, fkVar.f240033q) && oy0.f.a(this.f240035r, fkVar.f240035r) && oy0.f.a(this.f240037s, fkVar.f240037s) && oy0.f.a(this.f240039t, fkVar.f240039t) && oy0.f.a(this.f240041u, fkVar.f240041u) && oy0.f.a(this.f240043v, fkVar.f240043v) && oy0.f.a(this.f240045w, fkVar.f240045w) && oy0.f.a(this.f240047x, fkVar.f240047x) && oy0.f.a(Integer.valueOf(this.f240050y), Integer.valueOf(fkVar.f240050y)) && oy0.f.a(this.f240053z, fkVar.f240053z) && oy0.f.a(this.A, fkVar.A) && oy0.f.a(this.B, fkVar.B) && oy0.f.a(this.C, fkVar.C) && oy0.f.a(Float.valueOf(this.D), Float.valueOf(fkVar.D)) && oy0.f.a(Float.valueOf(this.E), Float.valueOf(fkVar.E)) && oy0.f.a(this.F, fkVar.F) && oy0.f.a(Integer.valueOf(this.G), Integer.valueOf(fkVar.G)) && oy0.f.a(Integer.valueOf(this.H), Integer.valueOf(fkVar.H)) && oy0.f.a(this.I, fkVar.I) && oy0.f.a(this.f240019J, fkVar.f240019J) && oy0.f.a(this.K, fkVar.K) && oy0.f.a(this.L, fkVar.L) && oy0.f.a(this.M, fkVar.M) && oy0.f.a(this.N, fkVar.N) && oy0.f.a(Integer.valueOf(this.P), Integer.valueOf(fkVar.P)) && oy0.f.a(Integer.valueOf(this.Q), Integer.valueOf(fkVar.Q)) && oy0.f.a(Integer.valueOf(this.R), Integer.valueOf(fkVar.R)) && oy0.f.a(Long.valueOf(this.S), Long.valueOf(fkVar.S)) && oy0.f.a(this.T, fkVar.T) && oy0.f.a(this.U, fkVar.U) && oy0.f.a(Long.valueOf(this.V), Long.valueOf(fkVar.V)) && oy0.f.a(this.W, fkVar.W) && oy0.f.a(this.X, fkVar.X) && oy0.f.a(this.Y, fkVar.Y) && oy0.f.a(this.Z, fkVar.Z) && oy0.f.a(this.f240031p0, fkVar.f240031p0) && oy0.f.a(this.f240048x0, fkVar.f240048x0) && oy0.f.a(this.f240051y0, fkVar.f240051y0) && oy0.f.a(this.f240026l1, fkVar.f240026l1) && oy0.f.a(this.f240032p1, fkVar.f240032p1) && oy0.f.a(this.f240034q1, fkVar.f240034q1) && oy0.f.a(this.f240036r1, fkVar.f240036r1) && oy0.f.a(this.f240038s1, fkVar.f240038s1) && oy0.f.a(Integer.valueOf(this.f240040t1), Integer.valueOf(fkVar.f240040t1)) && oy0.f.a(Long.valueOf(this.f240042u1), Long.valueOf(fkVar.f240042u1)) && oy0.f.a(this.f240044v1, fkVar.f240044v1) && oy0.f.a(this.f240046w1, fkVar.f240046w1) && oy0.f.a(this.f240049x1, fkVar.f240049x1);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new fk();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iF = 0;
        boolean[] zArr = this.f240052y1;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f240020d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f240021e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            if (zArr[3]) {
                aVar.f(3, this.f240022f);
            }
            if (zArr[4]) {
                aVar.f(4, this.f240023g);
            }
            if (zArr[5]) {
                aVar.d(5, this.f240024h);
            }
            if (zArr[6]) {
                aVar.d(6, this.f240025i);
            }
            String str3 = this.f240027m;
            if (str3 != null && zArr[7]) {
                aVar.j(7, str3);
            }
            if (zArr[8]) {
                aVar.f(8, this.f240028n);
            }
            if (zArr[9]) {
                aVar.f(9, this.f240029o);
            }
            aVar.g(10, 8, this.f240030p);
            String str4 = this.f240033q;
            if (str4 != null && zArr[11]) {
                aVar.j(11, str4);
            }
            String str5 = this.f240035r;
            if (str5 != null && zArr[12]) {
                aVar.j(12, str5);
            }
            String str6 = this.f240037s;
            if (str6 != null && zArr[13]) {
                aVar.j(13, str6);
            }
            String str7 = this.f240039t;
            if (str7 != null && zArr[14]) {
                aVar.j(14, str7);
            }
            String str8 = this.f240041u;
            if (str8 != null && zArr[15]) {
                aVar.j(15, str8);
            }
            hk hkVar = this.f240043v;
            if (hkVar != null && zArr[16]) {
                aVar.i(16, hkVar.computeSize());
                this.f240043v.writeFields(aVar);
            }
            tg tgVar = this.f240045w;
            if (tgVar != null && zArr[17]) {
                aVar.i(17, tgVar.computeSize());
                this.f240045w.writeFields(aVar);
            }
            nb nbVar = this.f240047x;
            if (nbVar != null && zArr[18]) {
                aVar.i(18, nbVar.computeSize());
                this.f240047x.writeFields(aVar);
            }
            if (zArr[19]) {
                aVar.f(19, this.f240050y);
            }
            jb jbVar = this.f240053z;
            if (jbVar != null && zArr[20]) {
                aVar.i(20, jbVar.computeSize());
                this.f240053z.writeFields(aVar);
            }
            String str9 = this.A;
            if (str9 != null && zArr[21]) {
                aVar.j(21, str9);
            }
            String str10 = this.B;
            if (str10 != null && zArr[22]) {
                aVar.j(22, str10);
            }
            String str11 = this.C;
            if (str11 != null && zArr[23]) {
                aVar.j(23, str11);
            }
            if (zArr[24]) {
                aVar.d(24, this.D);
            }
            if (zArr[25]) {
                aVar.d(25, this.E);
            }
            String str12 = this.F;
            if (str12 != null && zArr[26]) {
                aVar.j(26, str12);
            }
            if (zArr[27]) {
                aVar.f(27, this.G);
            }
            if (zArr[28]) {
                aVar.f(28, this.H);
            }
            String str13 = this.I;
            if (str13 != null && zArr[29]) {
                aVar.j(29, str13);
            }
            String str14 = this.f240019J;
            if (str14 != null && zArr[30]) {
                aVar.j(30, str14);
            }
            String str15 = this.K;
            if (str15 != null && zArr[31]) {
                aVar.j(31, str15);
            }
            kb kbVar = this.L;
            if (kbVar != null && zArr[32]) {
                aVar.i(32, kbVar.computeSize());
                this.L.writeFields(aVar);
            }
            aVar.g(33, 8, this.M);
            hn hnVar = this.N;
            if (hnVar != null && zArr[34]) {
                aVar.i(34, hnVar.computeSize());
                this.N.writeFields(aVar);
            }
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
                aVar.h(38, this.S);
            }
            aVar.g(39, 8, this.T);
            gk gkVar = this.U;
            if (gkVar != null && zArr[40]) {
                aVar.i(40, gkVar.computeSize());
                this.U.writeFields(aVar);
            }
            if (zArr[41]) {
                aVar.h(41, this.V);
            }
            String str16 = this.W;
            if (str16 != null && zArr[42]) {
                aVar.j(42, str16);
            }
            s9 s9Var = this.X;
            if (s9Var != null && zArr[43]) {
                aVar.i(43, s9Var.computeSize());
                this.X.writeFields(aVar);
            }
            ik ikVar = this.Y;
            if (ikVar != null && zArr[44]) {
                aVar.i(44, ikVar.computeSize());
                this.Y.writeFields(aVar);
            }
            z7 z7Var = this.Z;
            if (z7Var != null && zArr[45]) {
                aVar.i(45, z7Var.computeSize());
                this.Z.writeFields(aVar);
            }
            String str17 = this.f240031p0;
            if (str17 != null && zArr[46]) {
                aVar.j(46, str17);
            }
            String str18 = this.f240048x0;
            if (str18 != null && zArr[47]) {
                aVar.j(47, str18);
            }
            String str19 = this.f240051y0;
            if (str19 != null && zArr[48]) {
                aVar.j(48, str19);
            }
            vh vhVar = this.f240026l1;
            if (vhVar != null && zArr[49]) {
                aVar.i(49, vhVar.computeSize());
                this.f240026l1.writeFields(aVar);
            }
            String str20 = this.f240032p1;
            if (str20 != null && zArr[50]) {
                aVar.j(50, str20);
            }
            String str21 = this.f240034q1;
            if (str21 != null && zArr[51]) {
                aVar.j(51, str21);
            }
            String str22 = this.f240036r1;
            if (str22 != null && zArr[52]) {
                aVar.j(52, str22);
            }
            String str23 = this.f240038s1;
            if (str23 != null && zArr[53]) {
                aVar.j(53, str23);
            }
            if (zArr[54]) {
                aVar.f(54, this.f240040t1);
            }
            if (zArr[55]) {
                aVar.h(55, this.f240042u1);
            }
            com.tencent.mm.protobuf.g gVar = this.f240044v1;
            if (gVar != null && zArr[56]) {
                aVar.b(56, gVar);
            }
            oj ojVar = this.f240046w1;
            if (ojVar != null && zArr[57]) {
                aVar.i(57, ojVar.computeSize());
                this.f240046w1.writeFields(aVar);
            }
            go goVar = this.f240049x1;
            if (goVar != null && zArr[58]) {
                aVar.i(58, goVar.computeSize());
                this.f240049x1.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str24 = this.f240020d;
            if (str24 != null && zArr[1]) {
                iF = gl5.a.j(1, str24) + 0;
            }
            String str25 = this.f240021e;
            if (str25 != null && zArr[2]) {
                iF += gl5.a.j(2, str25);
            }
            if (zArr[3]) {
                iF += gl5.a.f(3, this.f240022f);
            }
            if (zArr[4]) {
                iF += gl5.a.f(4, this.f240023g);
            }
            if (zArr[5]) {
                iF += gl5.a.d(5, this.f240024h);
            }
            if (zArr[6]) {
                iF += gl5.a.d(6, this.f240025i);
            }
            String str26 = this.f240027m;
            if (str26 != null && zArr[7]) {
                iF += gl5.a.j(7, str26);
            }
            if (zArr[8]) {
                iF += gl5.a.f(8, this.f240028n);
            }
            if (zArr[9]) {
                iF += gl5.a.f(9, this.f240029o);
            }
            int iG = iF + gl5.a.g(10, 8, this.f240030p);
            String str27 = this.f240033q;
            if (str27 != null && zArr[11]) {
                iG += gl5.a.j(11, str27);
            }
            String str28 = this.f240035r;
            if (str28 != null && zArr[12]) {
                iG += gl5.a.j(12, str28);
            }
            String str29 = this.f240037s;
            if (str29 != null && zArr[13]) {
                iG += gl5.a.j(13, str29);
            }
            String str30 = this.f240039t;
            if (str30 != null && zArr[14]) {
                iG += gl5.a.j(14, str30);
            }
            String str31 = this.f240041u;
            if (str31 != null && zArr[15]) {
                iG += gl5.a.j(15, str31);
            }
            hk hkVar2 = this.f240043v;
            if (hkVar2 != null && zArr[16]) {
                iG += gl5.a.i(16, hkVar2.computeSize());
            }
            tg tgVar2 = this.f240045w;
            if (tgVar2 != null && zArr[17]) {
                iG += gl5.a.i(17, tgVar2.computeSize());
            }
            nb nbVar2 = this.f240047x;
            if (nbVar2 != null && zArr[18]) {
                iG += gl5.a.i(18, nbVar2.computeSize());
            }
            if (zArr[19]) {
                iG += gl5.a.f(19, this.f240050y);
            }
            jb jbVar2 = this.f240053z;
            if (jbVar2 != null && zArr[20]) {
                iG += gl5.a.i(20, jbVar2.computeSize());
            }
            String str32 = this.A;
            if (str32 != null && zArr[21]) {
                iG += gl5.a.j(21, str32);
            }
            String str33 = this.B;
            if (str33 != null && zArr[22]) {
                iG += gl5.a.j(22, str33);
            }
            String str34 = this.C;
            if (str34 != null && zArr[23]) {
                iG += gl5.a.j(23, str34);
            }
            if (zArr[24]) {
                iG += gl5.a.d(24, this.D);
            }
            if (zArr[25]) {
                iG += gl5.a.d(25, this.E);
            }
            String str35 = this.F;
            if (str35 != null && zArr[26]) {
                iG += gl5.a.j(26, str35);
            }
            if (zArr[27]) {
                iG += gl5.a.f(27, this.G);
            }
            if (zArr[28]) {
                iG += gl5.a.f(28, this.H);
            }
            String str36 = this.I;
            if (str36 != null && zArr[29]) {
                iG += gl5.a.j(29, str36);
            }
            String str37 = this.f240019J;
            if (str37 != null && zArr[30]) {
                iG += gl5.a.j(30, str37);
            }
            String str38 = this.K;
            if (str38 != null && zArr[31]) {
                iG += gl5.a.j(31, str38);
            }
            kb kbVar2 = this.L;
            if (kbVar2 != null && zArr[32]) {
                iG += gl5.a.i(32, kbVar2.computeSize());
            }
            int iG2 = iG + gl5.a.g(33, 8, this.M);
            hn hnVar2 = this.N;
            if (hnVar2 != null && zArr[34]) {
                iG2 += gl5.a.i(34, hnVar2.computeSize());
            }
            if (zArr[35]) {
                iG2 += gl5.a.f(35, this.P);
            }
            if (zArr[36]) {
                iG2 += gl5.a.f(36, this.Q);
            }
            if (zArr[37]) {
                iG2 += gl5.a.f(37, this.R);
            }
            if (zArr[38]) {
                iG2 += gl5.a.h(38, this.S);
            }
            int iG3 = iG2 + gl5.a.g(39, 8, this.T);
            gk gkVar2 = this.U;
            if (gkVar2 != null && zArr[40]) {
                iG3 += gl5.a.i(40, gkVar2.computeSize());
            }
            if (zArr[41]) {
                iG3 += gl5.a.h(41, this.V);
            }
            String str39 = this.W;
            if (str39 != null && zArr[42]) {
                iG3 += gl5.a.j(42, str39);
            }
            s9 s9Var2 = this.X;
            if (s9Var2 != null && zArr[43]) {
                iG3 += gl5.a.i(43, s9Var2.computeSize());
            }
            ik ikVar2 = this.Y;
            if (ikVar2 != null && zArr[44]) {
                iG3 += gl5.a.i(44, ikVar2.computeSize());
            }
            z7 z7Var2 = this.Z;
            if (z7Var2 != null && zArr[45]) {
                iG3 += gl5.a.i(45, z7Var2.computeSize());
            }
            String str40 = this.f240031p0;
            if (str40 != null && zArr[46]) {
                iG3 += gl5.a.j(46, str40);
            }
            String str41 = this.f240048x0;
            if (str41 != null && zArr[47]) {
                iG3 += gl5.a.j(47, str41);
            }
            String str42 = this.f240051y0;
            if (str42 != null && zArr[48]) {
                iG3 += gl5.a.j(48, str42);
            }
            vh vhVar2 = this.f240026l1;
            if (vhVar2 != null && zArr[49]) {
                iG3 += gl5.a.i(49, vhVar2.computeSize());
            }
            String str43 = this.f240032p1;
            if (str43 != null && zArr[50]) {
                iG3 += gl5.a.j(50, str43);
            }
            String str44 = this.f240034q1;
            if (str44 != null && zArr[51]) {
                iG3 += gl5.a.j(51, str44);
            }
            String str45 = this.f240036r1;
            if (str45 != null && zArr[52]) {
                iG3 += gl5.a.j(52, str45);
            }
            String str46 = this.f240038s1;
            if (str46 != null && zArr[53]) {
                iG3 += gl5.a.j(53, str46);
            }
            if (zArr[54]) {
                iG3 += gl5.a.f(54, this.f240040t1);
            }
            if (zArr[55]) {
                iG3 += gl5.a.h(55, this.f240042u1);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f240044v1;
            if (gVar2 != null && zArr[56]) {
                iG3 += gl5.a.b(56, gVar2);
            }
            oj ojVar2 = this.f240046w1;
            if (ojVar2 != null && zArr[57]) {
                iG3 += gl5.a.i(57, ojVar2.computeSize());
            }
            go goVar2 = this.f240049x1;
            return (goVar2 == null || !zArr[58]) ? iG3 : iG3 + gl5.a.i(58, goVar2.computeSize());
        }
        if (i16 == 2) {
            this.f240030p.clear();
            this.M.clear();
            this.T.clear();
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
                this.f240020d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f240021e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f240022f = aVar3.h(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f240023g = aVar3.h(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f240024h = aVar3.f(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f240025i = aVar3.f(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f240027m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f240028n = aVar3.h(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f240029o = aVar3.h(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    kk kkVar = new kk();
                    if (bArr != null && bArr.length > 0) {
                        kkVar.parseFrom(bArr);
                    }
                    this.f240030p.add(kkVar);
                }
                zArr[10] = true;
                return 0;
            case 11:
                this.f240033q = aVar3.k(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f240035r = aVar3.k(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f240037s = aVar3.k(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f240039t = aVar3.k(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f240041u = aVar3.k(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    hk hkVar3 = new hk();
                    if (bArr2 != null && bArr2.length > 0) {
                        hkVar3.parseFrom(bArr2);
                    }
                    this.f240043v = hkVar3;
                }
                zArr[16] = true;
                return 0;
            case 17:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    tg tgVar3 = new tg();
                    if (bArr3 != null && bArr3.length > 0) {
                        tgVar3.parseFrom(bArr3);
                    }
                    this.f240045w = tgVar3;
                }
                zArr[17] = true;
                return 0;
            case 18:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    nb nbVar3 = new nb();
                    if (bArr4 != null && bArr4.length > 0) {
                        nbVar3.parseFrom(bArr4);
                    }
                    this.f240047x = nbVar3;
                }
                zArr[18] = true;
                return 0;
            case 19:
                this.f240050y = aVar3.h(iIntValue);
                zArr[19] = true;
                return 0;
            case 20:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    jb jbVar3 = new jb();
                    if (bArr5 != null && bArr5.length > 0) {
                        jbVar3.parseFrom(bArr5);
                    }
                    this.f240053z = jbVar3;
                }
                zArr[20] = true;
                return 0;
            case 21:
                this.A = aVar3.k(iIntValue);
                zArr[21] = true;
                return 0;
            case 22:
                this.B = aVar3.k(iIntValue);
                zArr[22] = true;
                return 0;
            case 23:
                this.C = aVar3.k(iIntValue);
                zArr[23] = true;
                return 0;
            case 24:
                this.D = aVar3.f(iIntValue);
                zArr[24] = true;
                return 0;
            case 25:
                this.E = aVar3.f(iIntValue);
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
                this.H = aVar3.h(iIntValue);
                zArr[28] = true;
                return 0;
            case 29:
                this.I = aVar3.k(iIntValue);
                zArr[29] = true;
                return 0;
            case 30:
                this.f240019J = aVar3.k(iIntValue);
                zArr[30] = true;
                return 0;
            case 31:
                this.K = aVar3.k(iIntValue);
                zArr[31] = true;
                return 0;
            case 32:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i28);
                    kb kbVar3 = new kb();
                    if (bArr6 != null && bArr6.length > 0) {
                        kbVar3.parseFrom(bArr6);
                    }
                    this.L = kbVar3;
                }
                zArr[32] = true;
                return 0;
            case 33:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i29);
                    ng ngVar = new ng();
                    if (bArr7 != null && bArr7.length > 0) {
                        ngVar.parseFrom(bArr7);
                    }
                    this.M.add(ngVar);
                }
                zArr[33] = true;
                return 0;
            case 34:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i36 = 0; i36 < size8; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i36);
                    hn hnVar3 = new hn();
                    if (bArr8 != null && bArr8.length > 0) {
                        hnVar3.parseFrom(bArr8);
                    }
                    this.N = hnVar3;
                }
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
                this.S = aVar3.i(iIntValue);
                zArr[38] = true;
                return 0;
            case 39:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i37 = 0; i37 < size9; i37++) {
                    byte[] bArr9 = (byte[]) linkedListJ9.get(i37);
                    t7 t7Var = new t7();
                    if (bArr9 != null && bArr9.length > 0) {
                        t7Var.parseFrom(bArr9);
                    }
                    this.T.add(t7Var);
                }
                zArr[39] = true;
                return 0;
            case 40:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i38 = 0; i38 < size10; i38++) {
                    byte[] bArr10 = (byte[]) linkedListJ10.get(i38);
                    gk gkVar3 = new gk();
                    if (bArr10 != null && bArr10.length > 0) {
                        gkVar3.parseFrom(bArr10);
                    }
                    this.U = gkVar3;
                }
                zArr[40] = true;
                return 0;
            case 41:
                this.V = aVar3.i(iIntValue);
                zArr[41] = true;
                return 0;
            case 42:
                this.W = aVar3.k(iIntValue);
                zArr[42] = true;
                return 0;
            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
                LinkedList linkedListJ11 = aVar3.j(iIntValue);
                int size11 = linkedListJ11.size();
                for (int i39 = 0; i39 < size11; i39++) {
                    byte[] bArr11 = (byte[]) linkedListJ11.get(i39);
                    s9 s9Var3 = new s9();
                    if (bArr11 != null && bArr11.length > 0) {
                        s9Var3.parseFrom(bArr11);
                    }
                    this.X = s9Var3;
                }
                zArr[43] = true;
                return 0;
            case 44:
                LinkedList linkedListJ12 = aVar3.j(iIntValue);
                int size12 = linkedListJ12.size();
                for (int i46 = 0; i46 < size12; i46++) {
                    byte[] bArr12 = (byte[]) linkedListJ12.get(i46);
                    ik ikVar3 = new ik();
                    if (bArr12 != null && bArr12.length > 0) {
                        ikVar3.parseFrom(bArr12);
                    }
                    this.Y = ikVar3;
                }
                zArr[44] = true;
                return 0;
            case 45:
                LinkedList linkedListJ13 = aVar3.j(iIntValue);
                int size13 = linkedListJ13.size();
                for (int i47 = 0; i47 < size13; i47++) {
                    byte[] bArr13 = (byte[]) linkedListJ13.get(i47);
                    z7 z7Var3 = new z7();
                    if (bArr13 != null && bArr13.length > 0) {
                        z7Var3.parseFrom(bArr13);
                    }
                    this.Z = z7Var3;
                }
                zArr[45] = true;
                return 0;
            case 46:
                this.f240031p0 = aVar3.k(iIntValue);
                zArr[46] = true;
                return 0;
            case 47:
                this.f240048x0 = aVar3.k(iIntValue);
                zArr[47] = true;
                return 0;
            case 48:
                this.f240051y0 = aVar3.k(iIntValue);
                zArr[48] = true;
                return 0;
            case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
                LinkedList linkedListJ14 = aVar3.j(iIntValue);
                int size14 = linkedListJ14.size();
                for (int i48 = 0; i48 < size14; i48++) {
                    byte[] bArr14 = (byte[]) linkedListJ14.get(i48);
                    vh vhVar3 = new vh();
                    if (bArr14 != null && bArr14.length > 0) {
                        vhVar3.parseFrom(bArr14);
                    }
                    this.f240026l1 = vhVar3;
                }
                zArr[49] = true;
                return 0;
            case 50:
                this.f240032p1 = aVar3.k(iIntValue);
                zArr[50] = true;
                return 0;
            case 51:
                this.f240034q1 = aVar3.k(iIntValue);
                zArr[51] = true;
                return 0;
            case 52:
                this.f240036r1 = aVar3.k(iIntValue);
                zArr[52] = true;
                return 0;
            case 53:
                this.f240038s1 = aVar3.k(iIntValue);
                zArr[53] = true;
                return 0;
            case 54:
                this.f240040t1 = aVar3.h(iIntValue);
                zArr[54] = true;
                return 0;
            case 55:
                this.f240042u1 = aVar3.i(iIntValue);
                zArr[55] = true;
                return 0;
            case 56:
                this.f240044v1 = aVar3.d(iIntValue);
                zArr[56] = true;
                return 0;
            case com.tencent.mm.plugin.appbrand.jsapi.pay.s1.CTRL_INDEX /* 57 */:
                LinkedList linkedListJ15 = aVar3.j(iIntValue);
                int size15 = linkedListJ15.size();
                for (int i49 = 0; i49 < size15; i49++) {
                    byte[] bArr15 = (byte[]) linkedListJ15.get(i49);
                    oj ojVar3 = new oj();
                    if (bArr15 != null && bArr15.length > 0) {
                        ojVar3.parseFrom(bArr15);
                    }
                    this.f240046w1 = ojVar3;
                }
                zArr[57] = true;
                return 0;
            case 58:
                LinkedList linkedListJ16 = aVar3.j(iIntValue);
                int size16 = linkedListJ16.size();
                for (int i56 = 0; i56 < size16; i56++) {
                    byte[] bArr16 = (byte[]) linkedListJ16.get(i56);
                    go goVar3 = new go();
                    if (bArr16 != null && bArr16.length > 0) {
                        goVar3.parseFrom(bArr16);
                    }
                    this.f240049x1 = goVar3;
                }
                zArr[58] = true;
                return 0;
            default:
                return -1;
        }
    }
}
