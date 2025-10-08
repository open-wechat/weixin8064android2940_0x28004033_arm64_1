package wq4;

import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class y45 extends yf5 {
    public int A;
    public boolean B;
    public int C;
    public String D;
    public String E;
    public String F;
    public String H;
    public String I;

    /* renamed from: J */
    public String f414896J;
    public String K;
    public qi4 L;
    public xu3 M;
    public xu3 N;
    public String P;
    public String Q;
    public bo0 R;
    public boolean S;
    public hy4 T;
    public String V;
    public String W;
    public qi4 X;
    public yv3 Y;
    public qi4 Z;

    /* renamed from: d */
    public int f414897d;

    /* renamed from: e */
    public String f414898e;

    /* renamed from: f */
    public int f414899f;

    /* renamed from: g */
    public String f414900g;

    /* renamed from: h */
    public String f414901h;

    /* renamed from: i */
    public String f414902i;

    /* renamed from: l1 */
    public x30 f414903l1;

    /* renamed from: m */
    public int f414904m;

    /* renamed from: o */
    public int f414906o;

    /* renamed from: p */
    public int f414907p;

    /* renamed from: p0 */
    public qi4 f414908p0;

    /* renamed from: p1 */
    public String f414909p1;

    /* renamed from: q1 */
    public boolean f414911q1;

    /* renamed from: r */
    public String f414912r;

    /* renamed from: r1 */
    public e34 f414913r1;

    /* renamed from: s */
    public pb0 f414914s;

    /* renamed from: s1 */
    public String f414915s1;

    /* renamed from: t1 */
    public gy4 f414917t1;

    /* renamed from: u */
    public pb0 f414918u;

    /* renamed from: u1 */
    public gy4 f414919u1;

    /* renamed from: v */
    public tb4 f414920v;

    /* renamed from: w */
    public String f414922w;

    /* renamed from: w1 */
    public int f414923w1;

    /* renamed from: x */
    public int f414924x;

    /* renamed from: x0 */
    public boolean f414925x0;

    /* renamed from: x1 */
    public gy4 f414926x1;

    /* renamed from: y */
    public String f414927y;

    /* renamed from: y0 */
    public boolean f414928y0;

    /* renamed from: y1 */
    public int f414929y1;

    /* renamed from: z */
    public String f414930z;

    /* renamed from: n */
    public final LinkedList f414905n = new LinkedList();

    /* renamed from: q */
    public final LinkedList f414910q = new LinkedList();

    /* renamed from: t */
    public final LinkedList f414916t = new LinkedList();
    public final LinkedList G = new LinkedList();
    public final LinkedList U = new LinkedList();

    /* renamed from: v1 */
    public final LinkedList f414921v1 = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof y45)) {
            return false;
        }
        y45 y45Var = (y45) fVar;
        return oy0.f.a(this.BaseResponse, y45Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f414897d), Integer.valueOf(y45Var.f414897d)) && oy0.f.a(this.f414898e, y45Var.f414898e) && oy0.f.a(Integer.valueOf(this.f414899f), Integer.valueOf(y45Var.f414899f)) && oy0.f.a(this.f414900g, y45Var.f414900g) && oy0.f.a(this.f414901h, y45Var.f414901h) && oy0.f.a(this.f414902i, y45Var.f414902i) && oy0.f.a(Integer.valueOf(this.f414904m), Integer.valueOf(y45Var.f414904m)) && oy0.f.a(this.f414905n, y45Var.f414905n) && oy0.f.a(Integer.valueOf(this.f414906o), Integer.valueOf(y45Var.f414906o)) && oy0.f.a(Integer.valueOf(this.f414907p), Integer.valueOf(y45Var.f414907p)) && oy0.f.a(this.f414910q, y45Var.f414910q) && oy0.f.a(this.f414912r, y45Var.f414912r) && oy0.f.a(this.f414914s, y45Var.f414914s) && oy0.f.a(this.f414916t, y45Var.f414916t) && oy0.f.a(this.f414918u, y45Var.f414918u) && oy0.f.a(this.f414920v, y45Var.f414920v) && oy0.f.a(this.f414922w, y45Var.f414922w) && oy0.f.a(Integer.valueOf(this.f414924x), Integer.valueOf(y45Var.f414924x)) && oy0.f.a(this.f414927y, y45Var.f414927y) && oy0.f.a(this.f414930z, y45Var.f414930z) && oy0.f.a(Integer.valueOf(this.A), Integer.valueOf(y45Var.A)) && oy0.f.a(Boolean.valueOf(this.B), Boolean.valueOf(y45Var.B)) && oy0.f.a(Integer.valueOf(this.C), Integer.valueOf(y45Var.C)) && oy0.f.a(this.D, y45Var.D) && oy0.f.a(this.E, y45Var.E) && oy0.f.a(this.F, y45Var.F) && oy0.f.a(this.G, y45Var.G) && oy0.f.a(this.H, y45Var.H) && oy0.f.a(this.I, y45Var.I) && oy0.f.a(this.f414896J, y45Var.f414896J) && oy0.f.a(this.K, y45Var.K) && oy0.f.a(this.L, y45Var.L) && oy0.f.a(this.M, y45Var.M) && oy0.f.a(this.N, y45Var.N) && oy0.f.a(this.P, y45Var.P) && oy0.f.a(this.Q, y45Var.Q) && oy0.f.a(this.R, y45Var.R) && oy0.f.a(Boolean.valueOf(this.S), Boolean.valueOf(y45Var.S)) && oy0.f.a(this.T, y45Var.T) && oy0.f.a(this.U, y45Var.U) && oy0.f.a(this.V, y45Var.V) && oy0.f.a(this.W, y45Var.W) && oy0.f.a(this.X, y45Var.X) && oy0.f.a(this.Y, y45Var.Y) && oy0.f.a(this.Z, y45Var.Z) && oy0.f.a(this.f414908p0, y45Var.f414908p0) && oy0.f.a(Boolean.valueOf(this.f414925x0), Boolean.valueOf(y45Var.f414925x0)) && oy0.f.a(Boolean.valueOf(this.f414928y0), Boolean.valueOf(y45Var.f414928y0)) && oy0.f.a(this.f414903l1, y45Var.f414903l1) && oy0.f.a(this.f414909p1, y45Var.f414909p1) && oy0.f.a(Boolean.valueOf(this.f414911q1), Boolean.valueOf(y45Var.f414911q1)) && oy0.f.a(this.f414913r1, y45Var.f414913r1) && oy0.f.a(this.f414915s1, y45Var.f414915s1) && oy0.f.a(this.f414917t1, y45Var.f414917t1) && oy0.f.a(this.f414919u1, y45Var.f414919u1) && oy0.f.a(this.f414921v1, y45Var.f414921v1) && oy0.f.a(Integer.valueOf(this.f414923w1), Integer.valueOf(y45Var.f414923w1)) && oy0.f.a(this.f414926x1, y45Var.f414926x1) && oy0.f.a(Integer.valueOf(this.f414929y1), Integer.valueOf(y45Var.f414929y1));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f414921v1;
        LinkedList linkedList2 = this.U;
        LinkedList linkedList3 = this.G;
        LinkedList linkedList4 = this.f414916t;
        LinkedList linkedList5 = this.f414910q;
        LinkedList linkedList6 = this.f414905n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f414897d);
            String str = this.f414898e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f414899f);
            String str2 = this.f414900g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f414901h;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            String str4 = this.f414902i;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            aVar.f(8, this.f414904m);
            aVar.g(9, 8, linkedList6);
            aVar.f(10, this.f414906o);
            aVar.f(11, this.f414907p);
            aVar.g(12, 8, linkedList5);
            String str5 = this.f414912r;
            if (str5 != null) {
                aVar.j(13, str5);
            }
            pb0 pb0Var = this.f414914s;
            if (pb0Var != null) {
                aVar.i(14, pb0Var.computeSize());
                this.f414914s.writeFields(aVar);
            }
            aVar.g(15, 8, linkedList4);
            pb0 pb0Var2 = this.f414918u;
            if (pb0Var2 != null) {
                aVar.i(16, pb0Var2.computeSize());
                this.f414918u.writeFields(aVar);
            }
            tb4 tb4Var = this.f414920v;
            if (tb4Var != null) {
                aVar.i(17, tb4Var.computeSize());
                this.f414920v.writeFields(aVar);
            }
            String str6 = this.f414922w;
            if (str6 != null) {
                aVar.j(18, str6);
            }
            aVar.f(19, this.f414924x);
            String str7 = this.f414927y;
            if (str7 != null) {
                aVar.j(20, str7);
            }
            String str8 = this.f414930z;
            if (str8 != null) {
                aVar.j(21, str8);
            }
            aVar.f(22, this.A);
            aVar.a(23, this.B);
            aVar.f(24, this.C);
            String str9 = this.D;
            if (str9 != null) {
                aVar.j(25, str9);
            }
            String str10 = this.E;
            if (str10 != null) {
                aVar.j(26, str10);
            }
            String str11 = this.F;
            if (str11 != null) {
                aVar.j(27, str11);
            }
            aVar.g(28, 8, linkedList3);
            String str12 = this.H;
            if (str12 != null) {
                aVar.j(29, str12);
            }
            String str13 = this.I;
            if (str13 != null) {
                aVar.j(30, str13);
            }
            String str14 = this.f414896J;
            if (str14 != null) {
                aVar.j(31, str14);
            }
            String str15 = this.K;
            if (str15 != null) {
                aVar.j(32, str15);
            }
            qi4 qi4Var = this.L;
            if (qi4Var != null) {
                aVar.i(33, qi4Var.computeSize());
                this.L.writeFields(aVar);
            }
            xu3 xu3Var = this.M;
            if (xu3Var != null) {
                aVar.i(34, xu3Var.computeSize());
                this.M.writeFields(aVar);
            }
            xu3 xu3Var2 = this.N;
            if (xu3Var2 != null) {
                aVar.i(35, xu3Var2.computeSize());
                this.N.writeFields(aVar);
            }
            String str16 = this.P;
            if (str16 != null) {
                aVar.j(36, str16);
            }
            String str17 = this.Q;
            if (str17 != null) {
                aVar.j(37, str17);
            }
            bo0 bo0Var = this.R;
            if (bo0Var != null) {
                aVar.i(38, bo0Var.computeSize());
                this.R.writeFields(aVar);
            }
            aVar.a(39, this.S);
            hy4 hy4Var = this.T;
            if (hy4Var != null) {
                aVar.i(40, hy4Var.computeSize());
                this.T.writeFields(aVar);
            }
            aVar.g(41, 8, linkedList2);
            String str18 = this.V;
            if (str18 != null) {
                aVar.j(42, str18);
            }
            String str19 = this.W;
            if (str19 != null) {
                aVar.j(43, str19);
            }
            qi4 qi4Var2 = this.X;
            if (qi4Var2 != null) {
                aVar.i(44, qi4Var2.computeSize());
                this.X.writeFields(aVar);
            }
            yv3 yv3Var = this.Y;
            if (yv3Var != null) {
                aVar.i(45, yv3Var.computeSize());
                this.Y.writeFields(aVar);
            }
            qi4 qi4Var3 = this.Z;
            if (qi4Var3 != null) {
                aVar.i(46, qi4Var3.computeSize());
                this.Z.writeFields(aVar);
            }
            qi4 qi4Var4 = this.f414908p0;
            if (qi4Var4 != null) {
                aVar.i(47, qi4Var4.computeSize());
                this.f414908p0.writeFields(aVar);
            }
            aVar.a(48, this.f414925x0);
            aVar.a(49, this.f414928y0);
            x30 x30Var = this.f414903l1;
            if (x30Var != null) {
                aVar.i(50, x30Var.computeSize());
                this.f414903l1.writeFields(aVar);
            }
            String str20 = this.f414909p1;
            if (str20 != null) {
                aVar.j(51, str20);
            }
            aVar.a(52, this.f414911q1);
            e34 e34Var = this.f414913r1;
            if (e34Var != null) {
                aVar.i(99, e34Var.computeSize());
                this.f414913r1.writeFields(aVar);
            }
            String str21 = this.f414915s1;
            if (str21 != null) {
                aVar.j(100, str21);
            }
            gy4 gy4Var = this.f414917t1;
            if (gy4Var != null) {
                aVar.i(101, gy4Var.computeSize());
                this.f414917t1.writeFields(aVar);
            }
            gy4 gy4Var2 = this.f414919u1;
            if (gy4Var2 != null) {
                aVar.i(102, gy4Var2.computeSize());
                this.f414919u1.writeFields(aVar);
            }
            aVar.g(103, 8, linkedList);
            aVar.f(104, this.f414923w1);
            gy4 gy4Var3 = this.f414926x1;
            if (gy4Var3 != null) {
                aVar.i(105, gy4Var3.computeSize());
                this.f414926x1.writeFields(aVar);
            }
            aVar.f(106, this.f414929y1);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0) + gl5.a.e(2, this.f414897d);
            String str22 = this.f414898e;
            if (str22 != null) {
                i17 += gl5.a.j(3, str22);
            }
            int iE = i17 + gl5.a.e(4, this.f414899f);
            String str23 = this.f414900g;
            if (str23 != null) {
                iE += gl5.a.j(5, str23);
            }
            String str24 = this.f414901h;
            if (str24 != null) {
                iE += gl5.a.j(6, str24);
            }
            String str25 = this.f414902i;
            if (str25 != null) {
                iE += gl5.a.j(7, str25);
            }
            int iF = iE + gl5.a.f(8, this.f414904m) + gl5.a.g(9, 8, linkedList6) + gl5.a.f(10, this.f414906o) + gl5.a.f(11, this.f414907p) + gl5.a.g(12, 8, linkedList5);
            String str26 = this.f414912r;
            if (str26 != null) {
                iF += gl5.a.j(13, str26);
            }
            pb0 pb0Var3 = this.f414914s;
            if (pb0Var3 != null) {
                iF += gl5.a.i(14, pb0Var3.computeSize());
            }
            int iG = iF + gl5.a.g(15, 8, linkedList4);
            pb0 pb0Var4 = this.f414918u;
            if (pb0Var4 != null) {
                iG += gl5.a.i(16, pb0Var4.computeSize());
            }
            tb4 tb4Var2 = this.f414920v;
            if (tb4Var2 != null) {
                iG += gl5.a.i(17, tb4Var2.computeSize());
            }
            String str27 = this.f414922w;
            if (str27 != null) {
                iG += gl5.a.j(18, str27);
            }
            int iF2 = iG + gl5.a.f(19, this.f414924x);
            String str28 = this.f414927y;
            if (str28 != null) {
                iF2 += gl5.a.j(20, str28);
            }
            String str29 = this.f414930z;
            if (str29 != null) {
                iF2 += gl5.a.j(21, str29);
            }
            int iF3 = iF2 + gl5.a.f(22, this.A) + gl5.a.a(23, this.B) + gl5.a.f(24, this.C);
            String str30 = this.D;
            if (str30 != null) {
                iF3 += gl5.a.j(25, str30);
            }
            String str31 = this.E;
            if (str31 != null) {
                iF3 += gl5.a.j(26, str31);
            }
            String str32 = this.F;
            if (str32 != null) {
                iF3 += gl5.a.j(27, str32);
            }
            int iG2 = iF3 + gl5.a.g(28, 8, linkedList3);
            String str33 = this.H;
            if (str33 != null) {
                iG2 += gl5.a.j(29, str33);
            }
            String str34 = this.I;
            if (str34 != null) {
                iG2 += gl5.a.j(30, str34);
            }
            String str35 = this.f414896J;
            if (str35 != null) {
                iG2 += gl5.a.j(31, str35);
            }
            String str36 = this.K;
            if (str36 != null) {
                iG2 += gl5.a.j(32, str36);
            }
            qi4 qi4Var5 = this.L;
            if (qi4Var5 != null) {
                iG2 += gl5.a.i(33, qi4Var5.computeSize());
            }
            xu3 xu3Var3 = this.M;
            if (xu3Var3 != null) {
                iG2 += gl5.a.i(34, xu3Var3.computeSize());
            }
            xu3 xu3Var4 = this.N;
            if (xu3Var4 != null) {
                iG2 += gl5.a.i(35, xu3Var4.computeSize());
            }
            String str37 = this.P;
            if (str37 != null) {
                iG2 += gl5.a.j(36, str37);
            }
            String str38 = this.Q;
            if (str38 != null) {
                iG2 += gl5.a.j(37, str38);
            }
            bo0 bo0Var2 = this.R;
            if (bo0Var2 != null) {
                iG2 += gl5.a.i(38, bo0Var2.computeSize());
            }
            int iA = iG2 + gl5.a.a(39, this.S);
            hy4 hy4Var2 = this.T;
            if (hy4Var2 != null) {
                iA += gl5.a.i(40, hy4Var2.computeSize());
            }
            int iG3 = iA + gl5.a.g(41, 8, linkedList2);
            String str39 = this.V;
            if (str39 != null) {
                iG3 += gl5.a.j(42, str39);
            }
            String str40 = this.W;
            if (str40 != null) {
                iG3 += gl5.a.j(43, str40);
            }
            qi4 qi4Var6 = this.X;
            if (qi4Var6 != null) {
                iG3 += gl5.a.i(44, qi4Var6.computeSize());
            }
            yv3 yv3Var2 = this.Y;
            if (yv3Var2 != null) {
                iG3 += gl5.a.i(45, yv3Var2.computeSize());
            }
            qi4 qi4Var7 = this.Z;
            if (qi4Var7 != null) {
                iG3 += gl5.a.i(46, qi4Var7.computeSize());
            }
            qi4 qi4Var8 = this.f414908p0;
            if (qi4Var8 != null) {
                iG3 += gl5.a.i(47, qi4Var8.computeSize());
            }
            int iA2 = iG3 + gl5.a.a(48, this.f414925x0) + gl5.a.a(49, this.f414928y0);
            x30 x30Var2 = this.f414903l1;
            if (x30Var2 != null) {
                iA2 += gl5.a.i(50, x30Var2.computeSize());
            }
            String str41 = this.f414909p1;
            if (str41 != null) {
                iA2 += gl5.a.j(51, str41);
            }
            int iA3 = iA2 + gl5.a.a(52, this.f414911q1);
            e34 e34Var2 = this.f414913r1;
            if (e34Var2 != null) {
                iA3 += gl5.a.i(99, e34Var2.computeSize());
            }
            String str42 = this.f414915s1;
            if (str42 != null) {
                iA3 += gl5.a.j(100, str42);
            }
            gy4 gy4Var4 = this.f414917t1;
            if (gy4Var4 != null) {
                iA3 += gl5.a.i(101, gy4Var4.computeSize());
            }
            gy4 gy4Var5 = this.f414919u1;
            if (gy4Var5 != null) {
                iA3 += gl5.a.i(102, gy4Var5.computeSize());
            }
            int iG4 = iA3 + gl5.a.g(103, 8, linkedList) + gl5.a.f(104, this.f414923w1);
            gy4 gy4Var6 = this.f414926x1;
            if (gy4Var6 != null) {
                iG4 += gl5.a.i(105, gy4Var6.computeSize());
            }
            return iG4 + gl5.a.f(106, this.f414929y1);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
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
        y45 y45Var = (y45) objArr[1];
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
                    y45Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                y45Var.f414897d = aVar3.g(iIntValue);
                return 0;
            case 3:
                y45Var.f414898e = aVar3.k(iIntValue);
                return 0;
            case 4:
                y45Var.f414899f = aVar3.g(iIntValue);
                return 0;
            case 5:
                y45Var.f414900g = aVar3.k(iIntValue);
                return 0;
            case 6:
                y45Var.f414901h = aVar3.k(iIntValue);
                return 0;
            case 7:
                y45Var.f414902i = aVar3.k(iIntValue);
                return 0;
            case 8:
                y45Var.f414904m = aVar3.g(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    pb0 pb0Var5 = new pb0();
                    if (bArr3 != null && bArr3.length > 0) {
                        pb0Var5.parseFrom(bArr3);
                    }
                    y45Var.f414905n.add(pb0Var5);
                }
                return 0;
            case 10:
                y45Var.f414906o = aVar3.g(iIntValue);
                return 0;
            case 11:
                y45Var.f414907p = aVar3.g(iIntValue);
                return 0;
            case 12:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    pb0 pb0Var6 = new pb0();
                    if (bArr4 != null && bArr4.length > 0) {
                        pb0Var6.parseFrom(bArr4);
                    }
                    y45Var.f414910q.add(pb0Var6);
                }
                return 0;
            case 13:
                y45Var.f414912r = aVar3.k(iIntValue);
                return 0;
            case 14:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    pb0 pb0Var7 = new pb0();
                    if (bArr5 != null && bArr5.length > 0) {
                        pb0Var7.parseFrom(bArr5);
                    }
                    y45Var.f414914s = pb0Var7;
                }
                return 0;
            case 15:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    pb0 pb0Var8 = new pb0();
                    if (bArr6 != null && bArr6.length > 0) {
                        pb0Var8.parseFrom(bArr6);
                    }
                    y45Var.f414916t.add(pb0Var8);
                }
                return 0;
            case 16:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i29);
                    pb0 pb0Var9 = new pb0();
                    if (bArr7 != null && bArr7.length > 0) {
                        pb0Var9.parseFrom(bArr7);
                    }
                    y45Var.f414918u = pb0Var9;
                }
                return 0;
            case 17:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ7.get(i36);
                    tb4 tb4Var3 = new tb4();
                    if (bArr8 != null && bArr8.length > 0) {
                        tb4Var3.parseFrom(bArr8);
                    }
                    y45Var.f414920v = tb4Var3;
                }
                return 0;
            case 18:
                y45Var.f414922w = aVar3.k(iIntValue);
                return 0;
            case 19:
                y45Var.f414924x = aVar3.g(iIntValue);
                return 0;
            case 20:
                y45Var.f414927y = aVar3.k(iIntValue);
                return 0;
            case 21:
                y45Var.f414930z = aVar3.k(iIntValue);
                return 0;
            case 22:
                y45Var.A = aVar3.g(iIntValue);
                return 0;
            case 23:
                y45Var.B = aVar3.c(iIntValue);
                return 0;
            case 24:
                y45Var.C = aVar3.g(iIntValue);
                return 0;
            case 25:
                y45Var.D = aVar3.k(iIntValue);
                return 0;
            case 26:
                y45Var.E = aVar3.k(iIntValue);
                return 0;
            case 27:
                y45Var.F = aVar3.k(iIntValue);
                return 0;
            case 28:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr9 = (byte[]) linkedListJ8.get(i37);
                    qi4 qi4Var9 = new qi4();
                    if (bArr9 != null && bArr9.length > 0) {
                        qi4Var9.parseFrom(bArr9);
                    }
                    y45Var.G.add(qi4Var9);
                }
                return 0;
            case 29:
                y45Var.H = aVar3.k(iIntValue);
                return 0;
            case 30:
                y45Var.I = aVar3.k(iIntValue);
                return 0;
            case 31:
                y45Var.f414896J = aVar3.k(iIntValue);
                return 0;
            case 32:
                y45Var.K = aVar3.k(iIntValue);
                return 0;
            case 33:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i38 = 0; i38 < size9; i38++) {
                    byte[] bArr10 = (byte[]) linkedListJ9.get(i38);
                    qi4 qi4Var10 = new qi4();
                    if (bArr10 != null && bArr10.length > 0) {
                        qi4Var10.parseFrom(bArr10);
                    }
                    y45Var.L = qi4Var10;
                }
                return 0;
            case 34:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i39 = 0; i39 < size10; i39++) {
                    byte[] bArr11 = (byte[]) linkedListJ10.get(i39);
                    xu3 xu3Var5 = new xu3();
                    if (bArr11 != null && bArr11.length > 0) {
                        xu3Var5.parseFrom(bArr11);
                    }
                    y45Var.M = xu3Var5;
                }
                return 0;
            case 35:
                LinkedList linkedListJ11 = aVar3.j(iIntValue);
                int size11 = linkedListJ11.size();
                for (int i46 = 0; i46 < size11; i46++) {
                    byte[] bArr12 = (byte[]) linkedListJ11.get(i46);
                    xu3 xu3Var6 = new xu3();
                    if (bArr12 != null && bArr12.length > 0) {
                        xu3Var6.parseFrom(bArr12);
                    }
                    y45Var.N = xu3Var6;
                }
                return 0;
            case 36:
                y45Var.P = aVar3.k(iIntValue);
                return 0;
            case 37:
                y45Var.Q = aVar3.k(iIntValue);
                return 0;
            case 38:
                LinkedList linkedListJ12 = aVar3.j(iIntValue);
                int size12 = linkedListJ12.size();
                for (int i47 = 0; i47 < size12; i47++) {
                    byte[] bArr13 = (byte[]) linkedListJ12.get(i47);
                    bo0 bo0Var3 = new bo0();
                    if (bArr13 != null && bArr13.length > 0) {
                        bo0Var3.parseFrom(bArr13);
                    }
                    y45Var.R = bo0Var3;
                }
                return 0;
            case 39:
                y45Var.S = aVar3.c(iIntValue);
                return 0;
            case 40:
                LinkedList linkedListJ13 = aVar3.j(iIntValue);
                int size13 = linkedListJ13.size();
                for (int i48 = 0; i48 < size13; i48++) {
                    byte[] bArr14 = (byte[]) linkedListJ13.get(i48);
                    hy4 hy4Var3 = new hy4();
                    if (bArr14 != null && bArr14.length > 0) {
                        hy4Var3.parseFrom(bArr14);
                    }
                    y45Var.T = hy4Var3;
                }
                return 0;
            case 41:
                LinkedList linkedListJ14 = aVar3.j(iIntValue);
                int size14 = linkedListJ14.size();
                for (int i49 = 0; i49 < size14; i49++) {
                    byte[] bArr15 = (byte[]) linkedListJ14.get(i49);
                    qi4 qi4Var11 = new qi4();
                    if (bArr15 != null && bArr15.length > 0) {
                        qi4Var11.parseFrom(bArr15);
                    }
                    y45Var.U.add(qi4Var11);
                }
                return 0;
            case 42:
                y45Var.V = aVar3.k(iIntValue);
                return 0;
            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
                y45Var.W = aVar3.k(iIntValue);
                return 0;
            case 44:
                LinkedList linkedListJ15 = aVar3.j(iIntValue);
                int size15 = linkedListJ15.size();
                for (int i56 = 0; i56 < size15; i56++) {
                    byte[] bArr16 = (byte[]) linkedListJ15.get(i56);
                    qi4 qi4Var12 = new qi4();
                    if (bArr16 != null && bArr16.length > 0) {
                        qi4Var12.parseFrom(bArr16);
                    }
                    y45Var.X = qi4Var12;
                }
                return 0;
            case 45:
                LinkedList linkedListJ16 = aVar3.j(iIntValue);
                int size16 = linkedListJ16.size();
                for (int i57 = 0; i57 < size16; i57++) {
                    byte[] bArr17 = (byte[]) linkedListJ16.get(i57);
                    yv3 yv3Var3 = new yv3();
                    if (bArr17 != null && bArr17.length > 0) {
                        yv3Var3.parseFrom(bArr17);
                    }
                    y45Var.Y = yv3Var3;
                }
                return 0;
            case 46:
                LinkedList linkedListJ17 = aVar3.j(iIntValue);
                int size17 = linkedListJ17.size();
                for (int i58 = 0; i58 < size17; i58++) {
                    byte[] bArr18 = (byte[]) linkedListJ17.get(i58);
                    qi4 qi4Var13 = new qi4();
                    if (bArr18 != null && bArr18.length > 0) {
                        qi4Var13.parseFrom(bArr18);
                    }
                    y45Var.Z = qi4Var13;
                }
                return 0;
            case 47:
                LinkedList linkedListJ18 = aVar3.j(iIntValue);
                int size18 = linkedListJ18.size();
                for (int i59 = 0; i59 < size18; i59++) {
                    byte[] bArr19 = (byte[]) linkedListJ18.get(i59);
                    qi4 qi4Var14 = new qi4();
                    if (bArr19 != null && bArr19.length > 0) {
                        qi4Var14.parseFrom(bArr19);
                    }
                    y45Var.f414908p0 = qi4Var14;
                }
                return 0;
            case 48:
                y45Var.f414925x0 = aVar3.c(iIntValue);
                return 0;
            case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
                y45Var.f414928y0 = aVar3.c(iIntValue);
                return 0;
            case 50:
                LinkedList linkedListJ19 = aVar3.j(iIntValue);
                int size19 = linkedListJ19.size();
                for (int i66 = 0; i66 < size19; i66++) {
                    byte[] bArr20 = (byte[]) linkedListJ19.get(i66);
                    x30 x30Var3 = new x30();
                    if (bArr20 != null && bArr20.length > 0) {
                        x30Var3.parseFrom(bArr20);
                    }
                    y45Var.f414903l1 = x30Var3;
                }
                return 0;
            case 51:
                y45Var.f414909p1 = aVar3.k(iIntValue);
                return 0;
            case 52:
                y45Var.f414911q1 = aVar3.c(iIntValue);
                return 0;
            default:
                switch (iIntValue) {
                    case 99:
                        LinkedList linkedListJ20 = aVar3.j(iIntValue);
                        int size20 = linkedListJ20.size();
                        for (int i67 = 0; i67 < size20; i67++) {
                            byte[] bArr21 = (byte[]) linkedListJ20.get(i67);
                            e34 e34Var3 = new e34();
                            if (bArr21 != null && bArr21.length > 0) {
                                e34Var3.parseFrom(bArr21);
                            }
                            y45Var.f414913r1 = e34Var3;
                        }
                        return 0;
                    case 100:
                        y45Var.f414915s1 = aVar3.k(iIntValue);
                        return 0;
                    case 101:
                        LinkedList linkedListJ21 = aVar3.j(iIntValue);
                        int size21 = linkedListJ21.size();
                        for (int i68 = 0; i68 < size21; i68++) {
                            byte[] bArr22 = (byte[]) linkedListJ21.get(i68);
                            gy4 gy4Var7 = new gy4();
                            if (bArr22 != null && bArr22.length > 0) {
                                gy4Var7.parseFrom(bArr22);
                            }
                            y45Var.f414917t1 = gy4Var7;
                        }
                        return 0;
                    case 102:
                        LinkedList linkedListJ22 = aVar3.j(iIntValue);
                        int size22 = linkedListJ22.size();
                        for (int i69 = 0; i69 < size22; i69++) {
                            byte[] bArr23 = (byte[]) linkedListJ22.get(i69);
                            gy4 gy4Var8 = new gy4();
                            if (bArr23 != null && bArr23.length > 0) {
                                gy4Var8.parseFrom(bArr23);
                            }
                            y45Var.f414919u1 = gy4Var8;
                        }
                        return 0;
                    case 103:
                        LinkedList linkedListJ23 = aVar3.j(iIntValue);
                        int size23 = linkedListJ23.size();
                        for (int i76 = 0; i76 < size23; i76++) {
                            byte[] bArr24 = (byte[]) linkedListJ23.get(i76);
                            yv3 yv3Var4 = new yv3();
                            if (bArr24 != null && bArr24.length > 0) {
                                yv3Var4.parseFrom(bArr24);
                            }
                            y45Var.f414921v1.add(yv3Var4);
                        }
                        return 0;
                    case 104:
                        y45Var.f414923w1 = aVar3.h(iIntValue);
                        return 0;
                    case 105:
                        LinkedList linkedListJ24 = aVar3.j(iIntValue);
                        int size24 = linkedListJ24.size();
                        for (int i77 = 0; i77 < size24; i77++) {
                            byte[] bArr25 = (byte[]) linkedListJ24.get(i77);
                            gy4 gy4Var9 = new gy4();
                            if (bArr25 != null && bArr25.length > 0) {
                                gy4Var9.parseFrom(bArr25);
                            }
                            y45Var.f414926x1 = gy4Var9;
                        }
                        return 0;
                    case 106:
                        y45Var.f414929y1 = aVar3.h(iIntValue);
                        return 0;
                    default:
                        return -1;
                }
        }
    }
}
