package wq4;

import com.tencent.mm.opensdk.constants.ConstantsAPI;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class a3 extends df5 {
    public String A;
    public String B;
    public float C;
    public float D;
    public float E;
    public int F;
    public long G;
    public long H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public int f394388J;
    public int K;
    public String L;
    public String M;
    public String N;
    public String P;
    public String Q;
    public int R;
    public int S;
    public int T;
    public String U;
    public int V;
    public String W;
    public y2 X;

    /* renamed from: d, reason: collision with root package name */
    public String f394389d;

    /* renamed from: e, reason: collision with root package name */
    public int f394390e;

    /* renamed from: f, reason: collision with root package name */
    public int f394391f;

    /* renamed from: g, reason: collision with root package name */
    public int f394392g;

    /* renamed from: h, reason: collision with root package name */
    public String f394393h;

    /* renamed from: i, reason: collision with root package name */
    public String f394394i;

    /* renamed from: m, reason: collision with root package name */
    public long f394395m;

    /* renamed from: n, reason: collision with root package name */
    public z2 f394396n;

    /* renamed from: o, reason: collision with root package name */
    public c3 f394397o;

    /* renamed from: p, reason: collision with root package name */
    public int f394398p;

    /* renamed from: q, reason: collision with root package name */
    public String f394399q;

    /* renamed from: r, reason: collision with root package name */
    public int f394400r;

    /* renamed from: s, reason: collision with root package name */
    public String f394401s;

    /* renamed from: t, reason: collision with root package name */
    public int f394402t;

    /* renamed from: u, reason: collision with root package name */
    public long f394403u;

    /* renamed from: v, reason: collision with root package name */
    public long f394404v;

    /* renamed from: w, reason: collision with root package name */
    public int f394405w;

    /* renamed from: x, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f394406x;

    /* renamed from: y, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f394407y;

    /* renamed from: z, reason: collision with root package name */
    public String f394408z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a3)) {
            return false;
        }
        a3 a3Var = (a3) fVar;
        return oy0.f.a(this.BaseRequest, a3Var.BaseRequest) && oy0.f.a(this.f394389d, a3Var.f394389d) && oy0.f.a(Integer.valueOf(this.f394390e), Integer.valueOf(a3Var.f394390e)) && oy0.f.a(Integer.valueOf(this.f394391f), Integer.valueOf(a3Var.f394391f)) && oy0.f.a(Integer.valueOf(this.f394392g), Integer.valueOf(a3Var.f394392g)) && oy0.f.a(this.f394393h, a3Var.f394393h) && oy0.f.a(this.f394394i, a3Var.f394394i) && oy0.f.a(Long.valueOf(this.f394395m), Long.valueOf(a3Var.f394395m)) && oy0.f.a(this.f394396n, a3Var.f394396n) && oy0.f.a(this.f394397o, a3Var.f394397o) && oy0.f.a(Integer.valueOf(this.f394398p), Integer.valueOf(a3Var.f394398p)) && oy0.f.a(this.f394399q, a3Var.f394399q) && oy0.f.a(Integer.valueOf(this.f394400r), Integer.valueOf(a3Var.f394400r)) && oy0.f.a(this.f394401s, a3Var.f394401s) && oy0.f.a(Integer.valueOf(this.f394402t), Integer.valueOf(a3Var.f394402t)) && oy0.f.a(Long.valueOf(this.f394403u), Long.valueOf(a3Var.f394403u)) && oy0.f.a(Long.valueOf(this.f394404v), Long.valueOf(a3Var.f394404v)) && oy0.f.a(Integer.valueOf(this.f394405w), Integer.valueOf(a3Var.f394405w)) && oy0.f.a(this.f394406x, a3Var.f394406x) && oy0.f.a(this.f394407y, a3Var.f394407y) && oy0.f.a(this.f394408z, a3Var.f394408z) && oy0.f.a(this.A, a3Var.A) && oy0.f.a(this.B, a3Var.B) && oy0.f.a(Float.valueOf(this.C), Float.valueOf(a3Var.C)) && oy0.f.a(Float.valueOf(this.D), Float.valueOf(a3Var.D)) && oy0.f.a(Float.valueOf(this.E), Float.valueOf(a3Var.E)) && oy0.f.a(Integer.valueOf(this.F), Integer.valueOf(a3Var.F)) && oy0.f.a(Long.valueOf(this.G), Long.valueOf(a3Var.G)) && oy0.f.a(Long.valueOf(this.H), Long.valueOf(a3Var.H)) && oy0.f.a(Integer.valueOf(this.I), Integer.valueOf(a3Var.I)) && oy0.f.a(Integer.valueOf(this.f394388J), Integer.valueOf(a3Var.f394388J)) && oy0.f.a(Integer.valueOf(this.K), Integer.valueOf(a3Var.K)) && oy0.f.a(this.L, a3Var.L) && oy0.f.a(this.M, a3Var.M) && oy0.f.a(this.N, a3Var.N) && oy0.f.a(this.P, a3Var.P) && oy0.f.a(this.Q, a3Var.Q) && oy0.f.a(Integer.valueOf(this.R), Integer.valueOf(a3Var.R)) && oy0.f.a(Integer.valueOf(this.S), Integer.valueOf(a3Var.S)) && oy0.f.a(Integer.valueOf(this.T), Integer.valueOf(a3Var.T)) && oy0.f.a(this.U, a3Var.U) && oy0.f.a(Integer.valueOf(this.V), Integer.valueOf(a3Var.V)) && oy0.f.a(this.W, a3Var.W) && oy0.f.a(this.X, a3Var.X);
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
            String str = this.f394389d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f394390e);
            aVar.e(4, this.f394391f);
            aVar.e(5, this.f394392g);
            String str2 = this.f394393h;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            String str3 = this.f394394i;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            aVar.h(8, this.f394395m);
            z2 z2Var = this.f394396n;
            if (z2Var != null) {
                aVar.i(9, z2Var.computeSize());
                this.f394396n.writeFields(aVar);
            }
            c3 c3Var = this.f394397o;
            if (c3Var != null) {
                aVar.i(10, c3Var.computeSize());
                this.f394397o.writeFields(aVar);
            }
            aVar.e(11, this.f394398p);
            String str4 = this.f394399q;
            if (str4 != null) {
                aVar.j(12, str4);
            }
            aVar.e(13, this.f394400r);
            String str5 = this.f394401s;
            if (str5 != null) {
                aVar.j(14, str5);
            }
            aVar.e(15, this.f394402t);
            aVar.h(16, this.f394403u);
            aVar.h(17, this.f394404v);
            aVar.e(18, this.f394405w);
            com.tencent.mm.protobuf.g gVar = this.f394406x;
            if (gVar != null) {
                aVar.b(19, gVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f394407y;
            if (gVar2 != null) {
                aVar.b(20, gVar2);
            }
            String str6 = this.f394408z;
            if (str6 != null) {
                aVar.j(21, str6);
            }
            String str7 = this.A;
            if (str7 != null) {
                aVar.j(22, str7);
            }
            String str8 = this.B;
            if (str8 != null) {
                aVar.j(23, str8);
            }
            aVar.d(24, this.C);
            aVar.d(25, this.D);
            aVar.d(26, this.E);
            aVar.e(27, this.F);
            aVar.h(28, this.G);
            aVar.h(29, this.H);
            aVar.e(30, this.I);
            aVar.e(31, this.f394388J);
            aVar.e(32, this.K);
            String str9 = this.L;
            if (str9 != null) {
                aVar.j(33, str9);
            }
            String str10 = this.M;
            if (str10 != null) {
                aVar.j(34, str10);
            }
            String str11 = this.N;
            if (str11 != null) {
                aVar.j(35, str11);
            }
            String str12 = this.P;
            if (str12 != null) {
                aVar.j(36, str12);
            }
            String str13 = this.Q;
            if (str13 != null) {
                aVar.j(37, str13);
            }
            aVar.e(38, this.R);
            aVar.e(39, this.S);
            aVar.e(40, this.T);
            String str14 = this.U;
            if (str14 != null) {
                aVar.j(41, str14);
            }
            aVar.e(42, this.V);
            String str15 = this.W;
            if (str15 != null) {
                aVar.j(43, str15);
            }
            y2 y2Var = this.X;
            if (y2Var != null) {
                aVar.i(44, y2Var.computeSize());
                this.X.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? gl5.a.i(1, jdVar2.computeSize()) + 0 : 0;
            String str16 = this.f394389d;
            if (str16 != null) {
                i17 += gl5.a.j(2, str16);
            }
            int iE = i17 + gl5.a.e(3, this.f394390e) + gl5.a.e(4, this.f394391f) + gl5.a.e(5, this.f394392g);
            String str17 = this.f394393h;
            if (str17 != null) {
                iE += gl5.a.j(6, str17);
            }
            String str18 = this.f394394i;
            if (str18 != null) {
                iE += gl5.a.j(7, str18);
            }
            int iH = iE + gl5.a.h(8, this.f394395m);
            z2 z2Var2 = this.f394396n;
            if (z2Var2 != null) {
                iH += gl5.a.i(9, z2Var2.computeSize());
            }
            c3 c3Var2 = this.f394397o;
            if (c3Var2 != null) {
                iH += gl5.a.i(10, c3Var2.computeSize());
            }
            int iE2 = iH + gl5.a.e(11, this.f394398p);
            String str19 = this.f394399q;
            if (str19 != null) {
                iE2 += gl5.a.j(12, str19);
            }
            int iE3 = iE2 + gl5.a.e(13, this.f394400r);
            String str20 = this.f394401s;
            if (str20 != null) {
                iE3 += gl5.a.j(14, str20);
            }
            int iE4 = iE3 + gl5.a.e(15, this.f394402t) + gl5.a.h(16, this.f394403u) + gl5.a.h(17, this.f394404v) + gl5.a.e(18, this.f394405w);
            com.tencent.mm.protobuf.g gVar3 = this.f394406x;
            if (gVar3 != null) {
                iE4 += gl5.a.b(19, gVar3);
            }
            com.tencent.mm.protobuf.g gVar4 = this.f394407y;
            if (gVar4 != null) {
                iE4 += gl5.a.b(20, gVar4);
            }
            String str21 = this.f394408z;
            if (str21 != null) {
                iE4 += gl5.a.j(21, str21);
            }
            String str22 = this.A;
            if (str22 != null) {
                iE4 += gl5.a.j(22, str22);
            }
            String str23 = this.B;
            if (str23 != null) {
                iE4 += gl5.a.j(23, str23);
            }
            int iD = iE4 + gl5.a.d(24, this.C) + gl5.a.d(25, this.D) + gl5.a.d(26, this.E) + gl5.a.e(27, this.F) + gl5.a.h(28, this.G) + gl5.a.h(29, this.H) + gl5.a.e(30, this.I) + gl5.a.e(31, this.f394388J) + gl5.a.e(32, this.K);
            String str24 = this.L;
            if (str24 != null) {
                iD += gl5.a.j(33, str24);
            }
            String str25 = this.M;
            if (str25 != null) {
                iD += gl5.a.j(34, str25);
            }
            String str26 = this.N;
            if (str26 != null) {
                iD += gl5.a.j(35, str26);
            }
            String str27 = this.P;
            if (str27 != null) {
                iD += gl5.a.j(36, str27);
            }
            String str28 = this.Q;
            if (str28 != null) {
                iD += gl5.a.j(37, str28);
            }
            int iE5 = iD + gl5.a.e(38, this.R) + gl5.a.e(39, this.S) + gl5.a.e(40, this.T);
            String str29 = this.U;
            if (str29 != null) {
                iE5 += gl5.a.j(41, str29);
            }
            int iE6 = iE5 + gl5.a.e(42, this.V);
            String str30 = this.W;
            if (str30 != null) {
                iE6 += gl5.a.j(43, str30);
            }
            y2 y2Var2 = this.X;
            return y2Var2 != null ? iE6 + gl5.a.i(44, y2Var2.computeSize()) : iE6;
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
        a3 a3Var = (a3) objArr[1];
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
                    a3Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                a3Var.f394389d = aVar3.k(iIntValue);
                return 0;
            case 3:
                a3Var.f394390e = aVar3.g(iIntValue);
                return 0;
            case 4:
                a3Var.f394391f = aVar3.g(iIntValue);
                return 0;
            case 5:
                a3Var.f394392g = aVar3.g(iIntValue);
                return 0;
            case 6:
                a3Var.f394393h = aVar3.k(iIntValue);
                return 0;
            case 7:
                a3Var.f394394i = aVar3.k(iIntValue);
                return 0;
            case 8:
                a3Var.f394395m = aVar3.i(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    z2 z2Var3 = new z2();
                    if (bArr2 != null && bArr2.length > 0) {
                        z2Var3.parseFrom(bArr2);
                    }
                    a3Var.f394396n = z2Var3;
                }
                return 0;
            case 10:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    c3 c3Var3 = new c3();
                    if (bArr3 != null && bArr3.length > 0) {
                        c3Var3.parseFrom(bArr3);
                    }
                    a3Var.f394397o = c3Var3;
                }
                return 0;
            case 11:
                a3Var.f394398p = aVar3.g(iIntValue);
                return 0;
            case 12:
                a3Var.f394399q = aVar3.k(iIntValue);
                return 0;
            case 13:
                a3Var.f394400r = aVar3.g(iIntValue);
                return 0;
            case 14:
                a3Var.f394401s = aVar3.k(iIntValue);
                return 0;
            case 15:
                a3Var.f394402t = aVar3.g(iIntValue);
                return 0;
            case 16:
                a3Var.f394403u = aVar3.i(iIntValue);
                return 0;
            case 17:
                a3Var.f394404v = aVar3.i(iIntValue);
                return 0;
            case 18:
                a3Var.f394405w = aVar3.g(iIntValue);
                return 0;
            case 19:
                a3Var.f394406x = aVar3.d(iIntValue);
                return 0;
            case 20:
                a3Var.f394407y = aVar3.d(iIntValue);
                return 0;
            case 21:
                a3Var.f394408z = aVar3.k(iIntValue);
                return 0;
            case 22:
                a3Var.A = aVar3.k(iIntValue);
                return 0;
            case 23:
                a3Var.B = aVar3.k(iIntValue);
                return 0;
            case 24:
                a3Var.C = aVar3.f(iIntValue);
                return 0;
            case 25:
                a3Var.D = aVar3.f(iIntValue);
                return 0;
            case 26:
                a3Var.E = aVar3.f(iIntValue);
                return 0;
            case 27:
                a3Var.F = aVar3.g(iIntValue);
                return 0;
            case 28:
                a3Var.G = aVar3.i(iIntValue);
                return 0;
            case 29:
                a3Var.H = aVar3.i(iIntValue);
                return 0;
            case 30:
                a3Var.I = aVar3.g(iIntValue);
                return 0;
            case 31:
                a3Var.f394388J = aVar3.g(iIntValue);
                return 0;
            case 32:
                a3Var.K = aVar3.g(iIntValue);
                return 0;
            case 33:
                a3Var.L = aVar3.k(iIntValue);
                return 0;
            case 34:
                a3Var.M = aVar3.k(iIntValue);
                return 0;
            case 35:
                a3Var.N = aVar3.k(iIntValue);
                return 0;
            case 36:
                a3Var.P = aVar3.k(iIntValue);
                return 0;
            case 37:
                a3Var.Q = aVar3.k(iIntValue);
                return 0;
            case 38:
                a3Var.R = aVar3.g(iIntValue);
                return 0;
            case 39:
                a3Var.S = aVar3.g(iIntValue);
                return 0;
            case 40:
                a3Var.T = aVar3.g(iIntValue);
                return 0;
            case 41:
                a3Var.U = aVar3.k(iIntValue);
                return 0;
            case 42:
                a3Var.V = aVar3.g(iIntValue);
                return 0;
            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
                a3Var.W = aVar3.k(iIntValue);
                return 0;
            case 44:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    y2 y2Var3 = new y2();
                    if (bArr4 != null && bArr4.length > 0) {
                        y2Var3.parseFrom(bArr4);
                    }
                    a3Var.X = y2Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
