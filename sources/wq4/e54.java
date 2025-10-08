package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class e54 extends com.tencent.mm.protobuf.f {
    public boolean A;
    public int B;
    public String C;
    public v54 E;
    public g54 G;
    public boolean H;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public int f397933J;
    public boolean K;
    public boolean L;
    public long M;
    public boolean N;
    public int P;
    public String Q;
    public boolean R;
    public int S;
    public r54 T;

    /* renamed from: d, reason: collision with root package name */
    public String f397934d;

    /* renamed from: e, reason: collision with root package name */
    public String f397935e;

    /* renamed from: f, reason: collision with root package name */
    public String f397936f;

    /* renamed from: h, reason: collision with root package name */
    public String f397938h;

    /* renamed from: i, reason: collision with root package name */
    public String f397939i;

    /* renamed from: m, reason: collision with root package name */
    public String f397940m;

    /* renamed from: n, reason: collision with root package name */
    public int f397941n;

    /* renamed from: o, reason: collision with root package name */
    public String f397942o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f397943p;

    /* renamed from: q, reason: collision with root package name */
    public int f397944q;

    /* renamed from: r, reason: collision with root package name */
    public int f397945r;

    /* renamed from: s, reason: collision with root package name */
    public int f397946s;

    /* renamed from: t, reason: collision with root package name */
    public int f397947t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f397948u;

    /* renamed from: v, reason: collision with root package name */
    public long f397949v;

    /* renamed from: w, reason: collision with root package name */
    public String f397950w;

    /* renamed from: x, reason: collision with root package name */
    public String f397951x;

    /* renamed from: y, reason: collision with root package name */
    public r54 f397952y;

    /* renamed from: z, reason: collision with root package name */
    public c64 f397953z;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f397937g = new LinkedList();
    public final LinkedList D = new LinkedList();
    public final LinkedList F = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e54)) {
            return false;
        }
        e54 e54Var = (e54) fVar;
        return oy0.f.a(this.f397934d, e54Var.f397934d) && oy0.f.a(this.f397935e, e54Var.f397935e) && oy0.f.a(this.f397936f, e54Var.f397936f) && oy0.f.a(this.f397937g, e54Var.f397937g) && oy0.f.a(this.f397938h, e54Var.f397938h) && oy0.f.a(this.f397939i, e54Var.f397939i) && oy0.f.a(this.f397940m, e54Var.f397940m) && oy0.f.a(Integer.valueOf(this.f397941n), Integer.valueOf(e54Var.f397941n)) && oy0.f.a(this.f397942o, e54Var.f397942o) && oy0.f.a(Boolean.valueOf(this.f397943p), Boolean.valueOf(e54Var.f397943p)) && oy0.f.a(Integer.valueOf(this.f397944q), Integer.valueOf(e54Var.f397944q)) && oy0.f.a(Integer.valueOf(this.f397945r), Integer.valueOf(e54Var.f397945r)) && oy0.f.a(Integer.valueOf(this.f397946s), Integer.valueOf(e54Var.f397946s)) && oy0.f.a(Integer.valueOf(this.f397947t), Integer.valueOf(e54Var.f397947t)) && oy0.f.a(Boolean.valueOf(this.f397948u), Boolean.valueOf(e54Var.f397948u)) && oy0.f.a(Long.valueOf(this.f397949v), Long.valueOf(e54Var.f397949v)) && oy0.f.a(this.f397950w, e54Var.f397950w) && oy0.f.a(this.f397951x, e54Var.f397951x) && oy0.f.a(this.f397952y, e54Var.f397952y) && oy0.f.a(this.f397953z, e54Var.f397953z) && oy0.f.a(Boolean.valueOf(this.A), Boolean.valueOf(e54Var.A)) && oy0.f.a(Integer.valueOf(this.B), Integer.valueOf(e54Var.B)) && oy0.f.a(this.C, e54Var.C) && oy0.f.a(this.D, e54Var.D) && oy0.f.a(this.E, e54Var.E) && oy0.f.a(this.F, e54Var.F) && oy0.f.a(this.G, e54Var.G) && oy0.f.a(Boolean.valueOf(this.H), Boolean.valueOf(e54Var.H)) && oy0.f.a(this.I, e54Var.I) && oy0.f.a(Integer.valueOf(this.f397933J), Integer.valueOf(e54Var.f397933J)) && oy0.f.a(Boolean.valueOf(this.K), Boolean.valueOf(e54Var.K)) && oy0.f.a(Boolean.valueOf(this.L), Boolean.valueOf(e54Var.L)) && oy0.f.a(Long.valueOf(this.M), Long.valueOf(e54Var.M)) && oy0.f.a(Boolean.valueOf(this.N), Boolean.valueOf(e54Var.N)) && oy0.f.a(Integer.valueOf(this.P), Integer.valueOf(e54Var.P)) && oy0.f.a(this.Q, e54Var.Q) && oy0.f.a(Boolean.valueOf(this.R), Boolean.valueOf(e54Var.R)) && oy0.f.a(Integer.valueOf(this.S), Integer.valueOf(e54Var.S)) && oy0.f.a(this.T, e54Var.T);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.F;
        LinkedList linkedList2 = this.D;
        LinkedList linkedList3 = this.f397937g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f397934d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f397935e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f397936f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.g(4, 8, linkedList3);
            String str4 = this.f397938h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f397939i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f397940m;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            aVar.e(8, this.f397941n);
            String str7 = this.f397942o;
            if (str7 != null) {
                aVar.j(9, str7);
            }
            aVar.a(10, this.f397943p);
            aVar.e(11, this.f397944q);
            aVar.e(12, this.f397945r);
            aVar.e(13, this.f397946s);
            aVar.e(14, this.f397947t);
            aVar.a(15, this.f397948u);
            aVar.h(16, this.f397949v);
            String str8 = this.f397950w;
            if (str8 != null) {
                aVar.j(17, str8);
            }
            String str9 = this.f397951x;
            if (str9 != null) {
                aVar.j(18, str9);
            }
            r54 r54Var = this.f397952y;
            if (r54Var != null) {
                aVar.i(19, r54Var.computeSize());
                this.f397952y.writeFields(aVar);
            }
            c64 c64Var = this.f397953z;
            if (c64Var != null) {
                aVar.i(20, c64Var.computeSize());
                this.f397953z.writeFields(aVar);
            }
            aVar.a(21, this.A);
            aVar.e(22, this.B);
            String str10 = this.C;
            if (str10 != null) {
                aVar.j(23, str10);
            }
            aVar.g(24, 8, linkedList2);
            v54 v54Var = this.E;
            if (v54Var != null) {
                aVar.i(25, v54Var.computeSize());
                this.E.writeFields(aVar);
            }
            aVar.g(26, 1, linkedList);
            g54 g54Var = this.G;
            if (g54Var != null) {
                aVar.i(27, g54Var.computeSize());
                this.G.writeFields(aVar);
            }
            aVar.a(28, this.H);
            String str11 = this.I;
            if (str11 != null) {
                aVar.j(29, str11);
            }
            aVar.e(30, this.f397933J);
            aVar.a(31, this.K);
            aVar.a(32, this.L);
            aVar.h(33, this.M);
            aVar.a(34, this.N);
            aVar.e(35, this.P);
            String str12 = this.Q;
            if (str12 != null) {
                aVar.j(36, str12);
            }
            aVar.a(37, this.R);
            aVar.e(38, this.S);
            r54 r54Var2 = this.T;
            if (r54Var2 != null) {
                aVar.i(39, r54Var2.computeSize());
                this.T.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str13 = this.f397934d;
            int iJ = str13 != null ? gl5.a.j(1, str13) + 0 : 0;
            String str14 = this.f397935e;
            if (str14 != null) {
                iJ += gl5.a.j(2, str14);
            }
            String str15 = this.f397936f;
            if (str15 != null) {
                iJ += gl5.a.j(3, str15);
            }
            int iG = iJ + gl5.a.g(4, 8, linkedList3);
            String str16 = this.f397938h;
            if (str16 != null) {
                iG += gl5.a.j(5, str16);
            }
            String str17 = this.f397939i;
            if (str17 != null) {
                iG += gl5.a.j(6, str17);
            }
            String str18 = this.f397940m;
            if (str18 != null) {
                iG += gl5.a.j(7, str18);
            }
            int iE = iG + gl5.a.e(8, this.f397941n);
            String str19 = this.f397942o;
            if (str19 != null) {
                iE += gl5.a.j(9, str19);
            }
            int iA = iE + gl5.a.a(10, this.f397943p) + gl5.a.e(11, this.f397944q) + gl5.a.e(12, this.f397945r) + gl5.a.e(13, this.f397946s) + gl5.a.e(14, this.f397947t) + gl5.a.a(15, this.f397948u) + gl5.a.h(16, this.f397949v);
            String str20 = this.f397950w;
            if (str20 != null) {
                iA += gl5.a.j(17, str20);
            }
            String str21 = this.f397951x;
            if (str21 != null) {
                iA += gl5.a.j(18, str21);
            }
            r54 r54Var3 = this.f397952y;
            if (r54Var3 != null) {
                iA += gl5.a.i(19, r54Var3.computeSize());
            }
            c64 c64Var2 = this.f397953z;
            if (c64Var2 != null) {
                iA += gl5.a.i(20, c64Var2.computeSize());
            }
            int iA2 = iA + gl5.a.a(21, this.A) + gl5.a.e(22, this.B);
            String str22 = this.C;
            if (str22 != null) {
                iA2 += gl5.a.j(23, str22);
            }
            int iG2 = iA2 + gl5.a.g(24, 8, linkedList2);
            v54 v54Var2 = this.E;
            if (v54Var2 != null) {
                iG2 += gl5.a.i(25, v54Var2.computeSize());
            }
            int iG3 = iG2 + gl5.a.g(26, 1, linkedList);
            g54 g54Var2 = this.G;
            if (g54Var2 != null) {
                iG3 += gl5.a.i(27, g54Var2.computeSize());
            }
            int iA3 = iG3 + gl5.a.a(28, this.H);
            String str23 = this.I;
            if (str23 != null) {
                iA3 += gl5.a.j(29, str23);
            }
            int iE2 = iA3 + gl5.a.e(30, this.f397933J) + gl5.a.a(31, this.K) + gl5.a.a(32, this.L) + gl5.a.h(33, this.M) + gl5.a.a(34, this.N) + gl5.a.e(35, this.P);
            String str24 = this.Q;
            if (str24 != null) {
                iE2 += gl5.a.j(36, str24);
            }
            int iA4 = iE2 + gl5.a.a(37, this.R) + gl5.a.e(38, this.S);
            r54 r54Var4 = this.T;
            return r54Var4 != null ? iA4 + gl5.a.i(39, r54Var4.computeSize()) : iA4;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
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
        e54 e54Var = (e54) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                e54Var.f397934d = aVar3.k(iIntValue);
                return 0;
            case 2:
                e54Var.f397935e = aVar3.k(iIntValue);
                return 0;
            case 3:
                e54Var.f397936f = aVar3.k(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    x54 x54Var = new x54();
                    if (bArr2 != null && bArr2.length > 0) {
                        x54Var.parseFrom(bArr2);
                    }
                    e54Var.f397937g.add(x54Var);
                }
                return 0;
            case 5:
                e54Var.f397938h = aVar3.k(iIntValue);
                return 0;
            case 6:
                e54Var.f397939i = aVar3.k(iIntValue);
                return 0;
            case 7:
                e54Var.f397940m = aVar3.k(iIntValue);
                return 0;
            case 8:
                e54Var.f397941n = aVar3.g(iIntValue);
                return 0;
            case 9:
                e54Var.f397942o = aVar3.k(iIntValue);
                return 0;
            case 10:
                e54Var.f397943p = aVar3.c(iIntValue);
                return 0;
            case 11:
                e54Var.f397944q = aVar3.g(iIntValue);
                return 0;
            case 12:
                e54Var.f397945r = aVar3.g(iIntValue);
                return 0;
            case 13:
                e54Var.f397946s = aVar3.g(iIntValue);
                return 0;
            case 14:
                e54Var.f397947t = aVar3.g(iIntValue);
                return 0;
            case 15:
                e54Var.f397948u = aVar3.c(iIntValue);
                return 0;
            case 16:
                e54Var.f397949v = aVar3.i(iIntValue);
                return 0;
            case 17:
                e54Var.f397950w = aVar3.k(iIntValue);
                return 0;
            case 18:
                e54Var.f397951x = aVar3.k(iIntValue);
                return 0;
            case 19:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    r54 r54Var5 = new r54();
                    if (bArr3 != null && bArr3.length > 0) {
                        r54Var5.parseFrom(bArr3);
                    }
                    e54Var.f397952y = r54Var5;
                }
                return 0;
            case 20:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    c64 c64Var3 = new c64();
                    if (bArr4 != null && bArr4.length > 0) {
                        c64Var3.parseFrom(bArr4);
                    }
                    e54Var.f397953z = c64Var3;
                }
                return 0;
            case 21:
                e54Var.A = aVar3.c(iIntValue);
                return 0;
            case 22:
                e54Var.B = aVar3.g(iIntValue);
                return 0;
            case 23:
                e54Var.C = aVar3.k(iIntValue);
                return 0;
            case 24:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
                    c64 c64Var4 = new c64();
                    if (bArr5 != null && bArr5.length > 0) {
                        c64Var4.parseFrom(bArr5);
                    }
                    e54Var.D.add(c64Var4);
                }
                return 0;
            case 25:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i27);
                    v54 v54Var3 = new v54();
                    if (bArr6 != null && bArr6.length > 0) {
                        v54Var3.parseFrom(bArr6);
                    }
                    e54Var.E = v54Var3;
                }
                return 0;
            case 26:
                e54Var.F.add(aVar3.k(iIntValue));
                return 0;
            case 27:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i28);
                    g54 g54Var3 = new g54();
                    if (bArr7 != null && bArr7.length > 0) {
                        g54Var3.parseFrom(bArr7);
                    }
                    e54Var.G = g54Var3;
                }
                return 0;
            case 28:
                e54Var.H = aVar3.c(iIntValue);
                return 0;
            case 29:
                e54Var.I = aVar3.k(iIntValue);
                return 0;
            case 30:
                e54Var.f397933J = aVar3.g(iIntValue);
                return 0;
            case 31:
                e54Var.K = aVar3.c(iIntValue);
                return 0;
            case 32:
                e54Var.L = aVar3.c(iIntValue);
                return 0;
            case 33:
                e54Var.M = aVar3.i(iIntValue);
                return 0;
            case 34:
                e54Var.N = aVar3.c(iIntValue);
                return 0;
            case 35:
                e54Var.P = aVar3.g(iIntValue);
                return 0;
            case 36:
                e54Var.Q = aVar3.k(iIntValue);
                return 0;
            case 37:
                e54Var.R = aVar3.c(iIntValue);
                return 0;
            case 38:
                e54Var.S = aVar3.g(iIntValue);
                return 0;
            case 39:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr8 = (byte[]) linkedListJ7.get(i29);
                    r54 r54Var6 = new r54();
                    if (bArr8 != null && bArr8.length > 0) {
                        r54Var6.parseFrom(bArr8);
                    }
                    e54Var.T = r54Var6;
                }
                return 0;
            default:
                return -1;
        }
    }
}
