package gf5;

import com.tencent.mm.opensdk.constants.ConstantsAPI;
import java.util.LinkedList;
import wq4.df5;
import wq4.lo3;

/* loaded from: classes2.dex */
public class qp extends df5 {
    public uf A;
    public String B;
    public int C;
    public eq D;
    public long E;
    public int G;
    public String H;
    public x8 I;

    /* renamed from: J */
    public sp f243759J;
    public nf K;
    public int L;
    public pp M;
    public xp N;
    public qa0 R;
    public com.tencent.mm.protobuf.g S;
    public int T;
    public long U;
    public String V;

    /* renamed from: d */
    public com.tencent.mm.protobuf.g f243760d;

    /* renamed from: e */
    public String f243761e;

    /* renamed from: f */
    public int f243762f;

    /* renamed from: g */
    public a8 f243763g;

    /* renamed from: h */
    public float f243764h;

    /* renamed from: i */
    public float f243765i;

    /* renamed from: m */
    public String f243766m;

    /* renamed from: n */
    public o8 f243767n;

    /* renamed from: p */
    public int f243769p;

    /* renamed from: q */
    public int f243770q;

    /* renamed from: r */
    public long f243771r;

    /* renamed from: s */
    public String f243772s;

    /* renamed from: u */
    public long f243774u;

    /* renamed from: w */
    public com.tencent.mm.protobuf.g f243776w;

    /* renamed from: x */
    public int f243777x;

    /* renamed from: y */
    public String f243778y;

    /* renamed from: z */
    public com.tencent.mm.protobuf.g f243779z;

    /* renamed from: o */
    public final LinkedList f243768o = new LinkedList();

    /* renamed from: t */
    public final LinkedList f243773t = new LinkedList();

    /* renamed from: v */
    public final LinkedList f243775v = new LinkedList();
    public final LinkedList F = new LinkedList();
    public final LinkedList P = new LinkedList();
    public final LinkedList Q = new LinkedList();
    public final boolean[] W = new boolean[45];

