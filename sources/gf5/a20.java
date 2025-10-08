package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class a20 extends com.tencent.mm.protobuf.f {
    public int A;
    public w10 B;
    public boolean C;
    public com.tencent.mm.protobuf.g D;
    public com.tencent.mm.protobuf.g E;
    public boolean F;
    public t10 G;
    public v10 H;
    public com.tencent.mm.protobuf.g I;

    /* renamed from: J, reason: collision with root package name */
    public u10 f238098J;
    public com.tencent.mm.protobuf.g K;
    public String L;
    public boolean M;

    /* renamed from: d, reason: collision with root package name */
    public int f238099d;

    /* renamed from: e, reason: collision with root package name */
    public String f238100e;

    /* renamed from: g, reason: collision with root package name */
    public String f238102g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f238103h;

    /* renamed from: i, reason: collision with root package name */
    public String f238104i;

    /* renamed from: m, reason: collision with root package name */
    public String f238105m;

    /* renamed from: n, reason: collision with root package name */
    public int f238106n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f238107o;

    /* renamed from: p, reason: collision with root package name */
    public String f238108p;

    /* renamed from: q, reason: collision with root package name */
    public String f238109q;

    /* renamed from: r, reason: collision with root package name */
    public String f238110r;

    /* renamed from: s, reason: collision with root package name */
    public p10 f238111s;

    /* renamed from: t, reason: collision with root package name */
    public x10 f238112t;

    /* renamed from: u, reason: collision with root package name */
    public String f238113u;

    /* renamed from: w, reason: collision with root package name */
    public z10 f238115w;

    /* renamed from: x, reason: collision with root package name */
    public String f238116x;

    /* renamed from: y, reason: collision with root package name */
    public u2 f238117y;

    /* renamed from: z, reason: collision with root package name */
    public String f238118z;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f238101f = new LinkedList();

    /* renamed from: v, reason: collision with root package name */
    public final LinkedList f238114v = new LinkedList();
    public final boolean[] N = new boolean[39];

    static {
        new a20();
    }

    public String b() {
        return this.N[15] ? this.f238113u : "";
    }

    public String c() {
        return this.N[4] ? this.f238102g : "";
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a20)) {
            return false;
        }
        a20 a20Var = (a20) fVar;
        return oy0.f.a(Integer.valueOf(this.f238099d), Integer.valueOf(a20Var.f238099d)) && oy0.f.a(this.f238100e, a20Var.f238100e) && oy0.f.a(this.f238101f, a20Var.f238101f) && oy0.f.a(this.f238102g, a20Var.f238102g) && oy0.f.a(this.f238103h, a20Var.f238103h) && oy0.f.a(this.f238104i, a20Var.f238104i) && oy0.f.a(this.f238105m, a20Var.f238105m) && oy0.f.a(Integer.valueOf(this.f238106n), Integer.valueOf(a20Var.f238106n)) && oy0.f.a(Boolean.valueOf(this.f238107o), Boolean.valueOf(a20Var.f238107o)) && oy0.f.a(this.f238108p, a20Var.f238108p) && oy0.f.a(this.f238109q, a20Var.f238109q) && oy0.f.a(this.f238110r, a20Var.f238110r) && oy0.f.a(this.f238111s, a20Var.f238111s) && oy0.f.a(this.f238112t, a20Var.f238112t) && oy0.f.a(this.f238113u, a20Var.f238113u) && oy0.f.a(this.f238114v, a20Var.f238114v) && oy0.f.a(this.f238115w, a20Var.f238115w) && oy0.f.a(this.f238116x, a20Var.f238116x) && oy0.f.a(this.f238117y, a20Var.f238117y) && oy0.f.a(this.f238118z, a20Var.f238118z) && oy0.f.a(Integer.valueOf(this.A), Integer.valueOf(a20Var.A)) && oy0.f.a(this.B, a20Var.B) && oy0.f.a(Boolean.valueOf(this.C), Boolean.valueOf(a20Var.C)) && oy0.f.a(this.D, a20Var.D) && oy0.f.a(this.E, a20Var.E) && oy0.f.a(Boolean.valueOf(this.F), Boolean.valueOf(a20Var.F)) && oy0.f.a(this.G, a20Var.G) && oy0.f.a(this.H, a20Var.H) && oy0.f.a(this.I, a20Var.I) && oy0.f.a(this.f238098J, a20Var.f238098J) && oy0.f.a(this.K, a20Var.K) && oy0.f.a(this.L, a20Var.L) && oy0.f.a(Boolean.valueOf(this.M), Boolean.valueOf(a20Var.M));
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public a20 parseFrom(byte[] bArr) {
        return (a20) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new a20();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.N;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f238099d);
            }
            String str = this.f238100e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            aVar.g(3, 8, this.f238101f);
            String str2 = this.f238102g;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            com.tencent.mm.protobuf.g gVar = this.f238103h;
            if (gVar != null && zArr[5]) {
                aVar.b(5, gVar);
            }
            String str3 = this.f238104i;
            if (str3 != null && zArr[6]) {
                aVar.j(6, str3);
            }
            String str4 = this.f238105m;
            if (str4 != null && zArr[7]) {
                aVar.j(7, str4);
            }
            if (zArr[8]) {
                aVar.e(8, this.f238106n);
            }
            if (zArr[9]) {
                aVar.a(9, this.f238107o);
            }
            String str5 = this.f238108p;
            if (str5 != null && zArr[10]) {
                aVar.j(10, str5);
            }
            String str6 = this.f238109q;
            if (str6 != null && zArr[11]) {
                aVar.j(11, str6);
            }
            String str7 = this.f238110r;
            if (str7 != null && zArr[12]) {
                aVar.j(12, str7);
            }
            p10 p10Var = this.f238111s;
            if (p10Var != null && zArr[13]) {
                aVar.i(13, p10Var.computeSize());
                this.f238111s.writeFields(aVar);
            }
            x10 x10Var = this.f238112t;
            if (x10Var != null && zArr[14]) {
                aVar.i(14, x10Var.computeSize());
                this.f238112t.writeFields(aVar);
            }
            String str8 = this.f238113u;
            if (str8 != null && zArr[15]) {
                aVar.j(15, str8);
            }
            aVar.g(16, 8, this.f238114v);
            z10 z10Var = this.f238115w;
            if (z10Var != null && zArr[17]) {
                aVar.i(17, z10Var.computeSize());
                this.f238115w.writeFields(aVar);
            }
            String str9 = this.f238116x;
            if (str9 != null && zArr[18]) {
                aVar.j(18, str9);
            }
            u2 u2Var = this.f238117y;
            if (u2Var != null && zArr[19]) {
                aVar.i(19, u2Var.computeSize());
                this.f238117y.writeFields(aVar);
            }
            String str10 = this.f238118z;
            if (str10 != null && zArr[20]) {
                aVar.j(20, str10);
            }
            if (zArr[21]) {
                aVar.e(21, this.A);
            }
            w10 w10Var = this.B;
            if (w10Var != null && zArr[22]) {
                aVar.i(22, w10Var.computeSize());
                this.B.writeFields(aVar);
            }
            if (zArr[23]) {
                aVar.a(23, this.C);
            }
            com.tencent.mm.protobuf.g gVar2 = this.D;
            if (gVar2 != null && zArr[25]) {
                aVar.b(25, gVar2);
            }
            com.tencent.mm.protobuf.g gVar3 = this.E;
            if (gVar3 != null && zArr[26]) {
                aVar.b(26, gVar3);
            }
            if (zArr[27]) {
                aVar.a(27, this.F);
            }
            t10 t10Var = this.G;
            if (t10Var != null && zArr[28]) {
                aVar.i(28, t10Var.computeSize());
                this.G.writeFields(aVar);
            }
            v10 v10Var = this.H;
            if (v10Var != null && zArr[29]) {
                aVar.i(29, v10Var.computeSize());
                this.H.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar4 = this.I;
            if (gVar4 != null && zArr[30]) {
                aVar.b(30, gVar4);
            }
            u10 u10Var = this.f238098J;
            if (u10Var != null && zArr[31]) {
                aVar.i(31, u10Var.computeSize());
                this.f238098J.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar5 = this.K;
            if (gVar5 != null && zArr[33]) {
                aVar.b(33, gVar5);
            }
            String str11 = this.L;
            if (str11 != null && zArr[36]) {
                aVar.j(36, str11);
            }
            if (zArr[38]) {
                aVar.a(38, this.M);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? gl5.a.e(1, this.f238099d) + 0 : 0;
            String str12 = this.f238100e;
            if (str12 != null && zArr[2]) {
                iE += gl5.a.j(2, str12);
            }
            int iG = iE + gl5.a.g(3, 8, this.f238101f);
            String str13 = this.f238102g;
            if (str13 != null && zArr[4]) {
                iG += gl5.a.j(4, str13);
            }
            com.tencent.mm.protobuf.g gVar6 = this.f238103h;
            if (gVar6 != null && zArr[5]) {
                iG += gl5.a.b(5, gVar6);
            }
            String str14 = this.f238104i;
            if (str14 != null && zArr[6]) {
                iG += gl5.a.j(6, str14);
            }
            String str15 = this.f238105m;
            if (str15 != null && zArr[7]) {
                iG += gl5.a.j(7, str15);
            }
            if (zArr[8]) {
                iG += gl5.a.e(8, this.f238106n);
            }
            if (zArr[9]) {
                iG += gl5.a.a(9, this.f238107o);
            }
            String str16 = this.f238108p;
            if (str16 != null && zArr[10]) {
                iG += gl5.a.j(10, str16);
            }
            String str17 = this.f238109q;
            if (str17 != null && zArr[11]) {
                iG += gl5.a.j(11, str17);
            }
            String str18 = this.f238110r;
            if (str18 != null && zArr[12]) {
                iG += gl5.a.j(12, str18);
            }
            p10 p10Var2 = this.f238111s;
            if (p10Var2 != null && zArr[13]) {
                iG += gl5.a.i(13, p10Var2.computeSize());
            }
            x10 x10Var2 = this.f238112t;
            if (x10Var2 != null && zArr[14]) {
                iG += gl5.a.i(14, x10Var2.computeSize());
            }
            String str19 = this.f238113u;
            if (str19 != null && zArr[15]) {
                iG += gl5.a.j(15, str19);
            }
            int iG2 = iG + gl5.a.g(16, 8, this.f238114v);
            z10 z10Var2 = this.f238115w;
            if (z10Var2 != null && zArr[17]) {
                iG2 += gl5.a.i(17, z10Var2.computeSize());
            }
            String str20 = this.f238116x;
            if (str20 != null && zArr[18]) {
                iG2 += gl5.a.j(18, str20);
            }
            u2 u2Var2 = this.f238117y;
            if (u2Var2 != null && zArr[19]) {
                iG2 += gl5.a.i(19, u2Var2.computeSize());
            }
            String str21 = this.f238118z;
            if (str21 != null && zArr[20]) {
                iG2 += gl5.a.j(20, str21);
            }
            if (zArr[21]) {
                iG2 += gl5.a.e(21, this.A);
            }
            w10 w10Var2 = this.B;
            if (w10Var2 != null && zArr[22]) {
                iG2 += gl5.a.i(22, w10Var2.computeSize());
            }
            if (zArr[23]) {
                iG2 += gl5.a.a(23, this.C);
            }
            com.tencent.mm.protobuf.g gVar7 = this.D;
            if (gVar7 != null && zArr[25]) {
                iG2 += gl5.a.b(25, gVar7);
            }
            com.tencent.mm.protobuf.g gVar8 = this.E;
            if (gVar8 != null && zArr[26]) {
                iG2 += gl5.a.b(26, gVar8);
            }
            if (zArr[27]) {
                iG2 += gl5.a.a(27, this.F);
            }
            t10 t10Var2 = this.G;
            if (t10Var2 != null && zArr[28]) {
                iG2 += gl5.a.i(28, t10Var2.computeSize());
            }
            v10 v10Var2 = this.H;
            if (v10Var2 != null && zArr[29]) {
                iG2 += gl5.a.i(29, v10Var2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar9 = this.I;
            if (gVar9 != null && zArr[30]) {
                iG2 += gl5.a.b(30, gVar9);
            }
            u10 u10Var2 = this.f238098J;
            if (u10Var2 != null && zArr[31]) {
                iG2 += gl5.a.i(31, u10Var2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar10 = this.K;
            if (gVar10 != null && zArr[33]) {
                iG2 += gl5.a.b(33, gVar10);
            }
            String str22 = this.L;
            if (str22 != null && zArr[36]) {
                iG2 += gl5.a.j(36, str22);
            }
            return zArr[38] ? iG2 + gl5.a.a(38, this.M) : iG2;
        }
        if (i16 == 2) {
            this.f238101f.clear();
            this.f238114v.clear();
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
                this.f238099d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f238100e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    y10 y10Var = new y10();
                    if (bArr != null && bArr.length > 0) {
                        y10Var.parseFrom(bArr);
                    }
                    this.f238101f.add(y10Var);
                }
                zArr[3] = true;
                return 0;
            case 4:
                this.f238102g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f238103h = aVar3.d(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f238104i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f238105m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f238106n = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f238107o = aVar3.c(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f238108p = aVar3.k(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f238109q = aVar3.k(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f238110r = aVar3.k(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    p10 p10Var3 = new p10();
                    if (bArr2 != null && bArr2.length > 0) {
                        p10Var3.parseFrom(bArr2);
                    }
                    this.f238111s = p10Var3;
                }
                zArr[13] = true;
                return 0;
            case 14:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    x10 x10Var3 = new x10();
                    if (bArr3 != null && bArr3.length > 0) {
                        x10Var3.parseFrom(bArr3);
                    }
                    this.f238112t = x10Var3;
                }
                zArr[14] = true;
                return 0;
            case 15:
                this.f238113u = aVar3.k(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    b20 b20Var = new b20();
                    if (bArr4 != null && bArr4.length > 0) {
                        b20Var.parseFrom(bArr4);
                    }
                    this.f238114v.add(b20Var);
                }
                zArr[16] = true;
                return 0;
            case 17:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    z10 z10Var3 = new z10();
                    if (bArr5 != null && bArr5.length > 0) {
                        z10Var3.parseFrom(bArr5);
                    }
                    this.f238115w = z10Var3;
                }
                zArr[17] = true;
                return 0;
            case 18:
                this.f238116x = aVar3.k(iIntValue);
                zArr[18] = true;
                return 0;
            case 19:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i28);
                    u2 u2Var3 = new u2();
                    if (bArr6 != null && bArr6.length > 0) {
                        u2Var3.parseFrom(bArr6);
                    }
                    this.f238117y = u2Var3;
                }
                zArr[19] = true;
                return 0;
            case 20:
                this.f238118z = aVar3.k(iIntValue);
                zArr[20] = true;
                return 0;
            case 21:
                this.A = aVar3.g(iIntValue);
                zArr[21] = true;
                return 0;
            case 22:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i29);
                    w10 w10Var3 = new w10();
                    if (bArr7 != null && bArr7.length > 0) {
                        w10Var3.parseFrom(bArr7);
                    }
                    this.B = w10Var3;
                }
                zArr[22] = true;
                return 0;
            case 23:
                this.C = aVar3.c(iIntValue);
                zArr[23] = true;
                return 0;
            case 24:
            case 32:
            case 34:
            case 35:
            case 37:
            default:
                return -1;
            case 25:
                this.D = aVar3.d(iIntValue);
                zArr[25] = true;
                return 0;
            case 26:
                this.E = aVar3.d(iIntValue);
                zArr[26] = true;
                return 0;
            case 27:
                this.F = aVar3.c(iIntValue);
                zArr[27] = true;
                return 0;
            case 28:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i36 = 0; i36 < size8; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i36);
                    t10 t10Var3 = new t10();
                    if (bArr8 != null && bArr8.length > 0) {
                        t10Var3.parseFrom(bArr8);
                    }
                    this.G = t10Var3;
                }
                zArr[28] = true;
                return 0;
            case 29:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i37 = 0; i37 < size9; i37++) {
                    byte[] bArr9 = (byte[]) linkedListJ9.get(i37);
                    v10 v10Var3 = new v10();
                    if (bArr9 != null && bArr9.length > 0) {
                        v10Var3.parseFrom(bArr9);
                    }
                    this.H = v10Var3;
                }
                zArr[29] = true;
                return 0;
            case 30:
                this.I = aVar3.d(iIntValue);
                zArr[30] = true;
                return 0;
            case 31:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i38 = 0; i38 < size10; i38++) {
                    byte[] bArr10 = (byte[]) linkedListJ10.get(i38);
                    u10 u10Var3 = new u10();
                    if (bArr10 != null && bArr10.length > 0) {
                        u10Var3.parseFrom(bArr10);
                    }
                    this.f238098J = u10Var3;
                }
                zArr[31] = true;
                return 0;
            case 33:
                this.K = aVar3.d(iIntValue);
                zArr[33] = true;
                return 0;
            case 36:
                this.L = aVar3.k(iIntValue);
                zArr[36] = true;
                return 0;
            case 38:
                this.M = aVar3.c(iIntValue);
                zArr[38] = true;
                return 0;
        }
    }
}
