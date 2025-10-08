package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class pv2 extends yf5 {
    public String A;
    public String B;
    public String C;
    public k75 D;
    public String E;
    public String F;
    public int G;
    public String H;
    public nt3 I;

    /* renamed from: J, reason: collision with root package name */
    public int f407667J;
    public int K;
    public cq3 L;
    public String M;
    public String N;
    public kv2 P;
    public qv2 Q;

    /* renamed from: f, reason: collision with root package name */
    public String f407670f;

    /* renamed from: g, reason: collision with root package name */
    public long f407671g;

    /* renamed from: h, reason: collision with root package name */
    public int f407672h;

    /* renamed from: i, reason: collision with root package name */
    public long f407673i;

    /* renamed from: m, reason: collision with root package name */
    public int f407674m;

    /* renamed from: n, reason: collision with root package name */
    public long f407675n;

    /* renamed from: o, reason: collision with root package name */
    public int f407676o;

    /* renamed from: p, reason: collision with root package name */
    public int f407677p;

    /* renamed from: q, reason: collision with root package name */
    public int f407678q;

    /* renamed from: r, reason: collision with root package name */
    public int f407679r;

    /* renamed from: s, reason: collision with root package name */
    public int f407680s;

    /* renamed from: t, reason: collision with root package name */
    public String f407681t;

    /* renamed from: u, reason: collision with root package name */
    public String f407682u;

    /* renamed from: v, reason: collision with root package name */
    public String f407683v;

    /* renamed from: w, reason: collision with root package name */
    public String f407684w;

    /* renamed from: z, reason: collision with root package name */
    public int f407687z;

    /* renamed from: d, reason: collision with root package name */
    public int f407668d = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f407669e = "ok";

    /* renamed from: x, reason: collision with root package name */
    public final LinkedList f407685x = new LinkedList();

    /* renamed from: y, reason: collision with root package name */
    public final LinkedList f407686y = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pv2)) {
            return false;
        }
        pv2 pv2Var = (pv2) fVar;
        return oy0.f.a(this.BaseResponse, pv2Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f407668d), Integer.valueOf(pv2Var.f407668d)) && oy0.f.a(this.f407669e, pv2Var.f407669e) && oy0.f.a(this.f407670f, pv2Var.f407670f) && oy0.f.a(Long.valueOf(this.f407671g), Long.valueOf(pv2Var.f407671g)) && oy0.f.a(Integer.valueOf(this.f407672h), Integer.valueOf(pv2Var.f407672h)) && oy0.f.a(Long.valueOf(this.f407673i), Long.valueOf(pv2Var.f407673i)) && oy0.f.a(Integer.valueOf(this.f407674m), Integer.valueOf(pv2Var.f407674m)) && oy0.f.a(Long.valueOf(this.f407675n), Long.valueOf(pv2Var.f407675n)) && oy0.f.a(Integer.valueOf(this.f407676o), Integer.valueOf(pv2Var.f407676o)) && oy0.f.a(Integer.valueOf(this.f407677p), Integer.valueOf(pv2Var.f407677p)) && oy0.f.a(Integer.valueOf(this.f407678q), Integer.valueOf(pv2Var.f407678q)) && oy0.f.a(Integer.valueOf(this.f407679r), Integer.valueOf(pv2Var.f407679r)) && oy0.f.a(Integer.valueOf(this.f407680s), Integer.valueOf(pv2Var.f407680s)) && oy0.f.a(this.f407681t, pv2Var.f407681t) && oy0.f.a(this.f407682u, pv2Var.f407682u) && oy0.f.a(this.f407683v, pv2Var.f407683v) && oy0.f.a(this.f407684w, pv2Var.f407684w) && oy0.f.a(this.f407685x, pv2Var.f407685x) && oy0.f.a(this.f407686y, pv2Var.f407686y) && oy0.f.a(Integer.valueOf(this.f407687z), Integer.valueOf(pv2Var.f407687z)) && oy0.f.a(this.A, pv2Var.A) && oy0.f.a(this.B, pv2Var.B) && oy0.f.a(this.C, pv2Var.C) && oy0.f.a(this.D, pv2Var.D) && oy0.f.a(this.E, pv2Var.E) && oy0.f.a(this.F, pv2Var.F) && oy0.f.a(Integer.valueOf(this.G), Integer.valueOf(pv2Var.G)) && oy0.f.a(this.H, pv2Var.H) && oy0.f.a(this.I, pv2Var.I) && oy0.f.a(Integer.valueOf(this.f407667J), Integer.valueOf(pv2Var.f407667J)) && oy0.f.a(Integer.valueOf(this.K), Integer.valueOf(pv2Var.K)) && oy0.f.a(this.L, pv2Var.L) && oy0.f.a(this.M, pv2Var.M) && oy0.f.a(this.N, pv2Var.N) && oy0.f.a(this.P, pv2Var.P) && oy0.f.a(this.Q, pv2Var.Q);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f407686y;
        LinkedList linkedList2 = this.f407685x;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f407668d);
            String str = this.f407669e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f407670f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.h(5, this.f407671g);
            aVar.e(6, this.f407672h);
            aVar.h(7, this.f407673i);
            aVar.e(8, this.f407674m);
            aVar.h(9, this.f407675n);
            aVar.e(10, this.f407676o);
            aVar.e(11, this.f407677p);
            aVar.e(12, this.f407678q);
            aVar.e(13, this.f407679r);
            aVar.e(14, this.f407680s);
            String str3 = this.f407681t;
            if (str3 != null) {
                aVar.j(15, str3);
            }
            String str4 = this.f407682u;
            if (str4 != null) {
                aVar.j(16, str4);
            }
            String str5 = this.f407683v;
            if (str5 != null) {
                aVar.j(17, str5);
            }
            String str6 = this.f407684w;
            if (str6 != null) {
                aVar.j(18, str6);
            }
            aVar.g(19, 8, linkedList2);
            aVar.g(20, 8, linkedList);
            aVar.e(21, this.f407687z);
            String str7 = this.A;
            if (str7 != null) {
                aVar.j(22, str7);
            }
            String str8 = this.B;
            if (str8 != null) {
                aVar.j(23, str8);
            }
            String str9 = this.C;
            if (str9 != null) {
                aVar.j(24, str9);
            }
            k75 k75Var = this.D;
            if (k75Var != null) {
                aVar.i(25, k75Var.computeSize());
                this.D.writeFields(aVar);
            }
            String str10 = this.E;
            if (str10 != null) {
                aVar.j(26, str10);
            }
            String str11 = this.F;
            if (str11 != null) {
                aVar.j(27, str11);
            }
            aVar.e(28, this.G);
            String str12 = this.H;
            if (str12 != null) {
                aVar.j(29, str12);
            }
            nt3 nt3Var = this.I;
            if (nt3Var != null) {
                aVar.i(30, nt3Var.computeSize());
                this.I.writeFields(aVar);
            }
            aVar.e(31, this.f407667J);
            aVar.e(32, this.K);
            cq3 cq3Var = this.L;
            if (cq3Var != null) {
                aVar.i(33, cq3Var.computeSize());
                this.L.writeFields(aVar);
            }
            String str13 = this.M;
            if (str13 != null) {
                aVar.j(34, str13);
            }
            String str14 = this.N;
            if (str14 != null) {
                aVar.j(35, str14);
            }
            kv2 kv2Var = this.P;
            if (kv2Var != null) {
                aVar.i(36, kv2Var.computeSize());
                this.P.writeFields(aVar);
            }
            qv2 qv2Var = this.Q;
            if (qv2Var != null) {
                aVar.i(37, qv2Var.computeSize());
                this.Q.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0) + gl5.a.e(2, this.f407668d);
            String str15 = this.f407669e;
            if (str15 != null) {
                i17 += gl5.a.j(3, str15);
            }
            String str16 = this.f407670f;
            if (str16 != null) {
                i17 += gl5.a.j(4, str16);
            }
            int iH = i17 + gl5.a.h(5, this.f407671g) + gl5.a.e(6, this.f407672h) + gl5.a.h(7, this.f407673i) + gl5.a.e(8, this.f407674m) + gl5.a.h(9, this.f407675n) + gl5.a.e(10, this.f407676o) + gl5.a.e(11, this.f407677p) + gl5.a.e(12, this.f407678q) + gl5.a.e(13, this.f407679r) + gl5.a.e(14, this.f407680s);
            String str17 = this.f407681t;
            if (str17 != null) {
                iH += gl5.a.j(15, str17);
            }
            String str18 = this.f407682u;
            if (str18 != null) {
                iH += gl5.a.j(16, str18);
            }
            String str19 = this.f407683v;
            if (str19 != null) {
                iH += gl5.a.j(17, str19);
            }
            String str20 = this.f407684w;
            if (str20 != null) {
                iH += gl5.a.j(18, str20);
            }
            int iG = iH + gl5.a.g(19, 8, linkedList2) + gl5.a.g(20, 8, linkedList) + gl5.a.e(21, this.f407687z);
            String str21 = this.A;
            if (str21 != null) {
                iG += gl5.a.j(22, str21);
            }
            String str22 = this.B;
            if (str22 != null) {
                iG += gl5.a.j(23, str22);
            }
            String str23 = this.C;
            if (str23 != null) {
                iG += gl5.a.j(24, str23);
            }
            k75 k75Var2 = this.D;
            if (k75Var2 != null) {
                iG += gl5.a.i(25, k75Var2.computeSize());
            }
            String str24 = this.E;
            if (str24 != null) {
                iG += gl5.a.j(26, str24);
            }
            String str25 = this.F;
            if (str25 != null) {
                iG += gl5.a.j(27, str25);
            }
            int iE = iG + gl5.a.e(28, this.G);
            String str26 = this.H;
            if (str26 != null) {
                iE += gl5.a.j(29, str26);
            }
            nt3 nt3Var2 = this.I;
            if (nt3Var2 != null) {
                iE += gl5.a.i(30, nt3Var2.computeSize());
            }
            int iE2 = iE + gl5.a.e(31, this.f407667J) + gl5.a.e(32, this.K);
            cq3 cq3Var2 = this.L;
            if (cq3Var2 != null) {
                iE2 += gl5.a.i(33, cq3Var2.computeSize());
            }
            String str27 = this.M;
            if (str27 != null) {
                iE2 += gl5.a.j(34, str27);
            }
            String str28 = this.N;
            if (str28 != null) {
                iE2 += gl5.a.j(35, str28);
            }
            kv2 kv2Var2 = this.P;
            if (kv2Var2 != null) {
                iE2 += gl5.a.i(36, kv2Var2.computeSize());
            }
            qv2 qv2Var2 = this.Q;
            return qv2Var2 != null ? iE2 + gl5.a.i(37, qv2Var2.computeSize()) : iE2;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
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
        pv2 pv2Var = (pv2) objArr[1];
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
                    pv2Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                pv2Var.f407668d = aVar3.g(iIntValue);
                return 0;
            case 3:
                pv2Var.f407669e = aVar3.k(iIntValue);
                return 0;
            case 4:
                pv2Var.f407670f = aVar3.k(iIntValue);
                return 0;
            case 5:
                pv2Var.f407671g = aVar3.i(iIntValue);
                return 0;
            case 6:
                pv2Var.f407672h = aVar3.g(iIntValue);
                return 0;
            case 7:
                pv2Var.f407673i = aVar3.i(iIntValue);
                return 0;
            case 8:
                pv2Var.f407674m = aVar3.g(iIntValue);
                return 0;
            case 9:
                pv2Var.f407675n = aVar3.i(iIntValue);
                return 0;
            case 10:
                pv2Var.f407676o = aVar3.g(iIntValue);
                return 0;
            case 11:
                pv2Var.f407677p = aVar3.g(iIntValue);
                return 0;
            case 12:
                pv2Var.f407678q = aVar3.g(iIntValue);
                return 0;
            case 13:
                pv2Var.f407679r = aVar3.g(iIntValue);
                return 0;
            case 14:
                pv2Var.f407680s = aVar3.g(iIntValue);
                return 0;
            case 15:
                pv2Var.f407681t = aVar3.k(iIntValue);
                return 0;
            case 16:
                pv2Var.f407682u = aVar3.k(iIntValue);
                return 0;
            case 17:
                pv2Var.f407683v = aVar3.k(iIntValue);
                return 0;
            case 18:
                pv2Var.f407684w = aVar3.k(iIntValue);
                return 0;
            case 19:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    qv2 qv2Var3 = new qv2();
                    if (bArr3 != null && bArr3.length > 0) {
                        qv2Var3.parseFrom(bArr3);
                    }
                    pv2Var.f407685x.add(qv2Var3);
                }
                return 0;
            case 20:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    lv2 lv2Var = new lv2();
                    if (bArr4 != null && bArr4.length > 0) {
                        lv2Var.parseFrom(bArr4);
                    }
                    pv2Var.f407686y.add(lv2Var);
                }
                return 0;
            case 21:
                pv2Var.f407687z = aVar3.g(iIntValue);
                return 0;
            case 22:
                pv2Var.A = aVar3.k(iIntValue);
                return 0;
            case 23:
                pv2Var.B = aVar3.k(iIntValue);
                return 0;
            case 24:
                pv2Var.C = aVar3.k(iIntValue);
                return 0;
            case 25:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    k75 k75Var3 = new k75();
                    if (bArr5 != null && bArr5.length > 0) {
                        k75Var3.parseFrom(bArr5);
                    }
                    pv2Var.D = k75Var3;
                }
                return 0;
            case 26:
                pv2Var.E = aVar3.k(iIntValue);
                return 0;
            case 27:
                pv2Var.F = aVar3.k(iIntValue);
                return 0;
            case 28:
                pv2Var.G = aVar3.g(iIntValue);
                return 0;
            case 29:
                pv2Var.H = aVar3.k(iIntValue);
                return 0;
            case 30:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    nt3 nt3Var3 = new nt3();
                    if (bArr6 != null && bArr6.length > 0) {
                        nt3Var3.parseFrom(bArr6);
                    }
                    pv2Var.I = nt3Var3;
                }
                return 0;
            case 31:
                pv2Var.f407667J = aVar3.g(iIntValue);
                return 0;
            case 32:
                pv2Var.K = aVar3.g(iIntValue);
                return 0;
            case 33:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i29);
                    cq3 cq3Var3 = new cq3();
                    if (bArr7 != null && bArr7.length > 0) {
                        cq3Var3.parseFrom(bArr7);
                    }
                    pv2Var.L = cq3Var3;
                }
                return 0;
            case 34:
                pv2Var.M = aVar3.k(iIntValue);
                return 0;
            case 35:
                pv2Var.N = aVar3.k(iIntValue);
                return 0;
            case 36:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ7.get(i36);
                    kv2 kv2Var3 = new kv2();
                    if (bArr8 != null && bArr8.length > 0) {
                        kv2Var3.parseFrom(bArr8);
                    }
                    pv2Var.P = kv2Var3;
                }
                return 0;
            case 37:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr9 = (byte[]) linkedListJ8.get(i37);
                    qv2 qv2Var4 = new qv2();
                    if (bArr9 != null && bArr9.length > 0) {
                        qv2Var4.parseFrom(bArr9);
                    }
                    pv2Var.Q = qv2Var4;
                }
                return 0;
            default:
                return -1;
        }
    }
}