    static {
        new qp();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public qp parseFrom(byte[] bArr) {
        return (qp) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qp)) {
            return false;
        }
        qp qpVar = (qp) fVar;
        return oy0.f.a(this.BaseRequest, qpVar.BaseRequest) && oy0.f.a(this.f243760d, qpVar.f243760d) && oy0.f.a(this.f243761e, qpVar.f243761e) && oy0.f.a(Integer.valueOf(this.f243762f), Integer.valueOf(qpVar.f243762f)) && oy0.f.a(this.f243763g, qpVar.f243763g) && oy0.f.a(Float.valueOf(this.f243764h), Float.valueOf(qpVar.f243764h)) && oy0.f.a(Float.valueOf(this.f243765i), Float.valueOf(qpVar.f243765i)) && oy0.f.a(this.f243766m, qpVar.f243766m) && oy0.f.a(this.f243767n, qpVar.f243767n) && oy0.f.a(this.f243768o, qpVar.f243768o) && oy0.f.a(Integer.valueOf(this.f243769p), Integer.valueOf(qpVar.f243769p)) && oy0.f.a(Integer.valueOf(this.f243770q), Integer.valueOf(qpVar.f243770q)) && oy0.f.a(Long.valueOf(this.f243771r), Long.valueOf(qpVar.f243771r)) && oy0.f.a(this.f243772s, qpVar.f243772s) && oy0.f.a(this.f243773t, qpVar.f243773t) && oy0.f.a(Long.valueOf(this.f243774u), Long.valueOf(qpVar.f243774u)) && oy0.f.a(this.f243775v, qpVar.f243775v) && oy0.f.a(this.f243776w, qpVar.f243776w) && oy0.f.a(Integer.valueOf(this.f243777x), Integer.valueOf(qpVar.f243777x)) && oy0.f.a(this.f243778y, qpVar.f243778y) && oy0.f.a(this.f243779z, qpVar.f243779z) && oy0.f.a(this.A, qpVar.A) && oy0.f.a(this.B, qpVar.B) && oy0.f.a(Integer.valueOf(this.C), Integer.valueOf(qpVar.C)) && oy0.f.a(this.D, qpVar.D) && oy0.f.a(Long.valueOf(this.E), Long.valueOf(qpVar.E)) && oy0.f.a(this.F, qpVar.F) && oy0.f.a(Integer.valueOf(this.G), Integer.valueOf(qpVar.G)) && oy0.f.a(this.H, qpVar.H) && oy0.f.a(this.I, qpVar.I) && oy0.f.a(this.f243759J, qpVar.f243759J) && oy0.f.a(this.K, qpVar.K) && oy0.f.a(Integer.valueOf(this.L), Integer.valueOf(qpVar.L)) && oy0.f.a(this.M, qpVar.M) && oy0.f.a(this.N, qpVar.N) && oy0.f.a(this.P, qpVar.P) && oy0.f.a(this.Q, qpVar.Q) && oy0.f.a(this.R, qpVar.R) && oy0.f.a(this.S, qpVar.S) && oy0.f.a(Integer.valueOf(this.T), Integer.valueOf(qpVar.T)) && oy0.f.a(Long.valueOf(this.U), Long.valueOf(qpVar.U)) && oy0.f.a(this.V, qpVar.V);
    }

    @Override // wq4.df5, wq4.lo3
    public wq4.jd getBaseRequest() {
        return this.W[1] ? this.BaseRequest : new wq4.jd();
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new qp();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int i17 = 0;
        boolean[] zArr = this.W;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            wq4.jd jdVar = this.BaseRequest;
            if (jdVar != null && zArr[1]) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f243760d;
            if (gVar != null && zArr[3]) {
                aVar.b(3, gVar);
            }
            String str = this.f243761e;
            if (str != null && zArr[4]) {
                aVar.j(4, str);
            }
            if (zArr[5]) {
                aVar.f(5, this.f243762f);
            }
            a8 a8Var = this.f243763g;
            if (a8Var != null && zArr[6]) {
                aVar.i(6, a8Var.computeSize());
                this.f243763g.writeFields(aVar);
            }
            if (zArr[7]) {
                aVar.d(7, this.f243764h);
            }
            if (zArr[8]) {
                aVar.d(8, this.f243765i);
            }
            String str2 = this.f243766m;
            if (str2 != null && zArr[9]) {
                aVar.j(9, str2);
            }
            o8 o8Var = this.f243767n;
            if (o8Var != null && zArr[10]) {
                aVar.i(10, o8Var.computeSize());
                this.f243767n.writeFields(aVar);
            }
            aVar.g(11, 8, this.f243768o);
            if (zArr[12]) {
                aVar.f(12, this.f243769p);
            }
            if (zArr[13]) {
                aVar.f(13, this.f243770q);
            }
            if (zArr[14]) {
                aVar.h(14, this.f243771r);
            }
            String str3 = this.f243772s;
            if (str3 != null && zArr[15]) {
                aVar.j(15, str3);
            }
            aVar.g(16, 8, this.f243773t);
            if (zArr[17]) {
                aVar.h(17, this.f243774u);
            }
            aVar.g(18, 8, this.f243775v);
            com.tencent.mm.protobuf.g gVar2 = this.f243776w;
            if (gVar2 != null && zArr[19]) {
                aVar.b(19, gVar2);
            }
            if (zArr[20]) {
                aVar.f(20, this.f243777x);
            }
            String str4 = this.f243778y;
            if (str4 != null && zArr[21]) {
                aVar.j(21, str4);
            }
            com.tencent.mm.protobuf.g gVar3 = this.f243779z;
            if (gVar3 != null && zArr[22]) {
                aVar.b(22, gVar3);
            }
            uf ufVar = this.A;
            if (ufVar != null && zArr[23]) {
                aVar.i(23, ufVar.computeSize());
                this.A.writeFields(aVar);
            }
            String str5 = this.B;
            if (str5 != null && zArr[24]) {
                aVar.j(24, str5);
            }
            if (zArr[25]) {
                aVar.f(25, this.C);
            }
            eq eqVar = this.D;
            if (eqVar != null && zArr[26]) {
                aVar.i(26, eqVar.computeSize());
                this.D.writeFields(aVar);
            }
            if (zArr[27]) {
                aVar.h(27, this.E);
            }
            aVar.g(28, 8, this.F);
            if (zArr[29]) {
                aVar.f(29, this.G);
            }
            String str6 = this.H;
            if (str6 != null && zArr[30]) {
                aVar.j(30, str6);
            }
            x8 x8Var = this.I;
            if (x8Var != null && zArr[32]) {
                aVar.i(32, x8Var.computeSize());
                this.I.writeFields(aVar);
            }
            sp spVar = this.f243759J;
            if (spVar != null && zArr[33]) {
                aVar.i(33, spVar.computeSize());
                this.f243759J.writeFields(aVar);
            }
            nf nfVar = this.K;
            if (nfVar != null && zArr[34]) {
                aVar.i(34, nfVar.computeSize());
                this.K.writeFields(aVar);
            }
            if (zArr[35]) {
                aVar.f(35, this.L);
            }
            pp ppVar = this.M;
            if (ppVar != null && zArr[36]) {
                aVar.i(36, ppVar.computeSize());
                this.M.writeFields(aVar);
            }
            xp xpVar = this.N;
            if (xpVar != null && zArr[37]) {
                aVar.i(37, xpVar.computeSize());
                this.N.writeFields(aVar);
            }
            aVar.g(38, 8, this.P);
            aVar.g(39, 8, this.Q);
            qa0 qa0Var = this.R;
            if (qa0Var != null && zArr[40]) {
                aVar.i(40, qa0Var.computeSize());
                this.R.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar4 = this.S;
            if (gVar4 != null && zArr[41]) {
                aVar.b(41, gVar4);
            }
            if (zArr[42]) {
                aVar.f(42, this.T);
            }
            if (zArr[43]) {
                aVar.h(43, this.U);
            }
            String str7 = this.V;
            if (str7 != null && zArr[44]) {
                aVar.j(44, str7);
            }
            return 0;
        }
        if (i16 == 1) {
            wq4.jd jdVar2 = this.BaseRequest;
            if (jdVar2 != null && zArr[1]) {
                i17 = gl5.a.i(1, jdVar2.computeSize()) + 0;
            }
            com.tencent.mm.protobuf.g gVar5 = this.f243760d;
            if (gVar5 != null && zArr[3]) {
                i17 += gl5.a.b(3, gVar5);
            }
            String str8 = this.f243761e;
            if (str8 != null && zArr[4]) {
                i17 += gl5.a.j(4, str8);
            }
            if (zArr[5]) {
                i17 += gl5.a.f(5, this.f243762f);
            }
            a8 a8Var2 = this.f243763g;
            if (a8Var2 != null && zArr[6]) {
                i17 += gl5.a.i(6, a8Var2.computeSize());
            }
            if (zArr[7]) {
                i17 += gl5.a.d(7, this.f243764h);
            }
            if (zArr[8]) {
                i17 += gl5.a.d(8, this.f243765i);
            }
            String str9 = this.f243766m;
            if (str9 != null && zArr[9]) {
                i17 += gl5.a.j(9, str9);
            }
            o8 o8Var2 = this.f243767n;
            if (o8Var2 != null && zArr[10]) {
                i17 += gl5.a.i(10, o8Var2.computeSize());
            }
            int iG = i17 + gl5.a.g(11, 8, this.f243768o);
            if (zArr[12]) {
                iG += gl5.a.f(12, this.f243769p);
            }
            if (zArr[13]) {
                iG += gl5.a.f(13, this.f243770q);
            }
            if (zArr[14]) {
                iG += gl5.a.h(14, this.f243771r);
            }
            String str10 = this.f243772s;
            if (str10 != null && zArr[15]) {
                iG += gl5.a.j(15, str10);
            }
            int iG2 = iG + gl5.a.g(16, 8, this.f243773t);
            if (zArr[17]) {
                iG2 += gl5.a.h(17, this.f243774u);
            }
            int iG3 = iG2 + gl5.a.g(18, 8, this.f243775v);
            com.tencent.mm.protobuf.g gVar6 = this.f243776w;
            if (gVar6 != null && zArr[19]) {
                iG3 += gl5.a.b(19, gVar6);
            }
            if (zArr[20]) {
                iG3 += gl5.a.f(20, this.f243777x);
            }
            String str11 = this.f243778y;
            if (str11 != null && zArr[21]) {
                iG3 += gl5.a.j(21, str11);
            }
            com.tencent.mm.protobuf.g gVar7 = this.f243779z;
            if (gVar7 != null && zArr[22]) {
                iG3 += gl5.a.b(22, gVar7);
            }
            uf ufVar2 = this.A;
            if (ufVar2 != null && zArr[23]) {
                iG3 += gl5.a.i(23, ufVar2.computeSize());
            }
            String str12 = this.B;
            if (str12 != null && zArr[24]) {
                iG3 += gl5.a.j(24, str12);
            }
            if (zArr[25]) {
                iG3 += gl5.a.f(25, this.C);
            }
            eq eqVar2 = this.D;
            if (eqVar2 != null && zArr[26]) {
                iG3 += gl5.a.i(26, eqVar2.computeSize());
            }
            if (zArr[27]) {
                iG3 += gl5.a.h(27, this.E);
            }
            int iG4 = iG3 + gl5.a.g(28, 8, this.F);
            if (zArr[29]) {
                iG4 += gl5.a.f(29, this.G);
            }
            String str13 = this.H;
            if (str13 != null && zArr[30]) {
                iG4 += gl5.a.j(30, str13);
            }
            x8 x8Var2 = this.I;
            if (x8Var2 != null && zArr[32]) {
                iG4 += gl5.a.i(32, x8Var2.computeSize());
            }
            sp spVar2 = this.f243759J;
            if (spVar2 != null && zArr[33]) {
                iG4 += gl5.a.i(33, spVar2.computeSize());
            }
            nf nfVar2 = this.K;
            if (nfVar2 != null && zArr[34]) {
                iG4 += gl5.a.i(34, nfVar2.computeSize());
            }
            if (zArr[35]) {
                iG4 += gl5.a.f(35, this.L);
            }
            pp ppVar2 = this.M;
            if (ppVar2 != null && zArr[36]) {
                iG4 += gl5.a.i(36, ppVar2.computeSize());
            }
            xp xpVar2 = this.N;
            if (xpVar2 != null && zArr[37]) {
                iG4 += gl5.a.i(37, xpVar2.computeSize());
            }
            int iG5 = iG4 + gl5.a.g(38, 8, this.P) + gl5.a.g(39, 8, this.Q);
            qa0 qa0Var2 = this.R;
            if (qa0Var2 != null && zArr[40]) {
                iG5 += gl5.a.i(40, qa0Var2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar8 = this.S;
            if (gVar8 != null && zArr[41]) {
                iG5 += gl5.a.b(41, gVar8);
            }
            if (zArr[42]) {
                iG5 += gl5.a.f(42, this.T);
            }
            if (zArr[43]) {
                iG5 += gl5.a.h(43, this.U);
            }
            String str14 = this.V;
            return (str14 == null || !zArr[44]) ? iG5 : iG5 + gl5.a.j(44, str14);
        }
        if (i16 == 2) {
            this.f243768o.clear();
            this.f243773t.clear();
            this.f243775v.clear();
            this.F.clear();
            this.P.clear();
            this.Q.clear();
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
                    wq4.jd jdVar3 = new wq4.jd();
                    if (bArr != null && bArr.length > 0) {
                        jdVar3.parseFrom(bArr);
                    }
                    this.BaseRequest = jdVar3;
                }
                zArr[1] = true;
                return 0;
            case 2:
            case 31:
            default:
                return -1;
            case 3:
                this.f243760d = aVar3.d(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f243761e = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f243762f = aVar3.h(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    a8 a8Var3 = new a8();
                    if (bArr2 != null && bArr2.length > 0) {
                        a8Var3.parseFrom(bArr2);
                    }
                    this.f243763g = a8Var3;
                }
                zArr[6] = true;
                return 0;
            case 7:
                this.f243764h = aVar3.f(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f243765i = aVar3.f(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f243766m = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    o8 o8Var3 = new o8();
                    if (bArr3 != null && bArr3.length > 0) {
                        o8Var3.parseFrom(bArr3);
                    }
                    this.f243767n = o8Var3;
                }
                zArr[10] = true;
                return 0;
            case 11:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    g30 g30Var = new g30();
                    if (bArr4 != null && bArr4.length > 0) {
                        g30Var.parseFrom(bArr4);
                    }
                    this.f243768o.add(g30Var);
                }
                zArr[11] = true;
                return 0;
            case 12:
                this.f243769p = aVar3.h(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f243770q = aVar3.h(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f243771r = aVar3.i(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f243772s = aVar3.k(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    c80 c80Var = new c80();
                    if (bArr5 != null && bArr5.length > 0) {
                        c80Var.parseFrom(bArr5);
                    }
                    this.f243773t.add(c80Var);
                }
                zArr[16] = true;
                return 0;
            case 17:
                this.f243774u = aVar3.i(iIntValue);
                zArr[17] = true;
                return 0;
            case 18:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    os osVar = new os();
                    if (bArr6 != null && bArr6.length > 0) {
                        osVar.parseFrom(bArr6);
                    }
                    this.f243775v.add(osVar);
                }
                zArr[18] = true;
                return 0;
            case 19:
                this.f243776w = aVar3.d(iIntValue);
                zArr[19] = true;
                return 0;
            case 20:
                this.f243777x = aVar3.h(iIntValue);
                zArr[20] = true;
                return 0;
            case 21:
                this.f243778y = aVar3.k(iIntValue);
                zArr[21] = true;
                return 0;
            case 22:
                this.f243779z = aVar3.d(iIntValue);
                zArr[22] = true;
                return 0;
            case 23:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i36);
                    uf ufVar3 = new uf();
                    if (bArr7 != null && bArr7.length > 0) {
                        ufVar3.parseFrom(bArr7);
                    }
                    this.A = ufVar3;
                }
                zArr[23] = true;
                return 0;
            case 24:
                this.B = aVar3.k(iIntValue);
                zArr[24] = true;
                return 0;
            case 25:
                this.C = aVar3.h(iIntValue);
                zArr[25] = true;
                return 0;
            case 26:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i37);
                    eq eqVar3 = new eq();
                    if (bArr8 != null && bArr8.length > 0) {
                        eqVar3.parseFrom(bArr8);
                    }
                    this.D = eqVar3;
                }
                zArr[26] = true;
                return 0;
            case 27:
                this.E = aVar3.i(iIntValue);
                zArr[27] = true;
                return 0;
            case 28:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i38 = 0; i38 < size9; i38++) {
                    byte[] bArr9 = (byte[]) linkedListJ9.get(i38);
                    vp vpVar = new vp();
                    if (bArr9 != null && bArr9.length > 0) {
                        vpVar.parseFrom(bArr9);
                    }
                    this.F.add(vpVar);
                }
                zArr[28] = true;
                return 0;
            case 29:
                this.G = aVar3.h(iIntValue);
                zArr[29] = true;
                return 0;
            case 30:
                this.H = aVar3.k(iIntValue);
                zArr[30] = true;
                return 0;
            case 32:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i39 = 0; i39 < size10; i39++) {
                    byte[] bArr10 = (byte[]) linkedListJ10.get(i39);
                    x8 x8Var3 = new x8();
                    if (bArr10 != null && bArr10.length > 0) {
                        x8Var3.parseFrom(bArr10);
                    }
                    this.I = x8Var3;
                }
                zArr[32] = true;
                return 0;
            case 33:
                LinkedList linkedListJ11 = aVar3.j(iIntValue);
                int size11 = linkedListJ11.size();
                for (int i46 = 0; i46 < size11; i46++) {
                    byte[] bArr11 = (byte[]) linkedListJ11.get(i46);
                    sp spVar3 = new sp();
                    if (bArr11 != null && bArr11.length > 0) {
                        spVar3.parseFrom(bArr11);
                    }
                    this.f243759J = spVar3;
                }
                zArr[33] = true;
                return 0;
            case 34:
                LinkedList linkedListJ12 = aVar3.j(iIntValue);
                int size12 = linkedListJ12.size();
                for (int i47 = 0; i47 < size12; i47++) {
                    byte[] bArr12 = (byte[]) linkedListJ12.get(i47);
                    nf nfVar3 = new nf();
                    if (bArr12 != null && bArr12.length > 0) {
                        nfVar3.parseFrom(bArr12);
                    }
                    this.K = nfVar3;
                }
                zArr[34] = true;
                return 0;
            case 35:
                this.L = aVar3.h(iIntValue);
                zArr[35] = true;
                return 0;
            case 36:
                LinkedList linkedListJ13 = aVar3.j(iIntValue);
                int size13 = linkedListJ13.size();
                for (int i48 = 0; i48 < size13; i48++) {
                    byte[] bArr13 = (byte[]) linkedListJ13.get(i48);
                    pp ppVar3 = new pp();
                    if (bArr13 != null && bArr13.length > 0) {
                        ppVar3.parseFrom(bArr13);
                    }
                    this.M = ppVar3;
                }
                zArr[36] = true;
                return 0;
            case 37:
                LinkedList linkedListJ14 = aVar3.j(iIntValue);
                int size14 = linkedListJ14.size();
                for (int i49 = 0; i49 < size14; i49++) {
                    byte[] bArr14 = (byte[]) linkedListJ14.get(i49);
                    xp xpVar3 = new xp();
                    if (bArr14 != null && bArr14.length > 0) {
                        xpVar3.parseFrom(bArr14);
                    }
                    this.N = xpVar3;
                }
                zArr[37] = true;
                return 0;
            case 38:
                LinkedList linkedListJ15 = aVar3.j(iIntValue);
                int size15 = linkedListJ15.size();
                for (int i56 = 0; i56 < size15; i56++) {
                    byte[] bArr15 = (byte[]) linkedListJ15.get(i56);
                    g30 g30Var2 = new g30();
                    if (bArr15 != null && bArr15.length > 0) {
                        g30Var2.parseFrom(bArr15);
                    }
                    this.P.add(g30Var2);
                }
                zArr[38] = true;
                return 0;
            case 39:
                LinkedList linkedListJ16 = aVar3.j(iIntValue);
                int size16 = linkedListJ16.size();
                for (int i57 = 0; i57 < size16; i57++) {
                    byte[] bArr16 = (byte[]) linkedListJ16.get(i57);
                    ep epVar = new ep();
                    if (bArr16 != null && bArr16.length > 0) {
                        epVar.parseFrom(bArr16);
                    }
                    this.Q.add(epVar);
                }
                zArr[39] = true;
                return 0;
            case 40:
                LinkedList linkedListJ17 = aVar3.j(iIntValue);
                int size17 = linkedListJ17.size();
                for (int i58 = 0; i58 < size17; i58++) {
                    byte[] bArr17 = (byte[]) linkedListJ17.get(i58);
                    qa0 qa0Var3 = new qa0();
                    if (bArr17 != null && bArr17.length > 0) {
                        qa0Var3.parseFrom(bArr17);
                    }
                    this.R = qa0Var3;
                }
                zArr[40] = true;
                return 0;
            case 41:
                this.S = aVar3.d(iIntValue);
                zArr[41] = true;
                return 0;
            case 42:
                this.T = aVar3.h(iIntValue);
                zArr[42] = true;
                return 0;
            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
                this.U = aVar3.i(iIntValue);
                zArr[43] = true;
                return 0;
            case 44:
                this.V = aVar3.k(iIntValue);
                zArr[44] = true;
                return 0;
        }
    }

    @Override // wq4.df5, wq4.lo3
    public lo3 setBaseRequest(wq4.jd jdVar) {
        this.BaseRequest = jdVar;
        this.W[1] = true;
        return this;
    }
}
