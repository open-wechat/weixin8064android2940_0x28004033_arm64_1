package gf5;

import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class p60 extends com.tencent.mm.protobuf.f {
    public int A;
    public int B;
    public x5 D;
    public int E;
    public String F;
    public String G;
    public String H;
    public String I;
    public int K;
    public String L;
    public int M;
    public int N;
    public int P;
    public int Q;
    public String R;
    public String S;
    public u60 W;
    public k60 X;
    public t60 Y;
    public t60 Z;

    /* renamed from: d, reason: collision with root package name */
    public long f243271d;

    /* renamed from: e, reason: collision with root package name */
    public String f243272e;

    /* renamed from: f, reason: collision with root package name */
    public String f243273f;

    /* renamed from: g, reason: collision with root package name */
    public String f243274g;

    /* renamed from: h, reason: collision with root package name */
    public long f243275h;

    /* renamed from: i, reason: collision with root package name */
    public u4 f243276i;

    /* renamed from: m, reason: collision with root package name */
    public int f243278m;

    /* renamed from: n, reason: collision with root package name */
    public x5 f243279n;

    /* renamed from: o, reason: collision with root package name */
    public int f243280o;

    /* renamed from: p, reason: collision with root package name */
    public long f243281p;

    /* renamed from: q, reason: collision with root package name */
    public int f243283q;

    /* renamed from: r, reason: collision with root package name */
    public String f243284r;

    /* renamed from: s, reason: collision with root package name */
    public String f243285s;

    /* renamed from: t, reason: collision with root package name */
    public long f243286t;

    /* renamed from: u, reason: collision with root package name */
    public String f243287u;

    /* renamed from: v, reason: collision with root package name */
    public String f243288v;

    /* renamed from: w, reason: collision with root package name */
    public String f243289w;

    /* renamed from: x, reason: collision with root package name */
    public long f243290x;

    /* renamed from: x0, reason: collision with root package name */
    public long f243291x0;

    /* renamed from: y, reason: collision with root package name */
    public int f243292y;

    /* renamed from: y0, reason: collision with root package name */
    public int f243293y0;

    /* renamed from: z, reason: collision with root package name */
    public int f243294z;
    public final LinkedList C = new LinkedList();

    /* renamed from: J, reason: collision with root package name */
    public final LinkedList f243270J = new LinkedList();
    public final LinkedList T = new LinkedList();
    public final LinkedList U = new LinkedList();
    public final LinkedList V = new LinkedList();

    /* renamed from: p0, reason: collision with root package name */
    public final LinkedList f243282p0 = new LinkedList();

    /* renamed from: l1, reason: collision with root package name */
    public final boolean[] f243277l1 = new boolean[50];

    static {
        new p60();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public p60 parseFrom(byte[] bArr) {
        return (p60) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p60)) {
            return false;
        }
        p60 p60Var = (p60) fVar;
        return oy0.f.a(Long.valueOf(this.f243271d), Long.valueOf(p60Var.f243271d)) && oy0.f.a(this.f243272e, p60Var.f243272e) && oy0.f.a(this.f243273f, p60Var.f243273f) && oy0.f.a(this.f243274g, p60Var.f243274g) && oy0.f.a(Long.valueOf(this.f243275h), Long.valueOf(p60Var.f243275h)) && oy0.f.a(this.f243276i, p60Var.f243276i) && oy0.f.a(Integer.valueOf(this.f243278m), Integer.valueOf(p60Var.f243278m)) && oy0.f.a(this.f243279n, p60Var.f243279n) && oy0.f.a(Integer.valueOf(this.f243280o), Integer.valueOf(p60Var.f243280o)) && oy0.f.a(Long.valueOf(this.f243281p), Long.valueOf(p60Var.f243281p)) && oy0.f.a(Integer.valueOf(this.f243283q), Integer.valueOf(p60Var.f243283q)) && oy0.f.a(this.f243284r, p60Var.f243284r) && oy0.f.a(this.f243285s, p60Var.f243285s) && oy0.f.a(Long.valueOf(this.f243286t), Long.valueOf(p60Var.f243286t)) && oy0.f.a(this.f243287u, p60Var.f243287u) && oy0.f.a(this.f243288v, p60Var.f243288v) && oy0.f.a(this.f243289w, p60Var.f243289w) && oy0.f.a(Long.valueOf(this.f243290x), Long.valueOf(p60Var.f243290x)) && oy0.f.a(Integer.valueOf(this.f243292y), Integer.valueOf(p60Var.f243292y)) && oy0.f.a(Integer.valueOf(this.f243294z), Integer.valueOf(p60Var.f243294z)) && oy0.f.a(Integer.valueOf(this.A), Integer.valueOf(p60Var.A)) && oy0.f.a(Integer.valueOf(this.B), Integer.valueOf(p60Var.B)) && oy0.f.a(this.C, p60Var.C) && oy0.f.a(this.D, p60Var.D) && oy0.f.a(Integer.valueOf(this.E), Integer.valueOf(p60Var.E)) && oy0.f.a(this.F, p60Var.F) && oy0.f.a(this.G, p60Var.G) && oy0.f.a(this.H, p60Var.H) && oy0.f.a(this.I, p60Var.I) && oy0.f.a(this.f243270J, p60Var.f243270J) && oy0.f.a(Integer.valueOf(this.K), Integer.valueOf(p60Var.K)) && oy0.f.a(this.L, p60Var.L) && oy0.f.a(Integer.valueOf(this.M), Integer.valueOf(p60Var.M)) && oy0.f.a(Integer.valueOf(this.N), Integer.valueOf(p60Var.N)) && oy0.f.a(Integer.valueOf(this.P), Integer.valueOf(p60Var.P)) && oy0.f.a(Integer.valueOf(this.Q), Integer.valueOf(p60Var.Q)) && oy0.f.a(this.R, p60Var.R) && oy0.f.a(this.S, p60Var.S) && oy0.f.a(this.T, p60Var.T) && oy0.f.a(this.U, p60Var.U) && oy0.f.a(this.V, p60Var.V) && oy0.f.a(this.W, p60Var.W) && oy0.f.a(this.X, p60Var.X) && oy0.f.a(this.Y, p60Var.Y) && oy0.f.a(this.Z, p60Var.Z) && oy0.f.a(this.f243282p0, p60Var.f243282p0) && oy0.f.a(Long.valueOf(this.f243291x0), Long.valueOf(p60Var.f243291x0)) && oy0.f.a(Integer.valueOf(this.f243293y0), Integer.valueOf(p60Var.f243293y0));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new p60();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f243277l1;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f243271d);
            }
            String str = this.f243272e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            String str2 = this.f243273f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            String str3 = this.f243274g;
            if (str3 != null && zArr[4]) {
                aVar.j(4, str3);
            }
            if (zArr[5]) {
                aVar.h(5, this.f243275h);
            }
            u4 u4Var = this.f243276i;
            if (u4Var != null && zArr[6]) {
                aVar.i(6, u4Var.computeSize());
                this.f243276i.writeFields(aVar);
            }
            if (zArr[7]) {
                aVar.f(7, this.f243278m);
            }
            x5 x5Var = this.f243279n;
            if (x5Var != null && zArr[8]) {
                aVar.i(8, x5Var.computeSize());
                this.f243279n.writeFields(aVar);
            }
            if (zArr[9]) {
                aVar.f(9, this.f243280o);
            }
            if (zArr[10]) {
                aVar.h(10, this.f243281p);
            }
            if (zArr[11]) {
                aVar.f(11, this.f243283q);
            }
            String str4 = this.f243284r;
            if (str4 != null && zArr[12]) {
                aVar.j(12, str4);
            }
            String str5 = this.f243285s;
            if (str5 != null && zArr[13]) {
                aVar.j(13, str5);
            }
            if (zArr[14]) {
                aVar.h(14, this.f243286t);
            }
            String str6 = this.f243287u;
            if (str6 != null && zArr[15]) {
                aVar.j(15, str6);
            }
            String str7 = this.f243288v;
            if (str7 != null && zArr[16]) {
                aVar.j(16, str7);
            }
            String str8 = this.f243289w;
            if (str8 != null && zArr[17]) {
                aVar.j(17, str8);
            }
            if (zArr[18]) {
                aVar.h(18, this.f243290x);
            }
            if (zArr[19]) {
                aVar.f(19, this.f243292y);
            }
            if (zArr[20]) {
                aVar.f(20, this.f243294z);
            }
            if (zArr[21]) {
                aVar.f(21, this.A);
            }
            if (zArr[22]) {
                aVar.f(22, this.B);
            }
            aVar.g(23, 8, this.C);
            x5 x5Var2 = this.D;
            if (x5Var2 != null && zArr[24]) {
                aVar.i(24, x5Var2.computeSize());
                this.D.writeFields(aVar);
            }
            if (zArr[25]) {
                aVar.f(25, this.E);
            }
            String str9 = this.F;
            if (str9 != null && zArr[26]) {
                aVar.j(26, str9);
            }
            String str10 = this.G;
            if (str10 != null && zArr[27]) {
                aVar.j(27, str10);
            }
            String str11 = this.H;
            if (str11 != null && zArr[28]) {
                aVar.j(28, str11);
            }
            String str12 = this.I;
            if (str12 != null && zArr[29]) {
                aVar.j(29, str12);
            }
            aVar.g(30, 8, this.f243270J);
            if (zArr[31]) {
                aVar.f(31, this.K);
            }
            String str13 = this.L;
            if (str13 != null && zArr[32]) {
                aVar.j(32, str13);
            }
            if (zArr[33]) {
                aVar.f(33, this.M);
            }
            if (zArr[34]) {
                aVar.f(34, this.N);
            }
            if (zArr[35]) {
                aVar.f(35, this.P);
            }
            if (zArr[36]) {
                aVar.f(36, this.Q);
            }
            String str14 = this.R;
            if (str14 != null && zArr[37]) {
                aVar.j(37, str14);
            }
            String str15 = this.S;
            if (str15 != null && zArr[38]) {
                aVar.j(38, str15);
            }
            aVar.g(39, 8, this.T);
            aVar.g(40, 8, this.U);
            aVar.g(41, 8, this.V);
            u60 u60Var = this.W;
            if (u60Var != null && zArr[42]) {
                aVar.i(42, u60Var.computeSize());
                this.W.writeFields(aVar);
            }
            k60 k60Var = this.X;
            if (k60Var != null && zArr[43]) {
                aVar.i(43, k60Var.computeSize());
                this.X.writeFields(aVar);
            }
            t60 t60Var = this.Y;
            if (t60Var != null && zArr[44]) {
                aVar.i(44, t60Var.computeSize());
                this.Y.writeFields(aVar);
            }
            t60 t60Var2 = this.Z;
            if (t60Var2 != null && zArr[45]) {
                aVar.i(45, t60Var2.computeSize());
                this.Z.writeFields(aVar);
            }
            aVar.g(46, 2, this.f243282p0);
            if (zArr[48]) {
                aVar.h(48, this.f243291x0);
            }
            if (zArr[49]) {
                aVar.f(49, this.f243293y0);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? gl5.a.h(1, this.f243271d) + 0 : 0;
            String str16 = this.f243272e;
            if (str16 != null && zArr[2]) {
                iH += gl5.a.j(2, str16);
            }
            String str17 = this.f243273f;
            if (str17 != null && zArr[3]) {
                iH += gl5.a.j(3, str17);
            }
            String str18 = this.f243274g;
            if (str18 != null && zArr[4]) {
                iH += gl5.a.j(4, str18);
            }
            if (zArr[5]) {
                iH += gl5.a.h(5, this.f243275h);
            }
            u4 u4Var2 = this.f243276i;
            if (u4Var2 != null && zArr[6]) {
                iH += gl5.a.i(6, u4Var2.computeSize());
            }
            if (zArr[7]) {
                iH += gl5.a.f(7, this.f243278m);
            }
            x5 x5Var3 = this.f243279n;
            if (x5Var3 != null && zArr[8]) {
                iH += gl5.a.i(8, x5Var3.computeSize());
            }
            if (zArr[9]) {
                iH += gl5.a.f(9, this.f243280o);
            }
            if (zArr[10]) {
                iH += gl5.a.h(10, this.f243281p);
            }
            if (zArr[11]) {
                iH += gl5.a.f(11, this.f243283q);
            }
            String str19 = this.f243284r;
            if (str19 != null && zArr[12]) {
                iH += gl5.a.j(12, str19);
            }
            String str20 = this.f243285s;
            if (str20 != null && zArr[13]) {
                iH += gl5.a.j(13, str20);
            }
            if (zArr[14]) {
                iH += gl5.a.h(14, this.f243286t);
            }
            String str21 = this.f243287u;
            if (str21 != null && zArr[15]) {
                iH += gl5.a.j(15, str21);
            }
            String str22 = this.f243288v;
            if (str22 != null && zArr[16]) {
                iH += gl5.a.j(16, str22);
            }
            String str23 = this.f243289w;
            if (str23 != null && zArr[17]) {
                iH += gl5.a.j(17, str23);
            }
            if (zArr[18]) {
                iH += gl5.a.h(18, this.f243290x);
            }
            if (zArr[19]) {
                iH += gl5.a.f(19, this.f243292y);
            }
            if (zArr[20]) {
                iH += gl5.a.f(20, this.f243294z);
            }
            if (zArr[21]) {
                iH += gl5.a.f(21, this.A);
            }
            if (zArr[22]) {
                iH += gl5.a.f(22, this.B);
            }
            int iG = iH + gl5.a.g(23, 8, this.C);
            x5 x5Var4 = this.D;
            if (x5Var4 != null && zArr[24]) {
                iG += gl5.a.i(24, x5Var4.computeSize());
            }
            if (zArr[25]) {
                iG += gl5.a.f(25, this.E);
            }
            String str24 = this.F;
            if (str24 != null && zArr[26]) {
                iG += gl5.a.j(26, str24);
            }
            String str25 = this.G;
            if (str25 != null && zArr[27]) {
                iG += gl5.a.j(27, str25);
            }
            String str26 = this.H;
            if (str26 != null && zArr[28]) {
                iG += gl5.a.j(28, str26);
            }
            String str27 = this.I;
            if (str27 != null && zArr[29]) {
                iG += gl5.a.j(29, str27);
            }
            int iG2 = iG + gl5.a.g(30, 8, this.f243270J);
            if (zArr[31]) {
                iG2 += gl5.a.f(31, this.K);
            }
            String str28 = this.L;
            if (str28 != null && zArr[32]) {
                iG2 += gl5.a.j(32, str28);
            }
            if (zArr[33]) {
                iG2 += gl5.a.f(33, this.M);
            }
            if (zArr[34]) {
                iG2 += gl5.a.f(34, this.N);
            }
            if (zArr[35]) {
                iG2 += gl5.a.f(35, this.P);
            }
            if (zArr[36]) {
                iG2 += gl5.a.f(36, this.Q);
            }
            String str29 = this.R;
            if (str29 != null && zArr[37]) {
                iG2 += gl5.a.j(37, str29);
            }
            String str30 = this.S;
            if (str30 != null && zArr[38]) {
                iG2 += gl5.a.j(38, str30);
            }
            int iG3 = iG2 + gl5.a.g(39, 8, this.T) + gl5.a.g(40, 8, this.U) + gl5.a.g(41, 8, this.V);
            u60 u60Var2 = this.W;
            if (u60Var2 != null && zArr[42]) {
                iG3 += gl5.a.i(42, u60Var2.computeSize());
            }
            k60 k60Var2 = this.X;
            if (k60Var2 != null && zArr[43]) {
                iG3 += gl5.a.i(43, k60Var2.computeSize());
            }
            t60 t60Var3 = this.Y;
            if (t60Var3 != null && zArr[44]) {
                iG3 += gl5.a.i(44, t60Var3.computeSize());
            }
            t60 t60Var4 = this.Z;
            if (t60Var4 != null && zArr[45]) {
                iG3 += gl5.a.i(45, t60Var4.computeSize());
            }
            int iG4 = iG3 + gl5.a.g(46, 2, this.f243282p0);
            if (zArr[48]) {
                iG4 += gl5.a.h(48, this.f243291x0);
            }
            return zArr[49] ? iG4 + gl5.a.f(49, this.f243293y0) : iG4;
        }
        if (i16 == 2) {
            this.C.clear();
            this.f243270J.clear();
            this.T.clear();
            this.U.clear();
            this.V.clear();
            this.f243282p0.clear();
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
                this.f243271d = aVar3.i(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f243272e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f243273f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f243274g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f243275h = aVar3.i(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    u4 u4Var3 = new u4();
                    if (bArr != null && bArr.length > 0) {
                        u4Var3.parseFrom(bArr);
                    }
                    this.f243276i = u4Var3;
                }
                zArr[6] = true;
                return 0;
            case 7:
                this.f243278m = aVar3.h(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    x5 x5Var5 = new x5();
                    if (bArr2 != null && bArr2.length > 0) {
                        x5Var5.parseFrom(bArr2);
                    }
                    this.f243279n = x5Var5;
                }
                zArr[8] = true;
                return 0;
            case 9:
                this.f243280o = aVar3.h(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f243281p = aVar3.i(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f243283q = aVar3.h(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f243284r = aVar3.k(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f243285s = aVar3.k(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f243286t = aVar3.i(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f243287u = aVar3.k(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                this.f243288v = aVar3.k(iIntValue);
                zArr[16] = true;
                return 0;
            case 17:
                this.f243289w = aVar3.k(iIntValue);
                zArr[17] = true;
                return 0;
            case 18:
                this.f243290x = aVar3.i(iIntValue);
                zArr[18] = true;
                return 0;
            case 19:
                this.f243292y = aVar3.h(iIntValue);
                zArr[19] = true;
                return 0;
            case 20:
                this.f243294z = aVar3.h(iIntValue);
                zArr[20] = true;
                return 0;
            case 21:
                this.A = aVar3.h(iIntValue);
                zArr[21] = true;
                return 0;
            case 22:
                this.B = aVar3.h(iIntValue);
                zArr[22] = true;
                return 0;
            case 23:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    m60 m60Var = new m60();
                    if (bArr3 != null && bArr3.length > 0) {
                        m60Var.parseFrom(bArr3);
                    }
                    this.C.add(m60Var);
                }
                zArr[23] = true;
                return 0;
            case 24:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    x5 x5Var6 = new x5();
                    if (bArr4 != null && bArr4.length > 0) {
                        x5Var6.parseFrom(bArr4);
                    }
                    this.D = x5Var6;
                }
                zArr[24] = true;
                return 0;
            case 25:
                this.E = aVar3.h(iIntValue);
                zArr[25] = true;
                return 0;
            case 26:
                this.F = aVar3.k(iIntValue);
                zArr[26] = true;
                return 0;
            case 27:
                this.G = aVar3.k(iIntValue);
                zArr[27] = true;
                return 0;
            case 28:
                this.H = aVar3.k(iIntValue);
                zArr[28] = true;
                return 0;
            case 29:
                this.I = aVar3.k(iIntValue);
                zArr[29] = true;
                return 0;
            case 30:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    n60 n60Var = new n60();
                    if (bArr5 != null && bArr5.length > 0) {
                        n60Var.parseFrom(bArr5);
                    }
                    this.f243270J.add(n60Var);
                }
                zArr[30] = true;
                return 0;
            case 31:
                this.K = aVar3.h(iIntValue);
                zArr[31] = true;
                return 0;
            case 32:
                this.L = aVar3.k(iIntValue);
                zArr[32] = true;
                return 0;
            case 33:
                this.M = aVar3.h(iIntValue);
                zArr[33] = true;
                return 0;
            case 34:
                this.N = aVar3.h(iIntValue);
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
                this.R = aVar3.k(iIntValue);
                zArr[37] = true;
                return 0;
            case 38:
                this.S = aVar3.k(iIntValue);
                zArr[38] = true;
                return 0;
            case 39:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i28);
                    t60 t60Var5 = new t60();
                    if (bArr6 != null && bArr6.length > 0) {
                        t60Var5.parseFrom(bArr6);
                    }
                    this.T.add(t60Var5);
                }
                zArr[39] = true;
                return 0;
            case 40:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i29);
                    t60 t60Var6 = new t60();
                    if (bArr7 != null && bArr7.length > 0) {
                        t60Var6.parseFrom(bArr7);
                    }
                    this.U.add(t60Var6);
                }
                zArr[40] = true;
                return 0;
            case 41:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i36 = 0; i36 < size8; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i36);
                    t60 t60Var7 = new t60();
                    if (bArr8 != null && bArr8.length > 0) {
                        t60Var7.parseFrom(bArr8);
                    }
                    this.V.add(t60Var7);
                }
                zArr[41] = true;
                return 0;
            case 42:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i37 = 0; i37 < size9; i37++) {
                    byte[] bArr9 = (byte[]) linkedListJ9.get(i37);
                    u60 u60Var3 = new u60();
                    if (bArr9 != null && bArr9.length > 0) {
                        u60Var3.parseFrom(bArr9);
                    }
                    this.W = u60Var3;
                }
                zArr[42] = true;
                return 0;
            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i38 = 0; i38 < size10; i38++) {
                    byte[] bArr10 = (byte[]) linkedListJ10.get(i38);
                    k60 k60Var3 = new k60();
                    if (bArr10 != null && bArr10.length > 0) {
                        k60Var3.parseFrom(bArr10);
                    }
                    this.X = k60Var3;
                }
                zArr[43] = true;
                return 0;
            case 44:
                LinkedList linkedListJ11 = aVar3.j(iIntValue);
                int size11 = linkedListJ11.size();
                for (int i39 = 0; i39 < size11; i39++) {
                    byte[] bArr11 = (byte[]) linkedListJ11.get(i39);
                    t60 t60Var8 = new t60();
                    if (bArr11 != null && bArr11.length > 0) {
                        t60Var8.parseFrom(bArr11);
                    }
                    this.Y = t60Var8;
                }
                zArr[44] = true;
                return 0;
            case 45:
                LinkedList linkedListJ12 = aVar3.j(iIntValue);
                int size12 = linkedListJ12.size();
                for (int i46 = 0; i46 < size12; i46++) {
                    byte[] bArr12 = (byte[]) linkedListJ12.get(i46);
                    t60 t60Var9 = new t60();
                    if (bArr12 != null && bArr12.length > 0) {
                        t60Var9.parseFrom(bArr12);
                    }
                    this.Z = t60Var9;
                }
                zArr[45] = true;
                return 0;
            case 46:
                this.f243282p0.add(Integer.valueOf(aVar3.h(iIntValue)));
                zArr[46] = true;
                return 0;
            case 47:
            default:
                return -1;
            case 48:
                this.f243291x0 = aVar3.i(iIntValue);
                zArr[48] = true;
                return 0;
            case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
                this.f243293y0 = aVar3.h(iIntValue);
                zArr[49] = true;
                return 0;
        }
    }
}
