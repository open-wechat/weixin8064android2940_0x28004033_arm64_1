package e64;

import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.plugin.appbrand.jsapi.a9;
import com.tencent.qqmusic.mediaplayer.PlayerException;
import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class h2 extends com.tencent.mm.protobuf.f {
    public long A;
    public String A1;
    public long B;
    public int B1;
    public long C;
    public String C1;
    public long D;
    public int D1;
    public long E;
    public String E1;
    public long F;
    public long F1;
    public long G;
    public long H;
    public long I;

    /* renamed from: J, reason: collision with root package name */
    public int f219123J;
    public long K;
    public long L;
    public long M;
    public String N;
    public long P;
    public int Q;
    public int R;
    public int S;
    public String T;
    public int U;
    public int V;
    public String W;
    public String X;
    public String Y;
    public String Z;

    /* renamed from: d, reason: collision with root package name */
    public String f219124d;

    /* renamed from: e, reason: collision with root package name */
    public int f219125e;

    /* renamed from: f, reason: collision with root package name */
    public int f219126f;

    /* renamed from: g, reason: collision with root package name */
    public long f219127g;

    /* renamed from: h, reason: collision with root package name */
    public long f219128h;

    /* renamed from: l1, reason: collision with root package name */
    public int f219130l1;

    /* renamed from: m, reason: collision with root package name */
    public String f219131m;

    /* renamed from: n, reason: collision with root package name */
    public String f219132n;

    /* renamed from: o, reason: collision with root package name */
    public long f219133o;

    /* renamed from: p, reason: collision with root package name */
    public long f219134p;

    /* renamed from: p0, reason: collision with root package name */
    public long f219135p0;

    /* renamed from: p1, reason: collision with root package name */
    public int f219136p1;

    /* renamed from: q, reason: collision with root package name */
    public long f219137q;

    /* renamed from: q1, reason: collision with root package name */
    public int f219138q1;

    /* renamed from: r, reason: collision with root package name */
    public long f219139r;

    /* renamed from: r1, reason: collision with root package name */
    public int f219140r1;

    /* renamed from: s, reason: collision with root package name */
    public long f219141s;

    /* renamed from: s1, reason: collision with root package name */
    public int f219142s1;

    /* renamed from: t, reason: collision with root package name */
    public String f219143t;

    /* renamed from: t1, reason: collision with root package name */
    public int f219144t1;

    /* renamed from: u, reason: collision with root package name */
    public String f219145u;

    /* renamed from: u1, reason: collision with root package name */
    public String f219146u1;

    /* renamed from: v, reason: collision with root package name */
    public String f219147v;

    /* renamed from: v1, reason: collision with root package name */
    public String f219148v1;

    /* renamed from: w, reason: collision with root package name */
    public String f219149w;

    /* renamed from: w1, reason: collision with root package name */
    public String f219150w1;

    /* renamed from: x, reason: collision with root package name */
    public long f219151x;

    /* renamed from: x0, reason: collision with root package name */
    public long f219152x0;

    /* renamed from: x1, reason: collision with root package name */
    public long f219153x1;

    /* renamed from: y, reason: collision with root package name */
    public long f219154y;

    /* renamed from: y0, reason: collision with root package name */
    public String f219155y0;

    /* renamed from: y1, reason: collision with root package name */
    public long f219156y1;

    /* renamed from: z, reason: collision with root package name */
    public long f219157z;

    /* renamed from: z1, reason: collision with root package name */
    public long f219158z1;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f219129i = new LinkedList();
    public LinkedList G1 = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h2)) {
            return false;
        }
        h2 h2Var = (h2) fVar;
        return oy0.f.a(this.f219124d, h2Var.f219124d) && oy0.f.a(Integer.valueOf(this.f219125e), Integer.valueOf(h2Var.f219125e)) && oy0.f.a(Integer.valueOf(this.f219126f), Integer.valueOf(h2Var.f219126f)) && oy0.f.a(Long.valueOf(this.f219127g), Long.valueOf(h2Var.f219127g)) && oy0.f.a(Long.valueOf(this.f219128h), Long.valueOf(h2Var.f219128h)) && oy0.f.a(this.f219129i, h2Var.f219129i) && oy0.f.a(this.f219131m, h2Var.f219131m) && oy0.f.a(this.f219132n, h2Var.f219132n) && oy0.f.a(Long.valueOf(this.f219133o), Long.valueOf(h2Var.f219133o)) && oy0.f.a(Long.valueOf(this.f219134p), Long.valueOf(h2Var.f219134p)) && oy0.f.a(Long.valueOf(this.f219137q), Long.valueOf(h2Var.f219137q)) && oy0.f.a(Long.valueOf(this.f219139r), Long.valueOf(h2Var.f219139r)) && oy0.f.a(Long.valueOf(this.f219141s), Long.valueOf(h2Var.f219141s)) && oy0.f.a(this.f219143t, h2Var.f219143t) && oy0.f.a(this.f219145u, h2Var.f219145u) && oy0.f.a(this.f219147v, h2Var.f219147v) && oy0.f.a(this.f219149w, h2Var.f219149w) && oy0.f.a(Long.valueOf(this.f219151x), Long.valueOf(h2Var.f219151x)) && oy0.f.a(Long.valueOf(this.f219154y), Long.valueOf(h2Var.f219154y)) && oy0.f.a(Long.valueOf(this.f219157z), Long.valueOf(h2Var.f219157z)) && oy0.f.a(Long.valueOf(this.A), Long.valueOf(h2Var.A)) && oy0.f.a(Long.valueOf(this.B), Long.valueOf(h2Var.B)) && oy0.f.a(Long.valueOf(this.C), Long.valueOf(h2Var.C)) && oy0.f.a(Long.valueOf(this.D), Long.valueOf(h2Var.D)) && oy0.f.a(Long.valueOf(this.E), Long.valueOf(h2Var.E)) && oy0.f.a(Long.valueOf(this.F), Long.valueOf(h2Var.F)) && oy0.f.a(Long.valueOf(this.G), Long.valueOf(h2Var.G)) && oy0.f.a(Long.valueOf(this.H), Long.valueOf(h2Var.H)) && oy0.f.a(Long.valueOf(this.I), Long.valueOf(h2Var.I)) && oy0.f.a(Integer.valueOf(this.f219123J), Integer.valueOf(h2Var.f219123J)) && oy0.f.a(Long.valueOf(this.K), Long.valueOf(h2Var.K)) && oy0.f.a(Long.valueOf(this.L), Long.valueOf(h2Var.L)) && oy0.f.a(Long.valueOf(this.M), Long.valueOf(h2Var.M)) && oy0.f.a(this.N, h2Var.N) && oy0.f.a(Long.valueOf(this.P), Long.valueOf(h2Var.P)) && oy0.f.a(Integer.valueOf(this.Q), Integer.valueOf(h2Var.Q)) && oy0.f.a(Integer.valueOf(this.R), Integer.valueOf(h2Var.R)) && oy0.f.a(Integer.valueOf(this.S), Integer.valueOf(h2Var.S)) && oy0.f.a(this.T, h2Var.T) && oy0.f.a(Integer.valueOf(this.U), Integer.valueOf(h2Var.U)) && oy0.f.a(Integer.valueOf(this.V), Integer.valueOf(h2Var.V)) && oy0.f.a(this.W, h2Var.W) && oy0.f.a(this.X, h2Var.X) && oy0.f.a(this.Y, h2Var.Y) && oy0.f.a(this.Z, h2Var.Z) && oy0.f.a(Long.valueOf(this.f219135p0), Long.valueOf(h2Var.f219135p0)) && oy0.f.a(Long.valueOf(this.f219152x0), Long.valueOf(h2Var.f219152x0)) && oy0.f.a(this.f219155y0, h2Var.f219155y0) && oy0.f.a(Integer.valueOf(this.f219130l1), Integer.valueOf(h2Var.f219130l1)) && oy0.f.a(Integer.valueOf(this.f219136p1), Integer.valueOf(h2Var.f219136p1)) && oy0.f.a(Integer.valueOf(this.f219138q1), Integer.valueOf(h2Var.f219138q1)) && oy0.f.a(Integer.valueOf(this.f219140r1), Integer.valueOf(h2Var.f219140r1)) && oy0.f.a(Integer.valueOf(this.f219142s1), Integer.valueOf(h2Var.f219142s1)) && oy0.f.a(Integer.valueOf(this.f219144t1), Integer.valueOf(h2Var.f219144t1)) && oy0.f.a(this.f219146u1, h2Var.f219146u1) && oy0.f.a(this.f219148v1, h2Var.f219148v1) && oy0.f.a(this.f219150w1, h2Var.f219150w1) && oy0.f.a(Long.valueOf(this.f219153x1), Long.valueOf(h2Var.f219153x1)) && oy0.f.a(Long.valueOf(this.f219156y1), Long.valueOf(h2Var.f219156y1)) && oy0.f.a(Long.valueOf(this.f219158z1), Long.valueOf(h2Var.f219158z1)) && oy0.f.a(this.A1, h2Var.A1) && oy0.f.a(Integer.valueOf(this.B1), Integer.valueOf(h2Var.B1)) && oy0.f.a(this.C1, h2Var.C1) && oy0.f.a(Integer.valueOf(this.D1), Integer.valueOf(h2Var.D1)) && oy0.f.a(this.E1, h2Var.E1) && oy0.f.a(Long.valueOf(this.F1), Long.valueOf(h2Var.F1)) && oy0.f.a(this.G1, h2Var.G1);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f219129i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f219124d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f219125e);
            aVar.e(3, this.f219126f);
            aVar.h(4, this.f219127g);
            aVar.h(5, this.f219128h);
            aVar.g(6, 1, linkedList);
            String str2 = this.f219131m;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            String str3 = this.f219132n;
            if (str3 != null) {
                aVar.j(8, str3);
            }
            aVar.h(9, this.f219133o);
            aVar.h(10, this.f219134p);
            aVar.h(11, this.f219137q);
            aVar.h(12, this.f219139r);
            aVar.h(13, this.f219141s);
            String str4 = this.f219143t;
            if (str4 != null) {
                aVar.j(14, str4);
            }
            String str5 = this.f219145u;
            if (str5 != null) {
                aVar.j(15, str5);
            }
            String str6 = this.f219147v;
            if (str6 != null) {
                aVar.j(16, str6);
            }
            String str7 = this.f219149w;
            if (str7 != null) {
                aVar.j(17, str7);
            }
            aVar.h(18, this.f219151x);
            aVar.h(19, this.f219154y);
            aVar.h(20, this.f219157z);
            aVar.h(21, this.A);
            aVar.h(22, this.B);
            aVar.h(23, this.C);
            aVar.h(24, this.D);
            aVar.h(25, this.E);
            aVar.h(26, this.F);
            aVar.h(27, this.G);
            aVar.h(28, this.H);
            aVar.h(29, this.I);
            aVar.e(30, this.f219123J);
            aVar.h(31, this.K);
            aVar.h(32, this.L);
            aVar.h(33, this.M);
            String str8 = this.N;
            if (str8 != null) {
                aVar.j(34, str8);
            }
            aVar.h(35, this.P);
            aVar.e(36, this.Q);
            aVar.e(37, this.R);
            aVar.e(38, this.S);
            String str9 = this.T;
            if (str9 != null) {
                aVar.j(39, str9);
            }
            aVar.e(40, this.U);
            aVar.e(41, this.V);
            String str10 = this.W;
            if (str10 != null) {
                aVar.j(42, str10);
            }
            String str11 = this.X;
            if (str11 != null) {
                aVar.j(43, str11);
            }
            String str12 = this.Y;
            if (str12 != null) {
                aVar.j(44, str12);
            }
            String str13 = this.Z;
            if (str13 != null) {
                aVar.j(45, str13);
            }
            aVar.h(46, this.f219135p0);
            aVar.h(47, this.f219152x0);
            String str14 = this.f219155y0;
            if (str14 != null) {
                aVar.j(48, str14);
            }
            aVar.e(49, this.f219130l1);
            aVar.e(50, this.f219136p1);
            aVar.e(51, this.f219138q1);
            aVar.e(52, this.f219140r1);
            aVar.e(53, this.f219142s1);
            aVar.e(54, this.f219144t1);
            String str15 = this.f219146u1;
            if (str15 != null) {
                aVar.j(55, str15);
            }
            String str16 = this.f219148v1;
            if (str16 != null) {
                aVar.j(56, str16);
            }
            String str17 = this.f219150w1;
            if (str17 != null) {
                aVar.j(57, str17);
            }
            aVar.h(58, this.f219153x1);
            aVar.h(59, this.f219156y1);
            aVar.h(60, this.f219158z1);
            String str18 = this.A1;
            if (str18 != null) {
                aVar.j(61, str18);
            }
            aVar.e(62, this.B1);
            String str19 = this.C1;
            if (str19 != null) {
                aVar.j(63, str19);
            }
            aVar.e(64, this.D1);
            String str20 = this.E1;
            if (str20 != null) {
                aVar.j(65, str20);
            }
            aVar.h(66, this.F1);
            aVar.g(67, 1, this.G1);
            return 0;
        }
        if (i16 == 1) {
            String str21 = this.f219124d;
            int iJ = (str21 != null ? gl5.a.j(1, str21) + 0 : 0) + gl5.a.e(2, this.f219125e) + gl5.a.e(3, this.f219126f) + gl5.a.h(4, this.f219127g) + gl5.a.h(5, this.f219128h) + gl5.a.g(6, 1, linkedList);
            String str22 = this.f219131m;
            if (str22 != null) {
                iJ += gl5.a.j(7, str22);
            }
            String str23 = this.f219132n;
            if (str23 != null) {
                iJ += gl5.a.j(8, str23);
            }
            int iH = iJ + gl5.a.h(9, this.f219133o) + gl5.a.h(10, this.f219134p) + gl5.a.h(11, this.f219137q) + gl5.a.h(12, this.f219139r) + gl5.a.h(13, this.f219141s);
            String str24 = this.f219143t;
            if (str24 != null) {
                iH += gl5.a.j(14, str24);
            }
            String str25 = this.f219145u;
            if (str25 != null) {
                iH += gl5.a.j(15, str25);
            }
            String str26 = this.f219147v;
            if (str26 != null) {
                iH += gl5.a.j(16, str26);
            }
            String str27 = this.f219149w;
            if (str27 != null) {
                iH += gl5.a.j(17, str27);
            }
            int iH2 = iH + gl5.a.h(18, this.f219151x) + gl5.a.h(19, this.f219154y) + gl5.a.h(20, this.f219157z) + gl5.a.h(21, this.A) + gl5.a.h(22, this.B) + gl5.a.h(23, this.C) + gl5.a.h(24, this.D) + gl5.a.h(25, this.E) + gl5.a.h(26, this.F) + gl5.a.h(27, this.G) + gl5.a.h(28, this.H) + gl5.a.h(29, this.I) + gl5.a.e(30, this.f219123J) + gl5.a.h(31, this.K) + gl5.a.h(32, this.L) + gl5.a.h(33, this.M);
            String str28 = this.N;
            if (str28 != null) {
                iH2 += gl5.a.j(34, str28);
            }
            int iH3 = iH2 + gl5.a.h(35, this.P) + gl5.a.e(36, this.Q) + gl5.a.e(37, this.R) + gl5.a.e(38, this.S);
            String str29 = this.T;
            if (str29 != null) {
                iH3 += gl5.a.j(39, str29);
            }
            int iE = iH3 + gl5.a.e(40, this.U) + gl5.a.e(41, this.V);
            String str30 = this.W;
            if (str30 != null) {
                iE += gl5.a.j(42, str30);
            }
            String str31 = this.X;
            if (str31 != null) {
                iE += gl5.a.j(43, str31);
            }
            String str32 = this.Y;
            if (str32 != null) {
                iE += gl5.a.j(44, str32);
            }
            String str33 = this.Z;
            if (str33 != null) {
                iE += gl5.a.j(45, str33);
            }
            int iH4 = iE + gl5.a.h(46, this.f219135p0) + gl5.a.h(47, this.f219152x0);
            String str34 = this.f219155y0;
            if (str34 != null) {
                iH4 += gl5.a.j(48, str34);
            }
            int iE2 = iH4 + gl5.a.e(49, this.f219130l1) + gl5.a.e(50, this.f219136p1) + gl5.a.e(51, this.f219138q1) + gl5.a.e(52, this.f219140r1) + gl5.a.e(53, this.f219142s1) + gl5.a.e(54, this.f219144t1);
            String str35 = this.f219146u1;
            if (str35 != null) {
                iE2 += gl5.a.j(55, str35);
            }
            String str36 = this.f219148v1;
            if (str36 != null) {
                iE2 += gl5.a.j(56, str36);
            }
            String str37 = this.f219150w1;
            if (str37 != null) {
                iE2 += gl5.a.j(57, str37);
            }
            int iH5 = iE2 + gl5.a.h(58, this.f219153x1) + gl5.a.h(59, this.f219156y1) + gl5.a.h(60, this.f219158z1);
            String str38 = this.A1;
            if (str38 != null) {
                iH5 += gl5.a.j(61, str38);
            }
            int iE3 = iH5 + gl5.a.e(62, this.B1);
            String str39 = this.C1;
            if (str39 != null) {
                iE3 += gl5.a.j(63, str39);
            }
            int iE4 = iE3 + gl5.a.e(64, this.D1);
            String str40 = this.E1;
            if (str40 != null) {
                iE4 += gl5.a.j(65, str40);
            }
            return iE4 + gl5.a.h(66, this.F1) + gl5.a.g(67, 1, this.G1);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            this.G1.clear();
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
        h2 h2Var = (h2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                h2Var.f219124d = aVar3.k(iIntValue);
                return 0;
            case 2:
                h2Var.f219125e = aVar3.g(iIntValue);
                return 0;
            case 3:
                h2Var.f219126f = aVar3.g(iIntValue);
                return 0;
            case 4:
                h2Var.f219127g = aVar3.i(iIntValue);
                return 0;
            case 5:
                h2Var.f219128h = aVar3.i(iIntValue);
                return 0;
            case 6:
                h2Var.f219129i.add(aVar3.k(iIntValue));
                return 0;
            case 7:
                h2Var.f219131m = aVar3.k(iIntValue);
                return 0;
            case 8:
                h2Var.f219132n = aVar3.k(iIntValue);
                return 0;
            case 9:
                h2Var.f219133o = aVar3.i(iIntValue);
                return 0;
            case 10:
                h2Var.f219134p = aVar3.i(iIntValue);
                return 0;
            case 11:
                h2Var.f219137q = aVar3.i(iIntValue);
                return 0;
            case 12:
                h2Var.f219139r = aVar3.i(iIntValue);
                return 0;
            case 13:
                h2Var.f219141s = aVar3.i(iIntValue);
                return 0;
            case 14:
                h2Var.f219143t = aVar3.k(iIntValue);
                return 0;
            case 15:
                h2Var.f219145u = aVar3.k(iIntValue);
                return 0;
            case 16:
                h2Var.f219147v = aVar3.k(iIntValue);
                return 0;
            case 17:
                h2Var.f219149w = aVar3.k(iIntValue);
                return 0;
            case 18:
                h2Var.f219151x = aVar3.i(iIntValue);
                return 0;
            case 19:
                h2Var.f219154y = aVar3.i(iIntValue);
                return 0;
            case 20:
                h2Var.f219157z = aVar3.i(iIntValue);
                return 0;
            case 21:
                h2Var.A = aVar3.i(iIntValue);
                return 0;
            case 22:
                h2Var.B = aVar3.i(iIntValue);
                return 0;
            case 23:
                h2Var.C = aVar3.i(iIntValue);
                return 0;
            case 24:
                h2Var.D = aVar3.i(iIntValue);
                return 0;
            case 25:
                h2Var.E = aVar3.i(iIntValue);
                return 0;
            case 26:
                h2Var.F = aVar3.i(iIntValue);
                return 0;
            case 27:
                h2Var.G = aVar3.i(iIntValue);
                return 0;
            case 28:
                h2Var.H = aVar3.i(iIntValue);
                return 0;
            case 29:
                h2Var.I = aVar3.i(iIntValue);
                return 0;
            case 30:
                h2Var.f219123J = aVar3.g(iIntValue);
                return 0;
            case 31:
                h2Var.K = aVar3.i(iIntValue);
                return 0;
            case 32:
                h2Var.L = aVar3.i(iIntValue);
                return 0;
            case 33:
                h2Var.M = aVar3.i(iIntValue);
                return 0;
            case 34:
                h2Var.N = aVar3.k(iIntValue);
                return 0;
            case 35:
                h2Var.P = aVar3.i(iIntValue);
                return 0;
            case 36:
                h2Var.Q = aVar3.g(iIntValue);
                return 0;
            case 37:
                h2Var.R = aVar3.g(iIntValue);
                return 0;
            case 38:
                h2Var.S = aVar3.g(iIntValue);
                return 0;
            case 39:
                h2Var.T = aVar3.k(iIntValue);
                return 0;
            case 40:
                h2Var.U = aVar3.g(iIntValue);
                return 0;
            case 41:
                h2Var.V = aVar3.g(iIntValue);
                return 0;
            case 42:
                h2Var.W = aVar3.k(iIntValue);
                return 0;
            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
                h2Var.X = aVar3.k(iIntValue);
                return 0;
            case 44:
                h2Var.Y = aVar3.k(iIntValue);
                return 0;
            case 45:
                h2Var.Z = aVar3.k(iIntValue);
                return 0;
            case 46:
                h2Var.f219135p0 = aVar3.i(iIntValue);
                return 0;
            case 47:
                h2Var.f219152x0 = aVar3.i(iIntValue);
                return 0;
            case 48:
                h2Var.f219155y0 = aVar3.k(iIntValue);
                return 0;
            case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
                h2Var.f219130l1 = aVar3.g(iIntValue);
                return 0;
            case 50:
                h2Var.f219136p1 = aVar3.g(iIntValue);
                return 0;
            case 51:
                h2Var.f219138q1 = aVar3.g(iIntValue);
                return 0;
            case 52:
                h2Var.f219140r1 = aVar3.g(iIntValue);
                return 0;
            case 53:
                h2Var.f219142s1 = aVar3.g(iIntValue);
                return 0;
            case 54:
                h2Var.f219144t1 = aVar3.g(iIntValue);
                return 0;
            case 55:
                h2Var.f219146u1 = aVar3.k(iIntValue);
                return 0;
            case 56:
                h2Var.f219148v1 = aVar3.k(iIntValue);
                return 0;
            case com.tencent.mm.plugin.appbrand.jsapi.pay.s1.CTRL_INDEX /* 57 */:
                h2Var.f219150w1 = aVar3.k(iIntValue);
                return 0;
            case 58:
                h2Var.f219153x1 = aVar3.i(iIntValue);
                return 0;
            case a9.CTRL_INDEX /* 59 */:
                h2Var.f219156y1 = aVar3.i(iIntValue);
                return 0;
            case 60:
                h2Var.f219158z1 = aVar3.i(iIntValue);
                return 0;
            case PlayerException.EXCEPTION_TYPE_INITLIB /* 61 */:
                h2Var.A1 = aVar3.k(iIntValue);
                return 0;
            case 62:
                h2Var.B1 = aVar3.g(iIntValue);
                return 0;
            case 63:
                h2Var.C1 = aVar3.k(iIntValue);
                return 0;
            case 64:
                h2Var.D1 = aVar3.g(iIntValue);
                return 0;
            case 65:
                h2Var.E1 = aVar3.k(iIntValue);
                return 0;
            case 66:
                h2Var.F1 = aVar3.i(iIntValue);
                return 0;
            case 67:
                h2Var.G1.add(aVar3.k(iIntValue));
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f219124d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "cliPostID", str, false);
            eVar.d(jSONObject, "enterScene", Integer.valueOf(this.f219125e), false);
            eVar.d(jSONObject, "exitScene", Integer.valueOf(this.f219126f), false);
            eVar.d(jSONObject, "enterTime", Long.valueOf(this.f219127g), false);
            eVar.d(jSONObject, "exitTime", Long.valueOf(this.f219128h), false);
            eVar.d(jSONObject, "statusIcons", this.f219129i, false);
            eVar.d(jSONObject, "exitTopicID", this.f219131m, false);
            eVar.d(jSONObject, "exitTextStatusID", this.f219132n, false);
            eVar.d(jSONObject, "videoOrigLength", Long.valueOf(this.f219133o), false);
            eVar.d(jSONObject, "videoFinalLength", Long.valueOf(this.f219134p), false);
            eVar.d(jSONObject, "imgVideoSize", Long.valueOf(this.f219137q), false);
            eVar.d(jSONObject, "imgVideoSource", Long.valueOf(this.f219139r), false);
            eVar.d(jSONObject, "finalTextLength", Long.valueOf(this.f219141s), false);
            eVar.d(jSONObject, "sourceID", this.f219143t, false);
            eVar.d(jSONObject, "sourceActivityID", this.f219145u, false);
            eVar.d(jSONObject, "sourceName", this.f219147v, false);
            eVar.d(jSONObject, "sourceIcon", this.f219149w, false);
            eVar.d(jSONObject, "editSourceTextCount", Long.valueOf(this.f219151x), false);
            eVar.d(jSONObject, "editSourceStatusIconCount", Long.valueOf(this.f219154y), false);
            eVar.d(jSONObject, "editSourceBackgroundCount", Long.valueOf(this.f219157z), false);
            eVar.d(jSONObject, "textTooLongHintCount", Long.valueOf(this.A), false);
            eVar.d(jSONObject, "textTooShortHintCount", Long.valueOf(this.B), false);
            eVar.d(jSONObject, "clkReSelectStatusIconCount", Long.valueOf(this.C), false);
            eVar.d(jSONObject, "clkHashCount", Long.valueOf(this.D), false);
            eVar.d(jSONObject, "clkCamCount", Long.valueOf(this.E), false);
            eVar.d(jSONObject, "clkPoiCount", Long.valueOf(this.F), false);
            eVar.d(jSONObject, "clkReSelectPoiCount", Long.valueOf(this.G), false);
            eVar.d(jSONObject, "finalHasPoi", Long.valueOf(this.H), false);
            eVar.d(jSONObject, "clkUserRangeCount", Long.valueOf(this.I), false);
            eVar.d(jSONObject, "userRangeSource", Integer.valueOf(this.f219123J), false);
            eVar.d(jSONObject, "blurCount", Long.valueOf(this.K), false);
            eVar.d(jSONObject, "unBlurCount", Long.valueOf(this.L), false);
            eVar.d(jSONObject, "finalHasBlur", Long.valueOf(this.M), false);
            eVar.d(jSONObject, "sessionId", this.N, false);
            eVar.d(jSONObject, "enterSource", Long.valueOf(this.P), false);
            eVar.d(jSONObject, "UserGuideShown", Integer.valueOf(this.Q), false);
            eVar.d(jSONObject, "UserGuideKnownClicked", Integer.valueOf(this.R), false);
            eVar.d(jSONObject, "ImgVideoSizeOrig", Integer.valueOf(this.S), false);
            eVar.d(jSONObject, "ImgVideoMd5Orig", this.T, false);
            eVar.d(jSONObject, "ClkSightInSheet", Integer.valueOf(this.U), false);
            eVar.d(jSONObject, "ClkAlbumInSheet", Integer.valueOf(this.V), false);
            eVar.d(jSONObject, "initDesc", this.W, false);
            eVar.d(jSONObject, "RefBackgroundUser", this.X, false);
            eVar.d(jSONObject, "RefBackgroundStatus", this.Y, false);
            eVar.d(jSONObject, "finderPickerSessionId", this.Z, false);
            eVar.d(jSONObject, "ClkCustomIconCount", Long.valueOf(this.f219135p0), false);
            eVar.d(jSONObject, "CustomTitleTooLongCount", Long.valueOf(this.f219152x0), false);
            eVar.d(jSONObject, "FinalCustomTitle", this.f219155y0, false);
            eVar.d(jSONObject, "QRCodeScene", Integer.valueOf(this.f219130l1), false);
            eVar.d(jSONObject, "BigEmoticonClkCount", Integer.valueOf(this.f219136p1), false);
            eVar.d(jSONObject, "BigEmoticonDelCount", Integer.valueOf(this.f219138q1), false);
            eVar.d(jSONObject, "BigEmoticonSearchCount", Integer.valueOf(this.f219140r1), false);
            eVar.d(jSONObject, "CannotAddEmoticonAlertCount", Integer.valueOf(this.f219142s1), false);
            eVar.d(jSONObject, "CannotAddTextEmojiAlertCount", Integer.valueOf(this.f219144t1), false);
            eVar.d(jSONObject, "FinalEmoticon", this.f219146u1, false);
            eVar.d(jSONObject, "WeRunInfo", this.f219148v1, false);
            eVar.d(jSONObject, "PaymentInfo", this.f219150w1, false);
            eVar.d(jSONObject, "ClkDelBackgroundCount", Long.valueOf(this.f219153x1), false);
            eVar.d(jSONObject, "ClkUserDefineIconCount", Long.valueOf(this.f219156y1), false);
            eVar.d(jSONObject, "ClkAddIconToCustomTitleCount", Long.valueOf(this.f219158z1), false);
            eVar.d(jSONObject, "iconSelections", this.A1, false);
            eVar.d(jSONObject, "publishSceneType", Integer.valueOf(this.B1), false);
            eVar.d(jSONObject, "enterSourceInfo", this.C1, false);
            eVar.d(jSONObject, "Visibility", Integer.valueOf(this.D1), false);
            eVar.d(jSONObject, "VisibilityRangeDetails", this.E1, false);
            eVar.d(jSONObject, "EnterCoExistStatusCount", Long.valueOf(this.F1), false);
            eVar.d(jSONObject, "CustomRecommendIconFromPicker", this.G1, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
