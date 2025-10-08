package wq4;

import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class wh6 extends df5 {
    public int A;
    public String B;
    public int C;
    public int D;
    public String E;
    public String F;
    public int G;
    public String H;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public String f413392J;
    public String K;
    public String L;
    public String M;
    public String N;
    public int P;
    public String Q;
    public int R;
    public int S;
    public int T;
    public String U;
    public String V;
    public String W;
    public String X;
    public String Y;
    public String Z;

    /* renamed from: d, reason: collision with root package name */
    public String f413393d;

    /* renamed from: e, reason: collision with root package name */
    public String f413394e;

    /* renamed from: f, reason: collision with root package name */
    public String f413395f;

    /* renamed from: g, reason: collision with root package name */
    public int f413396g;

    /* renamed from: h, reason: collision with root package name */
    public int f413397h;

    /* renamed from: i, reason: collision with root package name */
    public nh5 f413398i;

    /* renamed from: l1, reason: collision with root package name */
    public String f413399l1;

    /* renamed from: m, reason: collision with root package name */
    public int f413400m;

    /* renamed from: n, reason: collision with root package name */
    public int f413401n;

    /* renamed from: o, reason: collision with root package name */
    public nh5 f413402o;

    /* renamed from: p, reason: collision with root package name */
    public int f413403p;

    /* renamed from: p0, reason: collision with root package name */
    public long f413404p0;

    /* renamed from: p1, reason: collision with root package name */
    public int f413405p1;

    /* renamed from: q, reason: collision with root package name */
    public int f413406q;

    /* renamed from: q1, reason: collision with root package name */
    public int f413407q1;

    /* renamed from: r, reason: collision with root package name */
    public int f413408r;

    /* renamed from: r1, reason: collision with root package name */
    public String f413409r1;

    /* renamed from: s, reason: collision with root package name */
    public int f413410s;

    /* renamed from: s1, reason: collision with root package name */
    public int f413411s1;

    /* renamed from: t, reason: collision with root package name */
    public String f413412t;

    /* renamed from: t1, reason: collision with root package name */
    public nh5 f413413t1;

    /* renamed from: u, reason: collision with root package name */
    public String f413414u;

    /* renamed from: u1, reason: collision with root package name */
    public mm6 f413415u1;

    /* renamed from: v, reason: collision with root package name */
    public String f413416v;

    /* renamed from: v1, reason: collision with root package name */
    public String f413417v1;

    /* renamed from: w, reason: collision with root package name */
    public int f413418w;

    /* renamed from: x, reason: collision with root package name */
    public String f413419x;

    /* renamed from: x0, reason: collision with root package name */
    public String f413420x0;

    /* renamed from: y, reason: collision with root package name */
    public int f413421y;

    /* renamed from: y0, reason: collision with root package name */
    public String f413422y0;

    /* renamed from: z, reason: collision with root package name */
    public int f413423z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wh6)) {
            return false;
        }
        wh6 wh6Var = (wh6) fVar;
        return oy0.f.a(this.BaseRequest, wh6Var.BaseRequest) && oy0.f.a(this.f413393d, wh6Var.f413393d) && oy0.f.a(this.f413394e, wh6Var.f413394e) && oy0.f.a(this.f413395f, wh6Var.f413395f) && oy0.f.a(Integer.valueOf(this.f413396g), Integer.valueOf(wh6Var.f413396g)) && oy0.f.a(Integer.valueOf(this.f413397h), Integer.valueOf(wh6Var.f413397h)) && oy0.f.a(this.f413398i, wh6Var.f413398i) && oy0.f.a(Integer.valueOf(this.f413400m), Integer.valueOf(wh6Var.f413400m)) && oy0.f.a(Integer.valueOf(this.f413401n), Integer.valueOf(wh6Var.f413401n)) && oy0.f.a(this.f413402o, wh6Var.f413402o) && oy0.f.a(Integer.valueOf(this.f413403p), Integer.valueOf(wh6Var.f413403p)) && oy0.f.a(Integer.valueOf(this.f413406q), Integer.valueOf(wh6Var.f413406q)) && oy0.f.a(Integer.valueOf(this.f413408r), Integer.valueOf(wh6Var.f413408r)) && oy0.f.a(Integer.valueOf(this.f413410s), Integer.valueOf(wh6Var.f413410s)) && oy0.f.a(this.f413412t, wh6Var.f413412t) && oy0.f.a(this.f413414u, wh6Var.f413414u) && oy0.f.a(this.f413416v, wh6Var.f413416v) && oy0.f.a(Integer.valueOf(this.f413418w), Integer.valueOf(wh6Var.f413418w)) && oy0.f.a(this.f413419x, wh6Var.f413419x) && oy0.f.a(Integer.valueOf(this.f413421y), Integer.valueOf(wh6Var.f413421y)) && oy0.f.a(Integer.valueOf(this.f413423z), Integer.valueOf(wh6Var.f413423z)) && oy0.f.a(Integer.valueOf(this.A), Integer.valueOf(wh6Var.A)) && oy0.f.a(this.B, wh6Var.B) && oy0.f.a(Integer.valueOf(this.C), Integer.valueOf(wh6Var.C)) && oy0.f.a(Integer.valueOf(this.D), Integer.valueOf(wh6Var.D)) && oy0.f.a(this.E, wh6Var.E) && oy0.f.a(this.F, wh6Var.F) && oy0.f.a(Integer.valueOf(this.G), Integer.valueOf(wh6Var.G)) && oy0.f.a(this.H, wh6Var.H) && oy0.f.a(this.I, wh6Var.I) && oy0.f.a(this.f413392J, wh6Var.f413392J) && oy0.f.a(this.K, wh6Var.K) && oy0.f.a(this.L, wh6Var.L) && oy0.f.a(this.M, wh6Var.M) && oy0.f.a(this.N, wh6Var.N) && oy0.f.a(Integer.valueOf(this.P), Integer.valueOf(wh6Var.P)) && oy0.f.a(this.Q, wh6Var.Q) && oy0.f.a(Integer.valueOf(this.R), Integer.valueOf(wh6Var.R)) && oy0.f.a(Integer.valueOf(this.S), Integer.valueOf(wh6Var.S)) && oy0.f.a(Integer.valueOf(this.T), Integer.valueOf(wh6Var.T)) && oy0.f.a(this.U, wh6Var.U) && oy0.f.a(this.V, wh6Var.V) && oy0.f.a(this.W, wh6Var.W) && oy0.f.a(this.X, wh6Var.X) && oy0.f.a(this.Y, wh6Var.Y) && oy0.f.a(this.Z, wh6Var.Z) && oy0.f.a(Long.valueOf(this.f413404p0), Long.valueOf(wh6Var.f413404p0)) && oy0.f.a(this.f413420x0, wh6Var.f413420x0) && oy0.f.a(this.f413422y0, wh6Var.f413422y0) && oy0.f.a(this.f413399l1, wh6Var.f413399l1) && oy0.f.a(Integer.valueOf(this.f413405p1), Integer.valueOf(wh6Var.f413405p1)) && oy0.f.a(Integer.valueOf(this.f413407q1), Integer.valueOf(wh6Var.f413407q1)) && oy0.f.a(this.f413409r1, wh6Var.f413409r1) && oy0.f.a(Integer.valueOf(this.f413411s1), Integer.valueOf(wh6Var.f413411s1)) && oy0.f.a(this.f413413t1, wh6Var.f413413t1) && oy0.f.a(this.f413415u1, wh6Var.f413415u1) && oy0.f.a(this.f413417v1, wh6Var.f413417v1);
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
            String str = this.f413393d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f413394e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f413395f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.e(5, this.f413396g);
            aVar.e(6, this.f413397h);
            nh5 nh5Var = this.f413398i;
            if (nh5Var != null) {
                aVar.i(7, nh5Var.computeSize());
                this.f413398i.writeFields(aVar);
            }
            aVar.e(8, this.f413400m);
            aVar.e(9, this.f413401n);
            nh5 nh5Var2 = this.f413402o;
            if (nh5Var2 != null) {
                aVar.i(10, nh5Var2.computeSize());
                this.f413402o.writeFields(aVar);
            }
            aVar.e(11, this.f413403p);
            aVar.e(12, this.f413406q);
            aVar.e(13, this.f413408r);
            aVar.e(14, this.f413410s);
            String str4 = this.f413412t;
            if (str4 != null) {
                aVar.j(15, str4);
            }
            String str5 = this.f413414u;
            if (str5 != null) {
                aVar.j(16, str5);
            }
            String str6 = this.f413416v;
            if (str6 != null) {
                aVar.j(17, str6);
            }
            aVar.e(18, this.f413418w);
            String str7 = this.f413419x;
            if (str7 != null) {
                aVar.j(19, str7);
            }
            aVar.e(20, this.f413421y);
            aVar.e(21, this.f413423z);
            aVar.e(22, this.A);
            String str8 = this.B;
            if (str8 != null) {
                aVar.j(23, str8);
            }
            aVar.e(24, this.C);
            aVar.e(25, this.D);
            String str9 = this.E;
            if (str9 != null) {
                aVar.j(26, str9);
            }
            String str10 = this.F;
            if (str10 != null) {
                aVar.j(27, str10);
            }
            aVar.e(28, this.G);
            String str11 = this.H;
            if (str11 != null) {
                aVar.j(29, str11);
            }
            String str12 = this.I;
            if (str12 != null) {
                aVar.j(30, str12);
            }
            String str13 = this.f413392J;
            if (str13 != null) {
                aVar.j(31, str13);
            }
            String str14 = this.K;
            if (str14 != null) {
                aVar.j(32, str14);
            }
            String str15 = this.L;
            if (str15 != null) {
                aVar.j(33, str15);
            }
            String str16 = this.M;
            if (str16 != null) {
                aVar.j(34, str16);
            }
            String str17 = this.N;
            if (str17 != null) {
                aVar.j(35, str17);
            }
            aVar.e(36, this.P);
            String str18 = this.Q;
            if (str18 != null) {
                aVar.j(37, str18);
            }
            aVar.e(38, this.R);
            aVar.e(39, this.S);
            aVar.e(40, this.T);
            String str19 = this.U;
            if (str19 != null) {
                aVar.j(41, str19);
            }
            String str20 = this.V;
            if (str20 != null) {
                aVar.j(42, str20);
            }
            String str21 = this.W;
            if (str21 != null) {
                aVar.j(43, str21);
            }
            String str22 = this.X;
            if (str22 != null) {
                aVar.j(44, str22);
            }
            String str23 = this.Y;
            if (str23 != null) {
                aVar.j(45, str23);
            }
            String str24 = this.Z;
            if (str24 != null) {
                aVar.j(46, str24);
            }
            aVar.h(47, this.f413404p0);
            String str25 = this.f413420x0;
            if (str25 != null) {
                aVar.j(48, str25);
            }
            String str26 = this.f413422y0;
            if (str26 != null) {
                aVar.j(49, str26);
            }
            String str27 = this.f413399l1;
            if (str27 != null) {
                aVar.j(50, str27);
            }
            aVar.e(51, this.f413405p1);
            aVar.e(52, this.f413407q1);
            String str28 = this.f413409r1;
            if (str28 != null) {
                aVar.j(53, str28);
            }
            aVar.e(54, this.f413411s1);
            nh5 nh5Var3 = this.f413413t1;
            if (nh5Var3 != null) {
                aVar.i(55, nh5Var3.computeSize());
                this.f413413t1.writeFields(aVar);
            }
            mm6 mm6Var = this.f413415u1;
            if (mm6Var != null) {
                aVar.i(56, mm6Var.computeSize());
                this.f413415u1.writeFields(aVar);
            }
            String str29 = this.f413417v1;
            if (str29 != null) {
                aVar.j(58, str29);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? gl5.a.i(1, jdVar2.computeSize()) + 0 : 0;
            String str30 = this.f413393d;
            if (str30 != null) {
                i17 += gl5.a.j(2, str30);
            }
            String str31 = this.f413394e;
            if (str31 != null) {
                i17 += gl5.a.j(3, str31);
            }
            String str32 = this.f413395f;
            if (str32 != null) {
                i17 += gl5.a.j(4, str32);
            }
            int iE = i17 + gl5.a.e(5, this.f413396g) + gl5.a.e(6, this.f413397h);
            nh5 nh5Var4 = this.f413398i;
            if (nh5Var4 != null) {
                iE += gl5.a.i(7, nh5Var4.computeSize());
            }
            int iE2 = iE + gl5.a.e(8, this.f413400m) + gl5.a.e(9, this.f413401n);
            nh5 nh5Var5 = this.f413402o;
            if (nh5Var5 != null) {
                iE2 += gl5.a.i(10, nh5Var5.computeSize());
            }
            int iE3 = iE2 + gl5.a.e(11, this.f413403p) + gl5.a.e(12, this.f413406q) + gl5.a.e(13, this.f413408r) + gl5.a.e(14, this.f413410s);
            String str33 = this.f413412t;
            if (str33 != null) {
                iE3 += gl5.a.j(15, str33);
            }
            String str34 = this.f413414u;
            if (str34 != null) {
                iE3 += gl5.a.j(16, str34);
            }
            String str35 = this.f413416v;
            if (str35 != null) {
                iE3 += gl5.a.j(17, str35);
            }
            int iE4 = iE3 + gl5.a.e(18, this.f413418w);
            String str36 = this.f413419x;
            if (str36 != null) {
                iE4 += gl5.a.j(19, str36);
            }
            int iE5 = iE4 + gl5.a.e(20, this.f413421y) + gl5.a.e(21, this.f413423z) + gl5.a.e(22, this.A);
            String str37 = this.B;
            if (str37 != null) {
                iE5 += gl5.a.j(23, str37);
            }
            int iE6 = iE5 + gl5.a.e(24, this.C) + gl5.a.e(25, this.D);
            String str38 = this.E;
            if (str38 != null) {
                iE6 += gl5.a.j(26, str38);
            }
            String str39 = this.F;
            if (str39 != null) {
                iE6 += gl5.a.j(27, str39);
            }
            int iE7 = iE6 + gl5.a.e(28, this.G);
            String str40 = this.H;
            if (str40 != null) {
                iE7 += gl5.a.j(29, str40);
            }
            String str41 = this.I;
            if (str41 != null) {
                iE7 += gl5.a.j(30, str41);
            }
            String str42 = this.f413392J;
            if (str42 != null) {
                iE7 += gl5.a.j(31, str42);
            }
            String str43 = this.K;
            if (str43 != null) {
                iE7 += gl5.a.j(32, str43);
            }
            String str44 = this.L;
            if (str44 != null) {
                iE7 += gl5.a.j(33, str44);
            }
            String str45 = this.M;
            if (str45 != null) {
                iE7 += gl5.a.j(34, str45);
            }
            String str46 = this.N;
            if (str46 != null) {
                iE7 += gl5.a.j(35, str46);
            }
            int iE8 = iE7 + gl5.a.e(36, this.P);
            String str47 = this.Q;
            if (str47 != null) {
                iE8 += gl5.a.j(37, str47);
            }
            int iE9 = iE8 + gl5.a.e(38, this.R) + gl5.a.e(39, this.S) + gl5.a.e(40, this.T);
            String str48 = this.U;
            if (str48 != null) {
                iE9 += gl5.a.j(41, str48);
            }
            String str49 = this.V;
            if (str49 != null) {
                iE9 += gl5.a.j(42, str49);
            }
            String str50 = this.W;
            if (str50 != null) {
                iE9 += gl5.a.j(43, str50);
            }
            String str51 = this.X;
            if (str51 != null) {
                iE9 += gl5.a.j(44, str51);
            }
            String str52 = this.Y;
            if (str52 != null) {
                iE9 += gl5.a.j(45, str52);
            }
            String str53 = this.Z;
            if (str53 != null) {
                iE9 += gl5.a.j(46, str53);
            }
            int iH = iE9 + gl5.a.h(47, this.f413404p0);
            String str54 = this.f413420x0;
            if (str54 != null) {
                iH += gl5.a.j(48, str54);
            }
            String str55 = this.f413422y0;
            if (str55 != null) {
                iH += gl5.a.j(49, str55);
            }
            String str56 = this.f413399l1;
            if (str56 != null) {
                iH += gl5.a.j(50, str56);
            }
            int iE10 = iH + gl5.a.e(51, this.f413405p1) + gl5.a.e(52, this.f413407q1);
            String str57 = this.f413409r1;
            if (str57 != null) {
                iE10 += gl5.a.j(53, str57);
            }
            int iE11 = iE10 + gl5.a.e(54, this.f413411s1);
            nh5 nh5Var6 = this.f413413t1;
            if (nh5Var6 != null) {
                iE11 += gl5.a.i(55, nh5Var6.computeSize());
            }
            mm6 mm6Var2 = this.f413415u1;
            if (mm6Var2 != null) {
                iE11 += gl5.a.i(56, mm6Var2.computeSize());
            }
            String str58 = this.f413417v1;
            return str58 != null ? iE11 + gl5.a.j(58, str58) : iE11;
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
        wh6 wh6Var = (wh6) objArr[1];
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
                    wh6Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                wh6Var.f413393d = aVar3.k(iIntValue);
                return 0;
            case 3:
                wh6Var.f413394e = aVar3.k(iIntValue);
                return 0;
            case 4:
                wh6Var.f413395f = aVar3.k(iIntValue);
                return 0;
            case 5:
                wh6Var.f413396g = aVar3.g(iIntValue);
                return 0;
            case 6:
                wh6Var.f413397h = aVar3.g(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    nh5 nh5Var7 = new nh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        nh5Var7.b(bArr2);
                    }
                    wh6Var.f413398i = nh5Var7;
                }
                return 0;
            case 8:
                wh6Var.f413400m = aVar3.g(iIntValue);
                return 0;
            case 9:
                wh6Var.f413401n = aVar3.g(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    nh5 nh5Var8 = new nh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        nh5Var8.b(bArr3);
                    }
                    wh6Var.f413402o = nh5Var8;
                }
                return 0;
            case 11:
                wh6Var.f413403p = aVar3.g(iIntValue);
                return 0;
            case 12:
                wh6Var.f413406q = aVar3.g(iIntValue);
                return 0;
            case 13:
                wh6Var.f413408r = aVar3.g(iIntValue);
                return 0;
            case 14:
                wh6Var.f413410s = aVar3.g(iIntValue);
                return 0;
            case 15:
                wh6Var.f413412t = aVar3.k(iIntValue);
                return 0;
            case 16:
                wh6Var.f413414u = aVar3.k(iIntValue);
                return 0;
            case 17:
                wh6Var.f413416v = aVar3.k(iIntValue);
                return 0;
            case 18:
                wh6Var.f413418w = aVar3.g(iIntValue);
                return 0;
            case 19:
                wh6Var.f413419x = aVar3.k(iIntValue);
                return 0;
            case 20:
                wh6Var.f413421y = aVar3.g(iIntValue);
                return 0;
            case 21:
                wh6Var.f413423z = aVar3.g(iIntValue);
                return 0;
            case 22:
                wh6Var.A = aVar3.g(iIntValue);
                return 0;
            case 23:
                wh6Var.B = aVar3.k(iIntValue);
                return 0;
            case 24:
                wh6Var.C = aVar3.g(iIntValue);
                return 0;
            case 25:
                wh6Var.D = aVar3.g(iIntValue);
                return 0;
            case 26:
                wh6Var.E = aVar3.k(iIntValue);
                return 0;
            case 27:
                wh6Var.F = aVar3.k(iIntValue);
                return 0;
            case 28:
                wh6Var.G = aVar3.g(iIntValue);
                return 0;
            case 29:
                wh6Var.H = aVar3.k(iIntValue);
                return 0;
            case 30:
                wh6Var.I = aVar3.k(iIntValue);
                return 0;
            case 31:
                wh6Var.f413392J = aVar3.k(iIntValue);
                return 0;
            case 32:
                wh6Var.K = aVar3.k(iIntValue);
                return 0;
            case 33:
                wh6Var.L = aVar3.k(iIntValue);
                return 0;
            case 34:
                wh6Var.M = aVar3.k(iIntValue);
                return 0;
            case 35:
                wh6Var.N = aVar3.k(iIntValue);
                return 0;
            case 36:
                wh6Var.P = aVar3.g(iIntValue);
                return 0;
            case 37:
                wh6Var.Q = aVar3.k(iIntValue);
                return 0;
            case 38:
                wh6Var.R = aVar3.g(iIntValue);
                return 0;
            case 39:
                wh6Var.S = aVar3.g(iIntValue);
                return 0;
            case 40:
                wh6Var.T = aVar3.g(iIntValue);
                return 0;
            case 41:
                wh6Var.U = aVar3.k(iIntValue);
                return 0;
            case 42:
                wh6Var.V = aVar3.k(iIntValue);
                return 0;
            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
                wh6Var.W = aVar3.k(iIntValue);
                return 0;
            case 44:
                wh6Var.X = aVar3.k(iIntValue);
                return 0;
            case 45:
                wh6Var.Y = aVar3.k(iIntValue);
                return 0;
            case 46:
                wh6Var.Z = aVar3.k(iIntValue);
                return 0;
            case 47:
                wh6Var.f413404p0 = aVar3.i(iIntValue);
                return 0;
            case 48:
                wh6Var.f413420x0 = aVar3.k(iIntValue);
                return 0;
            case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
                wh6Var.f413422y0 = aVar3.k(iIntValue);
                return 0;
            case 50:
                wh6Var.f413399l1 = aVar3.k(iIntValue);
                return 0;
            case 51:
                wh6Var.f413405p1 = aVar3.g(iIntValue);
                return 0;
            case 52:
                wh6Var.f413407q1 = aVar3.g(iIntValue);
                return 0;
            case 53:
                wh6Var.f413409r1 = aVar3.k(iIntValue);
                return 0;
            case 54:
                wh6Var.f413411s1 = aVar3.g(iIntValue);
                return 0;
            case 55:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    nh5 nh5Var9 = new nh5();
                    if (bArr4 != null && bArr4.length > 0) {
                        nh5Var9.b(bArr4);
                    }
                    wh6Var.f413413t1 = nh5Var9;
                }
                return 0;
            case 56:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    mm6 mm6Var3 = new mm6();
                    if (bArr5 != null && bArr5.length > 0) {
                        mm6Var3.parseFrom(bArr5);
                    }
                    wh6Var.f413415u1 = mm6Var3;
                }
                return 0;
            case com.tencent.mm.plugin.appbrand.jsapi.pay.s1.CTRL_INDEX /* 57 */:
            default:
                return -1;
            case 58:
                wh6Var.f413417v1 = aVar3.k(iIntValue);
                return 0;
        }
    }
}
