package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class fn extends df5 {
    public String A;
    public String B;
    public String C;
    public String D;
    public int E;
    public String F;
    public int G;
    public int H;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public String f399196J;
    public String K;
    public int M;
    public String N;
    public String R;

    /* renamed from: d, reason: collision with root package name */
    public String f399197d;

    /* renamed from: e, reason: collision with root package name */
    public String f399198e;

    /* renamed from: f, reason: collision with root package name */
    public int f399199f;

    /* renamed from: g, reason: collision with root package name */
    public String f399200g;

    /* renamed from: h, reason: collision with root package name */
    public String f399201h;

    /* renamed from: i, reason: collision with root package name */
    public int f399202i;

    /* renamed from: m, reason: collision with root package name */
    public int f399203m;

    /* renamed from: n, reason: collision with root package name */
    public String f399204n;

    /* renamed from: o, reason: collision with root package name */
    public String f399205o;

    /* renamed from: p, reason: collision with root package name */
    public String f399206p;

    /* renamed from: q, reason: collision with root package name */
    public int f399207q;

    /* renamed from: r, reason: collision with root package name */
    public int f399208r;

    /* renamed from: s, reason: collision with root package name */
    public String f399209s;

    /* renamed from: t, reason: collision with root package name */
    public mm0 f399210t;

    /* renamed from: u, reason: collision with root package name */
    public String f399211u;

    /* renamed from: v, reason: collision with root package name */
    public int f399212v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f399213w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f399214x;

    /* renamed from: y, reason: collision with root package name */
    public String f399215y;

    /* renamed from: z, reason: collision with root package name */
    public String f399216z;
    public LinkedList L = new LinkedList();
    public boolean P = false;
    public boolean Q = false;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fn)) {
            return false;
        }
        fn fnVar = (fn) fVar;
        return oy0.f.a(this.BaseRequest, fnVar.BaseRequest) && oy0.f.a(this.f399197d, fnVar.f399197d) && oy0.f.a(this.f399198e, fnVar.f399198e) && oy0.f.a(Integer.valueOf(this.f399199f), Integer.valueOf(fnVar.f399199f)) && oy0.f.a(this.f399200g, fnVar.f399200g) && oy0.f.a(this.f399201h, fnVar.f399201h) && oy0.f.a(Integer.valueOf(this.f399202i), Integer.valueOf(fnVar.f399202i)) && oy0.f.a(Integer.valueOf(this.f399203m), Integer.valueOf(fnVar.f399203m)) && oy0.f.a(this.f399204n, fnVar.f399204n) && oy0.f.a(this.f399205o, fnVar.f399205o) && oy0.f.a(this.f399206p, fnVar.f399206p) && oy0.f.a(Integer.valueOf(this.f399207q), Integer.valueOf(fnVar.f399207q)) && oy0.f.a(Integer.valueOf(this.f399208r), Integer.valueOf(fnVar.f399208r)) && oy0.f.a(this.f399209s, fnVar.f399209s) && oy0.f.a(this.f399210t, fnVar.f399210t) && oy0.f.a(this.f399211u, fnVar.f399211u) && oy0.f.a(Integer.valueOf(this.f399212v), Integer.valueOf(fnVar.f399212v)) && oy0.f.a(Boolean.valueOf(this.f399213w), Boolean.valueOf(fnVar.f399213w)) && oy0.f.a(Boolean.valueOf(this.f399214x), Boolean.valueOf(fnVar.f399214x)) && oy0.f.a(this.f399215y, fnVar.f399215y) && oy0.f.a(this.f399216z, fnVar.f399216z) && oy0.f.a(this.A, fnVar.A) && oy0.f.a(this.B, fnVar.B) && oy0.f.a(this.C, fnVar.C) && oy0.f.a(this.D, fnVar.D) && oy0.f.a(Integer.valueOf(this.E), Integer.valueOf(fnVar.E)) && oy0.f.a(this.F, fnVar.F) && oy0.f.a(Integer.valueOf(this.G), Integer.valueOf(fnVar.G)) && oy0.f.a(Integer.valueOf(this.H), Integer.valueOf(fnVar.H)) && oy0.f.a(this.I, fnVar.I) && oy0.f.a(this.f399196J, fnVar.f399196J) && oy0.f.a(this.K, fnVar.K) && oy0.f.a(this.L, fnVar.L) && oy0.f.a(Integer.valueOf(this.M), Integer.valueOf(fnVar.M)) && oy0.f.a(this.N, fnVar.N) && oy0.f.a(Boolean.valueOf(this.P), Boolean.valueOf(fnVar.P)) && oy0.f.a(Boolean.valueOf(this.Q), Boolean.valueOf(fnVar.Q)) && oy0.f.a(this.R, fnVar.R);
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
            String str = this.f399197d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f399198e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f399199f);
            String str3 = this.f399200g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f399201h;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            aVar.e(7, this.f399202i);
            aVar.e(8, this.f399203m);
            String str5 = this.f399204n;
            if (str5 != null) {
                aVar.j(9, str5);
            }
            String str6 = this.f399205o;
            if (str6 != null) {
                aVar.j(10, str6);
            }
            String str7 = this.f399206p;
            if (str7 != null) {
                aVar.j(11, str7);
            }
            aVar.e(12, this.f399207q);
            aVar.e(13, this.f399208r);
            String str8 = this.f399209s;
            if (str8 != null) {
                aVar.j(14, str8);
            }
            mm0 mm0Var = this.f399210t;
            if (mm0Var != null) {
                aVar.i(15, mm0Var.computeSize());
                this.f399210t.writeFields(aVar);
            }
            String str9 = this.f399211u;
            if (str9 != null) {
                aVar.j(16, str9);
            }
            aVar.e(17, this.f399212v);
            aVar.a(18, this.f399213w);
            aVar.a(19, this.f399214x);
            String str10 = this.f399215y;
            if (str10 != null) {
                aVar.j(20, str10);
            }
            String str11 = this.f399216z;
            if (str11 != null) {
                aVar.j(21, str11);
            }
            String str12 = this.A;
            if (str12 != null) {
                aVar.j(22, str12);
            }
            String str13 = this.B;
            if (str13 != null) {
                aVar.j(23, str13);
            }
            String str14 = this.C;
            if (str14 != null) {
                aVar.j(24, str14);
            }
            String str15 = this.D;
            if (str15 != null) {
                aVar.j(25, str15);
            }
            aVar.e(26, this.E);
            String str16 = this.F;
            if (str16 != null) {
                aVar.j(27, str16);
            }
            aVar.e(28, this.G);
            aVar.e(29, this.H);
            String str17 = this.I;
            if (str17 != null) {
                aVar.j(30, str17);
            }
            String str18 = this.f399196J;
            if (str18 != null) {
                aVar.j(31, str18);
            }
            String str19 = this.K;
            if (str19 != null) {
                aVar.j(32, str19);
            }
            aVar.g(33, 8, this.L);
            aVar.e(34, this.M);
            String str20 = this.N;
            if (str20 != null) {
                aVar.j(35, str20);
            }
            aVar.a(101, this.P);
            aVar.a(102, this.Q);
            String str21 = this.R;
            if (str21 != null) {
                aVar.j(103, str21);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? gl5.a.i(1, jdVar2.computeSize()) + 0 : 0;
            String str22 = this.f399197d;
            if (str22 != null) {
                i17 += gl5.a.j(2, str22);
            }
            String str23 = this.f399198e;
            if (str23 != null) {
                i17 += gl5.a.j(3, str23);
            }
            int iE = i17 + gl5.a.e(4, this.f399199f);
            String str24 = this.f399200g;
            if (str24 != null) {
                iE += gl5.a.j(5, str24);
            }
            String str25 = this.f399201h;
            if (str25 != null) {
                iE += gl5.a.j(6, str25);
            }
            int iE2 = iE + gl5.a.e(7, this.f399202i) + gl5.a.e(8, this.f399203m);
            String str26 = this.f399204n;
            if (str26 != null) {
                iE2 += gl5.a.j(9, str26);
            }
            String str27 = this.f399205o;
            if (str27 != null) {
                iE2 += gl5.a.j(10, str27);
            }
            String str28 = this.f399206p;
            if (str28 != null) {
                iE2 += gl5.a.j(11, str28);
            }
            int iE3 = iE2 + gl5.a.e(12, this.f399207q) + gl5.a.e(13, this.f399208r);
            String str29 = this.f399209s;
            if (str29 != null) {
                iE3 += gl5.a.j(14, str29);
            }
            mm0 mm0Var2 = this.f399210t;
            if (mm0Var2 != null) {
                iE3 += gl5.a.i(15, mm0Var2.computeSize());
            }
            String str30 = this.f399211u;
            if (str30 != null) {
                iE3 += gl5.a.j(16, str30);
            }
            int iE4 = iE3 + gl5.a.e(17, this.f399212v) + gl5.a.a(18, this.f399213w) + gl5.a.a(19, this.f399214x);
            String str31 = this.f399215y;
            if (str31 != null) {
                iE4 += gl5.a.j(20, str31);
            }
            String str32 = this.f399216z;
            if (str32 != null) {
                iE4 += gl5.a.j(21, str32);
            }
            String str33 = this.A;
            if (str33 != null) {
                iE4 += gl5.a.j(22, str33);
            }
            String str34 = this.B;
            if (str34 != null) {
                iE4 += gl5.a.j(23, str34);
            }
            String str35 = this.C;
            if (str35 != null) {
                iE4 += gl5.a.j(24, str35);
            }
            String str36 = this.D;
            if (str36 != null) {
                iE4 += gl5.a.j(25, str36);
            }
            int iE5 = iE4 + gl5.a.e(26, this.E);
            String str37 = this.F;
            if (str37 != null) {
                iE5 += gl5.a.j(27, str37);
            }
            int iE6 = iE5 + gl5.a.e(28, this.G) + gl5.a.e(29, this.H);
            String str38 = this.I;
            if (str38 != null) {
                iE6 += gl5.a.j(30, str38);
            }
            String str39 = this.f399196J;
            if (str39 != null) {
                iE6 += gl5.a.j(31, str39);
            }
            String str40 = this.K;
            if (str40 != null) {
                iE6 += gl5.a.j(32, str40);
            }
            int iG = iE6 + gl5.a.g(33, 8, this.L) + gl5.a.e(34, this.M);
            String str41 = this.N;
            if (str41 != null) {
                iG += gl5.a.j(35, str41);
            }
            int iA = iG + gl5.a.a(101, this.P) + gl5.a.a(102, this.Q);
            String str42 = this.R;
            return str42 != null ? iA + gl5.a.j(103, str42) : iA;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.L.clear();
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
        fn fnVar = (fn) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr2 != null && bArr2.length > 0) {
                        jdVar3.parseFrom(bArr2);
                    }
                    fnVar.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                fnVar.f399197d = aVar3.k(iIntValue);
                return 0;
            case 3:
                fnVar.f399198e = aVar3.k(iIntValue);
                return 0;
            case 4:
                fnVar.f399199f = aVar3.g(iIntValue);
                return 0;
            case 5:
                fnVar.f399200g = aVar3.k(iIntValue);
                return 0;
            case 6:
                fnVar.f399201h = aVar3.k(iIntValue);
                return 0;
            case 7:
                fnVar.f399202i = aVar3.g(iIntValue);
                return 0;
            case 8:
                fnVar.f399203m = aVar3.g(iIntValue);
                return 0;
            case 9:
                fnVar.f399204n = aVar3.k(iIntValue);
                return 0;
            case 10:
                fnVar.f399205o = aVar3.k(iIntValue);
                return 0;
            case 11:
                fnVar.f399206p = aVar3.k(iIntValue);
                return 0;
            case 12:
                fnVar.f399207q = aVar3.g(iIntValue);
                return 0;
            case 13:
                fnVar.f399208r = aVar3.g(iIntValue);
                return 0;
            case 14:
                fnVar.f399209s = aVar3.k(iIntValue);
                return 0;
            case 15:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    mm0 mm0Var3 = new mm0();
                    if (bArr3 != null && bArr3.length > 0) {
                        mm0Var3.parseFrom(bArr3);
                    }
                    fnVar.f399210t = mm0Var3;
                }
                return 0;
            case 16:
                fnVar.f399211u = aVar3.k(iIntValue);
                return 0;
            case 17:
                fnVar.f399212v = aVar3.g(iIntValue);
                return 0;
            case 18:
                fnVar.f399213w = aVar3.c(iIntValue);
                return 0;
            case 19:
                fnVar.f399214x = aVar3.c(iIntValue);
                return 0;
            case 20:
                fnVar.f399215y = aVar3.k(iIntValue);
                return 0;
            case 21:
                fnVar.f399216z = aVar3.k(iIntValue);
                return 0;
            case 22:
                fnVar.A = aVar3.k(iIntValue);
                return 0;
            case 23:
                fnVar.B = aVar3.k(iIntValue);
                return 0;
            case 24:
                fnVar.C = aVar3.k(iIntValue);
                return 0;
            case 25:
                fnVar.D = aVar3.k(iIntValue);
                return 0;
            case 26:
                fnVar.E = aVar3.g(iIntValue);
                return 0;
            case 27:
                fnVar.F = aVar3.k(iIntValue);
                return 0;
            case 28:
                fnVar.G = aVar3.g(iIntValue);
                return 0;
            case 29:
                fnVar.H = aVar3.g(iIntValue);
                return 0;
            case 30:
                fnVar.I = aVar3.k(iIntValue);
                return 0;
            case 31:
                fnVar.f399196J = aVar3.k(iIntValue);
                return 0;
            case 32:
                fnVar.K = aVar3.k(iIntValue);
                return 0;
            case 33:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    jj0 jj0Var = new jj0();
                    if (bArr4 != null && bArr4.length > 0) {
                        jj0Var.parseFrom(bArr4);
                    }
                    fnVar.L.add(jj0Var);
                }
                return 0;
            case 34:
                fnVar.M = aVar3.g(iIntValue);
                return 0;
            case 35:
                fnVar.N = aVar3.k(iIntValue);
                return 0;
            default:
                switch (iIntValue) {
                    case 101:
                        fnVar.P = aVar3.c(iIntValue);
                        return 0;
                    case 102:
                        fnVar.Q = aVar3.c(iIntValue);
                        return 0;
                    case 103:
                        fnVar.R = aVar3.k(iIntValue);
                        return 0;
                    default:
                        return -1;
                }
        }
    }
}
