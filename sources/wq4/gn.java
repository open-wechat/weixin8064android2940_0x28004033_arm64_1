package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class gn extends yf5 {
    public int A;
    public int B = 0;
    public String C;
    public String D;
    public int E;
    public String F;
    public String G;
    public int H;
    public zm I;

    /* renamed from: J, reason: collision with root package name */
    public s6 f400068J;
    public r6 K;
    public gz L;
    public boolean M;
    public String N;

    /* renamed from: d, reason: collision with root package name */
    public int f400069d;

    /* renamed from: e, reason: collision with root package name */
    public String f400070e;

    /* renamed from: f, reason: collision with root package name */
    public String f400071f;

    /* renamed from: g, reason: collision with root package name */
    public String f400072g;

    /* renamed from: h, reason: collision with root package name */
    public et5 f400073h;

    /* renamed from: i, reason: collision with root package name */
    public String f400074i;

    /* renamed from: m, reason: collision with root package name */
    public String f400075m;

    /* renamed from: n, reason: collision with root package name */
    public String f400076n;

    /* renamed from: o, reason: collision with root package name */
    public String f400077o;

    /* renamed from: p, reason: collision with root package name */
    public int f400078p;

    /* renamed from: q, reason: collision with root package name */
    public String f400079q;

    /* renamed from: r, reason: collision with root package name */
    public String f400080r;

    /* renamed from: s, reason: collision with root package name */
    public int f400081s;

    /* renamed from: t, reason: collision with root package name */
    public int f400082t;

    /* renamed from: u, reason: collision with root package name */
    public p96 f400083u;

    /* renamed from: v, reason: collision with root package name */
    public String f400084v;

    /* renamed from: w, reason: collision with root package name */
    public int f400085w;

    /* renamed from: x, reason: collision with root package name */
    public int f400086x;

    /* renamed from: y, reason: collision with root package name */
    public int f400087y;

    /* renamed from: z, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f400088z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gn)) {
            return false;
        }
        gn gnVar = (gn) fVar;
        return oy0.f.a(this.BaseResponse, gnVar.BaseResponse) && oy0.f.a(Integer.valueOf(this.f400069d), Integer.valueOf(gnVar.f400069d)) && oy0.f.a(this.f400070e, gnVar.f400070e) && oy0.f.a(this.f400071f, gnVar.f400071f) && oy0.f.a(this.f400072g, gnVar.f400072g) && oy0.f.a(this.f400073h, gnVar.f400073h) && oy0.f.a(this.f400074i, gnVar.f400074i) && oy0.f.a(this.f400075m, gnVar.f400075m) && oy0.f.a(this.f400076n, gnVar.f400076n) && oy0.f.a(this.f400077o, gnVar.f400077o) && oy0.f.a(Integer.valueOf(this.f400078p), Integer.valueOf(gnVar.f400078p)) && oy0.f.a(this.f400079q, gnVar.f400079q) && oy0.f.a(this.f400080r, gnVar.f400080r) && oy0.f.a(Integer.valueOf(this.f400081s), Integer.valueOf(gnVar.f400081s)) && oy0.f.a(Integer.valueOf(this.f400082t), Integer.valueOf(gnVar.f400082t)) && oy0.f.a(this.f400083u, gnVar.f400083u) && oy0.f.a(this.f400084v, gnVar.f400084v) && oy0.f.a(Integer.valueOf(this.f400085w), Integer.valueOf(gnVar.f400085w)) && oy0.f.a(Integer.valueOf(this.f400086x), Integer.valueOf(gnVar.f400086x)) && oy0.f.a(Integer.valueOf(this.f400087y), Integer.valueOf(gnVar.f400087y)) && oy0.f.a(this.f400088z, gnVar.f400088z) && oy0.f.a(Integer.valueOf(this.A), Integer.valueOf(gnVar.A)) && oy0.f.a(Integer.valueOf(this.B), Integer.valueOf(gnVar.B)) && oy0.f.a(this.C, gnVar.C) && oy0.f.a(this.D, gnVar.D) && oy0.f.a(Integer.valueOf(this.E), Integer.valueOf(gnVar.E)) && oy0.f.a(this.F, gnVar.F) && oy0.f.a(this.G, gnVar.G) && oy0.f.a(Integer.valueOf(this.H), Integer.valueOf(gnVar.H)) && oy0.f.a(this.I, gnVar.I) && oy0.f.a(this.f400068J, gnVar.f400068J) && oy0.f.a(this.K, gnVar.K) && oy0.f.a(this.L, gnVar.L) && oy0.f.a(Boolean.valueOf(this.M), Boolean.valueOf(gnVar.M)) && oy0.f.a(this.N, gnVar.N);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f400069d);
            String str = this.f400070e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f400071f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f400072g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            et5 et5Var = this.f400073h;
            if (et5Var != null) {
                aVar.i(6, et5Var.computeSize());
                this.f400073h.writeFields(aVar);
            }
            String str4 = this.f400074i;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            String str5 = this.f400075m;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            String str6 = this.f400076n;
            if (str6 != null) {
                aVar.j(9, str6);
            }
            String str7 = this.f400077o;
            if (str7 != null) {
                aVar.j(10, str7);
            }
            aVar.e(11, this.f400078p);
            String str8 = this.f400079q;
            if (str8 != null) {
                aVar.j(12, str8);
            }
            String str9 = this.f400080r;
            if (str9 != null) {
                aVar.j(13, str9);
            }
            aVar.e(14, this.f400081s);
            aVar.e(15, this.f400082t);
            p96 p96Var = this.f400083u;
            if (p96Var != null) {
                aVar.i(16, p96Var.computeSize());
                this.f400083u.writeFields(aVar);
            }
            String str10 = this.f400084v;
            if (str10 != null) {
                aVar.j(17, str10);
            }
            aVar.e(18, this.f400085w);
            aVar.e(19, this.f400086x);
            aVar.e(20, this.f400087y);
            com.tencent.mm.protobuf.g gVar = this.f400088z;
            if (gVar != null) {
                aVar.b(21, gVar);
            }
            aVar.e(22, this.A);
            aVar.e(23, this.B);
            String str11 = this.C;
            if (str11 != null) {
                aVar.j(24, str11);
            }
            String str12 = this.D;
            if (str12 != null) {
                aVar.j(25, str12);
            }
            aVar.e(26, this.E);
            String str13 = this.F;
            if (str13 != null) {
                aVar.j(27, str13);
            }
            String str14 = this.G;
            if (str14 != null) {
                aVar.j(28, str14);
            }
            aVar.e(29, this.H);
            zm zmVar = this.I;
            if (zmVar != null) {
                aVar.i(30, zmVar.computeSize());
                this.I.writeFields(aVar);
            }
            s6 s6Var = this.f400068J;
            if (s6Var != null) {
                aVar.i(31, s6Var.computeSize());
                this.f400068J.writeFields(aVar);
            }
            r6 r6Var = this.K;
            if (r6Var != null) {
                aVar.i(32, r6Var.computeSize());
                this.K.writeFields(aVar);
            }
            gz gzVar = this.L;
            if (gzVar != null) {
                aVar.i(33, gzVar.computeSize());
                this.L.writeFields(aVar);
            }
            aVar.a(34, this.M);
            String str15 = this.N;
            if (str15 != null) {
                aVar.j(35, str15);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0) + gl5.a.e(2, this.f400069d);
            String str16 = this.f400070e;
            if (str16 != null) {
                i17 += gl5.a.j(3, str16);
            }
            String str17 = this.f400071f;
            if (str17 != null) {
                i17 += gl5.a.j(4, str17);
            }
            String str18 = this.f400072g;
            if (str18 != null) {
                i17 += gl5.a.j(5, str18);
            }
            et5 et5Var2 = this.f400073h;
            if (et5Var2 != null) {
                i17 += gl5.a.i(6, et5Var2.computeSize());
            }
            String str19 = this.f400074i;
            if (str19 != null) {
                i17 += gl5.a.j(7, str19);
            }
            String str20 = this.f400075m;
            if (str20 != null) {
                i17 += gl5.a.j(8, str20);
            }
            String str21 = this.f400076n;
            if (str21 != null) {
                i17 += gl5.a.j(9, str21);
            }
            String str22 = this.f400077o;
            if (str22 != null) {
                i17 += gl5.a.j(10, str22);
            }
            int iE = i17 + gl5.a.e(11, this.f400078p);
            String str23 = this.f400079q;
            if (str23 != null) {
                iE += gl5.a.j(12, str23);
            }
            String str24 = this.f400080r;
            if (str24 != null) {
                iE += gl5.a.j(13, str24);
            }
            int iE2 = iE + gl5.a.e(14, this.f400081s) + gl5.a.e(15, this.f400082t);
            p96 p96Var2 = this.f400083u;
            if (p96Var2 != null) {
                iE2 += gl5.a.i(16, p96Var2.computeSize());
            }
            String str25 = this.f400084v;
            if (str25 != null) {
                iE2 += gl5.a.j(17, str25);
            }
            int iE3 = iE2 + gl5.a.e(18, this.f400085w) + gl5.a.e(19, this.f400086x) + gl5.a.e(20, this.f400087y);
            com.tencent.mm.protobuf.g gVar2 = this.f400088z;
            if (gVar2 != null) {
                iE3 += gl5.a.b(21, gVar2);
            }
            int iE4 = iE3 + gl5.a.e(22, this.A) + gl5.a.e(23, this.B);
            String str26 = this.C;
            if (str26 != null) {
                iE4 += gl5.a.j(24, str26);
            }
            String str27 = this.D;
            if (str27 != null) {
                iE4 += gl5.a.j(25, str27);
            }
            int iE5 = iE4 + gl5.a.e(26, this.E);
            String str28 = this.F;
            if (str28 != null) {
                iE5 += gl5.a.j(27, str28);
            }
            String str29 = this.G;
            if (str29 != null) {
                iE5 += gl5.a.j(28, str29);
            }
            int iE6 = iE5 + gl5.a.e(29, this.H);
            zm zmVar2 = this.I;
            if (zmVar2 != null) {
                iE6 += gl5.a.i(30, zmVar2.computeSize());
            }
            s6 s6Var2 = this.f400068J;
            if (s6Var2 != null) {
                iE6 += gl5.a.i(31, s6Var2.computeSize());
            }
            r6 r6Var2 = this.K;
            if (r6Var2 != null) {
                iE6 += gl5.a.i(32, r6Var2.computeSize());
            }
            gz gzVar2 = this.L;
            if (gzVar2 != null) {
                iE6 += gl5.a.i(33, gzVar2.computeSize());
            }
            int iA = iE6 + gl5.a.a(34, this.M);
            String str30 = this.N;
            return str30 != null ? iA + gl5.a.j(35, str30) : iA;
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
        gn gnVar = (gn) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr != null && bArr.length > 0) {
                        kdVar3.parseFrom(bArr);
                    }
                    gnVar.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                gnVar.f400069d = aVar3.g(iIntValue);
                return 0;
            case 3:
                gnVar.f400070e = aVar3.k(iIntValue);
                return 0;
            case 4:
                gnVar.f400071f = aVar3.k(iIntValue);
                return 0;
            case 5:
                gnVar.f400072g = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    et5 et5Var3 = new et5();
                    if (bArr2 != null && bArr2.length > 0) {
                        et5Var3.parseFrom(bArr2);
                    }
                    gnVar.f400073h = et5Var3;
                }
                return 0;
            case 7:
                gnVar.f400074i = aVar3.k(iIntValue);
                return 0;
            case 8:
                gnVar.f400075m = aVar3.k(iIntValue);
                return 0;
            case 9:
                gnVar.f400076n = aVar3.k(iIntValue);
                return 0;
            case 10:
                gnVar.f400077o = aVar3.k(iIntValue);
                return 0;
            case 11:
                gnVar.f400078p = aVar3.g(iIntValue);
                return 0;
            case 12:
                gnVar.f400079q = aVar3.k(iIntValue);
                return 0;
            case 13:
                gnVar.f400080r = aVar3.k(iIntValue);
                return 0;
            case 14:
                gnVar.f400081s = aVar3.g(iIntValue);
                return 0;
            case 15:
                gnVar.f400082t = aVar3.g(iIntValue);
                return 0;
            case 16:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    p96 p96Var3 = new p96();
                    if (bArr3 != null && bArr3.length > 0) {
                        p96Var3.parseFrom(bArr3);
                    }
                    gnVar.f400083u = p96Var3;
                }
                return 0;
            case 17:
                gnVar.f400084v = aVar3.k(iIntValue);
                return 0;
            case 18:
                gnVar.f400085w = aVar3.g(iIntValue);
                return 0;
            case 19:
                gnVar.f400086x = aVar3.g(iIntValue);
                return 0;
            case 20:
                gnVar.f400087y = aVar3.g(iIntValue);
                return 0;
            case 21:
                gnVar.f400088z = aVar3.d(iIntValue);
                return 0;
            case 22:
                gnVar.A = aVar3.g(iIntValue);
                return 0;
            case 23:
                gnVar.B = aVar3.g(iIntValue);
                return 0;
            case 24:
                gnVar.C = aVar3.k(iIntValue);
                return 0;
            case 25:
                gnVar.D = aVar3.k(iIntValue);
                return 0;
            case 26:
                gnVar.E = aVar3.g(iIntValue);
                return 0;
            case 27:
                gnVar.F = aVar3.k(iIntValue);
                return 0;
            case 28:
                gnVar.G = aVar3.k(iIntValue);
                return 0;
            case 29:
                gnVar.H = aVar3.g(iIntValue);
                return 0;
            case 30:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    zm zmVar3 = new zm();
                    if (bArr4 != null && bArr4.length > 0) {
                        zmVar3.parseFrom(bArr4);
                    }
                    gnVar.I = zmVar3;
                }
                return 0;
            case 31:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    s6 s6Var3 = new s6();
                    if (bArr5 != null && bArr5.length > 0) {
                        s6Var3.parseFrom(bArr5);
                    }
                    gnVar.f400068J = s6Var3;
                }
                return 0;
            case 32:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    r6 r6Var3 = new r6();
                    if (bArr6 != null && bArr6.length > 0) {
                        r6Var3.parseFrom(bArr6);
                    }
                    gnVar.K = r6Var3;
                }
                return 0;
            case 33:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i36);
                    gz gzVar3 = new gz();
                    if (bArr7 != null && bArr7.length > 0) {
                        gzVar3.parseFrom(bArr7);
                    }
                    gnVar.L = gzVar3;
                }
                return 0;
            case 34:
                gnVar.M = aVar3.c(iIntValue);
                return 0;
            case 35:
                gnVar.N = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
