package gf5;

import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class a9 extends com.tencent.mm.protobuf.f {
    public String A;
    public String B;
    public int C;
    public int D;
    public int E;
    public int F;
    public j9 G;
    public f9 H;
    public f9 I;

    /* renamed from: J, reason: collision with root package name */
    public int f238197J;
    public x2 K;
    public String L;
    public int M;
    public int N;
    public sb P;
    public String R;
    public z8 S;
    public int T;
    public String U;
    public d3 V;
    public f3 X;
    public e9 Y;

    /* renamed from: d, reason: collision with root package name */
    public String f238198d;

    /* renamed from: e, reason: collision with root package name */
    public String f238199e;

    /* renamed from: f, reason: collision with root package name */
    public String f238200f;

    /* renamed from: g, reason: collision with root package name */
    public long f238201g;

    /* renamed from: h, reason: collision with root package name */
    public long f238202h;

    /* renamed from: i, reason: collision with root package name */
    public int f238203i;

    /* renamed from: l1, reason: collision with root package name */
    public b3 f238204l1;

    /* renamed from: m, reason: collision with root package name */
    public String f238205m;

    /* renamed from: o, reason: collision with root package name */
    public long f238207o;

    /* renamed from: p, reason: collision with root package name */
    public String f238208p;

    /* renamed from: p0, reason: collision with root package name */
    public d9 f238209p0;

    /* renamed from: p1, reason: collision with root package name */
    public k1 f238210p1;

    /* renamed from: q, reason: collision with root package name */
    public String f238211q;

    /* renamed from: q1, reason: collision with root package name */
    public int f238212q1;

    /* renamed from: r, reason: collision with root package name */
    public int f238213r;

    /* renamed from: r1, reason: collision with root package name */
    public sa f238214r1;

    /* renamed from: s, reason: collision with root package name */
    public int f238215s;

    /* renamed from: t, reason: collision with root package name */
    public long f238217t;

    /* renamed from: u, reason: collision with root package name */
    public int f238218u;

    /* renamed from: v, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f238219v;

    /* renamed from: w, reason: collision with root package name */
    public int f238220w;

    /* renamed from: x, reason: collision with root package name */
    public int f238221x;

    /* renamed from: x0, reason: collision with root package name */
    public int f238222x0;

    /* renamed from: y, reason: collision with root package name */
    public int f238223y;

    /* renamed from: y0, reason: collision with root package name */
    public int f238224y0;

    /* renamed from: z, reason: collision with root package name */
    public String f238225z;

    /* renamed from: n, reason: collision with root package name */
    public final LinkedList f238206n = new LinkedList();
    public final LinkedList Q = new LinkedList();
    public final LinkedList W = new LinkedList();
    public final LinkedList Z = new LinkedList();

    /* renamed from: s1, reason: collision with root package name */
    public final boolean[] f238216s1 = new boolean[56];

    static {
        new a9();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public a9 parseFrom(byte[] bArr) {
        return (a9) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a9)) {
            return false;
        }
        a9 a9Var = (a9) fVar;
        return oy0.f.a(this.f238198d, a9Var.f238198d) && oy0.f.a(this.f238199e, a9Var.f238199e) && oy0.f.a(this.f238200f, a9Var.f238200f) && oy0.f.a(Long.valueOf(this.f238201g), Long.valueOf(a9Var.f238201g)) && oy0.f.a(Long.valueOf(this.f238202h), Long.valueOf(a9Var.f238202h)) && oy0.f.a(Integer.valueOf(this.f238203i), Integer.valueOf(a9Var.f238203i)) && oy0.f.a(this.f238205m, a9Var.f238205m) && oy0.f.a(this.f238206n, a9Var.f238206n) && oy0.f.a(Long.valueOf(this.f238207o), Long.valueOf(a9Var.f238207o)) && oy0.f.a(this.f238208p, a9Var.f238208p) && oy0.f.a(this.f238211q, a9Var.f238211q) && oy0.f.a(Integer.valueOf(this.f238213r), Integer.valueOf(a9Var.f238213r)) && oy0.f.a(Integer.valueOf(this.f238215s), Integer.valueOf(a9Var.f238215s)) && oy0.f.a(Long.valueOf(this.f238217t), Long.valueOf(a9Var.f238217t)) && oy0.f.a(Integer.valueOf(this.f238218u), Integer.valueOf(a9Var.f238218u)) && oy0.f.a(this.f238219v, a9Var.f238219v) && oy0.f.a(Integer.valueOf(this.f238220w), Integer.valueOf(a9Var.f238220w)) && oy0.f.a(Integer.valueOf(this.f238221x), Integer.valueOf(a9Var.f238221x)) && oy0.f.a(Integer.valueOf(this.f238223y), Integer.valueOf(a9Var.f238223y)) && oy0.f.a(this.f238225z, a9Var.f238225z) && oy0.f.a(this.A, a9Var.A) && oy0.f.a(this.B, a9Var.B) && oy0.f.a(Integer.valueOf(this.C), Integer.valueOf(a9Var.C)) && oy0.f.a(Integer.valueOf(this.D), Integer.valueOf(a9Var.D)) && oy0.f.a(Integer.valueOf(this.E), Integer.valueOf(a9Var.E)) && oy0.f.a(Integer.valueOf(this.F), Integer.valueOf(a9Var.F)) && oy0.f.a(this.G, a9Var.G) && oy0.f.a(this.H, a9Var.H) && oy0.f.a(this.I, a9Var.I) && oy0.f.a(Integer.valueOf(this.f238197J), Integer.valueOf(a9Var.f238197J)) && oy0.f.a(this.K, a9Var.K) && oy0.f.a(this.L, a9Var.L) && oy0.f.a(Integer.valueOf(this.M), Integer.valueOf(a9Var.M)) && oy0.f.a(Integer.valueOf(this.N), Integer.valueOf(a9Var.N)) && oy0.f.a(this.P, a9Var.P) && oy0.f.a(this.Q, a9Var.Q) && oy0.f.a(this.R, a9Var.R) && oy0.f.a(this.S, a9Var.S) && oy0.f.a(Integer.valueOf(this.T), Integer.valueOf(a9Var.T)) && oy0.f.a(this.U, a9Var.U) && oy0.f.a(this.V, a9Var.V) && oy0.f.a(this.W, a9Var.W) && oy0.f.a(this.X, a9Var.X) && oy0.f.a(this.Y, a9Var.Y) && oy0.f.a(this.Z, a9Var.Z) && oy0.f.a(this.f238209p0, a9Var.f238209p0) && oy0.f.a(Integer.valueOf(this.f238222x0), Integer.valueOf(a9Var.f238222x0)) && oy0.f.a(Integer.valueOf(this.f238224y0), Integer.valueOf(a9Var.f238224y0)) && oy0.f.a(this.f238204l1, a9Var.f238204l1) && oy0.f.a(this.f238210p1, a9Var.f238210p1) && oy0.f.a(Integer.valueOf(this.f238212q1), Integer.valueOf(a9Var.f238212q1)) && oy0.f.a(this.f238214r1, a9Var.f238214r1);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new a9();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.f238216s1;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f238198d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f238199e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f238200f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            if (zArr[4]) {
                aVar.h(4, this.f238201g);
            }
            if (zArr[5]) {
                aVar.h(5, this.f238202h);
            }
            if (zArr[6]) {
                aVar.f(6, this.f238203i);
            }
            String str4 = this.f238205m;
            if (str4 != null && zArr[7]) {
                aVar.j(7, str4);
            }
            aVar.g(8, 8, this.f238206n);
            if (zArr[9]) {
                aVar.h(9, this.f238207o);
            }
            String str5 = this.f238208p;
            if (str5 != null && zArr[10]) {
                aVar.j(10, str5);
            }
            String str6 = this.f238211q;
            if (str6 != null && zArr[11]) {
                aVar.j(11, str6);
            }
            if (zArr[12]) {
                aVar.f(12, this.f238213r);
            }
            if (zArr[13]) {
                aVar.f(13, this.f238215s);
            }
            if (zArr[14]) {
                aVar.h(14, this.f238217t);
            }
            if (zArr[15]) {
                aVar.f(15, this.f238218u);
            }
            com.tencent.mm.protobuf.g gVar = this.f238219v;
            if (gVar != null && zArr[16]) {
                aVar.b(16, gVar);
            }
            if (zArr[17]) {
                aVar.f(17, this.f238220w);
            }
            if (zArr[18]) {
                aVar.f(18, this.f238221x);
            }
            if (zArr[19]) {
                aVar.f(19, this.f238223y);
            }
            String str7 = this.f238225z;
            if (str7 != null && zArr[20]) {
                aVar.j(20, str7);
            }
            String str8 = this.A;
            if (str8 != null && zArr[21]) {
                aVar.j(21, str8);
            }
            String str9 = this.B;
            if (str9 != null && zArr[22]) {
                aVar.j(22, str9);
            }
            if (zArr[23]) {
                aVar.f(23, this.C);
            }
            if (zArr[24]) {
                aVar.f(24, this.D);
            }
            if (zArr[25]) {
                aVar.f(25, this.E);
            }
            if (zArr[26]) {
                aVar.f(26, this.F);
            }
            j9 j9Var = this.G;
            if (j9Var != null && zArr[27]) {
                aVar.i(27, j9Var.computeSize());
                this.G.writeFields(aVar);
            }
            f9 f9Var = this.H;
            if (f9Var != null && zArr[28]) {
                aVar.i(28, f9Var.computeSize());
                this.H.writeFields(aVar);
            }
            f9 f9Var2 = this.I;
            if (f9Var2 != null && zArr[29]) {
                aVar.i(29, f9Var2.computeSize());
                this.I.writeFields(aVar);
            }
            if (zArr[30]) {
                aVar.f(30, this.f238197J);
            }
            x2 x2Var = this.K;
            if (x2Var != null && zArr[31]) {
                aVar.i(31, x2Var.computeSize());
                this.K.writeFields(aVar);
            }
            String str10 = this.L;
            if (str10 != null && zArr[32]) {
                aVar.j(32, str10);
            }
            if (zArr[33]) {
                aVar.f(33, this.M);
            }
            if (zArr[34]) {
                aVar.f(34, this.N);
            }
            sb sbVar = this.P;
            if (sbVar != null && zArr[35]) {
                aVar.i(35, sbVar.computeSize());
                this.P.writeFields(aVar);
            }
            aVar.g(36, 8, this.Q);
            String str11 = this.R;
            if (str11 != null && zArr[37]) {
                aVar.j(37, str11);
            }
            z8 z8Var = this.S;
            if (z8Var != null && zArr[38]) {
                aVar.i(38, z8Var.computeSize());
                this.S.writeFields(aVar);
            }
            if (zArr[39]) {
                aVar.f(39, this.T);
            }
            String str12 = this.U;
            if (str12 != null && zArr[40]) {
                aVar.j(40, str12);
            }
            d3 d3Var = this.V;
            if (d3Var != null && zArr[41]) {
                aVar.i(41, d3Var.computeSize());
                this.V.writeFields(aVar);
            }
            aVar.g(42, 8, this.W);
            f3 f3Var = this.X;
            if (f3Var != null && zArr[43]) {
                aVar.i(43, f3Var.computeSize());
                this.X.writeFields(aVar);
            }
            e9 e9Var = this.Y;
            if (e9Var != null && zArr[44]) {
                aVar.i(44, e9Var.computeSize());
                this.Y.writeFields(aVar);
            }
            aVar.g(45, 8, this.Z);
            d9 d9Var = this.f238209p0;
            if (d9Var != null && zArr[46]) {
                aVar.i(46, d9Var.computeSize());
                this.f238209p0.writeFields(aVar);
            }
            if (zArr[47]) {
                aVar.f(47, this.f238222x0);
            }
            if (zArr[48]) {
                aVar.f(48, this.f238224y0);
            }
            b3 b3Var = this.f238204l1;
            if (b3Var != null && zArr[49]) {
                aVar.i(49, b3Var.computeSize());
                this.f238204l1.writeFields(aVar);
            }
            k1 k1Var = this.f238210p1;
            if (k1Var != null && zArr[50]) {
                aVar.i(50, k1Var.computeSize());
                this.f238210p1.writeFields(aVar);
            }
            if (zArr[52]) {
                aVar.f(52, this.f238212q1);
            }
            sa saVar = this.f238214r1;
            if (saVar != null && zArr[55]) {
                aVar.i(55, saVar.computeSize());
                this.f238214r1.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str13 = this.f238198d;
            if (str13 != null && zArr[1]) {
                iJ = gl5.a.j(1, str13) + 0;
            }
            String str14 = this.f238199e;
            if (str14 != null && zArr[2]) {
                iJ += gl5.a.j(2, str14);
            }
            String str15 = this.f238200f;
            if (str15 != null && zArr[3]) {
                iJ += gl5.a.j(3, str15);
            }
            if (zArr[4]) {
                iJ += gl5.a.h(4, this.f238201g);
            }
            if (zArr[5]) {
                iJ += gl5.a.h(5, this.f238202h);
            }
            if (zArr[6]) {
                iJ += gl5.a.f(6, this.f238203i);
            }
            String str16 = this.f238205m;
            if (str16 != null && zArr[7]) {
                iJ += gl5.a.j(7, str16);
            }
            int iG = iJ + gl5.a.g(8, 8, this.f238206n);
            if (zArr[9]) {
                iG += gl5.a.h(9, this.f238207o);
            }
            String str17 = this.f238208p;
            if (str17 != null && zArr[10]) {
                iG += gl5.a.j(10, str17);
            }
            String str18 = this.f238211q;
            if (str18 != null && zArr[11]) {
                iG += gl5.a.j(11, str18);
            }
            if (zArr[12]) {
                iG += gl5.a.f(12, this.f238213r);
            }
            if (zArr[13]) {
                iG += gl5.a.f(13, this.f238215s);
            }
            if (zArr[14]) {
                iG += gl5.a.h(14, this.f238217t);
            }
            if (zArr[15]) {
                iG += gl5.a.f(15, this.f238218u);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f238219v;
            if (gVar2 != null && zArr[16]) {
                iG += gl5.a.b(16, gVar2);
            }
            if (zArr[17]) {
                iG += gl5.a.f(17, this.f238220w);
            }
            if (zArr[18]) {
                iG += gl5.a.f(18, this.f238221x);
            }
            if (zArr[19]) {
                iG += gl5.a.f(19, this.f238223y);
            }
            String str19 = this.f238225z;
            if (str19 != null && zArr[20]) {
                iG += gl5.a.j(20, str19);
            }
            String str20 = this.A;
            if (str20 != null && zArr[21]) {
                iG += gl5.a.j(21, str20);
            }
            String str21 = this.B;
            if (str21 != null && zArr[22]) {
                iG += gl5.a.j(22, str21);
            }
            if (zArr[23]) {
                iG += gl5.a.f(23, this.C);
            }
            if (zArr[24]) {
                iG += gl5.a.f(24, this.D);
            }
            if (zArr[25]) {
                iG += gl5.a.f(25, this.E);
            }
            if (zArr[26]) {
                iG += gl5.a.f(26, this.F);
            }
            j9 j9Var2 = this.G;
            if (j9Var2 != null && zArr[27]) {
                iG += gl5.a.i(27, j9Var2.computeSize());
            }
            f9 f9Var3 = this.H;
            if (f9Var3 != null && zArr[28]) {
                iG += gl5.a.i(28, f9Var3.computeSize());
            }
            f9 f9Var4 = this.I;
            if (f9Var4 != null && zArr[29]) {
                iG += gl5.a.i(29, f9Var4.computeSize());
            }
            if (zArr[30]) {
                iG += gl5.a.f(30, this.f238197J);
            }
            x2 x2Var2 = this.K;
            if (x2Var2 != null && zArr[31]) {
                iG += gl5.a.i(31, x2Var2.computeSize());
            }
            String str22 = this.L;
            if (str22 != null && zArr[32]) {
                iG += gl5.a.j(32, str22);
            }
            if (zArr[33]) {
                iG += gl5.a.f(33, this.M);
            }
            if (zArr[34]) {
                iG += gl5.a.f(34, this.N);
            }
            sb sbVar2 = this.P;
            if (sbVar2 != null && zArr[35]) {
                iG += gl5.a.i(35, sbVar2.computeSize());
            }
            int iG2 = iG + gl5.a.g(36, 8, this.Q);
            String str23 = this.R;
            if (str23 != null && zArr[37]) {
                iG2 += gl5.a.j(37, str23);
            }
            z8 z8Var2 = this.S;
            if (z8Var2 != null && zArr[38]) {
                iG2 += gl5.a.i(38, z8Var2.computeSize());
            }
            if (zArr[39]) {
                iG2 += gl5.a.f(39, this.T);
            }
            String str24 = this.U;
            if (str24 != null && zArr[40]) {
                iG2 += gl5.a.j(40, str24);
            }
            d3 d3Var2 = this.V;
            if (d3Var2 != null && zArr[41]) {
                iG2 += gl5.a.i(41, d3Var2.computeSize());
            }
            int iG3 = iG2 + gl5.a.g(42, 8, this.W);
            f3 f3Var2 = this.X;
            if (f3Var2 != null && zArr[43]) {
                iG3 += gl5.a.i(43, f3Var2.computeSize());
            }
            e9 e9Var2 = this.Y;
            if (e9Var2 != null && zArr[44]) {
                iG3 += gl5.a.i(44, e9Var2.computeSize());
            }
            int iG4 = iG3 + gl5.a.g(45, 8, this.Z);
            d9 d9Var2 = this.f238209p0;
            if (d9Var2 != null && zArr[46]) {
                iG4 += gl5.a.i(46, d9Var2.computeSize());
            }
            if (zArr[47]) {
                iG4 += gl5.a.f(47, this.f238222x0);
            }
            if (zArr[48]) {
                iG4 += gl5.a.f(48, this.f238224y0);
            }
            b3 b3Var2 = this.f238204l1;
            if (b3Var2 != null && zArr[49]) {
                iG4 += gl5.a.i(49, b3Var2.computeSize());
            }
            k1 k1Var2 = this.f238210p1;
            if (k1Var2 != null && zArr[50]) {
                iG4 += gl5.a.i(50, k1Var2.computeSize());
            }
            if (zArr[52]) {
                iG4 += gl5.a.f(52, this.f238212q1);
            }
            sa saVar2 = this.f238214r1;
            return (saVar2 == null || !zArr[55]) ? iG4 : iG4 + gl5.a.i(55, saVar2.computeSize());
        }
        if (i16 == 2) {
            this.f238206n.clear();
            this.Q.clear();
            this.W.clear();
            this.Z.clear();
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
        if (iIntValue == 52) {
            this.f238212q1 = aVar3.h(iIntValue);
            zArr[52] = true;
            return 0;
        }
        if (iIntValue == 55) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                sa saVar3 = new sa();
                if (bArr != null && bArr.length > 0) {
                    saVar3.parseFrom(bArr);
                }
                this.f238214r1 = saVar3;
            }
            zArr[55] = true;
            return 0;
        }
        switch (iIntValue) {
            case 1:
                this.f238198d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f238199e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f238200f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f238201g = aVar3.i(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f238202h = aVar3.i(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f238203i = aVar3.h(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f238205m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    a9 a9Var = new a9();
                    if (bArr2 != null && bArr2.length > 0) {
                        a9Var.parseFrom(bArr2);
                    }
                    this.f238206n.add(a9Var);
                }
                zArr[8] = true;
                return 0;
            case 9:
                this.f238207o = aVar3.i(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f238208p = aVar3.k(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f238211q = aVar3.k(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f238213r = aVar3.h(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f238215s = aVar3.h(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f238217t = aVar3.i(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f238218u = aVar3.h(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                this.f238219v = aVar3.d(iIntValue);
                zArr[16] = true;
                return 0;
            case 17:
                this.f238220w = aVar3.h(iIntValue);
                zArr[17] = true;
                return 0;
            case 18:
                this.f238221x = aVar3.h(iIntValue);
                zArr[18] = true;
                return 0;
            case 19:
                this.f238223y = aVar3.h(iIntValue);
                zArr[19] = true;
                return 0;
            case 20:
                this.f238225z = aVar3.k(iIntValue);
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
                this.C = aVar3.h(iIntValue);
                zArr[23] = true;
                return 0;
            case 24:
                this.D = aVar3.h(iIntValue);
                zArr[24] = true;
                return 0;
            case 25:
                this.E = aVar3.h(iIntValue);
                zArr[25] = true;
                return 0;
            case 26:
                this.F = aVar3.h(iIntValue);
                zArr[26] = true;
                return 0;
            case 27:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    j9 j9Var3 = new j9();
                    if (bArr3 != null && bArr3.length > 0) {
                        j9Var3.parseFrom(bArr3);
                    }
                    this.G = j9Var3;
                }
                zArr[27] = true;
                return 0;
            case 28:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    f9 f9Var5 = new f9();
                    if (bArr4 != null && bArr4.length > 0) {
                        f9Var5.parseFrom(bArr4);
                    }
                    this.H = f9Var5;
                }
                zArr[28] = true;
                return 0;
            case 29:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    f9 f9Var6 = new f9();
                    if (bArr5 != null && bArr5.length > 0) {
                        f9Var6.parseFrom(bArr5);
                    }
                    this.I = f9Var6;
                }
                zArr[29] = true;
                return 0;
            case 30:
                this.f238197J = aVar3.h(iIntValue);
                zArr[30] = true;
                return 0;
            case 31:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i28);
                    x2 x2Var3 = new x2();
                    if (bArr6 != null && bArr6.length > 0) {
                        x2Var3.parseFrom(bArr6);
                    }
                    this.K = x2Var3;
                }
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
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i29);
                    sb sbVar3 = new sb();
                    if (bArr7 != null && bArr7.length > 0) {
                        sbVar3.parseFrom(bArr7);
                    }
                    this.P = sbVar3;
                }
                zArr[35] = true;
                return 0;
            case 36:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i36 = 0; i36 < size8; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i36);
                    b9 b9Var = new b9();
                    if (bArr8 != null && bArr8.length > 0) {
                        b9Var.parseFrom(bArr8);
                    }
                    this.Q.add(b9Var);
                }
                zArr[36] = true;
                return 0;
            case 37:
                this.R = aVar3.k(iIntValue);
                zArr[37] = true;
                return 0;
            case 38:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i37 = 0; i37 < size9; i37++) {
                    byte[] bArr9 = (byte[]) linkedListJ9.get(i37);
                    z8 z8Var3 = new z8();
                    if (bArr9 != null && bArr9.length > 0) {
                        z8Var3.parseFrom(bArr9);
                    }
                    this.S = z8Var3;
                }
                zArr[38] = true;
                return 0;
            case 39:
                this.T = aVar3.h(iIntValue);
                zArr[39] = true;
                return 0;
            case 40:
                this.U = aVar3.k(iIntValue);
                zArr[40] = true;
                return 0;
            case 41:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i38 = 0; i38 < size10; i38++) {
                    byte[] bArr10 = (byte[]) linkedListJ10.get(i38);
                    d3 d3Var3 = new d3();
                    if (bArr10 != null && bArr10.length > 0) {
                        d3Var3.parseFrom(bArr10);
                    }
                    this.V = d3Var3;
                }
                zArr[41] = true;
                return 0;
            case 42:
                LinkedList linkedListJ11 = aVar3.j(iIntValue);
                int size11 = linkedListJ11.size();
                for (int i39 = 0; i39 < size11; i39++) {
                    byte[] bArr11 = (byte[]) linkedListJ11.get(i39);
                    c9 c9Var = new c9();
                    if (bArr11 != null && bArr11.length > 0) {
                        c9Var.parseFrom(bArr11);
                    }
                    this.W.add(c9Var);
                }
                zArr[42] = true;
                return 0;
            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
                LinkedList linkedListJ12 = aVar3.j(iIntValue);
                int size12 = linkedListJ12.size();
                for (int i46 = 0; i46 < size12; i46++) {
                    byte[] bArr12 = (byte[]) linkedListJ12.get(i46);
                    f3 f3Var3 = new f3();
                    if (bArr12 != null && bArr12.length > 0) {
                        f3Var3.parseFrom(bArr12);
                    }
                    this.X = f3Var3;
                }
                zArr[43] = true;
                return 0;
            case 44:
                LinkedList linkedListJ13 = aVar3.j(iIntValue);
                int size13 = linkedListJ13.size();
                for (int i47 = 0; i47 < size13; i47++) {
                    byte[] bArr13 = (byte[]) linkedListJ13.get(i47);
                    e9 e9Var3 = new e9();
                    if (bArr13 != null && bArr13.length > 0) {
                        e9Var3.parseFrom(bArr13);
                    }
                    this.Y = e9Var3;
                }
                zArr[44] = true;
                return 0;
            case 45:
                LinkedList linkedListJ14 = aVar3.j(iIntValue);
                int size14 = linkedListJ14.size();
                for (int i48 = 0; i48 < size14; i48++) {
                    byte[] bArr14 = (byte[]) linkedListJ14.get(i48);
                    pb pbVar = new pb();
                    if (bArr14 != null && bArr14.length > 0) {
                        pbVar.parseFrom(bArr14);
                    }
                    this.Z.add(pbVar);
                }
                zArr[45] = true;
                return 0;
            case 46:
                LinkedList linkedListJ15 = aVar3.j(iIntValue);
                int size15 = linkedListJ15.size();
                for (int i49 = 0; i49 < size15; i49++) {
                    byte[] bArr15 = (byte[]) linkedListJ15.get(i49);
                    d9 d9Var3 = new d9();
                    if (bArr15 != null && bArr15.length > 0) {
                        d9Var3.parseFrom(bArr15);
                    }
                    this.f238209p0 = d9Var3;
                }
                zArr[46] = true;
                return 0;
            case 47:
                this.f238222x0 = aVar3.h(iIntValue);
                zArr[47] = true;
                return 0;
            case 48:
                this.f238224y0 = aVar3.h(iIntValue);
                zArr[48] = true;
                return 0;
            case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
                LinkedList linkedListJ16 = aVar3.j(iIntValue);
                int size16 = linkedListJ16.size();
                for (int i56 = 0; i56 < size16; i56++) {
                    byte[] bArr16 = (byte[]) linkedListJ16.get(i56);
                    b3 b3Var3 = new b3();
                    if (bArr16 != null && bArr16.length > 0) {
                        b3Var3.parseFrom(bArr16);
                    }
                    this.f238204l1 = b3Var3;
                }
                zArr[49] = true;
                return 0;
            case 50:
                LinkedList linkedListJ17 = aVar3.j(iIntValue);
                int size17 = linkedListJ17.size();
                for (int i57 = 0; i57 < size17; i57++) {
                    byte[] bArr17 = (byte[]) linkedListJ17.get(i57);
                    k1 k1Var3 = new k1();
                    if (bArr17 != null && bArr17.length > 0) {
                        k1Var3.parseFrom(bArr17);
                    }
                    this.f238210p1 = k1Var3;
                }
                zArr[50] = true;
                return 0;
            default:
                return -1;
        }
    }
}
