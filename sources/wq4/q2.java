package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class q2 extends df5 {
    public int A;
    public int B;
    public String C;
    public String D;
    public String E;
    public String F;
    public String G;
    public int H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public int f407935J;
    public int K;
    public String L;
    public String M;
    public int N;
    public String P;
    public p2 Q;

    /* renamed from: d, reason: collision with root package name */
    public String f407936d;

    /* renamed from: e, reason: collision with root package name */
    public int f407937e;

    /* renamed from: f, reason: collision with root package name */
    public String f407938f;

    /* renamed from: g, reason: collision with root package name */
    public int f407939g;

    /* renamed from: h, reason: collision with root package name */
    public String f407940h;

    /* renamed from: i, reason: collision with root package name */
    public String f407941i;

    /* renamed from: m, reason: collision with root package name */
    public long f407942m;

    /* renamed from: n, reason: collision with root package name */
    public j3 f407943n;

    /* renamed from: o, reason: collision with root package name */
    public int f407944o;

    /* renamed from: p, reason: collision with root package name */
    public int f407945p;

    /* renamed from: q, reason: collision with root package name */
    public int f407946q;

    /* renamed from: r, reason: collision with root package name */
    public String f407947r;

    /* renamed from: s, reason: collision with root package name */
    public int f407948s;

    /* renamed from: t, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f407949t;

    /* renamed from: u, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f407950u;

    /* renamed from: v, reason: collision with root package name */
    public long f407951v;

    /* renamed from: w, reason: collision with root package name */
    public String f407952w;

    /* renamed from: x, reason: collision with root package name */
    public String f407953x;

    /* renamed from: y, reason: collision with root package name */
    public String f407954y;

    /* renamed from: z, reason: collision with root package name */
    public int f407955z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof q2)) {
            return false;
        }
        q2 q2Var = (q2) fVar;
        return oy0.f.a(this.BaseRequest, q2Var.BaseRequest) && oy0.f.a(this.f407936d, q2Var.f407936d) && oy0.f.a(Integer.valueOf(this.f407937e), Integer.valueOf(q2Var.f407937e)) && oy0.f.a(this.f407938f, q2Var.f407938f) && oy0.f.a(Integer.valueOf(this.f407939g), Integer.valueOf(q2Var.f407939g)) && oy0.f.a(this.f407940h, q2Var.f407940h) && oy0.f.a(this.f407941i, q2Var.f407941i) && oy0.f.a(Long.valueOf(this.f407942m), Long.valueOf(q2Var.f407942m)) && oy0.f.a(this.f407943n, q2Var.f407943n) && oy0.f.a(Integer.valueOf(this.f407944o), Integer.valueOf(q2Var.f407944o)) && oy0.f.a(Integer.valueOf(this.f407945p), Integer.valueOf(q2Var.f407945p)) && oy0.f.a(Integer.valueOf(this.f407946q), Integer.valueOf(q2Var.f407946q)) && oy0.f.a(this.f407947r, q2Var.f407947r) && oy0.f.a(Integer.valueOf(this.f407948s), Integer.valueOf(q2Var.f407948s)) && oy0.f.a(this.f407949t, q2Var.f407949t) && oy0.f.a(this.f407950u, q2Var.f407950u) && oy0.f.a(Long.valueOf(this.f407951v), Long.valueOf(q2Var.f407951v)) && oy0.f.a(this.f407952w, q2Var.f407952w) && oy0.f.a(this.f407953x, q2Var.f407953x) && oy0.f.a(this.f407954y, q2Var.f407954y) && oy0.f.a(Integer.valueOf(this.f407955z), Integer.valueOf(q2Var.f407955z)) && oy0.f.a(Integer.valueOf(this.A), Integer.valueOf(q2Var.A)) && oy0.f.a(Integer.valueOf(this.B), Integer.valueOf(q2Var.B)) && oy0.f.a(this.C, q2Var.C) && oy0.f.a(this.D, q2Var.D) && oy0.f.a(this.E, q2Var.E) && oy0.f.a(this.F, q2Var.F) && oy0.f.a(this.G, q2Var.G) && oy0.f.a(Integer.valueOf(this.H), Integer.valueOf(q2Var.H)) && oy0.f.a(Integer.valueOf(this.I), Integer.valueOf(q2Var.I)) && oy0.f.a(Integer.valueOf(this.f407935J), Integer.valueOf(q2Var.f407935J)) && oy0.f.a(Integer.valueOf(this.K), Integer.valueOf(q2Var.K)) && oy0.f.a(this.L, q2Var.L) && oy0.f.a(this.M, q2Var.M) && oy0.f.a(Integer.valueOf(this.N), Integer.valueOf(q2Var.N)) && oy0.f.a(this.P, q2Var.P) && oy0.f.a(this.Q, q2Var.Q);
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
            String str = this.f407936d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f407937e);
            String str2 = this.f407938f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.e(5, this.f407939g);
            String str3 = this.f407940h;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            String str4 = this.f407941i;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            aVar.h(8, this.f407942m);
            j3 j3Var = this.f407943n;
            if (j3Var != null) {
                aVar.i(9, j3Var.computeSize());
                this.f407943n.writeFields(aVar);
            }
            aVar.e(10, this.f407944o);
            aVar.e(11, this.f407945p);
            aVar.e(12, this.f407946q);
            String str5 = this.f407947r;
            if (str5 != null) {
                aVar.j(13, str5);
            }
            aVar.e(14, this.f407948s);
            com.tencent.mm.protobuf.g gVar = this.f407949t;
            if (gVar != null) {
                aVar.b(15, gVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f407950u;
            if (gVar2 != null) {
                aVar.b(16, gVar2);
            }
            aVar.h(17, this.f407951v);
            String str6 = this.f407952w;
            if (str6 != null) {
                aVar.j(18, str6);
            }
            String str7 = this.f407953x;
            if (str7 != null) {
                aVar.j(19, str7);
            }
            String str8 = this.f407954y;
            if (str8 != null) {
                aVar.j(20, str8);
            }
            aVar.e(21, this.f407955z);
            aVar.e(22, this.A);
            aVar.e(23, this.B);
            String str9 = this.C;
            if (str9 != null) {
                aVar.j(24, str9);
            }
            String str10 = this.D;
            if (str10 != null) {
                aVar.j(25, str10);
            }
            String str11 = this.E;
            if (str11 != null) {
                aVar.j(26, str11);
            }
            String str12 = this.F;
            if (str12 != null) {
                aVar.j(27, str12);
            }
            String str13 = this.G;
            if (str13 != null) {
                aVar.j(28, str13);
            }
            aVar.e(29, this.H);
            aVar.e(30, this.I);
            aVar.e(31, this.f407935J);
            aVar.e(32, this.K);
            String str14 = this.L;
            if (str14 != null) {
                aVar.j(33, str14);
            }
            String str15 = this.M;
            if (str15 != null) {
                aVar.j(34, str15);
            }
            aVar.e(35, this.N);
            String str16 = this.P;
            if (str16 != null) {
                aVar.j(36, str16);
            }
            p2 p2Var = this.Q;
            if (p2Var != null) {
                aVar.i(37, p2Var.computeSize());
                this.Q.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? gl5.a.i(1, jdVar2.computeSize()) + 0 : 0;
            String str17 = this.f407936d;
            if (str17 != null) {
                i17 += gl5.a.j(2, str17);
            }
            int iE = i17 + gl5.a.e(3, this.f407937e);
            String str18 = this.f407938f;
            if (str18 != null) {
                iE += gl5.a.j(4, str18);
            }
            int iE2 = iE + gl5.a.e(5, this.f407939g);
            String str19 = this.f407940h;
            if (str19 != null) {
                iE2 += gl5.a.j(6, str19);
            }
            String str20 = this.f407941i;
            if (str20 != null) {
                iE2 += gl5.a.j(7, str20);
            }
            int iH = iE2 + gl5.a.h(8, this.f407942m);
            j3 j3Var2 = this.f407943n;
            if (j3Var2 != null) {
                iH += gl5.a.i(9, j3Var2.computeSize());
            }
            int iE3 = iH + gl5.a.e(10, this.f407944o) + gl5.a.e(11, this.f407945p) + gl5.a.e(12, this.f407946q);
            String str21 = this.f407947r;
            if (str21 != null) {
                iE3 += gl5.a.j(13, str21);
            }
            int iE4 = iE3 + gl5.a.e(14, this.f407948s);
            com.tencent.mm.protobuf.g gVar3 = this.f407949t;
            if (gVar3 != null) {
                iE4 += gl5.a.b(15, gVar3);
            }
            com.tencent.mm.protobuf.g gVar4 = this.f407950u;
            if (gVar4 != null) {
                iE4 += gl5.a.b(16, gVar4);
            }
            int iH2 = iE4 + gl5.a.h(17, this.f407951v);
            String str22 = this.f407952w;
            if (str22 != null) {
                iH2 += gl5.a.j(18, str22);
            }
            String str23 = this.f407953x;
            if (str23 != null) {
                iH2 += gl5.a.j(19, str23);
            }
            String str24 = this.f407954y;
            if (str24 != null) {
                iH2 += gl5.a.j(20, str24);
            }
            int iE5 = iH2 + gl5.a.e(21, this.f407955z) + gl5.a.e(22, this.A) + gl5.a.e(23, this.B);
            String str25 = this.C;
            if (str25 != null) {
                iE5 += gl5.a.j(24, str25);
            }
            String str26 = this.D;
            if (str26 != null) {
                iE5 += gl5.a.j(25, str26);
            }
            String str27 = this.E;
            if (str27 != null) {
                iE5 += gl5.a.j(26, str27);
            }
            String str28 = this.F;
            if (str28 != null) {
                iE5 += gl5.a.j(27, str28);
            }
            String str29 = this.G;
            if (str29 != null) {
                iE5 += gl5.a.j(28, str29);
            }
            int iE6 = iE5 + gl5.a.e(29, this.H) + gl5.a.e(30, this.I) + gl5.a.e(31, this.f407935J) + gl5.a.e(32, this.K);
            String str30 = this.L;
            if (str30 != null) {
                iE6 += gl5.a.j(33, str30);
            }
            String str31 = this.M;
            if (str31 != null) {
                iE6 += gl5.a.j(34, str31);
            }
            int iE7 = iE6 + gl5.a.e(35, this.N);
            String str32 = this.P;
            if (str32 != null) {
                iE7 += gl5.a.j(36, str32);
            }
            p2 p2Var2 = this.Q;
            return p2Var2 != null ? iE7 + gl5.a.i(37, p2Var2.computeSize()) : iE7;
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
        q2 q2Var = (q2) objArr[1];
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
                    q2Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                q2Var.f407936d = aVar3.k(iIntValue);
                return 0;
            case 3:
                q2Var.f407937e = aVar3.g(iIntValue);
                return 0;
            case 4:
                q2Var.f407938f = aVar3.k(iIntValue);
                return 0;
            case 5:
                q2Var.f407939g = aVar3.g(iIntValue);
                return 0;
            case 6:
                q2Var.f407940h = aVar3.k(iIntValue);
                return 0;
            case 7:
                q2Var.f407941i = aVar3.k(iIntValue);
                return 0;
            case 8:
                q2Var.f407942m = aVar3.i(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    j3 j3Var3 = new j3();
                    if (bArr2 != null && bArr2.length > 0) {
                        j3Var3.parseFrom(bArr2);
                    }
                    q2Var.f407943n = j3Var3;
                }
                return 0;
            case 10:
                q2Var.f407944o = aVar3.g(iIntValue);
                return 0;
            case 11:
                q2Var.f407945p = aVar3.g(iIntValue);
                return 0;
            case 12:
                q2Var.f407946q = aVar3.g(iIntValue);
                return 0;
            case 13:
                q2Var.f407947r = aVar3.k(iIntValue);
                return 0;
            case 14:
                q2Var.f407948s = aVar3.g(iIntValue);
                return 0;
            case 15:
                q2Var.f407949t = aVar3.d(iIntValue);
                return 0;
            case 16:
                q2Var.f407950u = aVar3.d(iIntValue);
                return 0;
            case 17:
                q2Var.f407951v = aVar3.i(iIntValue);
                return 0;
            case 18:
                q2Var.f407952w = aVar3.k(iIntValue);
                return 0;
            case 19:
                q2Var.f407953x = aVar3.k(iIntValue);
                return 0;
            case 20:
                q2Var.f407954y = aVar3.k(iIntValue);
                return 0;
            case 21:
                q2Var.f407955z = aVar3.g(iIntValue);
                return 0;
            case 22:
                q2Var.A = aVar3.g(iIntValue);
                return 0;
            case 23:
                q2Var.B = aVar3.g(iIntValue);
                return 0;
            case 24:
                q2Var.C = aVar3.k(iIntValue);
                return 0;
            case 25:
                q2Var.D = aVar3.k(iIntValue);
                return 0;
            case 26:
                q2Var.E = aVar3.k(iIntValue);
                return 0;
            case 27:
                q2Var.F = aVar3.k(iIntValue);
                return 0;
            case 28:
                q2Var.G = aVar3.k(iIntValue);
                return 0;
            case 29:
                q2Var.H = aVar3.g(iIntValue);
                return 0;
            case 30:
                q2Var.I = aVar3.g(iIntValue);
                return 0;
            case 31:
                q2Var.f407935J = aVar3.g(iIntValue);
                return 0;
            case 32:
                q2Var.K = aVar3.g(iIntValue);
                return 0;
            case 33:
                q2Var.L = aVar3.k(iIntValue);
                return 0;
            case 34:
                q2Var.M = aVar3.k(iIntValue);
                return 0;
            case 35:
                q2Var.N = aVar3.g(iIntValue);
                return 0;
            case 36:
                q2Var.P = aVar3.k(iIntValue);
                return 0;
            case 37:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    p2 p2Var3 = new p2();
                    if (bArr3 != null && bArr3.length > 0) {
                        p2Var3.parseFrom(bArr3);
                    }
                    q2Var.Q = p2Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
