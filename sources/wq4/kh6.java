package wq4;

import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class kh6 extends df5 {
    public int A;
    public int B;
    public int C;
    public String D;
    public int E;
    public String F;
    public int G;
    public int H;
    public int I;

    /* renamed from: J */
    public String f403132J;
    public String K;
    public String L;
    public String M;
    public String N;
    public int P;
    public String Q;
    public String R;
    public String S;
    public String T;
    public int U;
    public String V;
    public String W;
    public gp3 X;
    public hp3 Y;
    public String Z;

    /* renamed from: d */
    public oh5 f403133d;

    /* renamed from: e */
    public oh5 f403134e;

    /* renamed from: f */
    public oh5 f403135f;

    /* renamed from: g */
    public int f403136g;

    /* renamed from: h */
    public int f403137h;

    /* renamed from: i */
    public int f403138i;

    /* renamed from: l1 */
    public String f403139l1;

    /* renamed from: m */
    public nh5 f403140m;

    /* renamed from: n */
    public int f403141n;

    /* renamed from: o */
    public String f403142o;

    /* renamed from: p */
    public int f403143p;

    /* renamed from: p0 */
    public int f403144p0;

    /* renamed from: p1 */
    public int f403145p1;

    /* renamed from: q */
    public int f403146q;

    /* renamed from: q1 */
    public String f403147q1;

    /* renamed from: r */
    public int f403148r;

    /* renamed from: r1 */
    public String f403149r1;

    /* renamed from: s */
    public String f403150s;

    /* renamed from: s1 */
    public String f403151s1;

    /* renamed from: t */
    public String f403152t;

    /* renamed from: t1 */
    public ep3 f403153t1;

    /* renamed from: u */
    public String f403154u;

    /* renamed from: u1 */
    public int f403155u1;

    /* renamed from: v */
    public String f403156v;

    /* renamed from: w */
    public int f403157w;

    /* renamed from: x */
    public int f403158x;

    /* renamed from: x0 */
    public int f403159x0;

    /* renamed from: y */
    public int f403160y;

    /* renamed from: y0 */
    public String f403161y0;

    /* renamed from: z */
    public String f403162z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kh6)) {
            return false;
        }
        kh6 kh6Var = (kh6) fVar;
        return oy0.f.a(this.BaseRequest, kh6Var.BaseRequest) && oy0.f.a(this.f403133d, kh6Var.f403133d) && oy0.f.a(this.f403134e, kh6Var.f403134e) && oy0.f.a(this.f403135f, kh6Var.f403135f) && oy0.f.a(Integer.valueOf(this.f403136g), Integer.valueOf(kh6Var.f403136g)) && oy0.f.a(Integer.valueOf(this.f403137h), Integer.valueOf(kh6Var.f403137h)) && oy0.f.a(Integer.valueOf(this.f403138i), Integer.valueOf(kh6Var.f403138i)) && oy0.f.a(this.f403140m, kh6Var.f403140m) && oy0.f.a(Integer.valueOf(this.f403141n), Integer.valueOf(kh6Var.f403141n)) && oy0.f.a(this.f403142o, kh6Var.f403142o) && oy0.f.a(Integer.valueOf(this.f403143p), Integer.valueOf(kh6Var.f403143p)) && oy0.f.a(Integer.valueOf(this.f403146q), Integer.valueOf(kh6Var.f403146q)) && oy0.f.a(Integer.valueOf(this.f403148r), Integer.valueOf(kh6Var.f403148r)) && oy0.f.a(this.f403150s, kh6Var.f403150s) && oy0.f.a(this.f403152t, kh6Var.f403152t) && oy0.f.a(this.f403154u, kh6Var.f403154u) && oy0.f.a(this.f403156v, kh6Var.f403156v) && oy0.f.a(Integer.valueOf(this.f403157w), Integer.valueOf(kh6Var.f403157w)) && oy0.f.a(Integer.valueOf(this.f403158x), Integer.valueOf(kh6Var.f403158x)) && oy0.f.a(Integer.valueOf(this.f403160y), Integer.valueOf(kh6Var.f403160y)) && oy0.f.a(this.f403162z, kh6Var.f403162z) && oy0.f.a(Integer.valueOf(this.A), Integer.valueOf(kh6Var.A)) && oy0.f.a(Integer.valueOf(this.B), Integer.valueOf(kh6Var.B)) && oy0.f.a(Integer.valueOf(this.C), Integer.valueOf(kh6Var.C)) && oy0.f.a(this.D, kh6Var.D) && oy0.f.a(Integer.valueOf(this.E), Integer.valueOf(kh6Var.E)) && oy0.f.a(this.F, kh6Var.F) && oy0.f.a(Integer.valueOf(this.G), Integer.valueOf(kh6Var.G)) && oy0.f.a(Integer.valueOf(this.H), Integer.valueOf(kh6Var.H)) && oy0.f.a(Integer.valueOf(this.I), Integer.valueOf(kh6Var.I)) && oy0.f.a(this.f403132J, kh6Var.f403132J) && oy0.f.a(this.K, kh6Var.K) && oy0.f.a(this.L, kh6Var.L) && oy0.f.a(this.M, kh6Var.M) && oy0.f.a(this.N, kh6Var.N) && oy0.f.a(Integer.valueOf(this.P), Integer.valueOf(kh6Var.P)) && oy0.f.a(this.Q, kh6Var.Q) && oy0.f.a(this.R, kh6Var.R) && oy0.f.a(this.S, kh6Var.S) && oy0.f.a(this.T, kh6Var.T) && oy0.f.a(Integer.valueOf(this.U), Integer.valueOf(kh6Var.U)) && oy0.f.a(this.V, kh6Var.V) && oy0.f.a(this.W, kh6Var.W) && oy0.f.a(this.X, kh6Var.X) && oy0.f.a(this.Y, kh6Var.Y) && oy0.f.a(this.Z, kh6Var.Z) && oy0.f.a(Integer.valueOf(this.f403144p0), Integer.valueOf(kh6Var.f403144p0)) && oy0.f.a(Integer.valueOf(this.f403159x0), Integer.valueOf(kh6Var.f403159x0)) && oy0.f.a(this.f403161y0, kh6Var.f403161y0) && oy0.f.a(this.f403139l1, kh6Var.f403139l1) && oy0.f.a(Integer.valueOf(this.f403145p1), Integer.valueOf(kh6Var.f403145p1)) && oy0.f.a(this.f403147q1, kh6Var.f403147q1) && oy0.f.a(this.f403149r1, kh6Var.f403149r1) && oy0.f.a(this.f403151s1, kh6Var.f403151s1) && oy0.f.a(this.f403153t1, kh6Var.f403153t1) && oy0.f.a(Integer.valueOf(this.f403155u1), Integer.valueOf(kh6Var.f403155u1));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            oh5 oh5Var = this.f403133d;
            if (oh5Var != null) {
                aVar.i(2, oh5Var.computeSize());
                this.f403133d.writeFields(aVar);
            }
            oh5 oh5Var2 = this.f403134e;
            if (oh5Var2 != null) {
                aVar.i(3, oh5Var2.computeSize());
                this.f403134e.writeFields(aVar);
            }
            oh5 oh5Var3 = this.f403135f;
            if (oh5Var3 != null) {
                aVar.i(4, oh5Var3.computeSize());
                this.f403135f.writeFields(aVar);
            }
            aVar.e(5, this.f403136g);
            aVar.e(6, this.f403137h);
            aVar.e(7, this.f403138i);
            nh5 nh5Var = this.f403140m;
            if (nh5Var != null) {
                aVar.i(8, nh5Var.computeSize());
                this.f403140m.writeFields(aVar);
            }
            aVar.e(9, this.f403141n);
            String str = this.f403142o;
            if (str != null) {
                aVar.j(10, str);
            }
            aVar.e(11, this.f403143p);
            aVar.e(12, this.f403146q);
            aVar.e(13, this.f403148r);
            String str2 = this.f403150s;
            if (str2 != null) {
                aVar.j(14, str2);
            }
            String str3 = this.f403152t;
            if (str3 != null) {
                aVar.j(15, str3);
            }
            String str4 = this.f403154u;
            if (str4 != null) {
                aVar.j(16, str4);
            }
            String str5 = this.f403156v;
            if (str5 != null) {
                aVar.j(17, str5);
            }
            aVar.e(18, this.f403157w);
            aVar.e(19, this.f403158x);
            aVar.e(20, this.f403160y);
            String str6 = this.f403162z;
            if (str6 != null) {
                aVar.j(21, str6);
            }
            aVar.e(22, this.A);
            aVar.e(23, this.B);
            aVar.e(24, this.C);
            String str7 = this.D;
            if (str7 != null) {
                aVar.j(25, str7);
            }
            aVar.e(26, this.E);
            String str8 = this.F;
            if (str8 != null) {
                aVar.j(27, str8);
            }
            aVar.e(28, this.G);
            aVar.e(29, this.H);
            aVar.e(30, this.I);
            String str9 = this.f403132J;
            if (str9 != null) {
                aVar.j(31, str9);
            }
            String str10 = this.K;
            if (str10 != null) {
                aVar.j(32, str10);
            }
            String str11 = this.L;
            if (str11 != null) {
                aVar.j(33, str11);
            }
            String str12 = this.M;
            if (str12 != null) {
                aVar.j(34, str12);
            }
            String str13 = this.N;
            if (str13 != null) {
                aVar.j(35, str13);
            }
            aVar.e(36, this.P);
            String str14 = this.Q;
            if (str14 != null) {
                aVar.j(37, str14);
            }
            String str15 = this.R;
            if (str15 != null) {
                aVar.j(38, str15);
            }
            String str16 = this.S;
            if (str16 != null) {
                aVar.j(39, str16);
            }
            String str17 = this.T;
            if (str17 != null) {
                aVar.j(40, str17);
            }
            aVar.e(41, this.U);
            String str18 = this.V;
            if (str18 != null) {
                aVar.j(42, str18);
            }
            String str19 = this.W;
            if (str19 != null) {
                aVar.j(43, str19);
            }
            gp3 gp3Var = this.X;
            if (gp3Var != null) {
                aVar.i(44, gp3Var.computeSize());
                this.X.writeFields(aVar);
            }
            hp3 hp3Var = this.Y;
            if (hp3Var != null) {
                aVar.i(45, hp3Var.computeSize());
                this.Y.writeFields(aVar);
            }
            String str20 = this.Z;
            if (str20 != null) {
                aVar.j(47, str20);
            }
            aVar.e(49, this.f403144p0);
            aVar.e(50, this.f403159x0);
            String str21 = this.f403161y0;
            if (str21 != null) {
                aVar.j(51, str21);
            }
            String str22 = this.f403139l1;
            if (str22 != null) {
                aVar.j(52, str22);
            }
            aVar.e(53, this.f403145p1);
            String str23 = this.f403147q1;
            if (str23 != null) {
                aVar.j(54, str23);
            }
            String str24 = this.f403149r1;
            if (str24 != null) {
                aVar.j(55, str24);
            }
            String str25 = this.f403151s1;
            if (str25 != null) {
                aVar.j(56, str25);
            }
            ep3 ep3Var = this.f403153t1;
            if (ep3Var != null) {
                aVar.i(57, ep3Var.computeSize());
                this.f403153t1.writeFields(aVar);
            }
            aVar.e(58, this.f403155u1);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? gl5.a.i(1, jdVar2.computeSize()) + 0 : 0;
            oh5 oh5Var4 = this.f403133d;
            if (oh5Var4 != null) {
                i17 += gl5.a.i(2, oh5Var4.computeSize());
            }
            oh5 oh5Var5 = this.f403134e;
            if (oh5Var5 != null) {
                i17 += gl5.a.i(3, oh5Var5.computeSize());
            }
            oh5 oh5Var6 = this.f403135f;
            if (oh5Var6 != null) {
                i17 += gl5.a.i(4, oh5Var6.computeSize());
            }
            int iE = i17 + gl5.a.e(5, this.f403136g) + gl5.a.e(6, this.f403137h) + gl5.a.e(7, this.f403138i);
            nh5 nh5Var2 = this.f403140m;
            if (nh5Var2 != null) {
                iE += gl5.a.i(8, nh5Var2.computeSize());
            }
            int iE2 = iE + gl5.a.e(9, this.f403141n);
            String str26 = this.f403142o;
            if (str26 != null) {
                iE2 += gl5.a.j(10, str26);
            }
            int iE3 = iE2 + gl5.a.e(11, this.f403143p) + gl5.a.e(12, this.f403146q) + gl5.a.e(13, this.f403148r);
            String str27 = this.f403150s;
            if (str27 != null) {
                iE3 += gl5.a.j(14, str27);
            }
            String str28 = this.f403152t;
            if (str28 != null) {
                iE3 += gl5.a.j(15, str28);
            }
            String str29 = this.f403154u;
            if (str29 != null) {
                iE3 += gl5.a.j(16, str29);
            }
            String str30 = this.f403156v;
            if (str30 != null) {
                iE3 += gl5.a.j(17, str30);
            }
            int iE4 = iE3 + gl5.a.e(18, this.f403157w) + gl5.a.e(19, this.f403158x) + gl5.a.e(20, this.f403160y);
            String str31 = this.f403162z;
            if (str31 != null) {
                iE4 += gl5.a.j(21, str31);
            }
            int iE5 = iE4 + gl5.a.e(22, this.A) + gl5.a.e(23, this.B) + gl5.a.e(24, this.C);
            String str32 = this.D;
            if (str32 != null) {
                iE5 += gl5.a.j(25, str32);
            }
            int iE6 = iE5 + gl5.a.e(26, this.E);
            String str33 = this.F;
            if (str33 != null) {
                iE6 += gl5.a.j(27, str33);
            }
            int iE7 = iE6 + gl5.a.e(28, this.G) + gl5.a.e(29, this.H) + gl5.a.e(30, this.I);
            String str34 = this.f403132J;
            if (str34 != null) {
                iE7 += gl5.a.j(31, str34);
            }
            String str35 = this.K;
            if (str35 != null) {
                iE7 += gl5.a.j(32, str35);
            }
            String str36 = this.L;
            if (str36 != null) {
                iE7 += gl5.a.j(33, str36);
            }
            String str37 = this.M;
            if (str37 != null) {
                iE7 += gl5.a.j(34, str37);
            }
            String str38 = this.N;
            if (str38 != null) {
                iE7 += gl5.a.j(35, str38);
            }
            int iE8 = iE7 + gl5.a.e(36, this.P);
            String str39 = this.Q;
            if (str39 != null) {
                iE8 += gl5.a.j(37, str39);
            }
            String str40 = this.R;
            if (str40 != null) {
                iE8 += gl5.a.j(38, str40);
            }
            String str41 = this.S;
            if (str41 != null) {
                iE8 += gl5.a.j(39, str41);
            }
            String str42 = this.T;
            if (str42 != null) {
                iE8 += gl5.a.j(40, str42);
            }
            int iE9 = iE8 + gl5.a.e(41, this.U);
            String str43 = this.V;
            if (str43 != null) {
                iE9 += gl5.a.j(42, str43);
            }
            String str44 = this.W;
            if (str44 != null) {
                iE9 += gl5.a.j(43, str44);
            }
            gp3 gp3Var2 = this.X;
            if (gp3Var2 != null) {
                iE9 += gl5.a.i(44, gp3Var2.computeSize());
            }
            hp3 hp3Var2 = this.Y;
            if (hp3Var2 != null) {
                iE9 += gl5.a.i(45, hp3Var2.computeSize());
            }
            String str45 = this.Z;
            if (str45 != null) {
                iE9 += gl5.a.j(47, str45);
            }
            int iE10 = iE9 + gl5.a.e(49, this.f403144p0) + gl5.a.e(50, this.f403159x0);
            String str46 = this.f403161y0;
            if (str46 != null) {
                iE10 += gl5.a.j(51, str46);
            }
            String str47 = this.f403139l1;
            if (str47 != null) {
                iE10 += gl5.a.j(52, str47);
            }
            int iE11 = iE10 + gl5.a.e(53, this.f403145p1);
            String str48 = this.f403147q1;
            if (str48 != null) {
                iE11 += gl5.a.j(54, str48);
            }
            String str49 = this.f403149r1;
            if (str49 != null) {
                iE11 += gl5.a.j(55, str49);
            }
            String str50 = this.f403151s1;
            if (str50 != null) {
                iE11 += gl5.a.j(56, str50);
            }
            ep3 ep3Var2 = this.f403153t1;
            if (ep3Var2 != null) {
                iE11 += gl5.a.i(57, ep3Var2.computeSize());
            }
            return iE11 + gl5.a.e(58, this.f403155u1);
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
        kh6 kh6Var = (kh6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr != null && bArr.length > 0) {
                        jdVar3.parseFrom(bArr);
                    }
                    kh6Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    oh5 oh5Var7 = new oh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        oh5Var7.b(bArr2);
                    }
                    kh6Var.f403133d = oh5Var7;
                }
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    oh5 oh5Var8 = new oh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        oh5Var8.b(bArr3);
                    }
                    kh6Var.f403134e = oh5Var8;
                }
                return 0;
            case 4:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    oh5 oh5Var9 = new oh5();
                    if (bArr4 != null && bArr4.length > 0) {
                        oh5Var9.b(bArr4);
                    }
                    kh6Var.f403135f = oh5Var9;
                }
                return 0;
            case 5:
                kh6Var.f403136g = aVar3.g(iIntValue);
                return 0;
            case 6:
                kh6Var.f403137h = aVar3.g(iIntValue);
                return 0;
            case 7:
                kh6Var.f403138i = aVar3.g(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    nh5 nh5Var3 = new nh5();
                    if (bArr5 != null && bArr5.length > 0) {
                        nh5Var3.b(bArr5);
                    }
                    kh6Var.f403140m = nh5Var3;
                }
                return 0;
            case 9:
                kh6Var.f403141n = aVar3.g(iIntValue);
                return 0;
            case 10:
                kh6Var.f403142o = aVar3.k(iIntValue);
                return 0;
            case 11:
                kh6Var.f403143p = aVar3.g(iIntValue);
                return 0;
            case 12:
                kh6Var.f403146q = aVar3.g(iIntValue);
                return 0;
            case 13:
                kh6Var.f403148r = aVar3.g(iIntValue);
                return 0;
            case 14:
                kh6Var.f403150s = aVar3.k(iIntValue);
                return 0;
            case 15:
                kh6Var.f403152t = aVar3.k(iIntValue);
                return 0;
            case 16:
                kh6Var.f403154u = aVar3.k(iIntValue);
                return 0;
            case 17:
                kh6Var.f403156v = aVar3.k(iIntValue);
                return 0;
            case 18:
                kh6Var.f403157w = aVar3.g(iIntValue);
                return 0;
            case 19:
                kh6Var.f403158x = aVar3.g(iIntValue);
                return 0;
            case 20:
                kh6Var.f403160y = aVar3.g(iIntValue);
                return 0;
            case 21:
                kh6Var.f403162z = aVar3.k(iIntValue);
                return 0;
            case 22:
                kh6Var.A = aVar3.g(iIntValue);
                return 0;
            case 23:
                kh6Var.B = aVar3.g(iIntValue);
                return 0;
            case 24:
                kh6Var.C = aVar3.g(iIntValue);
                return 0;
            case 25:
                kh6Var.D = aVar3.k(iIntValue);
                return 0;
            case 26:
                kh6Var.E = aVar3.g(iIntValue);
                return 0;
            case 27:
                kh6Var.F = aVar3.k(iIntValue);
                return 0;
            case 28:
                kh6Var.G = aVar3.g(iIntValue);
                return 0;
            case 29:
                kh6Var.H = aVar3.g(iIntValue);
                return 0;
            case 30:
                kh6Var.I = aVar3.g(iIntValue);
                return 0;
            case 31:
                kh6Var.f403132J = aVar3.k(iIntValue);
                return 0;
            case 32:
                kh6Var.K = aVar3.k(iIntValue);
                return 0;
            case 33:
                kh6Var.L = aVar3.k(iIntValue);
                return 0;
            case 34:
                kh6Var.M = aVar3.k(iIntValue);
                return 0;
            case 35:
                kh6Var.N = aVar3.k(iIntValue);
                return 0;
            case 36:
                kh6Var.P = aVar3.g(iIntValue);
                return 0;
            case 37:
                kh6Var.Q = aVar3.k(iIntValue);
                return 0;
            case 38:
                kh6Var.R = aVar3.k(iIntValue);
                return 0;
            case 39:
                kh6Var.S = aVar3.k(iIntValue);
                return 0;
            case 40:
                kh6Var.T = aVar3.k(iIntValue);
                return 0;
            case 41:
                kh6Var.U = aVar3.g(iIntValue);
                return 0;
            case 42:
                kh6Var.V = aVar3.k(iIntValue);
                return 0;
            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
                kh6Var.W = aVar3.k(iIntValue);
                return 0;
            case 44:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    gp3 gp3Var3 = new gp3();
                    if (bArr6 != null && bArr6.length > 0) {
                        gp3Var3.parseFrom(bArr6);
                    }
                    kh6Var.X = gp3Var3;
                }
                return 0;
            case 45:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i36);
                    hp3 hp3Var3 = new hp3();
                    if (bArr7 != null && bArr7.length > 0) {
                        hp3Var3.parseFrom(bArr7);
                    }
                    kh6Var.Y = hp3Var3;
                }
                return 0;
            case 46:
            case 48:
            default:
                return -1;
            case 47:
                kh6Var.Z = aVar3.k(iIntValue);
                return 0;
            case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
                kh6Var.f403144p0 = aVar3.g(iIntValue);
                return 0;
            case 50:
                kh6Var.f403159x0 = aVar3.g(iIntValue);
                return 0;
            case 51:
                kh6Var.f403161y0 = aVar3.k(iIntValue);
                return 0;
            case 52:
                kh6Var.f403139l1 = aVar3.k(iIntValue);
                return 0;
            case 53:
                kh6Var.f403145p1 = aVar3.g(iIntValue);
                return 0;
            case 54:
                kh6Var.f403147q1 = aVar3.k(iIntValue);
                return 0;
            case 55:
                kh6Var.f403149r1 = aVar3.k(iIntValue);
                return 0;
            case 56:
                kh6Var.f403151s1 = aVar3.k(iIntValue);
                return 0;
            case com.tencent.mm.plugin.appbrand.jsapi.pay.s1.CTRL_INDEX /* 57 */:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i37);
                    ep3 ep3Var3 = new ep3();
                    if (bArr8 != null && bArr8.length > 0) {
                        ep3Var3.parseFrom(bArr8);
                    }
                    kh6Var.f403153t1 = ep3Var3;
                }
                return 0;
            case 58:
                kh6Var.f403155u1 = aVar3.g(iIntValue);
                return 0;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            jd jdVar = this.BaseRequest;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "BaseRequest", jdVar, false);
            eVar.d(jSONObject, "ClientImgId", this.f403133d, false);
            eVar.d(jSONObject, "FromUserName", this.f403134e, false);
            eVar.d(jSONObject, "ToUserName", this.f403135f, false);
            eVar.d(jSONObject, "TotalLen", Integer.valueOf(this.f403136g), false);
            eVar.d(jSONObject, "StartPos", Integer.valueOf(this.f403137h), false);
            eVar.d(jSONObject, "DataLen", Integer.valueOf(this.f403138i), false);
            eVar.d(jSONObject, "Data", this.f403140m, false);
            eVar.d(jSONObject, "MsgType", Integer.valueOf(this.f403141n), false);
            eVar.d(jSONObject, "MsgSource", this.f403142o, false);
            eVar.d(jSONObject, "CompressType", Integer.valueOf(this.f403143p), false);
            eVar.d(jSONObject, "NetType", Integer.valueOf(this.f403146q), false);
            eVar.d(jSONObject, "PhotoFrom", Integer.valueOf(this.f403148r), false);
            eVar.d(jSONObject, "MediaId", this.f403150s, false);
            eVar.d(jSONObject, "CDNBigImgUrl", this.f403152t, false);
            eVar.d(jSONObject, "CDNMidImgUrl", this.f403154u, false);
            eVar.d(jSONObject, "AESKey", this.f403156v, false);
            eVar.d(jSONObject, "EncryVer", Integer.valueOf(this.f403157w), false);
            eVar.d(jSONObject, "CDNBigImgSize", Integer.valueOf(this.f403158x), false);
            eVar.d(jSONObject, "CDNMidImgSize", Integer.valueOf(this.f403160y), false);
            eVar.d(jSONObject, "CDNThumbImgUrl", this.f403162z, false);
            eVar.d(jSONObject, "CDNThumbImgSize", Integer.valueOf(this.A), false);
            eVar.d(jSONObject, "CDNThumbImgHeight", Integer.valueOf(this.B), false);
            eVar.d(jSONObject, "CDNThumbImgWidth", Integer.valueOf(this.C), false);
            eVar.d(jSONObject, "CDNThumbAESKey", this.D, false);
            eVar.d(jSONObject, "ReqTime", Integer.valueOf(this.E), false);
            eVar.d(jSONObject, "Md5", this.F, false);
            eVar.d(jSONObject, "CRC32", Integer.valueOf(this.G), false);
            eVar.d(jSONObject, "MsgForwardType", Integer.valueOf(this.H), false);
            eVar.d(jSONObject, "HitMd5", Integer.valueOf(this.I), false);
            eVar.d(jSONObject, "AppId", this.f403132J, false);
            eVar.d(jSONObject, "MessageAction", this.K, false);
            eVar.d(jSONObject, "MessageExt", this.L, false);
            eVar.d(jSONObject, "MediaTagName", this.M, false);
            eVar.d(jSONObject, "SendMsgTicket", this.N, false);
            eVar.d(jSONObject, "ImgType", Integer.valueOf(this.P), false);
            eVar.d(jSONObject, "ImgInfo", this.Q, false);
            eVar.d(jSONObject, "PlatformSignature", this.R, false);
            eVar.d(jSONObject, "ImgDataHash", this.S, false);
            eVar.d(jSONObject, "ImgSourceUrl", this.T, false);
            eVar.d(jSONObject, "HevcMidSize", Integer.valueOf(this.U), false);
            eVar.d(jSONObject, "RawMd5", this.V, false);
            eVar.d(jSONObject, "OriginSourceMd5", this.W, false);
            eVar.d(jSONObject, "ImgSourceInfo", this.X, false);
            eVar.d(jSONObject, "ImgWxaInfo", this.Y, false);
            eVar.d(jSONObject, "SecHashInfoBase64", this.Z, false);
            eVar.d(jSONObject, "LiveDuration", Integer.valueOf(this.f403144p0), false);
            eVar.d(jSONObject, "LiveVideoSize", Integer.valueOf(this.f403159x0), false);
            eVar.d(jSONObject, "LiveVideoMd5", this.f403161y0, false);
            eVar.d(jSONObject, "LiveVideoFileid", this.f403139l1, false);
            eVar.d(jSONObject, "LiveHDVideoSize", Integer.valueOf(this.f403145p1), false);
            eVar.d(jSONObject, "LiveHDVideoMd5", this.f403147q1, false);
            eVar.d(jSONObject, "LiveHDVideoFileid", this.f403149r1, false);
            eVar.d(jSONObject, "ExtCommonInfoXml", this.f403151s1, false);
            eVar.d(jSONObject, "ImgMpInfo", this.f403153t1, false);
            eVar.d(jSONObject, "LivePhotoStillImageTimeMs", Integer.valueOf(this.f403155u1), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
