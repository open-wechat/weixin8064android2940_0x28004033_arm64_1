package wq4;

import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.qqmusic.mediaplayer.PlayerException;
import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class cj6 extends com.tencent.mm.protobuf.f {
    public String A;
    public xn5 A1;
    public String B;
    public int B1;
    public rw3 C;
    public nh5 C1;
    public String D;
    public long D1;
    public xt4 E;
    public String F;
    public int G;
    public String H;
    public int I;

    /* renamed from: J */
    public long f396461J;
    public String K;
    public int L;
    public long M;
    public int N;
    public String P;
    public String Q;
    public String R;
    public int S;
    public int T;
    public int U;
    public int V;
    public a47 W;
    public String X;
    public String Y;
    public String Z;

    /* renamed from: d */
    public fy5 f396462d;

    /* renamed from: e */
    public String f396463e;

    /* renamed from: f */
    public String f396464f;

    /* renamed from: g */
    public String f396465g;

    /* renamed from: h */
    public int f396466h;

    /* renamed from: i */
    public int f396467i;

    /* renamed from: l1 */
    public nk4 f396468l1;

    /* renamed from: m */
    public int f396469m;

    /* renamed from: n */
    public String f396470n;

    /* renamed from: o */
    public String f396471o;

    /* renamed from: p */
    public String f396472p;

    /* renamed from: p0 */
    public long f396473p0;

    /* renamed from: p1 */
    public int f396474p1;

    /* renamed from: q */
    public int f396475q;

    /* renamed from: q1 */
    public long f396476q1;

    /* renamed from: r */
    public oh5 f396477r;

    /* renamed from: r1 */
    public long f396478r1;

    /* renamed from: s */
    public sh5 f396479s;

    /* renamed from: s1 */
    public m91 f396480s1;

    /* renamed from: t */
    public int f396481t;

    /* renamed from: t1 */
    public int f396482t1;

    /* renamed from: u */
    public int f396483u;

    /* renamed from: u1 */
    public String f396484u1;

    /* renamed from: v */
    public String f396485v;

    /* renamed from: v1 */
    public fk6 f396486v1;

    /* renamed from: w */
    public String f396487w;

    /* renamed from: w1 */
    public int f396488w1;

    /* renamed from: x */
    public String f396489x;

    /* renamed from: x0 */
    public vg5 f396490x0;

    /* renamed from: x1 */
    public String f396491x1;

    /* renamed from: y */
    public String f396492y;

    /* renamed from: y0 */
    public int f396493y0;

    /* renamed from: y1 */
    public int f396494y1;

    /* renamed from: z */
    public String f396495z;

    /* renamed from: z1 */
    public int f396496z1;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cj6)) {
            return false;
        }
        cj6 cj6Var = (cj6) fVar;
        return oy0.f.a(this.f396462d, cj6Var.f396462d) && oy0.f.a(this.f396463e, cj6Var.f396463e) && oy0.f.a(this.f396464f, cj6Var.f396464f) && oy0.f.a(this.f396465g, cj6Var.f396465g) && oy0.f.a(Integer.valueOf(this.f396466h), Integer.valueOf(cj6Var.f396466h)) && oy0.f.a(Integer.valueOf(this.f396467i), Integer.valueOf(cj6Var.f396467i)) && oy0.f.a(Integer.valueOf(this.f396469m), Integer.valueOf(cj6Var.f396469m)) && oy0.f.a(this.f396470n, cj6Var.f396470n) && oy0.f.a(this.f396471o, cj6Var.f396471o) && oy0.f.a(this.f396472p, cj6Var.f396472p) && oy0.f.a(Integer.valueOf(this.f396475q), Integer.valueOf(cj6Var.f396475q)) && oy0.f.a(this.f396477r, cj6Var.f396477r) && oy0.f.a(this.f396479s, cj6Var.f396479s) && oy0.f.a(Integer.valueOf(this.f396481t), Integer.valueOf(cj6Var.f396481t)) && oy0.f.a(Integer.valueOf(this.f396483u), Integer.valueOf(cj6Var.f396483u)) && oy0.f.a(this.f396485v, cj6Var.f396485v) && oy0.f.a(this.f396487w, cj6Var.f396487w) && oy0.f.a(this.f396489x, cj6Var.f396489x) && oy0.f.a(this.f396492y, cj6Var.f396492y) && oy0.f.a(this.f396495z, cj6Var.f396495z) && oy0.f.a(this.A, cj6Var.A) && oy0.f.a(this.B, cj6Var.B) && oy0.f.a(this.C, cj6Var.C) && oy0.f.a(this.D, cj6Var.D) && oy0.f.a(this.E, cj6Var.E) && oy0.f.a(this.F, cj6Var.F) && oy0.f.a(Integer.valueOf(this.G), Integer.valueOf(cj6Var.G)) && oy0.f.a(this.H, cj6Var.H) && oy0.f.a(Integer.valueOf(this.I), Integer.valueOf(cj6Var.I)) && oy0.f.a(Long.valueOf(this.f396461J), Long.valueOf(cj6Var.f396461J)) && oy0.f.a(this.K, cj6Var.K) && oy0.f.a(Integer.valueOf(this.L), Integer.valueOf(cj6Var.L)) && oy0.f.a(Long.valueOf(this.M), Long.valueOf(cj6Var.M)) && oy0.f.a(Integer.valueOf(this.N), Integer.valueOf(cj6Var.N)) && oy0.f.a(this.P, cj6Var.P) && oy0.f.a(this.Q, cj6Var.Q) && oy0.f.a(this.R, cj6Var.R) && oy0.f.a(Integer.valueOf(this.S), Integer.valueOf(cj6Var.S)) && oy0.f.a(Integer.valueOf(this.T), Integer.valueOf(cj6Var.T)) && oy0.f.a(Integer.valueOf(this.U), Integer.valueOf(cj6Var.U)) && oy0.f.a(Integer.valueOf(this.V), Integer.valueOf(cj6Var.V)) && oy0.f.a(this.W, cj6Var.W) && oy0.f.a(this.X, cj6Var.X) && oy0.f.a(this.Y, cj6Var.Y) && oy0.f.a(this.Z, cj6Var.Z) && oy0.f.a(Long.valueOf(this.f396473p0), Long.valueOf(cj6Var.f396473p0)) && oy0.f.a(this.f396490x0, cj6Var.f396490x0) && oy0.f.a(Integer.valueOf(this.f396493y0), Integer.valueOf(cj6Var.f396493y0)) && oy0.f.a(this.f396468l1, cj6Var.f396468l1) && oy0.f.a(Integer.valueOf(this.f396474p1), Integer.valueOf(cj6Var.f396474p1)) && oy0.f.a(Long.valueOf(this.f396476q1), Long.valueOf(cj6Var.f396476q1)) && oy0.f.a(Long.valueOf(this.f396478r1), Long.valueOf(cj6Var.f396478r1)) && oy0.f.a(this.f396480s1, cj6Var.f396480s1) && oy0.f.a(Integer.valueOf(this.f396482t1), Integer.valueOf(cj6Var.f396482t1)) && oy0.f.a(this.f396484u1, cj6Var.f396484u1) && oy0.f.a(this.f396486v1, cj6Var.f396486v1) && oy0.f.a(Integer.valueOf(this.f396488w1), Integer.valueOf(cj6Var.f396488w1)) && oy0.f.a(this.f396491x1, cj6Var.f396491x1) && oy0.f.a(Integer.valueOf(this.f396494y1), Integer.valueOf(cj6Var.f396494y1)) && oy0.f.a(Integer.valueOf(this.f396496z1), Integer.valueOf(cj6Var.f396496z1)) && oy0.f.a(this.A1, cj6Var.A1) && oy0.f.a(Integer.valueOf(this.B1), Integer.valueOf(cj6Var.B1)) && oy0.f.a(this.C1, cj6Var.C1) && oy0.f.a(Long.valueOf(this.D1), Long.valueOf(cj6Var.D1));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            fy5 fy5Var = this.f396462d;
            if (fy5Var != null) {
                aVar.i(1, fy5Var.computeSize());
                this.f396462d.writeFields(aVar);
            }
            String str = this.f396463e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f396464f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f396465g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.e(5, this.f396466h);
            aVar.e(6, this.f396467i);
            aVar.e(7, this.f396469m);
            String str4 = this.f396470n;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            String str5 = this.f396471o;
            if (str5 != null) {
                aVar.j(9, str5);
            }
            String str6 = this.f396472p;
            if (str6 != null) {
                aVar.j(10, str6);
            }
            aVar.e(11, this.f396475q);
            oh5 oh5Var = this.f396477r;
            if (oh5Var != null) {
                aVar.i(12, oh5Var.computeSize());
                this.f396477r.writeFields(aVar);
            }
            sh5 sh5Var = this.f396479s;
            if (sh5Var != null) {
                aVar.i(13, sh5Var.computeSize());
                this.f396479s.writeFields(aVar);
            }
            aVar.e(14, this.f396481t);
            aVar.e(15, this.f396483u);
            String str7 = this.f396485v;
            if (str7 != null) {
                aVar.j(16, str7);
            }
            String str8 = this.f396487w;
            if (str8 != null) {
                aVar.j(17, str8);
            }
            String str9 = this.f396489x;
            if (str9 != null) {
                aVar.j(18, str9);
            }
            String str10 = this.f396492y;
            if (str10 != null) {
                aVar.j(19, str10);
            }
            String str11 = this.f396495z;
            if (str11 != null) {
                aVar.j(20, str11);
            }
            String str12 = this.A;
            if (str12 != null) {
                aVar.j(21, str12);
            }
            String str13 = this.B;
            if (str13 != null) {
                aVar.j(22, str13);
            }
            rw3 rw3Var = this.C;
            if (rw3Var != null) {
                aVar.i(23, rw3Var.computeSize());
                this.C.writeFields(aVar);
            }
            String str14 = this.D;
            if (str14 != null) {
                aVar.j(24, str14);
            }
            xt4 xt4Var = this.E;
            if (xt4Var != null) {
                aVar.i(25, xt4Var.computeSize());
                this.E.writeFields(aVar);
            }
            String str15 = this.F;
            if (str15 != null) {
                aVar.j(26, str15);
            }
            aVar.e(27, this.G);
            String str16 = this.H;
            if (str16 != null) {
                aVar.j(28, str16);
            }
            aVar.e(29, this.I);
            aVar.h(30, this.f396461J);
            String str17 = this.K;
            if (str17 != null) {
                aVar.j(31, str17);
            }
            aVar.e(32, this.L);
            aVar.h(34, this.M);
            aVar.e(35, this.N);
            String str18 = this.P;
            if (str18 != null) {
                aVar.j(36, str18);
            }
            String str19 = this.Q;
            if (str19 != null) {
                aVar.j(37, str19);
            }
            String str20 = this.R;
            if (str20 != null) {
                aVar.j(38, str20);
            }
            aVar.e(39, this.S);
            aVar.e(44, this.T);
            aVar.e(45, this.U);
            aVar.e(46, this.V);
            a47 a47Var = this.W;
            if (a47Var != null) {
                aVar.i(47, a47Var.computeSize());
                this.W.writeFields(aVar);
            }
            String str21 = this.X;
            if (str21 != null) {
                aVar.j(49, str21);
            }
            String str22 = this.Y;
            if (str22 != null) {
                aVar.j(51, str22);
            }
            String str23 = this.Z;
            if (str23 != null) {
                aVar.j(52, str23);
            }
            aVar.h(53, this.f396473p0);
            vg5 vg5Var = this.f396490x0;
            if (vg5Var != null) {
                aVar.i(55, vg5Var.computeSize());
                this.f396490x0.writeFields(aVar);
            }
            aVar.e(56, this.f396493y0);
            nk4 nk4Var = this.f396468l1;
            if (nk4Var != null) {
                aVar.i(57, nk4Var.computeSize());
                this.f396468l1.writeFields(aVar);
            }
            aVar.e(58, this.f396474p1);
            aVar.h(59, this.f396476q1);
            aVar.h(60, this.f396478r1);
            m91 m91Var = this.f396480s1;
            if (m91Var != null) {
                aVar.i(61, m91Var.computeSize());
                this.f396480s1.writeFields(aVar);
            }
            aVar.e(62, this.f396482t1);
            String str24 = this.f396484u1;
            if (str24 != null) {
                aVar.j(63, str24);
            }
            fk6 fk6Var = this.f396486v1;
            if (fk6Var != null) {
                aVar.i(64, fk6Var.computeSize());
                this.f396486v1.writeFields(aVar);
            }
            aVar.e(65, this.f396488w1);
            String str25 = this.f396491x1;
            if (str25 != null) {
                aVar.j(66, str25);
            }
            aVar.e(67, this.f396494y1);
            aVar.e(68, this.f396496z1);
            xn5 xn5Var = this.A1;
            if (xn5Var != null) {
                aVar.i(70, xn5Var.computeSize());
                this.A1.writeFields(aVar);
            }
            aVar.e(71, this.B1);
            nh5 nh5Var = this.C1;
            if (nh5Var != null) {
                aVar.i(72, nh5Var.computeSize());
                this.C1.writeFields(aVar);
            }
            aVar.h(73, this.D1);
            return 0;
        }
        if (i16 == 1) {
            fy5 fy5Var2 = this.f396462d;
            int i17 = fy5Var2 != null ? gl5.a.i(1, fy5Var2.computeSize()) + 0 : 0;
            String str26 = this.f396463e;
            if (str26 != null) {
                i17 += gl5.a.j(2, str26);
            }
            String str27 = this.f396464f;
            if (str27 != null) {
                i17 += gl5.a.j(3, str27);
            }
            String str28 = this.f396465g;
            if (str28 != null) {
                i17 += gl5.a.j(4, str28);
            }
            int iE = i17 + gl5.a.e(5, this.f396466h) + gl5.a.e(6, this.f396467i) + gl5.a.e(7, this.f396469m);
            String str29 = this.f396470n;
            if (str29 != null) {
                iE += gl5.a.j(8, str29);
            }
            String str30 = this.f396471o;
            if (str30 != null) {
                iE += gl5.a.j(9, str30);
            }
            String str31 = this.f396472p;
            if (str31 != null) {
                iE += gl5.a.j(10, str31);
            }
            int iE2 = iE + gl5.a.e(11, this.f396475q);
            oh5 oh5Var2 = this.f396477r;
            if (oh5Var2 != null) {
                iE2 += gl5.a.i(12, oh5Var2.computeSize());
            }
            sh5 sh5Var2 = this.f396479s;
            if (sh5Var2 != null) {
                iE2 += gl5.a.i(13, sh5Var2.computeSize());
            }
            int iE3 = iE2 + gl5.a.e(14, this.f396481t) + gl5.a.e(15, this.f396483u);
            String str32 = this.f396485v;
            if (str32 != null) {
                iE3 += gl5.a.j(16, str32);
            }
            String str33 = this.f396487w;
            if (str33 != null) {
                iE3 += gl5.a.j(17, str33);
            }
            String str34 = this.f396489x;
            if (str34 != null) {
                iE3 += gl5.a.j(18, str34);
            }
            String str35 = this.f396492y;
            if (str35 != null) {
                iE3 += gl5.a.j(19, str35);
            }
            String str36 = this.f396495z;
            if (str36 != null) {
                iE3 += gl5.a.j(20, str36);
            }
            String str37 = this.A;
            if (str37 != null) {
                iE3 += gl5.a.j(21, str37);
            }
            String str38 = this.B;
            if (str38 != null) {
                iE3 += gl5.a.j(22, str38);
            }
            rw3 rw3Var2 = this.C;
            if (rw3Var2 != null) {
                iE3 += gl5.a.i(23, rw3Var2.computeSize());
            }
            String str39 = this.D;
            if (str39 != null) {
                iE3 += gl5.a.j(24, str39);
            }
            xt4 xt4Var2 = this.E;
            if (xt4Var2 != null) {
                iE3 += gl5.a.i(25, xt4Var2.computeSize());
            }
            String str40 = this.F;
            if (str40 != null) {
                iE3 += gl5.a.j(26, str40);
            }
            int iE4 = iE3 + gl5.a.e(27, this.G);
            String str41 = this.H;
            if (str41 != null) {
                iE4 += gl5.a.j(28, str41);
            }
            int iE5 = iE4 + gl5.a.e(29, this.I) + gl5.a.h(30, this.f396461J);
            String str42 = this.K;
            if (str42 != null) {
                iE5 += gl5.a.j(31, str42);
            }
            int iE6 = iE5 + gl5.a.e(32, this.L) + gl5.a.h(34, this.M) + gl5.a.e(35, this.N);
            String str43 = this.P;
            if (str43 != null) {
                iE6 += gl5.a.j(36, str43);
            }
            String str44 = this.Q;
            if (str44 != null) {
                iE6 += gl5.a.j(37, str44);
            }
            String str45 = this.R;
            if (str45 != null) {
                iE6 += gl5.a.j(38, str45);
            }
            int iE7 = iE6 + gl5.a.e(39, this.S) + gl5.a.e(44, this.T) + gl5.a.e(45, this.U) + gl5.a.e(46, this.V);
            a47 a47Var2 = this.W;
            if (a47Var2 != null) {
                iE7 += gl5.a.i(47, a47Var2.computeSize());
            }
            String str46 = this.X;
            if (str46 != null) {
                iE7 += gl5.a.j(49, str46);
            }
            String str47 = this.Y;
            if (str47 != null) {
                iE7 += gl5.a.j(51, str47);
            }
            String str48 = this.Z;
            if (str48 != null) {
                iE7 += gl5.a.j(52, str48);
            }
            int iH = iE7 + gl5.a.h(53, this.f396473p0);
            vg5 vg5Var2 = this.f396490x0;
            if (vg5Var2 != null) {
                iH += gl5.a.i(55, vg5Var2.computeSize());
            }
            int iE8 = iH + gl5.a.e(56, this.f396493y0);
            nk4 nk4Var2 = this.f396468l1;
            if (nk4Var2 != null) {
                iE8 += gl5.a.i(57, nk4Var2.computeSize());
            }
            int iE9 = iE8 + gl5.a.e(58, this.f396474p1) + gl5.a.h(59, this.f396476q1) + gl5.a.h(60, this.f396478r1);
            m91 m91Var2 = this.f396480s1;
            if (m91Var2 != null) {
                iE9 += gl5.a.i(61, m91Var2.computeSize());
            }
            int iE10 = iE9 + gl5.a.e(62, this.f396482t1);
            String str49 = this.f396484u1;
            if (str49 != null) {
                iE10 += gl5.a.j(63, str49);
            }
            fk6 fk6Var2 = this.f396486v1;
            if (fk6Var2 != null) {
                iE10 += gl5.a.i(64, fk6Var2.computeSize());
            }
            int iE11 = iE10 + gl5.a.e(65, this.f396488w1);
            String str50 = this.f396491x1;
            if (str50 != null) {
                iE11 += gl5.a.j(66, str50);
            }
            int iE12 = iE11 + gl5.a.e(67, this.f396494y1) + gl5.a.e(68, this.f396496z1);
            xn5 xn5Var2 = this.A1;
            if (xn5Var2 != null) {
                iE12 += gl5.a.i(70, xn5Var2.computeSize());
            }
            int iE13 = iE12 + gl5.a.e(71, this.B1);
            nh5 nh5Var2 = this.C1;
            if (nh5Var2 != null) {
                iE13 += gl5.a.i(72, nh5Var2.computeSize());
            }
            return iE13 + gl5.a.h(73, this.D1);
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
        cj6 cj6Var = (cj6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    fy5 fy5Var3 = new fy5();
                    if (bArr != null && bArr.length > 0) {
                        fy5Var3.parseFrom(bArr);
                    }
                    cj6Var.f396462d = fy5Var3;
                }
                return 0;
            case 2:
                cj6Var.f396463e = aVar3.k(iIntValue);
                return 0;
            case 3:
                cj6Var.f396464f = aVar3.k(iIntValue);
                return 0;
            case 4:
                cj6Var.f396465g = aVar3.k(iIntValue);
                return 0;
            case 5:
                cj6Var.f396466h = aVar3.g(iIntValue);
                return 0;
            case 6:
                cj6Var.f396467i = aVar3.g(iIntValue);
                return 0;
            case 7:
                cj6Var.f396469m = aVar3.g(iIntValue);
                return 0;
            case 8:
                cj6Var.f396470n = aVar3.k(iIntValue);
                return 0;
            case 9:
                cj6Var.f396471o = aVar3.k(iIntValue);
                return 0;
            case 10:
                cj6Var.f396472p = aVar3.k(iIntValue);
                return 0;
            case 11:
                cj6Var.f396475q = aVar3.g(iIntValue);
                return 0;
            case 12:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    oh5 oh5Var3 = new oh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        oh5Var3.b(bArr2);
                    }
                    cj6Var.f396477r = oh5Var3;
                }
                return 0;
            case 13:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    sh5 sh5Var3 = new sh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        sh5Var3.parseFrom(bArr3);
                    }
                    cj6Var.f396479s = sh5Var3;
                }
                return 0;
            case 14:
                cj6Var.f396481t = aVar3.g(iIntValue);
                return 0;
            case 15:
                cj6Var.f396483u = aVar3.g(iIntValue);
                return 0;
            case 16:
                cj6Var.f396485v = aVar3.k(iIntValue);
                return 0;
            case 17:
                cj6Var.f396487w = aVar3.k(iIntValue);
                return 0;
            case 18:
                cj6Var.f396489x = aVar3.k(iIntValue);
                return 0;
            case 19:
                cj6Var.f396492y = aVar3.k(iIntValue);
                return 0;
            case 20:
                cj6Var.f396495z = aVar3.k(iIntValue);
                return 0;
            case 21:
                cj6Var.A = aVar3.k(iIntValue);
                return 0;
            case 22:
                cj6Var.B = aVar3.k(iIntValue);
                return 0;
            case 23:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    rw3 rw3Var3 = new rw3();
                    if (bArr4 != null && bArr4.length > 0) {
                        rw3Var3.parseFrom(bArr4);
                    }
                    cj6Var.C = rw3Var3;
                }
                return 0;
            case 24:
                cj6Var.D = aVar3.k(iIntValue);
                return 0;
            case 25:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    xt4 xt4Var3 = new xt4();
                    if (bArr5 != null && bArr5.length > 0) {
                        xt4Var3.parseFrom(bArr5);
                    }
                    cj6Var.E = xt4Var3;
                }
                return 0;
            case 26:
                cj6Var.F = aVar3.k(iIntValue);
                return 0;
            case 27:
                cj6Var.G = aVar3.g(iIntValue);
                return 0;
            case 28:
                cj6Var.H = aVar3.k(iIntValue);
                return 0;
            case 29:
                cj6Var.I = aVar3.g(iIntValue);
                return 0;
            case 30:
                cj6Var.f396461J = aVar3.i(iIntValue);
                return 0;
            case 31:
                cj6Var.K = aVar3.k(iIntValue);
                return 0;
            case 32:
                cj6Var.L = aVar3.g(iIntValue);
                return 0;
            case 33:
            case 40:
            case 41:
            case 42:
            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
            case 48:
            case 50:
            case 54:
            case 69:
            default:
                return -1;
            case 34:
                cj6Var.M = aVar3.i(iIntValue);
                return 0;
            case 35:
                cj6Var.N = aVar3.g(iIntValue);
                return 0;
            case 36:
                cj6Var.P = aVar3.k(iIntValue);
                return 0;
            case 37:
                cj6Var.Q = aVar3.k(iIntValue);
                return 0;
            case 38:
                cj6Var.R = aVar3.k(iIntValue);
                return 0;
            case 39:
                cj6Var.S = aVar3.g(iIntValue);
                return 0;
            case 44:
                cj6Var.T = aVar3.g(iIntValue);
                return 0;
            case 45:
                cj6Var.U = aVar3.g(iIntValue);
                return 0;
            case 46:
                cj6Var.V = aVar3.g(iIntValue);
                return 0;
            case 47:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    a47 a47Var3 = new a47();
                    if (bArr6 != null && bArr6.length > 0) {
                        a47Var3.parseFrom(bArr6);
                    }
                    cj6Var.W = a47Var3;
                }
                return 0;
            case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
                cj6Var.X = aVar3.k(iIntValue);
                return 0;
            case 51:
                cj6Var.Y = aVar3.k(iIntValue);
                return 0;
            case 52:
                cj6Var.Z = aVar3.k(iIntValue);
                return 0;
            case 53:
                cj6Var.f396473p0 = aVar3.i(iIntValue);
                return 0;
            case 55:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i36);
                    vg5 vg5Var3 = new vg5();
                    if (bArr7 != null && bArr7.length > 0) {
                        vg5Var3.parseFrom(bArr7);
                    }
                    cj6Var.f396490x0 = vg5Var3;
                }
                return 0;
            case 56:
                cj6Var.f396493y0 = aVar3.g(iIntValue);
                return 0;
            case com.tencent.mm.plugin.appbrand.jsapi.pay.s1.CTRL_INDEX /* 57 */:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i37);
                    nk4 nk4Var3 = new nk4();
                    if (bArr8 != null && bArr8.length > 0) {
                        nk4Var3.parseFrom(bArr8);
                    }
                    cj6Var.f396468l1 = nk4Var3;
                }
                return 0;
            case 58:
                cj6Var.f396474p1 = aVar3.g(iIntValue);
                return 0;
            case com.tencent.mm.plugin.appbrand.jsapi.a9.CTRL_INDEX /* 59 */:
                cj6Var.f396476q1 = aVar3.i(iIntValue);
                return 0;
            case 60:
                cj6Var.f396478r1 = aVar3.i(iIntValue);
                return 0;
            case PlayerException.EXCEPTION_TYPE_INITLIB /* 61 */:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i38 = 0; i38 < size9; i38++) {
                    byte[] bArr9 = (byte[]) linkedListJ9.get(i38);
                    m91 m91Var3 = new m91();
                    if (bArr9 != null && bArr9.length > 0) {
                        m91Var3.parseFrom(bArr9);
                    }
                    cj6Var.f396480s1 = m91Var3;
                }
                return 0;
            case 62:
                cj6Var.f396482t1 = aVar3.g(iIntValue);
                return 0;
            case 63:
                cj6Var.f396484u1 = aVar3.k(iIntValue);
                return 0;
            case 64:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i39 = 0; i39 < size10; i39++) {
                    byte[] bArr10 = (byte[]) linkedListJ10.get(i39);
                    fk6 fk6Var3 = new fk6();
                    if (bArr10 != null && bArr10.length > 0) {
                        fk6Var3.parseFrom(bArr10);
                    }
                    cj6Var.f396486v1 = fk6Var3;
                }
                return 0;
            case 65:
                cj6Var.f396488w1 = aVar3.g(iIntValue);
                return 0;
            case 66:
                cj6Var.f396491x1 = aVar3.k(iIntValue);
                return 0;
            case 67:
                cj6Var.f396494y1 = aVar3.g(iIntValue);
                return 0;
            case 68:
                cj6Var.f396496z1 = aVar3.g(iIntValue);
                return 0;
            case 70:
                LinkedList linkedListJ11 = aVar3.j(iIntValue);
                int size11 = linkedListJ11.size();
                for (int i46 = 0; i46 < size11; i46++) {
                    byte[] bArr11 = (byte[]) linkedListJ11.get(i46);
                    xn5 xn5Var3 = new xn5();
                    if (bArr11 != null && bArr11.length > 0) {
                        xn5Var3.parseFrom(bArr11);
                    }
                    cj6Var.A1 = xn5Var3;
                }
                return 0;
            case 71:
                cj6Var.B1 = aVar3.g(iIntValue);
                return 0;
            case 72:
                LinkedList linkedListJ12 = aVar3.j(iIntValue);
                int size12 = linkedListJ12.size();
                for (int i47 = 0; i47 < size12; i47++) {
                    byte[] bArr12 = (byte[]) linkedListJ12.get(i47);
                    nh5 nh5Var3 = new nh5();
                    if (bArr12 != null && bArr12.length > 0) {
                        nh5Var3.b(bArr12);
                    }
                    cj6Var.C1 = nh5Var3;
                }
                return 0;
            case com.tencent.mm.plugin.appbrand.jsapi.share.h.CTRL_INDEX /* 73 */:
                cj6Var.D1 = aVar3.i(iIntValue);
                return 0;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            fy5 fy5Var = this.f396462d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "SnsUserInfo", fy5Var, false);
            eVar.d(jSONObject, "MyBrandList", this.f396463e, false);
            eVar.d(jSONObject, "MsgPushSound", this.f396464f, false);
            eVar.d(jSONObject, "VoipPushSound", this.f396465g, false);
            eVar.d(jSONObject, "BigChatRoomSize", Integer.valueOf(this.f396466h), false);
            eVar.d(jSONObject, "BigChatRoomQuota", Integer.valueOf(this.f396467i), false);
            eVar.d(jSONObject, "BigChatRoomInvite", Integer.valueOf(this.f396469m), false);
            eVar.d(jSONObject, "SafeMobile", this.f396470n, false);
            eVar.d(jSONObject, "BigHeadImgUrl", this.f396471o, false);
            eVar.d(jSONObject, "SmallHeadImgUrl", this.f396472p, false);
            eVar.d(jSONObject, "MainAcctType", Integer.valueOf(this.f396475q), false);
            eVar.d(jSONObject, "ExtXml", this.f396477r, false);
            eVar.d(jSONObject, "SafeDeviceList", this.f396479s, false);
            eVar.d(jSONObject, "SafeDevice", Integer.valueOf(this.f396481t), false);
            eVar.d(jSONObject, "GrayscaleFlag", Integer.valueOf(this.f396483u), false);
            eVar.d(jSONObject, "GoogleContactName", this.f396485v, false);
            eVar.d(jSONObject, "IDCardNum", this.f396487w, false);
            eVar.d(jSONObject, "RealName", this.f396489x, false);
            eVar.d(jSONObject, "RegCountry", this.f396492y, false);
            eVar.d(jSONObject, "BBPPID", this.f396495z, false);
            eVar.d(jSONObject, "BBPIN", this.A, false);
            eVar.d(jSONObject, "BBMNickName", this.B, false);
            eVar.d(jSONObject, "LinkedinContactItem", this.C, false);
            eVar.d(jSONObject, "KFInfo", this.D, false);
            eVar.d(jSONObject, "PatternLockInfo", this.E, false);
            eVar.d(jSONObject, "SecurityDeviceId", this.F, false);
            eVar.d(jSONObject, "PayWalletType", Integer.valueOf(this.G), false);
            eVar.d(jSONObject, "WeiDianInfo", this.H, false);
            eVar.d(jSONObject, "WalletRegion", Integer.valueOf(this.I), false);
            eVar.d(jSONObject, "ExtStatus", Long.valueOf(this.f396461J), false);
            eVar.d(jSONObject, "F2FPushSound", this.K, false);
            eVar.d(jSONObject, "UserStatus", Integer.valueOf(this.L), false);
            eVar.d(jSONObject, "PaySetting", Long.valueOf(this.M), false);
            eVar.d(jSONObject, "PayBindMobileTransfer", Integer.valueOf(this.N), false);
            eVar.d(jSONObject, "TextStatus", this.P, false);
            eVar.d(jSONObject, "BindXMail", this.Q, false);
            eVar.d(jSONObject, "PatSuffix", this.R, false);
            eVar.d(jSONObject, "PatSuffixVersion", Integer.valueOf(this.S), false);
            eVar.d(jSONObject, "TeenagerModeFinderSetting", Integer.valueOf(this.T), false);
            eVar.d(jSONObject, "TeenagerModeBizAcctSetting", Integer.valueOf(this.U), false);
            eVar.d(jSONObject, "TeenagerModeMiniProgramSetting", Integer.valueOf(this.V), false);
            eVar.d(jSONObject, "XAgreementInfo", this.W, false);
            eVar.d(jSONObject, "TextStatusID", this.X, false);
            eVar.d(jSONObject, "TextStatusExtInfo", this.Y, false);
            eVar.d(jSONObject, "Salt", this.Z, false);
            eVar.d(jSONObject, "FinderSetting", Long.valueOf(this.f396473p0), false);
            eVar.d(jSONObject, "RingBackSetting", this.f396490x0, false);
            eVar.d(jSONObject, "SMCryptoFlag", Integer.valueOf(this.f396493y0), false);
            eVar.d(jSONObject, "GlobalRingBackSetting", this.f396468l1, false);
            eVar.d(jSONObject, "NewcomeMsgDefaultVoiceNumber", Integer.valueOf(this.f396474p1), false);
            eVar.d(jSONObject, "DiscoveryPageCtrlFlag", Long.valueOf(this.f396476q1), false);
            eVar.d(jSONObject, "ExtStatus2", Long.valueOf(this.f396478r1), false);
            eVar.d(jSONObject, "FinderLiveAliasSync", this.f396480s1, false);
            eVar.d(jSONObject, "LiveAliasRoleType", Integer.valueOf(this.f396482t1), false);
            eVar.d(jSONObject, "IndirectMobile", this.f396484u1, false);
            eVar.d(jSONObject, "VerifyContentList", this.f396486v1, false);
            eVar.d(jSONObject, "LQTVersion", Integer.valueOf(this.f396488w1), false);
            eVar.d(jSONObject, "TranslationLanguage", this.f396491x1, false);
            eVar.d(jSONObject, "TeenagerModeEmotionSetting", Integer.valueOf(this.f396494y1), false);
            eVar.d(jSONObject, "NotificationBannerDisplayContentSetting", Integer.valueOf(this.f396496z1), false);
            eVar.d(jSONObject, "ServiceAgreementInfo", this.A1, false);
            eVar.d(jSONObject, "ApnsBannerDisplayContentSetting", Integer.valueOf(this.B1), false);
            eVar.d(jSONObject, "CareModeInfo", this.C1, false);
            eVar.d(jSONObject, "ClientGrayFlag", Long.valueOf(this.D1), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
