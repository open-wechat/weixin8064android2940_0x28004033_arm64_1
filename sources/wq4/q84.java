package wq4;

import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.qqmusic.mediaplayer.PlayerException;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class q84 extends com.tencent.mm.protobuf.f {
    public int A;
    public lw5 A1;
    public String B;
    public String C;
    public int D;
    public long E;
    public String F;
    public String G;
    public int H;
    public String I;

    /* renamed from: J */
    public String f408098J;
    public int K;
    public String L;
    public String M;
    public boolean N;
    public String P;
    public String Q;
    public float R;
    public int S;
    public String U;
    public jx5 W;
    public q84 X;
    public int Y;
    public long Z;

    /* renamed from: d */
    public String f408099d;

    /* renamed from: e */
    public int f408100e;

    /* renamed from: f */
    public String f408101f;

    /* renamed from: g */
    public String f408102g;

    /* renamed from: h */
    public int f408103h;

    /* renamed from: i */
    public String f408104i;

    /* renamed from: l1 */
    public String f408105l1;

    /* renamed from: m */
    public int f408106m;

    /* renamed from: n */
    public int f408107n;

    /* renamed from: o */
    public String f408108o;

    /* renamed from: p */
    public s84 f408109p;

    /* renamed from: p0 */
    public String f408110p0;

    /* renamed from: p1 */
    public int f408111p1;

    /* renamed from: q */
    public String f408112q;

    /* renamed from: q1 */
    public String f408113q1;

    /* renamed from: r */
    public int f408114r;

    /* renamed from: r1 */
    public String f408115r1;

    /* renamed from: s */
    public int f408116s;

    /* renamed from: s1 */
    public s84 f408117s1;

    /* renamed from: t */
    public int f408118t;

    /* renamed from: t1 */
    public String f408119t1;

    /* renamed from: u */
    public String f408120u;

    /* renamed from: u1 */
    public String f408121u1;

    /* renamed from: v */
    public int f408122v;

    /* renamed from: v1 */
    public int f408123v1;

    /* renamed from: w */
    public String f408124w;

    /* renamed from: w1 */
    public String f408125w1;

    /* renamed from: x */
    public String f408126x;

    /* renamed from: x0 */
    public mw5 f408127x0;

    /* renamed from: x1 */
    public String f408128x1;

    /* renamed from: y */
    public String f408129y;

    /* renamed from: y0 */
    public String f408130y0;

    /* renamed from: y1 */
    public s84 f408131y1;

    /* renamed from: z */
    public String f408132z;

    /* renamed from: z1 */
    public m61 f408133z1;
    public final LinkedList T = new LinkedList();
    public LinkedList V = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof q84)) {
            return false;
        }
        q84 q84Var = (q84) fVar;
        return oy0.f.a(this.f408099d, q84Var.f408099d) && oy0.f.a(Integer.valueOf(this.f408100e), Integer.valueOf(q84Var.f408100e)) && oy0.f.a(this.f408101f, q84Var.f408101f) && oy0.f.a(this.f408102g, q84Var.f408102g) && oy0.f.a(Integer.valueOf(this.f408103h), Integer.valueOf(q84Var.f408103h)) && oy0.f.a(this.f408104i, q84Var.f408104i) && oy0.f.a(Integer.valueOf(this.f408106m), Integer.valueOf(q84Var.f408106m)) && oy0.f.a(Integer.valueOf(this.f408107n), Integer.valueOf(q84Var.f408107n)) && oy0.f.a(this.f408108o, q84Var.f408108o) && oy0.f.a(this.f408109p, q84Var.f408109p) && oy0.f.a(this.f408112q, q84Var.f408112q) && oy0.f.a(Integer.valueOf(this.f408114r), Integer.valueOf(q84Var.f408114r)) && oy0.f.a(Integer.valueOf(this.f408116s), Integer.valueOf(q84Var.f408116s)) && oy0.f.a(Integer.valueOf(this.f408118t), Integer.valueOf(q84Var.f408118t)) && oy0.f.a(this.f408120u, q84Var.f408120u) && oy0.f.a(Integer.valueOf(this.f408122v), Integer.valueOf(q84Var.f408122v)) && oy0.f.a(this.f408124w, q84Var.f408124w) && oy0.f.a(this.f408126x, q84Var.f408126x) && oy0.f.a(this.f408129y, q84Var.f408129y) && oy0.f.a(this.f408132z, q84Var.f408132z) && oy0.f.a(Integer.valueOf(this.A), Integer.valueOf(q84Var.A)) && oy0.f.a(this.B, q84Var.B) && oy0.f.a(this.C, q84Var.C) && oy0.f.a(Integer.valueOf(this.D), Integer.valueOf(q84Var.D)) && oy0.f.a(Long.valueOf(this.E), Long.valueOf(q84Var.E)) && oy0.f.a(this.F, q84Var.F) && oy0.f.a(this.G, q84Var.G) && oy0.f.a(Integer.valueOf(this.H), Integer.valueOf(q84Var.H)) && oy0.f.a(this.I, q84Var.I) && oy0.f.a(this.f408098J, q84Var.f408098J) && oy0.f.a(Integer.valueOf(this.K), Integer.valueOf(q84Var.K)) && oy0.f.a(this.L, q84Var.L) && oy0.f.a(this.M, q84Var.M) && oy0.f.a(Boolean.valueOf(this.N), Boolean.valueOf(q84Var.N)) && oy0.f.a(this.P, q84Var.P) && oy0.f.a(this.Q, q84Var.Q) && oy0.f.a(Float.valueOf(this.R), Float.valueOf(q84Var.R)) && oy0.f.a(Integer.valueOf(this.S), Integer.valueOf(q84Var.S)) && oy0.f.a(this.T, q84Var.T) && oy0.f.a(this.U, q84Var.U) && oy0.f.a(this.V, q84Var.V) && oy0.f.a(this.W, q84Var.W) && oy0.f.a(this.X, q84Var.X) && oy0.f.a(Integer.valueOf(this.Y), Integer.valueOf(q84Var.Y)) && oy0.f.a(Long.valueOf(this.Z), Long.valueOf(q84Var.Z)) && oy0.f.a(this.f408110p0, q84Var.f408110p0) && oy0.f.a(this.f408127x0, q84Var.f408127x0) && oy0.f.a(this.f408130y0, q84Var.f408130y0) && oy0.f.a(this.f408105l1, q84Var.f408105l1) && oy0.f.a(Integer.valueOf(this.f408111p1), Integer.valueOf(q84Var.f408111p1)) && oy0.f.a(this.f408113q1, q84Var.f408113q1) && oy0.f.a(this.f408115r1, q84Var.f408115r1) && oy0.f.a(this.f408117s1, q84Var.f408117s1) && oy0.f.a(this.f408119t1, q84Var.f408119t1) && oy0.f.a(this.f408121u1, q84Var.f408121u1) && oy0.f.a(Integer.valueOf(this.f408123v1), Integer.valueOf(q84Var.f408123v1)) && oy0.f.a(this.f408125w1, q84Var.f408125w1) && oy0.f.a(this.f408128x1, q84Var.f408128x1) && oy0.f.a(this.f408131y1, q84Var.f408131y1) && oy0.f.a(this.f408133z1, q84Var.f408133z1) && oy0.f.a(this.A1, q84Var.A1);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.T;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f408099d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f408100e);
            String str2 = this.f408101f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f408102g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.e(5, this.f408103h);
            String str4 = this.f408104i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            aVar.e(7, this.f408106m);
            aVar.e(8, this.f408107n);
            String str5 = this.f408108o;
            if (str5 != null) {
                aVar.j(9, str5);
            }
            s84 s84Var = this.f408109p;
            if (s84Var != null) {
                aVar.i(10, s84Var.computeSize());
                this.f408109p.writeFields(aVar);
            }
            String str6 = this.f408112q;
            if (str6 != null) {
                aVar.j(11, str6);
            }
            aVar.e(12, this.f408114r);
            aVar.e(13, this.f408116s);
            aVar.e(14, this.f408118t);
            String str7 = this.f408120u;
            if (str7 != null) {
                aVar.j(15, str7);
            }
            aVar.e(16, this.f408122v);
            String str8 = this.f408124w;
            if (str8 != null) {
                aVar.j(17, str8);
            }
            String str9 = this.f408126x;
            if (str9 != null) {
                aVar.j(18, str9);
            }
            String str10 = this.f408129y;
            if (str10 != null) {
                aVar.j(19, str10);
            }
            String str11 = this.f408132z;
            if (str11 != null) {
                aVar.j(20, str11);
            }
            aVar.e(21, this.A);
            String str12 = this.B;
            if (str12 != null) {
                aVar.j(22, str12);
            }
            String str13 = this.C;
            if (str13 != null) {
                aVar.j(23, str13);
            }
            aVar.e(24, this.D);
            aVar.h(25, this.E);
            String str14 = this.F;
            if (str14 != null) {
                aVar.j(26, str14);
            }
            String str15 = this.G;
            if (str15 != null) {
                aVar.j(27, str15);
            }
            aVar.e(28, this.H);
            String str16 = this.I;
            if (str16 != null) {
                aVar.j(29, str16);
            }
            String str17 = this.f408098J;
            if (str17 != null) {
                aVar.j(30, str17);
            }
            aVar.e(31, this.K);
            String str18 = this.L;
            if (str18 != null) {
                aVar.j(32, str18);
            }
            String str19 = this.M;
            if (str19 != null) {
                aVar.j(33, str19);
            }
            aVar.a(34, this.N);
            String str20 = this.P;
            if (str20 != null) {
                aVar.j(35, str20);
            }
            String str21 = this.Q;
            if (str21 != null) {
                aVar.j(36, str21);
            }
            aVar.d(37, this.R);
            aVar.e(38, this.S);
            aVar.g(39, 8, linkedList);
            String str22 = this.U;
            if (str22 != null) {
                aVar.j(40, str22);
            }
            aVar.g(41, 8, this.V);
            jx5 jx5Var = this.W;
            if (jx5Var != null) {
                aVar.i(42, jx5Var.computeSize());
                this.W.writeFields(aVar);
            }
            q84 q84Var = this.X;
            if (q84Var != null) {
                aVar.i(43, q84Var.computeSize());
                this.X.writeFields(aVar);
            }
            aVar.e(44, this.Y);
            aVar.h(45, this.Z);
            String str23 = this.f408110p0;
            if (str23 != null) {
                aVar.j(46, str23);
            }
            mw5 mw5Var = this.f408127x0;
            if (mw5Var != null) {
                aVar.i(47, mw5Var.computeSize());
                this.f408127x0.writeFields(aVar);
            }
            String str24 = this.f408130y0;
            if (str24 != null) {
                aVar.j(48, str24);
            }
            String str25 = this.f408105l1;
            if (str25 != null) {
                aVar.j(49, str25);
            }
            aVar.e(50, this.f408111p1);
            String str26 = this.f408113q1;
            if (str26 != null) {
                aVar.j(51, str26);
            }
            String str27 = this.f408115r1;
            if (str27 != null) {
                aVar.j(52, str27);
            }
            s84 s84Var2 = this.f408117s1;
            if (s84Var2 != null) {
                aVar.i(53, s84Var2.computeSize());
                this.f408117s1.writeFields(aVar);
            }
            String str28 = this.f408119t1;
            if (str28 != null) {
                aVar.j(54, str28);
            }
            String str29 = this.f408121u1;
            if (str29 != null) {
                aVar.j(55, str29);
            }
            aVar.e(56, this.f408123v1);
            String str30 = this.f408125w1;
            if (str30 != null) {
                aVar.j(57, str30);
            }
            String str31 = this.f408128x1;
            if (str31 != null) {
                aVar.j(58, str31);
            }
            s84 s84Var3 = this.f408131y1;
            if (s84Var3 != null) {
                aVar.i(59, s84Var3.computeSize());
                this.f408131y1.writeFields(aVar);
            }
            m61 m61Var = this.f408133z1;
            if (m61Var != null) {
                aVar.i(60, m61Var.computeSize());
                this.f408133z1.writeFields(aVar);
            }
            lw5 lw5Var = this.A1;
            if (lw5Var != null) {
                aVar.i(61, lw5Var.computeSize());
                this.A1.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str32 = this.f408099d;
            int iJ = (str32 != null ? gl5.a.j(1, str32) + 0 : 0) + gl5.a.e(2, this.f408100e);
            String str33 = this.f408101f;
            if (str33 != null) {
                iJ += gl5.a.j(3, str33);
            }
            String str34 = this.f408102g;
            if (str34 != null) {
                iJ += gl5.a.j(4, str34);
            }
            int iE = iJ + gl5.a.e(5, this.f408103h);
            String str35 = this.f408104i;
            if (str35 != null) {
                iE += gl5.a.j(6, str35);
            }
            int iE2 = iE + gl5.a.e(7, this.f408106m) + gl5.a.e(8, this.f408107n);
            String str36 = this.f408108o;
            if (str36 != null) {
                iE2 += gl5.a.j(9, str36);
            }
            s84 s84Var4 = this.f408109p;
            if (s84Var4 != null) {
                iE2 += gl5.a.i(10, s84Var4.computeSize());
            }
            String str37 = this.f408112q;
            if (str37 != null) {
                iE2 += gl5.a.j(11, str37);
            }
            int iE3 = iE2 + gl5.a.e(12, this.f408114r) + gl5.a.e(13, this.f408116s) + gl5.a.e(14, this.f408118t);
            String str38 = this.f408120u;
            if (str38 != null) {
                iE3 += gl5.a.j(15, str38);
            }
            int iE4 = iE3 + gl5.a.e(16, this.f408122v);
            String str39 = this.f408124w;
            if (str39 != null) {
                iE4 += gl5.a.j(17, str39);
            }
            String str40 = this.f408126x;
            if (str40 != null) {
                iE4 += gl5.a.j(18, str40);
            }
            String str41 = this.f408129y;
            if (str41 != null) {
                iE4 += gl5.a.j(19, str41);
            }
            String str42 = this.f408132z;
            if (str42 != null) {
                iE4 += gl5.a.j(20, str42);
            }
            int iE5 = iE4 + gl5.a.e(21, this.A);
            String str43 = this.B;
            if (str43 != null) {
                iE5 += gl5.a.j(22, str43);
            }
            String str44 = this.C;
            if (str44 != null) {
                iE5 += gl5.a.j(23, str44);
            }
            int iE6 = iE5 + gl5.a.e(24, this.D) + gl5.a.h(25, this.E);
            String str45 = this.F;
            if (str45 != null) {
                iE6 += gl5.a.j(26, str45);
            }
            String str46 = this.G;
            if (str46 != null) {
                iE6 += gl5.a.j(27, str46);
            }
            int iE7 = iE6 + gl5.a.e(28, this.H);
            String str47 = this.I;
            if (str47 != null) {
                iE7 += gl5.a.j(29, str47);
            }
            String str48 = this.f408098J;
            if (str48 != null) {
                iE7 += gl5.a.j(30, str48);
            }
            int iE8 = iE7 + gl5.a.e(31, this.K);
            String str49 = this.L;
            if (str49 != null) {
                iE8 += gl5.a.j(32, str49);
            }
            String str50 = this.M;
            if (str50 != null) {
                iE8 += gl5.a.j(33, str50);
            }
            int iA = iE8 + gl5.a.a(34, this.N);
            String str51 = this.P;
            if (str51 != null) {
                iA += gl5.a.j(35, str51);
            }
            String str52 = this.Q;
            if (str52 != null) {
                iA += gl5.a.j(36, str52);
            }
            int iD = iA + gl5.a.d(37, this.R) + gl5.a.e(38, this.S) + gl5.a.g(39, 8, linkedList);
            String str53 = this.U;
            if (str53 != null) {
                iD += gl5.a.j(40, str53);
            }
            int iG = iD + gl5.a.g(41, 8, this.V);
            jx5 jx5Var2 = this.W;
            if (jx5Var2 != null) {
                iG += gl5.a.i(42, jx5Var2.computeSize());
            }
            q84 q84Var2 = this.X;
            if (q84Var2 != null) {
                iG += gl5.a.i(43, q84Var2.computeSize());
            }
            int iE9 = iG + gl5.a.e(44, this.Y) + gl5.a.h(45, this.Z);
            String str54 = this.f408110p0;
            if (str54 != null) {
                iE9 += gl5.a.j(46, str54);
            }
            mw5 mw5Var2 = this.f408127x0;
            if (mw5Var2 != null) {
                iE9 += gl5.a.i(47, mw5Var2.computeSize());
            }
            String str55 = this.f408130y0;
            if (str55 != null) {
                iE9 += gl5.a.j(48, str55);
            }
            String str56 = this.f408105l1;
            if (str56 != null) {
                iE9 += gl5.a.j(49, str56);
            }
            int iE10 = iE9 + gl5.a.e(50, this.f408111p1);
            String str57 = this.f408113q1;
            if (str57 != null) {
                iE10 += gl5.a.j(51, str57);
            }
            String str58 = this.f408115r1;
            if (str58 != null) {
                iE10 += gl5.a.j(52, str58);
            }
            s84 s84Var5 = this.f408117s1;
            if (s84Var5 != null) {
                iE10 += gl5.a.i(53, s84Var5.computeSize());
            }
            String str59 = this.f408119t1;
            if (str59 != null) {
                iE10 += gl5.a.j(54, str59);
            }
            String str60 = this.f408121u1;
            if (str60 != null) {
                iE10 += gl5.a.j(55, str60);
            }
            int iE11 = iE10 + gl5.a.e(56, this.f408123v1);
            String str61 = this.f408125w1;
            if (str61 != null) {
                iE11 += gl5.a.j(57, str61);
            }
            String str62 = this.f408128x1;
            if (str62 != null) {
                iE11 += gl5.a.j(58, str62);
            }
            s84 s84Var6 = this.f408131y1;
            if (s84Var6 != null) {
                iE11 += gl5.a.i(59, s84Var6.computeSize());
            }
            m61 m61Var2 = this.f408133z1;
            if (m61Var2 != null) {
                iE11 += gl5.a.i(60, m61Var2.computeSize());
            }
            lw5 lw5Var2 = this.A1;
            return lw5Var2 != null ? iE11 + gl5.a.i(61, lw5Var2.computeSize()) : iE11;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            this.V.clear();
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
        q84 q84Var3 = (q84) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                q84Var3.f408099d = aVar3.k(iIntValue);
                return 0;
            case 2:
                q84Var3.f408100e = aVar3.g(iIntValue);
                return 0;
            case 3:
                q84Var3.f408101f = aVar3.k(iIntValue);
                return 0;
            case 4:
                q84Var3.f408102g = aVar3.k(iIntValue);
                return 0;
            case 5:
                q84Var3.f408103h = aVar3.g(iIntValue);
                return 0;
            case 6:
                q84Var3.f408104i = aVar3.k(iIntValue);
                return 0;
            case 7:
                q84Var3.f408106m = aVar3.g(iIntValue);
                return 0;
            case 8:
                q84Var3.f408107n = aVar3.g(iIntValue);
                return 0;
            case 9:
                q84Var3.f408108o = aVar3.k(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    s84 s84Var7 = new s84();
                    if (bArr2 != null && bArr2.length > 0) {
                        s84Var7.parseFrom(bArr2);
                    }
                    q84Var3.f408109p = s84Var7;
                }
                return 0;
            case 11:
                q84Var3.f408112q = aVar3.k(iIntValue);
                return 0;
            case 12:
                q84Var3.f408114r = aVar3.g(iIntValue);
                return 0;
            case 13:
                q84Var3.f408116s = aVar3.g(iIntValue);
                return 0;
            case 14:
                q84Var3.f408118t = aVar3.g(iIntValue);
                return 0;
            case 15:
                q84Var3.f408120u = aVar3.k(iIntValue);
                return 0;
            case 16:
                q84Var3.f408122v = aVar3.g(iIntValue);
                return 0;
            case 17:
                q84Var3.f408124w = aVar3.k(iIntValue);
                return 0;
            case 18:
                q84Var3.f408126x = aVar3.k(iIntValue);
                return 0;
            case 19:
                q84Var3.f408129y = aVar3.k(iIntValue);
                return 0;
            case 20:
                q84Var3.f408132z = aVar3.k(iIntValue);
                return 0;
            case 21:
                q84Var3.A = aVar3.g(iIntValue);
                return 0;
            case 22:
                q84Var3.B = aVar3.k(iIntValue);
                return 0;
            case 23:
                q84Var3.C = aVar3.k(iIntValue);
                return 0;
            case 24:
                q84Var3.D = aVar3.g(iIntValue);
                return 0;
            case 25:
                q84Var3.E = aVar3.i(iIntValue);
                return 0;
            case 26:
                q84Var3.F = aVar3.k(iIntValue);
                return 0;
            case 27:
                q84Var3.G = aVar3.k(iIntValue);
                return 0;
            case 28:
                q84Var3.H = aVar3.g(iIntValue);
                return 0;
            case 29:
                q84Var3.I = aVar3.k(iIntValue);
                return 0;
            case 30:
                q84Var3.f408098J = aVar3.k(iIntValue);
                return 0;
            case 31:
                q84Var3.K = aVar3.g(iIntValue);
                return 0;
            case 32:
                q84Var3.L = aVar3.k(iIntValue);
                return 0;
            case 33:
                q84Var3.M = aVar3.k(iIntValue);
                return 0;
            case 34:
                q84Var3.N = aVar3.c(iIntValue);
                return 0;
            case 35:
                q84Var3.P = aVar3.k(iIntValue);
                return 0;
            case 36:
                q84Var3.Q = aVar3.k(iIntValue);
                return 0;
            case 37:
                q84Var3.R = aVar3.f(iIntValue);
                return 0;
            case 38:
                q84Var3.S = aVar3.g(iIntValue);
                return 0;
            case 39:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    cm6 cm6Var = new cm6();
                    if (bArr3 != null && bArr3.length > 0) {
                        cm6Var.parseFrom(bArr3);
                    }
                    q84Var3.T.add(cm6Var);
                }
                return 0;
            case 40:
                q84Var3.U = aVar3.k(iIntValue);
                return 0;
            case 41:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    bx5 bx5Var = new bx5();
                    if (bArr4 != null && bArr4.length > 0) {
                        bx5Var.parseFrom(bArr4);
                    }
                    q84Var3.V.add(bx5Var);
                }
                return 0;
            case 42:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
                    jx5 jx5Var3 = new jx5();
                    if (bArr5 != null && bArr5.length > 0) {
                        jx5Var3.parseFrom(bArr5);
                    }
                    q84Var3.W = jx5Var3;
                }
                return 0;
            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i27);
                    q84 q84Var4 = new q84();
                    if (bArr6 != null && bArr6.length > 0) {
                        q84Var4.parseFrom(bArr6);
                    }
                    q84Var3.X = q84Var4;
                }
                return 0;
            case 44:
                q84Var3.Y = aVar3.g(iIntValue);
                return 0;
            case 45:
                q84Var3.Z = aVar3.i(iIntValue);
                return 0;
            case 46:
                q84Var3.f408110p0 = aVar3.k(iIntValue);
                return 0;
            case 47:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i28);
                    mw5 mw5Var3 = new mw5();
                    if (bArr7 != null && bArr7.length > 0) {
                        mw5Var3.parseFrom(bArr7);
                    }
                    q84Var3.f408127x0 = mw5Var3;
                }
                return 0;
            case 48:
                q84Var3.f408130y0 = aVar3.k(iIntValue);
                return 0;
            case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
                q84Var3.f408105l1 = aVar3.k(iIntValue);
                return 0;
            case 50:
                q84Var3.f408111p1 = aVar3.g(iIntValue);
                return 0;
            case 51:
                q84Var3.f408113q1 = aVar3.k(iIntValue);
                return 0;
            case 52:
                q84Var3.f408115r1 = aVar3.k(iIntValue);
                return 0;
            case 53:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr8 = (byte[]) linkedListJ7.get(i29);
                    s84 s84Var8 = new s84();
                    if (bArr8 != null && bArr8.length > 0) {
                        s84Var8.parseFrom(bArr8);
                    }
                    q84Var3.f408117s1 = s84Var8;
                }
                return 0;
            case 54:
                q84Var3.f408119t1 = aVar3.k(iIntValue);
                return 0;
            case 55:
                q84Var3.f408121u1 = aVar3.k(iIntValue);
                return 0;
            case 56:
                q84Var3.f408123v1 = aVar3.g(iIntValue);
                return 0;
            case com.tencent.mm.plugin.appbrand.jsapi.pay.s1.CTRL_INDEX /* 57 */:
                q84Var3.f408125w1 = aVar3.k(iIntValue);
                return 0;
            case 58:
                q84Var3.f408128x1 = aVar3.k(iIntValue);
                return 0;
            case com.tencent.mm.plugin.appbrand.jsapi.a9.CTRL_INDEX /* 59 */:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i36 = 0; i36 < size8; i36++) {
                    byte[] bArr9 = (byte[]) linkedListJ8.get(i36);
                    s84 s84Var9 = new s84();
                    if (bArr9 != null && bArr9.length > 0) {
                        s84Var9.parseFrom(bArr9);
                    }
                    q84Var3.f408131y1 = s84Var9;
                }
                return 0;
            case 60:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i37 = 0; i37 < size9; i37++) {
                    byte[] bArr10 = (byte[]) linkedListJ9.get(i37);
                    m61 m61Var3 = new m61();
                    if (bArr10 != null && bArr10.length > 0) {
                        m61Var3.parseFrom(bArr10);
                    }
                    q84Var3.f408133z1 = m61Var3;
                }
                return 0;
            case PlayerException.EXCEPTION_TYPE_INITLIB /* 61 */:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i38 = 0; i38 < size10; i38++) {
                    byte[] bArr11 = (byte[]) linkedListJ10.get(i38);
                    lw5 lw5Var3 = new lw5();
                    if (bArr11 != null && bArr11.length > 0) {
                        lw5Var3.parseFrom(bArr11);
                    }
                    q84Var3.A1 = lw5Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
