package gf5;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class v60 extends com.tencent.mm.protobuf.f {
    public String A;
    public int B;
    public int C;
    public int D;
    public String E;
    public o60 F;
    public t60 G;
    public int H;
    public l60 I;

    /* renamed from: J, reason: collision with root package name */
    public t60 f245265J;
    public int K;
    public int L;
    public String M;
    public String N;
    public int P;
    public String Q;
    public final boolean[] R = new boolean[59];

    /* renamed from: d, reason: collision with root package name */
    public q60 f245266d;

    /* renamed from: e, reason: collision with root package name */
    public x5 f245267e;

    /* renamed from: f, reason: collision with root package name */
    public String f245268f;

    /* renamed from: g, reason: collision with root package name */
    public x5 f245269g;

    /* renamed from: h, reason: collision with root package name */
    public x5 f245270h;

    /* renamed from: i, reason: collision with root package name */
    public int f245271i;

    /* renamed from: m, reason: collision with root package name */
    public String f245272m;

    /* renamed from: n, reason: collision with root package name */
    public int f245273n;

    /* renamed from: o, reason: collision with root package name */
    public s60 f245274o;

    /* renamed from: p, reason: collision with root package name */
    public int f245275p;

    /* renamed from: q, reason: collision with root package name */
    public String f245276q;

    /* renamed from: q2, reason: collision with root package name */
    public int f245277q2;

    /* renamed from: r, reason: collision with root package name */
    public String f245278r;

    /* renamed from: s, reason: collision with root package name */
    public String f245279s;

    /* renamed from: t, reason: collision with root package name */
    public String f245280t;

    /* renamed from: u, reason: collision with root package name */
    public String f245281u;

    /* renamed from: v, reason: collision with root package name */
    public String f245282v;

    /* renamed from: w, reason: collision with root package name */
    public int f245283w;

    /* renamed from: x, reason: collision with root package name */
    public String f245284x;

    /* renamed from: y, reason: collision with root package name */
    public long f245285y;

    /* renamed from: z, reason: collision with root package name */
    public String f245286z;

    static {
        new v60();
    }

    public o60 b() {
        return this.R[29] ? this.F : new o60();
    }

    public q60 c() {
        return this.R[2] ? this.f245266d : new q60();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v60)) {
            return false;
        }
        v60 v60Var = (v60) fVar;
        return oy0.f.a(this.f245266d, v60Var.f245266d) && oy0.f.a(this.f245267e, v60Var.f245267e) && oy0.f.a(this.f245268f, v60Var.f245268f) && oy0.f.a(this.f245269g, v60Var.f245269g) && oy0.f.a(this.f245270h, v60Var.f245270h) && oy0.f.a(Integer.valueOf(this.f245271i), Integer.valueOf(v60Var.f245271i)) && oy0.f.a(this.f245272m, v60Var.f245272m) && oy0.f.a(Integer.valueOf(this.f245273n), Integer.valueOf(v60Var.f245273n)) && oy0.f.a(this.f245274o, v60Var.f245274o) && oy0.f.a(Integer.valueOf(this.f245275p), Integer.valueOf(v60Var.f245275p)) && oy0.f.a(this.f245276q, v60Var.f245276q) && oy0.f.a(this.f245278r, v60Var.f245278r) && oy0.f.a(this.f245279s, v60Var.f245279s) && oy0.f.a(this.f245280t, v60Var.f245280t) && oy0.f.a(this.f245281u, v60Var.f245281u) && oy0.f.a(this.f245282v, v60Var.f245282v) && oy0.f.a(Integer.valueOf(this.f245283w), Integer.valueOf(v60Var.f245283w)) && oy0.f.a(this.f245284x, v60Var.f245284x) && oy0.f.a(Long.valueOf(this.f245285y), Long.valueOf(v60Var.f245285y)) && oy0.f.a(this.f245286z, v60Var.f245286z) && oy0.f.a(this.A, v60Var.A) && oy0.f.a(Integer.valueOf(this.B), Integer.valueOf(v60Var.B)) && oy0.f.a(Integer.valueOf(this.C), Integer.valueOf(v60Var.C)) && oy0.f.a(Integer.valueOf(this.D), Integer.valueOf(v60Var.D)) && oy0.f.a(this.E, v60Var.E) && oy0.f.a(this.F, v60Var.F) && oy0.f.a(this.G, v60Var.G) && oy0.f.a(Integer.valueOf(this.H), Integer.valueOf(v60Var.H)) && oy0.f.a(this.I, v60Var.I) && oy0.f.a(this.f245265J, v60Var.f245265J) && oy0.f.a(Integer.valueOf(this.K), Integer.valueOf(v60Var.K)) && oy0.f.a(Integer.valueOf(this.L), Integer.valueOf(v60Var.L)) && oy0.f.a(this.M, v60Var.M) && oy0.f.a(this.N, v60Var.N) && oy0.f.a(Integer.valueOf(this.P), Integer.valueOf(v60Var.P)) && oy0.f.a(this.Q, v60Var.Q) && oy0.f.a(Integer.valueOf(this.f245277q2), Integer.valueOf(v60Var.f245277q2));
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public v60 parseFrom(byte[] bArr) {
        return (v60) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new v60();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.R;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            q60 q60Var = this.f245266d;
            if (q60Var != null && zArr[2]) {
                aVar.i(2, q60Var.computeSize());
                this.f245266d.writeFields(aVar);
            }
            x5 x5Var = this.f245267e;
            if (x5Var != null && zArr[3]) {
                aVar.i(3, x5Var.computeSize());
                this.f245267e.writeFields(aVar);
            }
            String str = this.f245268f;
            if (str != null && zArr[4]) {
                aVar.j(4, str);
            }
            x5 x5Var2 = this.f245269g;
            if (x5Var2 != null && zArr[5]) {
                aVar.i(5, x5Var2.computeSize());
                this.f245269g.writeFields(aVar);
            }
            x5 x5Var3 = this.f245270h;
            if (x5Var3 != null && zArr[6]) {
                aVar.i(6, x5Var3.computeSize());
                this.f245270h.writeFields(aVar);
            }
            if (zArr[7]) {
                aVar.e(7, this.f245271i);
            }
            String str2 = this.f245272m;
            if (str2 != null && zArr[8]) {
                aVar.j(8, str2);
            }
            if (zArr[9]) {
                aVar.e(9, this.f245273n);
            }
            s60 s60Var = this.f245274o;
            if (s60Var != null && zArr[10]) {
                aVar.i(10, s60Var.computeSize());
                this.f245274o.writeFields(aVar);
            }
            if (zArr[11]) {
                aVar.e(11, this.f245275p);
            }
            String str3 = this.f245276q;
            if (str3 != null && zArr[12]) {
                aVar.j(12, str3);
            }
            String str4 = this.f245278r;
            if (str4 != null && zArr[13]) {
                aVar.j(13, str4);
            }
            String str5 = this.f245279s;
            if (str5 != null && zArr[14]) {
                aVar.j(14, str5);
            }
            String str6 = this.f245280t;
            if (str6 != null && zArr[15]) {
                aVar.j(15, str6);
            }
            String str7 = this.f245281u;
            if (str7 != null && zArr[16]) {
                aVar.j(16, str7);
            }
            String str8 = this.f245282v;
            if (str8 != null && zArr[17]) {
                aVar.j(17, str8);
            }
            if (zArr[18]) {
                aVar.e(18, this.f245283w);
            }
            String str9 = this.f245284x;
            if (str9 != null && zArr[19]) {
                aVar.j(19, str9);
            }
            if (zArr[20]) {
                aVar.h(20, this.f245285y);
            }
            String str10 = this.f245286z;
            if (str10 != null && zArr[21]) {
                aVar.j(21, str10);
            }
            String str11 = this.A;
            if (str11 != null && zArr[22]) {
                aVar.j(22, str11);
            }
            if (zArr[23]) {
                aVar.e(23, this.B);
            }
            if (zArr[25]) {
                aVar.e(25, this.C);
            }
            if (zArr[27]) {
                aVar.e(27, this.D);
            }
            String str12 = this.E;
            if (str12 != null && zArr[28]) {
                aVar.j(28, str12);
            }
            o60 o60Var = this.F;
            if (o60Var != null && zArr[29]) {
                aVar.i(29, o60Var.computeSize());
                this.F.writeFields(aVar);
            }
            t60 t60Var = this.G;
            if (t60Var != null && zArr[47]) {
                aVar.i(47, t60Var.computeSize());
                this.G.writeFields(aVar);
            }
            if (zArr[48]) {
                aVar.e(48, this.H);
            }
            l60 l60Var = this.I;
            if (l60Var != null && zArr[50]) {
                aVar.i(50, l60Var.computeSize());
                this.I.writeFields(aVar);
            }
            t60 t60Var2 = this.f245265J;
            if (t60Var2 != null && zArr[51]) {
                aVar.i(51, t60Var2.computeSize());
                this.f245265J.writeFields(aVar);
            }
            if (zArr[52]) {
                aVar.e(52, this.K);
            }
            if (zArr[53]) {
                aVar.e(53, this.L);
            }
            String str13 = this.M;
            if (str13 != null && zArr[54]) {
                aVar.j(54, str13);
            }
            String str14 = this.N;
            if (str14 != null && zArr[55]) {
                aVar.j(55, str14);
            }
            if (zArr[56]) {
                aVar.e(56, this.P);
            }
            String str15 = this.Q;
            if (str15 != null && zArr[57]) {
                aVar.j(57, str15);
            }
            if (zArr[58]) {
                aVar.e(58, this.f245277q2);
            }
            return 0;
        }
        if (i16 == 1) {
            q60 q60Var2 = this.f245266d;
            if (q60Var2 != null && zArr[2]) {
                iJ = gl5.a.i(2, q60Var2.computeSize()) + 0;
            }
            x5 x5Var4 = this.f245267e;
            if (x5Var4 != null && zArr[3]) {
                iJ += gl5.a.i(3, x5Var4.computeSize());
            }
            String str16 = this.f245268f;
            if (str16 != null && zArr[4]) {
                iJ += gl5.a.j(4, str16);
            }
            x5 x5Var5 = this.f245269g;
            if (x5Var5 != null && zArr[5]) {
                iJ += gl5.a.i(5, x5Var5.computeSize());
            }
            x5 x5Var6 = this.f245270h;
            if (x5Var6 != null && zArr[6]) {
                iJ += gl5.a.i(6, x5Var6.computeSize());
            }
            if (zArr[7]) {
                iJ += gl5.a.e(7, this.f245271i);
            }
            String str17 = this.f245272m;
            if (str17 != null && zArr[8]) {
                iJ += gl5.a.j(8, str17);
            }
            if (zArr[9]) {
                iJ += gl5.a.e(9, this.f245273n);
            }
            s60 s60Var2 = this.f245274o;
            if (s60Var2 != null && zArr[10]) {
                iJ += gl5.a.i(10, s60Var2.computeSize());
            }
            if (zArr[11]) {
                iJ += gl5.a.e(11, this.f245275p);
            }
            String str18 = this.f245276q;
            if (str18 != null && zArr[12]) {
                iJ += gl5.a.j(12, str18);
            }
            String str19 = this.f245278r;
            if (str19 != null && zArr[13]) {
                iJ += gl5.a.j(13, str19);
            }
            String str20 = this.f245279s;
            if (str20 != null && zArr[14]) {
                iJ += gl5.a.j(14, str20);
            }
            String str21 = this.f245280t;
            if (str21 != null && zArr[15]) {
                iJ += gl5.a.j(15, str21);
            }
            String str22 = this.f245281u;
            if (str22 != null && zArr[16]) {
                iJ += gl5.a.j(16, str22);
            }
            String str23 = this.f245282v;
            if (str23 != null && zArr[17]) {
                iJ += gl5.a.j(17, str23);
            }
            if (zArr[18]) {
                iJ += gl5.a.e(18, this.f245283w);
            }
            String str24 = this.f245284x;
            if (str24 != null && zArr[19]) {
                iJ += gl5.a.j(19, str24);
            }
            if (zArr[20]) {
                iJ += gl5.a.h(20, this.f245285y);
            }
            String str25 = this.f245286z;
            if (str25 != null && zArr[21]) {
                iJ += gl5.a.j(21, str25);
            }
            String str26 = this.A;
            if (str26 != null && zArr[22]) {
                iJ += gl5.a.j(22, str26);
            }
            if (zArr[23]) {
                iJ += gl5.a.e(23, this.B);
            }
            if (zArr[25]) {
                iJ += gl5.a.e(25, this.C);
            }
            if (zArr[27]) {
                iJ += gl5.a.e(27, this.D);
            }
            String str27 = this.E;
            if (str27 != null && zArr[28]) {
                iJ += gl5.a.j(28, str27);
            }
            o60 o60Var2 = this.F;
            if (o60Var2 != null && zArr[29]) {
                iJ += gl5.a.i(29, o60Var2.computeSize());
            }
            t60 t60Var3 = this.G;
            if (t60Var3 != null && zArr[47]) {
                iJ += gl5.a.i(47, t60Var3.computeSize());
            }
            if (zArr[48]) {
                iJ += gl5.a.e(48, this.H);
            }
            l60 l60Var2 = this.I;
            if (l60Var2 != null && zArr[50]) {
                iJ += gl5.a.i(50, l60Var2.computeSize());
            }
            t60 t60Var4 = this.f245265J;
            if (t60Var4 != null && zArr[51]) {
                iJ += gl5.a.i(51, t60Var4.computeSize());
            }
            if (zArr[52]) {
                iJ += gl5.a.e(52, this.K);
            }
            if (zArr[53]) {
                iJ += gl5.a.e(53, this.L);
            }
            String str28 = this.M;
            if (str28 != null && zArr[54]) {
                iJ += gl5.a.j(54, str28);
            }
            String str29 = this.N;
            if (str29 != null && zArr[55]) {
                iJ += gl5.a.j(55, str29);
            }
            if (zArr[56]) {
                iJ += gl5.a.e(56, this.P);
            }
            String str30 = this.Q;
            if (str30 != null && zArr[57]) {
                iJ += gl5.a.j(57, str30);
            }
            return zArr[58] ? iJ + gl5.a.e(58, this.f245277q2) : iJ;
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 25) {
            this.C = aVar3.g(iIntValue);
            zArr[25] = true;
            return 0;
        }
        if (iIntValue == 47) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                t60 t60Var5 = new t60();
                if (bArr != null && bArr.length > 0) {
                    t60Var5.parseFrom(bArr);
                }
                this.G = t60Var5;
            }
            zArr[47] = true;
            return 0;
        }
        if (iIntValue == 48) {
            this.H = aVar3.g(iIntValue);
            zArr[48] = true;
            return 0;
        }
        switch (iIntValue) {
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    q60 q60Var3 = new q60();
                    if (bArr2 != null && bArr2.length > 0) {
                        q60Var3.parseFrom(bArr2);
                    }
                    this.f245266d = q60Var3;
                }
                zArr[2] = true;
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    x5 x5Var7 = new x5();
                    if (bArr3 != null && bArr3.length > 0) {
                        x5Var7.parseFrom(bArr3);
                    }
                    this.f245267e = x5Var7;
                }
                zArr[3] = true;
                return 0;
            case 4:
                this.f245268f = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    x5 x5Var8 = new x5();
                    if (bArr4 != null && bArr4.length > 0) {
                        x5Var8.parseFrom(bArr4);
                    }
                    this.f245269g = x5Var8;
                }
                zArr[5] = true;
                return 0;
            case 6:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    x5 x5Var9 = new x5();
                    if (bArr5 != null && bArr5.length > 0) {
                        x5Var9.parseFrom(bArr5);
                    }
                    this.f245270h = x5Var9;
                }
                zArr[6] = true;
                return 0;
            case 7:
                this.f245271i = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f245272m = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f245273n = aVar3.g(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i28);
                    s60 s60Var3 = new s60();
                    if (bArr6 != null && bArr6.length > 0) {
                        s60Var3.parseFrom(bArr6);
                    }
                    this.f245274o = s60Var3;
                }
                zArr[10] = true;
                return 0;
            case 11:
                this.f245275p = aVar3.g(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f245276q = aVar3.k(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f245278r = aVar3.k(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f245279s = aVar3.k(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f245280t = aVar3.k(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                this.f245281u = aVar3.k(iIntValue);
                zArr[16] = true;
                return 0;
            case 17:
                this.f245282v = aVar3.k(iIntValue);
                zArr[17] = true;
                return 0;
            case 18:
                this.f245283w = aVar3.g(iIntValue);
                zArr[18] = true;
                return 0;
            case 19:
                this.f245284x = aVar3.k(iIntValue);
                zArr[19] = true;
                return 0;
            case 20:
                this.f245285y = aVar3.i(iIntValue);
                zArr[20] = true;
                return 0;
            case 21:
                this.f245286z = aVar3.k(iIntValue);
                zArr[21] = true;
                return 0;
            case 22:
                this.A = aVar3.k(iIntValue);
                zArr[22] = true;
                return 0;
            case 23:
                this.B = aVar3.g(iIntValue);
                zArr[23] = true;
                return 0;
            default:
                switch (iIntValue) {
                    case 27:
                        this.D = aVar3.g(iIntValue);
                        zArr[27] = true;
                        return 0;
                    case 28:
                        this.E = aVar3.k(iIntValue);
                        zArr[28] = true;
                        return 0;
                    case 29:
                        LinkedList linkedListJ7 = aVar3.j(iIntValue);
                        int size7 = linkedListJ7.size();
                        for (int i29 = 0; i29 < size7; i29++) {
                            byte[] bArr7 = (byte[]) linkedListJ7.get(i29);
                            o60 o60Var3 = new o60();
                            if (bArr7 != null && bArr7.length > 0) {
                                o60Var3.parseFrom(bArr7);
                            }
                            this.F = o60Var3;
                        }
                        zArr[29] = true;
                        return 0;
                    default:
                        switch (iIntValue) {
                            case 50:
                                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                                int size8 = linkedListJ8.size();
                                for (int i36 = 0; i36 < size8; i36++) {
                                    byte[] bArr8 = (byte[]) linkedListJ8.get(i36);
                                    l60 l60Var3 = new l60();
                                    if (bArr8 != null && bArr8.length > 0) {
                                        l60Var3.parseFrom(bArr8);
                                    }
                                    this.I = l60Var3;
                                }
                                zArr[50] = true;
                                return 0;
                            case 51:
                                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                                int size9 = linkedListJ9.size();
                                for (int i37 = 0; i37 < size9; i37++) {
                                    byte[] bArr9 = (byte[]) linkedListJ9.get(i37);
                                    t60 t60Var6 = new t60();
                                    if (bArr9 != null && bArr9.length > 0) {
                                        t60Var6.parseFrom(bArr9);
                                    }
                                    this.f245265J = t60Var6;
                                }
                                zArr[51] = true;
                                return 0;
                            case 52:
                                this.K = aVar3.g(iIntValue);
                                zArr[52] = true;
                                return 0;
                            case 53:
                                this.L = aVar3.g(iIntValue);
                                zArr[53] = true;
                                return 0;
                            case 54:
                                this.M = aVar3.k(iIntValue);
                                zArr[54] = true;
                                return 0;
                            case 55:
                                this.N = aVar3.k(iIntValue);
                                zArr[55] = true;
                                return 0;
                            case 56:
                                this.P = aVar3.g(iIntValue);
                                zArr[56] = true;
                                return 0;
                            case com.tencent.mm.plugin.appbrand.jsapi.pay.s1.CTRL_INDEX /* 57 */:
                                this.Q = aVar3.k(iIntValue);
                                zArr[57] = true;
                                return 0;
                            case 58:
                                this.f245277q2 = aVar3.g(iIntValue);
                                zArr[58] = true;
                                return 0;
                            default:
                                return -1;
                        }
                }
        }
    }
}
