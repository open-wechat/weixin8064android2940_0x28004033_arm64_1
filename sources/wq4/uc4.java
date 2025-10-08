package wq4;

import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.qqmusic.mediaplayer.PlayerException;
import com.tencent.thumbplayer.core.common.TPCodecParamers;
import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class uc4 extends com.tencent.mm.protobuf.f {
    public String A;
    public String A1;
    public int B;
    public int B1;
    public int C;
    public int C1;
    public int D;
    public int D1;
    public String E;
    public int E1;
    public int F;
    public String F1;
    public int G;
    public String G1;
    public String H;
    public long H1;
    public String I;
    public String I1;

    /* renamed from: J */
    public String f411506J;
    public String J1;
    public String K;
    public String K1;
    public String L;
    public int L1;
    public int M;
    public vg5 M1;
    public int N;
    public long N1;
    public long O1;
    public int P;
    public nh5 P1;
    public String Q;
    public int Q1;
    public fy5 R;
    public int R1;
    public String S;
    public int S1;
    public String T;
    public String U;
    public String V;
    public i70 W;
    public String X;
    public String Y;
    public String Z;

    /* renamed from: d */
    public oh5 f411507d;

    /* renamed from: e */
    public oh5 f411508e;

    /* renamed from: f */
    public oh5 f411509f;

    /* renamed from: g */
    public oh5 f411510g;

    /* renamed from: h */
    public int f411511h;

    /* renamed from: i */
    public nh5 f411512i;

    /* renamed from: l1 */
    public String f411513l1;

    /* renamed from: m */
    public int f411514m;

    /* renamed from: n */
    public int f411515n;

    /* renamed from: o */
    public int f411516o;

    /* renamed from: p */
    public oh5 f411517p;

    /* renamed from: p0 */
    public String f411518p0;

    /* renamed from: p1 */
    public s4 f411519p1;

    /* renamed from: q */
    public oh5 f411520q;

    /* renamed from: q1 */
    public int f411521q1;

    /* renamed from: r */
    public oh5 f411522r;

    /* renamed from: r1 */
    public String f411523r1;

    /* renamed from: s */
    public int f411524s;

    /* renamed from: s1 */
    public int f411525s1;

    /* renamed from: t */
    public int f411526t;

    /* renamed from: t1 */
    public int f411527t1;

    /* renamed from: u */
    public final LinkedList f411528u = new LinkedList();

    /* renamed from: u1 */
    public ew f411529u1;

    /* renamed from: v */
    public oh5 f411530v;

    /* renamed from: v1 */
    public int f411531v1;

    /* renamed from: w */
    public int f411532w;

    /* renamed from: w1 */
    public String f411533w1;

    /* renamed from: x */
    public int f411534x;

    /* renamed from: x0 */
    public String f411535x0;

    /* renamed from: x1 */
    public String f411536x1;

    /* renamed from: y */
    public String f411537y;

    /* renamed from: y0 */
    public String f411538y0;

    /* renamed from: y1 */
    public String f411539y1;

    /* renamed from: z */
    public String f411540z;

    /* renamed from: z1 */
    public dw4 f411541z1;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof uc4)) {
            return false;
        }
        uc4 uc4Var = (uc4) fVar;
        return oy0.f.a(this.f411507d, uc4Var.f411507d) && oy0.f.a(this.f411508e, uc4Var.f411508e) && oy0.f.a(this.f411509f, uc4Var.f411509f) && oy0.f.a(this.f411510g, uc4Var.f411510g) && oy0.f.a(Integer.valueOf(this.f411511h), Integer.valueOf(uc4Var.f411511h)) && oy0.f.a(this.f411512i, uc4Var.f411512i) && oy0.f.a(Integer.valueOf(this.f411514m), Integer.valueOf(uc4Var.f411514m)) && oy0.f.a(Integer.valueOf(this.f411515n), Integer.valueOf(uc4Var.f411515n)) && oy0.f.a(Integer.valueOf(this.f411516o), Integer.valueOf(uc4Var.f411516o)) && oy0.f.a(this.f411517p, uc4Var.f411517p) && oy0.f.a(this.f411520q, uc4Var.f411520q) && oy0.f.a(this.f411522r, uc4Var.f411522r) && oy0.f.a(Integer.valueOf(this.f411524s), Integer.valueOf(uc4Var.f411524s)) && oy0.f.a(Integer.valueOf(this.f411526t), Integer.valueOf(uc4Var.f411526t)) && oy0.f.a(this.f411528u, uc4Var.f411528u) && oy0.f.a(this.f411530v, uc4Var.f411530v) && oy0.f.a(Integer.valueOf(this.f411532w), Integer.valueOf(uc4Var.f411532w)) && oy0.f.a(Integer.valueOf(this.f411534x), Integer.valueOf(uc4Var.f411534x)) && oy0.f.a(this.f411537y, uc4Var.f411537y) && oy0.f.a(this.f411540z, uc4Var.f411540z) && oy0.f.a(this.A, uc4Var.A) && oy0.f.a(Integer.valueOf(this.B), Integer.valueOf(uc4Var.B)) && oy0.f.a(Integer.valueOf(this.C), Integer.valueOf(uc4Var.C)) && oy0.f.a(Integer.valueOf(this.D), Integer.valueOf(uc4Var.D)) && oy0.f.a(this.E, uc4Var.E) && oy0.f.a(Integer.valueOf(this.F), Integer.valueOf(uc4Var.F)) && oy0.f.a(Integer.valueOf(this.G), Integer.valueOf(uc4Var.G)) && oy0.f.a(this.H, uc4Var.H) && oy0.f.a(this.I, uc4Var.I) && oy0.f.a(this.f411506J, uc4Var.f411506J) && oy0.f.a(this.K, uc4Var.K) && oy0.f.a(this.L, uc4Var.L) && oy0.f.a(Integer.valueOf(this.M), Integer.valueOf(uc4Var.M)) && oy0.f.a(Integer.valueOf(this.N), Integer.valueOf(uc4Var.N)) && oy0.f.a(Integer.valueOf(this.P), Integer.valueOf(uc4Var.P)) && oy0.f.a(this.Q, uc4Var.Q) && oy0.f.a(this.R, uc4Var.R) && oy0.f.a(this.S, uc4Var.S) && oy0.f.a(this.T, uc4Var.T) && oy0.f.a(this.U, uc4Var.U) && oy0.f.a(this.V, uc4Var.V) && oy0.f.a(this.W, uc4Var.W) && oy0.f.a(this.X, uc4Var.X) && oy0.f.a(this.Y, uc4Var.Y) && oy0.f.a(this.Z, uc4Var.Z) && oy0.f.a(this.f411518p0, uc4Var.f411518p0) && oy0.f.a(this.f411535x0, uc4Var.f411535x0) && oy0.f.a(this.f411538y0, uc4Var.f411538y0) && oy0.f.a(this.f411513l1, uc4Var.f411513l1) && oy0.f.a(this.f411519p1, uc4Var.f411519p1) && oy0.f.a(Integer.valueOf(this.f411521q1), Integer.valueOf(uc4Var.f411521q1)) && oy0.f.a(this.f411523r1, uc4Var.f411523r1) && oy0.f.a(Integer.valueOf(this.f411525s1), Integer.valueOf(uc4Var.f411525s1)) && oy0.f.a(Integer.valueOf(this.f411527t1), Integer.valueOf(uc4Var.f411527t1)) && oy0.f.a(this.f411529u1, uc4Var.f411529u1) && oy0.f.a(Integer.valueOf(this.f411531v1), Integer.valueOf(uc4Var.f411531v1)) && oy0.f.a(this.f411533w1, uc4Var.f411533w1) && oy0.f.a(this.f411536x1, uc4Var.f411536x1) && oy0.f.a(this.f411539y1, uc4Var.f411539y1) && oy0.f.a(this.f411541z1, uc4Var.f411541z1) && oy0.f.a(this.A1, uc4Var.A1) && oy0.f.a(Integer.valueOf(this.B1), Integer.valueOf(uc4Var.B1)) && oy0.f.a(Integer.valueOf(this.C1), Integer.valueOf(uc4Var.C1)) && oy0.f.a(Integer.valueOf(this.D1), Integer.valueOf(uc4Var.D1)) && oy0.f.a(Integer.valueOf(this.E1), Integer.valueOf(uc4Var.E1)) && oy0.f.a(this.F1, uc4Var.F1) && oy0.f.a(this.G1, uc4Var.G1) && oy0.f.a(Long.valueOf(this.H1), Long.valueOf(uc4Var.H1)) && oy0.f.a(this.I1, uc4Var.I1) && oy0.f.a(this.J1, uc4Var.J1) && oy0.f.a(this.K1, uc4Var.K1) && oy0.f.a(Integer.valueOf(this.L1), Integer.valueOf(uc4Var.L1)) && oy0.f.a(this.M1, uc4Var.M1) && oy0.f.a(Long.valueOf(this.N1), Long.valueOf(uc4Var.N1)) && oy0.f.a(Long.valueOf(this.O1), Long.valueOf(uc4Var.O1)) && oy0.f.a(this.P1, uc4Var.P1) && oy0.f.a(Integer.valueOf(this.Q1), Integer.valueOf(uc4Var.Q1)) && oy0.f.a(Integer.valueOf(this.R1), Integer.valueOf(uc4Var.R1)) && oy0.f.a(Integer.valueOf(this.S1), Integer.valueOf(uc4Var.S1));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f411528u;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            oh5 oh5Var = this.f411507d;
            if (oh5Var != null) {
                aVar.i(1, oh5Var.computeSize());
                this.f411507d.writeFields(aVar);
            }
            oh5 oh5Var2 = this.f411508e;
            if (oh5Var2 != null) {
                aVar.i(2, oh5Var2.computeSize());
                this.f411508e.writeFields(aVar);
            }
            oh5 oh5Var3 = this.f411509f;
            if (oh5Var3 != null) {
                aVar.i(3, oh5Var3.computeSize());
                this.f411509f.writeFields(aVar);
            }
            oh5 oh5Var4 = this.f411510g;
            if (oh5Var4 != null) {
                aVar.i(4, oh5Var4.computeSize());
                this.f411510g.writeFields(aVar);
            }
            aVar.f(5, this.f411511h);
            nh5 nh5Var = this.f411512i;
            if (nh5Var != null) {
                aVar.i(6, nh5Var.computeSize());
                this.f411512i.writeFields(aVar);
            }
            aVar.f(7, this.f411514m);
            aVar.f(8, this.f411515n);
            aVar.f(9, this.f411516o);
            oh5 oh5Var5 = this.f411517p;
            if (oh5Var5 != null) {
                aVar.i(10, oh5Var5.computeSize());
                this.f411517p.writeFields(aVar);
            }
            oh5 oh5Var6 = this.f411520q;
            if (oh5Var6 != null) {
                aVar.i(11, oh5Var6.computeSize());
                this.f411520q.writeFields(aVar);
            }
            oh5 oh5Var7 = this.f411522r;
            if (oh5Var7 != null) {
                aVar.i(12, oh5Var7.computeSize());
                this.f411522r.writeFields(aVar);
            }
            aVar.f(13, this.f411524s);
            aVar.f(14, this.f411526t);
            aVar.g(15, 8, linkedList);
            oh5 oh5Var8 = this.f411530v;
            if (oh5Var8 != null) {
                aVar.i(16, oh5Var8.computeSize());
                this.f411530v.writeFields(aVar);
            }
            aVar.f(17, this.f411532w);
            aVar.f(18, this.f411534x);
            String str = this.f411537y;
            if (str != null) {
                aVar.j(19, str);
            }
            String str2 = this.f411540z;
            if (str2 != null) {
                aVar.j(20, str2);
            }
            String str3 = this.A;
            if (str3 != null) {
                aVar.j(21, str3);
            }
            aVar.f(22, this.B);
            aVar.f(23, this.C);
            aVar.f(24, this.D);
            String str4 = this.E;
            if (str4 != null) {
                aVar.j(25, str4);
            }
            aVar.f(26, this.F);
            aVar.f(27, this.G);
            String str5 = this.H;
            if (str5 != null) {
                aVar.j(28, str5);
            }
            String str6 = this.I;
            if (str6 != null) {
                aVar.j(29, str6);
            }
            String str7 = this.f411506J;
            if (str7 != null) {
                aVar.j(30, str7);
            }
            String str8 = this.K;
            if (str8 != null) {
                aVar.j(31, str8);
            }
            String str9 = this.L;
            if (str9 != null) {
                aVar.j(32, str9);
            }
            aVar.f(33, this.M);
            aVar.f(34, this.N);
            aVar.f(35, this.P);
            String str10 = this.Q;
            if (str10 != null) {
                aVar.j(36, str10);
            }
            fy5 fy5Var = this.R;
            if (fy5Var != null) {
                aVar.i(37, fy5Var.computeSize());
                this.R.writeFields(aVar);
            }
            String str11 = this.S;
            if (str11 != null) {
                aVar.j(38, str11);
            }
            String str12 = this.T;
            if (str12 != null) {
                aVar.j(39, str12);
            }
            String str13 = this.U;
            if (str13 != null) {
                aVar.j(40, str13);
            }
            String str14 = this.V;
            if (str14 != null) {
                aVar.j(41, str14);
            }
            i70 i70Var = this.W;
            if (i70Var != null) {
                aVar.i(42, i70Var.computeSize());
                this.W.writeFields(aVar);
            }
            String str15 = this.X;
            if (str15 != null) {
                aVar.j(43, str15);
            }
            String str16 = this.Y;
            if (str16 != null) {
                aVar.j(44, str16);
            }
            String str17 = this.Z;
            if (str17 != null) {
                aVar.j(45, str17);
            }
            String str18 = this.f411518p0;
            if (str18 != null) {
                aVar.j(46, str18);
            }
            String str19 = this.f411535x0;
            if (str19 != null) {
                aVar.j(47, str19);
            }
            String str20 = this.f411538y0;
            if (str20 != null) {
                aVar.j(48, str20);
            }
            String str21 = this.f411513l1;
            if (str21 != null) {
                aVar.j(49, str21);
            }
            s4 s4Var = this.f411519p1;
            if (s4Var != null) {
                aVar.i(50, s4Var.computeSize());
                this.f411519p1.writeFields(aVar);
            }
            aVar.f(53, this.f411521q1);
            String str22 = this.f411523r1;
            if (str22 != null) {
                aVar.j(54, str22);
            }
            aVar.f(55, this.f411525s1);
            aVar.f(56, this.f411527t1);
            ew ewVar = this.f411529u1;
            if (ewVar != null) {
                aVar.i(57, ewVar.computeSize());
                this.f411529u1.writeFields(aVar);
            }
            aVar.f(58, this.f411531v1);
            String str23 = this.f411533w1;
            if (str23 != null) {
                aVar.j(59, str23);
            }
            String str24 = this.f411536x1;
            if (str24 != null) {
                aVar.j(60, str24);
            }
            String str25 = this.f411539y1;
            if (str25 != null) {
                aVar.j(61, str25);
            }
            dw4 dw4Var = this.f411541z1;
            if (dw4Var != null) {
                aVar.i(62, dw4Var.computeSize());
                this.f411541z1.writeFields(aVar);
            }
            String str26 = this.A1;
            if (str26 != null) {
                aVar.j(63, str26);
            }
            aVar.f(64, this.B1);
            aVar.f(65, this.C1);
            aVar.f(66, this.D1);
            aVar.f(67, this.E1);
            String str27 = this.F1;
            if (str27 != null) {
                aVar.j(68, str27);
            }
            String str28 = this.G1;
            if (str28 != null) {
                aVar.j(69, str28);
            }
            aVar.h(70, this.H1);
            String str29 = this.I1;
            if (str29 != null) {
                aVar.j(71, str29);
            }
            String str30 = this.J1;
            if (str30 != null) {
                aVar.j(77, str30);
            }
            String str31 = this.K1;
            if (str31 != null) {
                aVar.j(79, str31);
            }
            aVar.f(80, this.L1);
            vg5 vg5Var = this.M1;
            if (vg5Var != null) {
                aVar.i(81, vg5Var.computeSize());
                this.M1.writeFields(aVar);
            }
            aVar.h(82, this.N1);
            aVar.h(83, this.O1);
            nh5 nh5Var2 = this.P1;
            if (nh5Var2 != null) {
                aVar.i(84, nh5Var2.computeSize());
                this.P1.writeFields(aVar);
            }
            aVar.f(85, this.Q1);
            aVar.f(86, this.R1);
            aVar.f(87, this.S1);
            return 0;
        }
        if (i16 == 1) {
            oh5 oh5Var9 = this.f411507d;
            int i17 = oh5Var9 != null ? gl5.a.i(1, oh5Var9.computeSize()) + 0 : 0;
            oh5 oh5Var10 = this.f411508e;
            if (oh5Var10 != null) {
                i17 += gl5.a.i(2, oh5Var10.computeSize());
            }
            oh5 oh5Var11 = this.f411509f;
            if (oh5Var11 != null) {
                i17 += gl5.a.i(3, oh5Var11.computeSize());
            }
            oh5 oh5Var12 = this.f411510g;
            if (oh5Var12 != null) {
                i17 += gl5.a.i(4, oh5Var12.computeSize());
            }
            int iF = i17 + gl5.a.f(5, this.f411511h);
            nh5 nh5Var3 = this.f411512i;
            if (nh5Var3 != null) {
                iF += gl5.a.i(6, nh5Var3.computeSize());
            }
            int iF2 = iF + gl5.a.f(7, this.f411514m) + gl5.a.f(8, this.f411515n) + gl5.a.f(9, this.f411516o);
            oh5 oh5Var13 = this.f411517p;
            if (oh5Var13 != null) {
                iF2 += gl5.a.i(10, oh5Var13.computeSize());
            }
            oh5 oh5Var14 = this.f411520q;
            if (oh5Var14 != null) {
                iF2 += gl5.a.i(11, oh5Var14.computeSize());
            }
            oh5 oh5Var15 = this.f411522r;
            if (oh5Var15 != null) {
                iF2 += gl5.a.i(12, oh5Var15.computeSize());
            }
            int iF3 = iF2 + gl5.a.f(13, this.f411524s) + gl5.a.f(14, this.f411526t) + gl5.a.g(15, 8, linkedList);
            oh5 oh5Var16 = this.f411530v;
            if (oh5Var16 != null) {
                iF3 += gl5.a.i(16, oh5Var16.computeSize());
            }
            int iF4 = iF3 + gl5.a.f(17, this.f411532w) + gl5.a.f(18, this.f411534x);
            String str32 = this.f411537y;
            if (str32 != null) {
                iF4 += gl5.a.j(19, str32);
            }
            String str33 = this.f411540z;
            if (str33 != null) {
                iF4 += gl5.a.j(20, str33);
            }
            String str34 = this.A;
            if (str34 != null) {
                iF4 += gl5.a.j(21, str34);
            }
            int iF5 = iF4 + gl5.a.f(22, this.B) + gl5.a.f(23, this.C) + gl5.a.f(24, this.D);
            String str35 = this.E;
            if (str35 != null) {
                iF5 += gl5.a.j(25, str35);
            }
            int iF6 = iF5 + gl5.a.f(26, this.F) + gl5.a.f(27, this.G);
            String str36 = this.H;
            if (str36 != null) {
                iF6 += gl5.a.j(28, str36);
            }
            String str37 = this.I;
            if (str37 != null) {
                iF6 += gl5.a.j(29, str37);
            }
            String str38 = this.f411506J;
            if (str38 != null) {
                iF6 += gl5.a.j(30, str38);
            }
            String str39 = this.K;
            if (str39 != null) {
                iF6 += gl5.a.j(31, str39);
            }
            String str40 = this.L;
            if (str40 != null) {
                iF6 += gl5.a.j(32, str40);
            }
            int iF7 = iF6 + gl5.a.f(33, this.M) + gl5.a.f(34, this.N) + gl5.a.f(35, this.P);
            String str41 = this.Q;
            if (str41 != null) {
                iF7 += gl5.a.j(36, str41);
            }
            fy5 fy5Var2 = this.R;
            if (fy5Var2 != null) {
                iF7 += gl5.a.i(37, fy5Var2.computeSize());
            }
            String str42 = this.S;
            if (str42 != null) {
                iF7 += gl5.a.j(38, str42);
            }
            String str43 = this.T;
            if (str43 != null) {
                iF7 += gl5.a.j(39, str43);
            }
            String str44 = this.U;
            if (str44 != null) {
                iF7 += gl5.a.j(40, str44);
            }
            String str45 = this.V;
            if (str45 != null) {
                iF7 += gl5.a.j(41, str45);
            }
            i70 i70Var2 = this.W;
            if (i70Var2 != null) {
                iF7 += gl5.a.i(42, i70Var2.computeSize());
            }
            String str46 = this.X;
            if (str46 != null) {
                iF7 += gl5.a.j(43, str46);
            }
            String str47 = this.Y;
            if (str47 != null) {
                iF7 += gl5.a.j(44, str47);
            }
            String str48 = this.Z;
            if (str48 != null) {
                iF7 += gl5.a.j(45, str48);
            }
            String str49 = this.f411518p0;
            if (str49 != null) {
                iF7 += gl5.a.j(46, str49);
            }
            String str50 = this.f411535x0;
            if (str50 != null) {
                iF7 += gl5.a.j(47, str50);
            }
            String str51 = this.f411538y0;
            if (str51 != null) {
                iF7 += gl5.a.j(48, str51);
            }
            String str52 = this.f411513l1;
            if (str52 != null) {
                iF7 += gl5.a.j(49, str52);
            }
            s4 s4Var2 = this.f411519p1;
            if (s4Var2 != null) {
                iF7 += gl5.a.i(50, s4Var2.computeSize());
            }
            int iF8 = iF7 + gl5.a.f(53, this.f411521q1);
            String str53 = this.f411523r1;
            if (str53 != null) {
                iF8 += gl5.a.j(54, str53);
            }
            int iF9 = iF8 + gl5.a.f(55, this.f411525s1) + gl5.a.f(56, this.f411527t1);
            ew ewVar2 = this.f411529u1;
            if (ewVar2 != null) {
                iF9 += gl5.a.i(57, ewVar2.computeSize());
            }
            int iF10 = iF9 + gl5.a.f(58, this.f411531v1);
            String str54 = this.f411533w1;
            if (str54 != null) {
                iF10 += gl5.a.j(59, str54);
            }
            String str55 = this.f411536x1;
            if (str55 != null) {
                iF10 += gl5.a.j(60, str55);
            }
            String str56 = this.f411539y1;
            if (str56 != null) {
                iF10 += gl5.a.j(61, str56);
            }
            dw4 dw4Var2 = this.f411541z1;
            if (dw4Var2 != null) {
                iF10 += gl5.a.i(62, dw4Var2.computeSize());
            }
            String str57 = this.A1;
            if (str57 != null) {
                iF10 += gl5.a.j(63, str57);
            }
            int iF11 = iF10 + gl5.a.f(64, this.B1) + gl5.a.f(65, this.C1) + gl5.a.f(66, this.D1) + gl5.a.f(67, this.E1);
            String str58 = this.F1;
            if (str58 != null) {
                iF11 += gl5.a.j(68, str58);
            }
            String str59 = this.G1;
            if (str59 != null) {
                iF11 += gl5.a.j(69, str59);
            }
            int iH = iF11 + gl5.a.h(70, this.H1);
            String str60 = this.I1;
            if (str60 != null) {
                iH += gl5.a.j(71, str60);
            }
            String str61 = this.J1;
            if (str61 != null) {
                iH += gl5.a.j(77, str61);
            }
            String str62 = this.K1;
            if (str62 != null) {
                iH += gl5.a.j(79, str62);
            }
            int iF12 = iH + gl5.a.f(80, this.L1);
            vg5 vg5Var2 = this.M1;
            if (vg5Var2 != null) {
                iF12 += gl5.a.i(81, vg5Var2.computeSize());
            }
            int iH2 = iF12 + gl5.a.h(82, this.N1) + gl5.a.h(83, this.O1);
            nh5 nh5Var4 = this.P1;
            if (nh5Var4 != null) {
                iH2 += gl5.a.i(84, nh5Var4.computeSize());
            }
            return iH2 + gl5.a.f(85, this.Q1) + gl5.a.f(86, this.R1) + gl5.a.f(87, this.S1);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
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
        uc4 uc4Var = (uc4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    oh5 oh5Var17 = new oh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        oh5Var17.b(bArr2);
                    }
                    uc4Var.f411507d = oh5Var17;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    oh5 oh5Var18 = new oh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        oh5Var18.b(bArr3);
                    }
                    uc4Var.f411508e = oh5Var18;
                }
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    oh5 oh5Var19 = new oh5();
                    if (bArr4 != null && bArr4.length > 0) {
                        oh5Var19.b(bArr4);
                    }
                    uc4Var.f411509f = oh5Var19;
                }
                return 0;
            case 4:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    oh5 oh5Var20 = new oh5();
                    if (bArr5 != null && bArr5.length > 0) {
                        oh5Var20.b(bArr5);
                    }
                    uc4Var.f411510g = oh5Var20;
                }
                return 0;
            case 5:
                uc4Var.f411511h = aVar3.h(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    nh5 nh5Var5 = new nh5();
                    if (bArr6 != null && bArr6.length > 0) {
                        nh5Var5.b(bArr6);
                    }
                    uc4Var.f411512i = nh5Var5;
                }
                return 0;
            case 7:
                uc4Var.f411514m = aVar3.h(iIntValue);
                return 0;
            case 8:
                uc4Var.f411515n = aVar3.h(iIntValue);
                return 0;
            case 9:
                uc4Var.f411516o = aVar3.h(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i29);
                    oh5 oh5Var21 = new oh5();
                    if (bArr7 != null && bArr7.length > 0) {
                        oh5Var21.b(bArr7);
                    }
                    uc4Var.f411517p = oh5Var21;
                }
                return 0;
            case 11:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ7.get(i36);
                    oh5 oh5Var22 = new oh5();
                    if (bArr8 != null && bArr8.length > 0) {
                        oh5Var22.b(bArr8);
                    }
                    uc4Var.f411520q = oh5Var22;
                }
                return 0;
            case 12:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr9 = (byte[]) linkedListJ8.get(i37);
                    oh5 oh5Var23 = new oh5();
                    if (bArr9 != null && bArr9.length > 0) {
                        oh5Var23.b(bArr9);
                    }
                    uc4Var.f411522r = oh5Var23;
                }
                return 0;
            case 13:
                uc4Var.f411524s = aVar3.h(iIntValue);
                return 0;
            case 14:
                uc4Var.f411526t = aVar3.h(iIntValue);
                return 0;
            case 15:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i38 = 0; i38 < size9; i38++) {
                    byte[] bArr10 = (byte[]) linkedListJ9.get(i38);
                    yg5 yg5Var = new yg5();
                    if (bArr10 != null && bArr10.length > 0) {
                        yg5Var.parseFrom(bArr10);
                    }
                    uc4Var.f411528u.add(yg5Var);
                }
                return 0;
            case 16:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i39 = 0; i39 < size10; i39++) {
                    byte[] bArr11 = (byte[]) linkedListJ10.get(i39);
                    oh5 oh5Var24 = new oh5();
                    if (bArr11 != null && bArr11.length > 0) {
                        oh5Var24.b(bArr11);
                    }
                    uc4Var.f411530v = oh5Var24;
                }
                return 0;
            case 17:
                uc4Var.f411532w = aVar3.h(iIntValue);
                return 0;
            case 18:
                uc4Var.f411534x = aVar3.h(iIntValue);
                return 0;
            case 19:
                uc4Var.f411537y = aVar3.k(iIntValue);
                return 0;
            case 20:
                uc4Var.f411540z = aVar3.k(iIntValue);
                return 0;
            case 21:
                uc4Var.A = aVar3.k(iIntValue);
                return 0;
            case 22:
                uc4Var.B = aVar3.h(iIntValue);
                return 0;
            case 23:
                uc4Var.C = aVar3.h(iIntValue);
                return 0;
            case 24:
                uc4Var.D = aVar3.h(iIntValue);
                return 0;
            case 25:
                uc4Var.E = aVar3.k(iIntValue);
                return 0;
            case 26:
                uc4Var.F = aVar3.h(iIntValue);
                return 0;
            case 27:
                uc4Var.G = aVar3.h(iIntValue);
                return 0;
            case 28:
                uc4Var.H = aVar3.k(iIntValue);
                return 0;
            case 29:
                uc4Var.I = aVar3.k(iIntValue);
                return 0;
            case 30:
                uc4Var.f411506J = aVar3.k(iIntValue);
                return 0;
            case 31:
                uc4Var.K = aVar3.k(iIntValue);
                return 0;
            case 32:
                uc4Var.L = aVar3.k(iIntValue);
                return 0;
            case 33:
                uc4Var.M = aVar3.h(iIntValue);
                return 0;
            case 34:
                uc4Var.N = aVar3.h(iIntValue);
                return 0;
            case 35:
                uc4Var.P = aVar3.h(iIntValue);
                return 0;
            case 36:
                uc4Var.Q = aVar3.k(iIntValue);
                return 0;
            case 37:
                LinkedList linkedListJ11 = aVar3.j(iIntValue);
                int size11 = linkedListJ11.size();
                for (int i46 = 0; i46 < size11; i46++) {
                    byte[] bArr12 = (byte[]) linkedListJ11.get(i46);
                    fy5 fy5Var3 = new fy5();
                    if (bArr12 != null && bArr12.length > 0) {
                        fy5Var3.parseFrom(bArr12);
                    }
                    uc4Var.R = fy5Var3;
                }
                return 0;
            case 38:
                uc4Var.S = aVar3.k(iIntValue);
                return 0;
            case 39:
                uc4Var.T = aVar3.k(iIntValue);
                return 0;
            case 40:
                uc4Var.U = aVar3.k(iIntValue);
                return 0;
            case 41:
                uc4Var.V = aVar3.k(iIntValue);
                return 0;
            case 42:
                LinkedList linkedListJ12 = aVar3.j(iIntValue);
                int size12 = linkedListJ12.size();
                for (int i47 = 0; i47 < size12; i47++) {
                    byte[] bArr13 = (byte[]) linkedListJ12.get(i47);
                    i70 i70Var3 = new i70();
                    if (bArr13 != null && bArr13.length > 0) {
                        i70Var3.parseFrom(bArr13);
                    }
                    uc4Var.W = i70Var3;
                }
                return 0;
            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
                uc4Var.X = aVar3.k(iIntValue);
                return 0;
            case 44:
                uc4Var.Y = aVar3.k(iIntValue);
                return 0;
            case 45:
                uc4Var.Z = aVar3.k(iIntValue);
                return 0;
            case 46:
                uc4Var.f411518p0 = aVar3.k(iIntValue);
                return 0;
            case 47:
                uc4Var.f411535x0 = aVar3.k(iIntValue);
                return 0;
            case 48:
                uc4Var.f411538y0 = aVar3.k(iIntValue);
                return 0;
            case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
                uc4Var.f411513l1 = aVar3.k(iIntValue);
                return 0;
            case 50:
                LinkedList linkedListJ13 = aVar3.j(iIntValue);
                int size13 = linkedListJ13.size();
                for (int i48 = 0; i48 < size13; i48++) {
                    byte[] bArr14 = (byte[]) linkedListJ13.get(i48);
                    s4 s4Var3 = new s4();
                    if (bArr14 != null && bArr14.length > 0) {
                        s4Var3.parseFrom(bArr14);
                    }
                    uc4Var.f411519p1 = s4Var3;
                }
                return 0;
            case 51:
            case 52:
            case 72:
            case com.tencent.mm.plugin.appbrand.jsapi.share.h.CTRL_INDEX /* 73 */:
            case 74:
            case 75:
            case WXMediaMessage.IMediaObject.TYPE_MUSIC_VIDEO /* 76 */:
            case m51.u.CTRL_INDEX /* 78 */:
            default:
                return -1;
            case 53:
                uc4Var.f411521q1 = aVar3.h(iIntValue);
                return 0;
            case 54:
                uc4Var.f411523r1 = aVar3.k(iIntValue);
                return 0;
            case 55:
                uc4Var.f411525s1 = aVar3.h(iIntValue);
                return 0;
            case 56:
                uc4Var.f411527t1 = aVar3.h(iIntValue);
                return 0;
            case com.tencent.mm.plugin.appbrand.jsapi.pay.s1.CTRL_INDEX /* 57 */:
                LinkedList linkedListJ14 = aVar3.j(iIntValue);
                int size14 = linkedListJ14.size();
                for (int i49 = 0; i49 < size14; i49++) {
                    byte[] bArr15 = (byte[]) linkedListJ14.get(i49);
                    ew ewVar3 = new ew();
                    if (bArr15 != null && bArr15.length > 0) {
                        ewVar3.parseFrom(bArr15);
                    }
                    uc4Var.f411529u1 = ewVar3;
                }
                return 0;
            case 58:
                uc4Var.f411531v1 = aVar3.h(iIntValue);
                return 0;
            case com.tencent.mm.plugin.appbrand.jsapi.a9.CTRL_INDEX /* 59 */:
                uc4Var.f411533w1 = aVar3.k(iIntValue);
                return 0;
            case 60:
                uc4Var.f411536x1 = aVar3.k(iIntValue);
                return 0;
            case PlayerException.EXCEPTION_TYPE_INITLIB /* 61 */:
                uc4Var.f411539y1 = aVar3.k(iIntValue);
                return 0;
            case 62:
                LinkedList linkedListJ15 = aVar3.j(iIntValue);
                int size15 = linkedListJ15.size();
                for (int i56 = 0; i56 < size15; i56++) {
                    byte[] bArr16 = (byte[]) linkedListJ15.get(i56);
                    dw4 dw4Var3 = new dw4();
                    if (bArr16 != null && bArr16.length > 0) {
                        dw4Var3.parseFrom(bArr16);
                    }
                    uc4Var.f411541z1 = dw4Var3;
                }
                return 0;
            case 63:
                uc4Var.A1 = aVar3.k(iIntValue);
                return 0;
            case 64:
                uc4Var.B1 = aVar3.h(iIntValue);
                return 0;
            case 65:
                uc4Var.C1 = aVar3.h(iIntValue);
                return 0;
            case 66:
                uc4Var.D1 = aVar3.h(iIntValue);
                return 0;
            case 67:
                uc4Var.E1 = aVar3.h(iIntValue);
                return 0;
            case 68:
                uc4Var.F1 = aVar3.k(iIntValue);
                return 0;
            case 69:
                uc4Var.G1 = aVar3.k(iIntValue);
                return 0;
            case 70:
                uc4Var.H1 = aVar3.i(iIntValue);
                return 0;
            case 71:
                uc4Var.I1 = aVar3.k(iIntValue);
                return 0;
            case TPCodecParamers.TP_PROFILE_H264_MAIN /* 77 */:
                uc4Var.J1 = aVar3.k(iIntValue);
                return 0;
            case 79:
                uc4Var.K1 = aVar3.k(iIntValue);
                return 0;
            case 80:
                uc4Var.L1 = aVar3.h(iIntValue);
                return 0;
            case 81:
                LinkedList linkedListJ16 = aVar3.j(iIntValue);
                int size16 = linkedListJ16.size();
                for (int i57 = 0; i57 < size16; i57++) {
                    byte[] bArr17 = (byte[]) linkedListJ16.get(i57);
                    vg5 vg5Var3 = new vg5();
                    if (bArr17 != null && bArr17.length > 0) {
                        vg5Var3.parseFrom(bArr17);
                    }
                    uc4Var.M1 = vg5Var3;
                }
                return 0;
            case PlayerException.EXCEPTION_TYPE_ERROR_CREATE_JAVA_DATASOURCE /* 82 */:
                uc4Var.N1 = aVar3.i(iIntValue);
                return 0;
            case 83:
                uc4Var.O1 = aVar3.i(iIntValue);
                return 0;
            case com.tencent.mm.plugin.appbrand.jsapi.picker.l.CTRL_INDEX /* 84 */:
                LinkedList linkedListJ17 = aVar3.j(iIntValue);
                int size17 = linkedListJ17.size();
                for (int i58 = 0; i58 < size17; i58++) {
                    byte[] bArr18 = (byte[]) linkedListJ17.get(i58);
                    nh5 nh5Var6 = new nh5();
                    if (bArr18 != null && bArr18.length > 0) {
                        nh5Var6.b(bArr18);
                    }
                    uc4Var.P1 = nh5Var6;
                }
                return 0;
            case com.tencent.mm.plugin.appbrand.jsapi.pay.k2.CTRL_INDEX /* 85 */:
                uc4Var.Q1 = aVar3.h(iIntValue);
                return 0;
            case com.tencent.mm.plugin.appbrand.jsapi.pay.l.CTRL_INDEX /* 86 */:
                uc4Var.R1 = aVar3.h(iIntValue);
                return 0;
            case 87:
                uc4Var.S1 = aVar3.h(iIntValue);
                return 0;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            oh5 oh5Var = this.f411507d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "UserName", oh5Var, false);
            eVar.d(jSONObject, "NickName", this.f411508e, false);
            eVar.d(jSONObject, "PYInitial", this.f411509f, false);
            eVar.d(jSONObject, "QuanPin", this.f411510g, false);
            eVar.d(jSONObject, "Sex", Integer.valueOf(this.f411511h), false);
            eVar.d(jSONObject, "ImgBuf", this.f411512i, false);
            eVar.d(jSONObject, "BitMask", Integer.valueOf(this.f411514m), false);
            eVar.d(jSONObject, "BitVal", Integer.valueOf(this.f411515n), false);
            eVar.d(jSONObject, "ImgFlag", Integer.valueOf(this.f411516o), false);
            eVar.d(jSONObject, "Remark", this.f411517p, false);
            eVar.d(jSONObject, "RemarkPYInitial", this.f411520q, false);
            eVar.d(jSONObject, "RemarkQuanPin", this.f411522r, false);
            eVar.d(jSONObject, "ContactType", Integer.valueOf(this.f411524s), false);
            eVar.d(jSONObject, "RoomInfoCount", Integer.valueOf(this.f411526t), false);
            eVar.d(jSONObject, "RoomInfoList", this.f411528u, false);
            eVar.d(jSONObject, "DomainList", this.f411530v, false);
            eVar.d(jSONObject, "ChatRoomNotify", Integer.valueOf(this.f411532w), false);
            eVar.d(jSONObject, "AddContactScene", Integer.valueOf(this.f411534x), false);
            eVar.d(jSONObject, "Province", this.f411537y, false);
            eVar.d(jSONObject, "City", this.f411540z, false);
            eVar.d(jSONObject, "Signature", this.A, false);
            eVar.d(jSONObject, "PersonalCard", Integer.valueOf(this.B), false);
            eVar.d(jSONObject, "HasWeiXinHdHeadImg", Integer.valueOf(this.C), false);
            eVar.d(jSONObject, "VerifyFlag", Integer.valueOf(this.D), false);
            eVar.d(jSONObject, "VerifyInfo", this.E, false);
            eVar.d(jSONObject, "Level", Integer.valueOf(this.F), false);
            eVar.d(jSONObject, "Source", Integer.valueOf(this.G), false);
            eVar.d(jSONObject, "Weibo", this.H, false);
            eVar.d(jSONObject, "VerifyContent", this.I, false);
            eVar.d(jSONObject, "Alias", this.f411506J, false);
            eVar.d(jSONObject, "ChatRoomOwner", this.K, false);
            eVar.d(jSONObject, "WeiboNickname", this.L, false);
            eVar.d(jSONObject, "WeiboFlag", Integer.valueOf(this.M), false);
            eVar.d(jSONObject, "AlbumStyle", Integer.valueOf(this.N), false);
            eVar.d(jSONObject, "AlbumFlag", Integer.valueOf(this.P), false);
            eVar.d(jSONObject, "AlbumBGImgID", this.Q, false);
            eVar.d(jSONObject, "SnsUserInfo", this.R, false);
            eVar.d(jSONObject, "Country", this.S, false);
            eVar.d(jSONObject, "BigHeadImgUrl", this.T, false);
            eVar.d(jSONObject, "SmallHeadImgUrl", this.U, false);
            eVar.d(jSONObject, "MyBrandList", this.V, false);
            eVar.d(jSONObject, "CustomizedInfo", this.W, false);
            eVar.d(jSONObject, "ChatRoomData", this.X, false);
            eVar.d(jSONObject, "HeadImgMd5", this.Y, false);
            eVar.d(jSONObject, "EncryptUserName", this.Z, false);
            eVar.d(jSONObject, "IDCardNum", this.f411518p0, false);
            eVar.d(jSONObject, "RealName", this.f411535x0, false);
            eVar.d(jSONObject, "MobileHash", this.f411538y0, false);
            eVar.d(jSONObject, "MobileFullHash", this.f411513l1, false);
            eVar.d(jSONObject, "AdditionalContactList", this.f411519p1, false);
            eVar.d(jSONObject, "ChatroomVersion", Integer.valueOf(this.f411521q1), false);
            eVar.d(jSONObject, "ExtInfo", this.f411523r1, false);
            eVar.d(jSONObject, "ChatroomMaxCount", Integer.valueOf(this.f411525s1), false);
            eVar.d(jSONObject, "ChatroomAccessType", Integer.valueOf(this.f411527t1), false);
            eVar.d(jSONObject, "NewChatroomData", this.f411529u1, false);
            eVar.d(jSONObject, "DeleteFlag", Integer.valueOf(this.f411531v1), false);
            eVar.d(jSONObject, "Description", this.f411533w1, false);
            eVar.d(jSONObject, "CardImgUrl", this.f411536x1, false);
            eVar.d(jSONObject, "LabelIDList", this.f411539y1, false);
            eVar.d(jSONObject, "PhoneNumListInfo", this.f411541z1, false);
            eVar.d(jSONObject, "WeiDianInfo", this.A1, false);
            eVar.d(jSONObject, "ChatroomInfoVersion", Integer.valueOf(this.B1), false);
            eVar.d(jSONObject, "DeleteContactScene", Integer.valueOf(this.C1), false);
            eVar.d(jSONObject, "ChatroomStatus", Integer.valueOf(this.D1), false);
            eVar.d(jSONObject, "ExtFlag", Integer.valueOf(this.E1), false);
            eVar.d(jSONObject, "SourceExtInfo", this.F1, false);
            eVar.d(jSONObject, "TextStatus", this.G1, false);
            eVar.d(jSONObject, "ChatRoomBusinessType", Long.valueOf(this.H1), false);
            eVar.d(jSONObject, "FriendUserName", this.I1, false);
            eVar.d(jSONObject, "TextStatusID", this.J1, false);
            eVar.d(jSONObject, "TextStatusExtInfo", this.K1, false);
            eVar.d(jSONObject, "TextStatusFlag", Integer.valueOf(this.L1), false);
            eVar.d(jSONObject, "RingBackSetting", this.M1, false);
            eVar.d(jSONObject, "BitMask2", Long.valueOf(this.N1), false);
            eVar.d(jSONObject, "BitValue2", Long.valueOf(this.O1), false);
            eVar.d(jSONObject, "ContactExtraInfoBuf", this.P1, false);
            eVar.d(jSONObject, "IsInChatRoom", Integer.valueOf(this.Q1), false);
            eVar.d(jSONObject, "EraseChatRoomMemberData", Integer.valueOf(this.R1), false);
            eVar.d(jSONObject, "CreateTime", Integer.valueOf(this.S1), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
