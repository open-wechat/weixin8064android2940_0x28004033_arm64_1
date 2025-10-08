package gf5;

/* loaded from: classes9.dex */
public class lw extends com.tencent.mm.protobuf.f {
    public String A;
    public String B;
    public String C;
    public String D;
    public String E;
    public long F;
    public int G;
    public final boolean[] H = new boolean[29];

    /* renamed from: d, reason: collision with root package name */
    public String f242075d;

    /* renamed from: e, reason: collision with root package name */
    public String f242076e;

    /* renamed from: f, reason: collision with root package name */
    public String f242077f;

    /* renamed from: g, reason: collision with root package name */
    public String f242078g;

    /* renamed from: h, reason: collision with root package name */
    public String f242079h;

    /* renamed from: i, reason: collision with root package name */
    public String f242080i;

    /* renamed from: m, reason: collision with root package name */
    public String f242081m;

    /* renamed from: n, reason: collision with root package name */
    public String f242082n;

    /* renamed from: o, reason: collision with root package name */
    public String f242083o;

    /* renamed from: p, reason: collision with root package name */
    public String f242084p;

    /* renamed from: q, reason: collision with root package name */
    public String f242085q;

    /* renamed from: r, reason: collision with root package name */
    public long f242086r;

    /* renamed from: s, reason: collision with root package name */
    public int f242087s;

    /* renamed from: t, reason: collision with root package name */
    public String f242088t;

    /* renamed from: u, reason: collision with root package name */
    public String f242089u;

    /* renamed from: v, reason: collision with root package name */
    public String f242090v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f242091w;

    /* renamed from: x, reason: collision with root package name */
    public String f242092x;

    /* renamed from: y, reason: collision with root package name */
    public String f242093y;

    /* renamed from: z, reason: collision with root package name */
    public int f242094z;

    static {
        new lw();
    }

    public String b() {
        return this.H[8] ? this.f242082n : "";
    }

    public String c() {
        return this.H[15] ? this.f242089u : "";
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof lw)) {
            return false;
        }
        lw lwVar = (lw) fVar;
        return oy0.f.a(this.f242075d, lwVar.f242075d) && oy0.f.a(this.f242076e, lwVar.f242076e) && oy0.f.a(this.f242077f, lwVar.f242077f) && oy0.f.a(this.f242078g, lwVar.f242078g) && oy0.f.a(this.f242079h, lwVar.f242079h) && oy0.f.a(this.f242080i, lwVar.f242080i) && oy0.f.a(this.f242081m, lwVar.f242081m) && oy0.f.a(this.f242082n, lwVar.f242082n) && oy0.f.a(this.f242083o, lwVar.f242083o) && oy0.f.a(this.f242084p, lwVar.f242084p) && oy0.f.a(this.f242085q, lwVar.f242085q) && oy0.f.a(Long.valueOf(this.f242086r), Long.valueOf(lwVar.f242086r)) && oy0.f.a(Integer.valueOf(this.f242087s), Integer.valueOf(lwVar.f242087s)) && oy0.f.a(this.f242088t, lwVar.f242088t) && oy0.f.a(this.f242089u, lwVar.f242089u) && oy0.f.a(this.f242090v, lwVar.f242090v) && oy0.f.a(Boolean.valueOf(this.f242091w), Boolean.valueOf(lwVar.f242091w)) && oy0.f.a(this.f242092x, lwVar.f242092x) && oy0.f.a(this.f242093y, lwVar.f242093y) && oy0.f.a(Integer.valueOf(this.f242094z), Integer.valueOf(lwVar.f242094z)) && oy0.f.a(this.A, lwVar.A) && oy0.f.a(this.B, lwVar.B) && oy0.f.a(this.C, lwVar.C) && oy0.f.a(this.D, lwVar.D) && oy0.f.a(this.E, lwVar.E) && oy0.f.a(Long.valueOf(this.F), Long.valueOf(lwVar.F)) && oy0.f.a(Integer.valueOf(this.G), Integer.valueOf(lwVar.G));
    }

    public String d() {
        return this.H[2] ? this.f242076e : "";
    }

    public String e() {
        return this.H[4] ? this.f242078g : "";
    }

    public String f() {
        return this.H[11] ? this.f242085q : "";
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public lw parseFrom(byte[] bArr) {
        return (lw) super.parseFrom(bArr);
    }

    public String getBizUsername() {
        return this.H[7] ? this.f242081m : "";
    }

    public String getUrl() {
        return this.H[1] ? this.f242075d : "";
    }

    public lw i(String str) {
        this.f242079h = str;
        this.H[5] = true;
        return this;
    }

    public lw j(String str) {
        this.f242075d = str;
        this.H[1] = true;
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new lw();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iH = 0;
        boolean[] zArr = this.H;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f242075d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f242076e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f242077f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            String str4 = this.f242078g;
            if (str4 != null && zArr[4]) {
                aVar.j(4, str4);
            }
            String str5 = this.f242079h;
            if (str5 != null && zArr[5]) {
                aVar.j(5, str5);
            }
            String str6 = this.f242080i;
            if (str6 != null && zArr[6]) {
                aVar.j(6, str6);
            }
            String str7 = this.f242081m;
            if (str7 != null && zArr[7]) {
                aVar.j(7, str7);
            }
            String str8 = this.f242082n;
            if (str8 != null && zArr[8]) {
                aVar.j(8, str8);
            }
            String str9 = this.f242083o;
            if (str9 != null && zArr[9]) {
                aVar.j(9, str9);
            }
            String str10 = this.f242084p;
            if (str10 != null && zArr[10]) {
                aVar.j(10, str10);
            }
            String str11 = this.f242085q;
            if (str11 != null && zArr[11]) {
                aVar.j(11, str11);
            }
            if (zArr[12]) {
                aVar.h(12, this.f242086r);
            }
            if (zArr[13]) {
                aVar.e(13, this.f242087s);
            }
            String str12 = this.f242088t;
            if (str12 != null && zArr[14]) {
                aVar.j(14, str12);
            }
            String str13 = this.f242089u;
            if (str13 != null && zArr[15]) {
                aVar.j(15, str13);
            }
            String str14 = this.f242090v;
            if (str14 != null && zArr[16]) {
                aVar.j(16, str14);
            }
            if (zArr[17]) {
                aVar.a(17, this.f242091w);
            }
            String str15 = this.f242092x;
            if (str15 != null && zArr[18]) {
                aVar.j(18, str15);
            }
            String str16 = this.f242093y;
            if (str16 != null && zArr[19]) {
                aVar.j(19, str16);
            }
            if (zArr[20]) {
                aVar.e(20, this.f242094z);
            }
            String str17 = this.A;
            if (str17 != null && zArr[21]) {
                aVar.j(21, str17);
            }
            String str18 = this.B;
            if (str18 != null && zArr[22]) {
                aVar.j(22, str18);
            }
            String str19 = this.C;
            if (str19 != null && zArr[23]) {
                aVar.j(23, str19);
            }
            String str20 = this.D;
            if (str20 != null && zArr[24]) {
                aVar.j(24, str20);
            }
            String str21 = this.E;
            if (str21 != null && zArr[25]) {
                aVar.j(25, str21);
            }
            if (zArr[27]) {
                aVar.h(27, this.F);
            }
            if (zArr[28]) {
                aVar.e(28, this.G);
            }
            return 0;
        }
        if (i16 == 1) {
            String str22 = this.f242075d;
            if (str22 != null && zArr[1]) {
                iH = gl5.a.j(1, str22) + 0;
            }
            String str23 = this.f242076e;
            if (str23 != null && zArr[2]) {
                iH += gl5.a.j(2, str23);
            }
            String str24 = this.f242077f;
            if (str24 != null && zArr[3]) {
                iH += gl5.a.j(3, str24);
            }
            String str25 = this.f242078g;
            if (str25 != null && zArr[4]) {
                iH += gl5.a.j(4, str25);
            }
            String str26 = this.f242079h;
            if (str26 != null && zArr[5]) {
                iH += gl5.a.j(5, str26);
            }
            String str27 = this.f242080i;
            if (str27 != null && zArr[6]) {
                iH += gl5.a.j(6, str27);
            }
            String str28 = this.f242081m;
            if (str28 != null && zArr[7]) {
                iH += gl5.a.j(7, str28);
            }
            String str29 = this.f242082n;
            if (str29 != null && zArr[8]) {
                iH += gl5.a.j(8, str29);
            }
            String str30 = this.f242083o;
            if (str30 != null && zArr[9]) {
                iH += gl5.a.j(9, str30);
            }
            String str31 = this.f242084p;
            if (str31 != null && zArr[10]) {
                iH += gl5.a.j(10, str31);
            }
            String str32 = this.f242085q;
            if (str32 != null && zArr[11]) {
                iH += gl5.a.j(11, str32);
            }
            if (zArr[12]) {
                iH += gl5.a.h(12, this.f242086r);
            }
            if (zArr[13]) {
                iH += gl5.a.e(13, this.f242087s);
            }
            String str33 = this.f242088t;
            if (str33 != null && zArr[14]) {
                iH += gl5.a.j(14, str33);
            }
            String str34 = this.f242089u;
            if (str34 != null && zArr[15]) {
                iH += gl5.a.j(15, str34);
            }
            String str35 = this.f242090v;
            if (str35 != null && zArr[16]) {
                iH += gl5.a.j(16, str35);
            }
            if (zArr[17]) {
                iH += gl5.a.a(17, this.f242091w);
            }
            String str36 = this.f242092x;
            if (str36 != null && zArr[18]) {
                iH += gl5.a.j(18, str36);
            }
            String str37 = this.f242093y;
            if (str37 != null && zArr[19]) {
                iH += gl5.a.j(19, str37);
            }
            if (zArr[20]) {
                iH += gl5.a.e(20, this.f242094z);
            }
            String str38 = this.A;
            if (str38 != null && zArr[21]) {
                iH += gl5.a.j(21, str38);
            }
            String str39 = this.B;
            if (str39 != null && zArr[22]) {
                iH += gl5.a.j(22, str39);
            }
            String str40 = this.C;
            if (str40 != null && zArr[23]) {
                iH += gl5.a.j(23, str40);
            }
            String str41 = this.D;
            if (str41 != null && zArr[24]) {
                iH += gl5.a.j(24, str41);
            }
            String str42 = this.E;
            if (str42 != null && zArr[25]) {
                iH += gl5.a.j(25, str42);
            }
            if (zArr[27]) {
                iH += gl5.a.h(27, this.F);
            }
            return zArr[28] ? iH + gl5.a.e(28, this.G) : iH;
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
        switch (iIntValue) {
            case 1:
                this.f242075d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f242076e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f242077f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f242078g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f242079h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f242080i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f242081m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f242082n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f242083o = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f242084p = aVar3.k(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f242085q = aVar3.k(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f242086r = aVar3.i(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f242087s = aVar3.g(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f242088t = aVar3.k(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f242089u = aVar3.k(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                this.f242090v = aVar3.k(iIntValue);
                zArr[16] = true;
                return 0;
            case 17:
                this.f242091w = aVar3.c(iIntValue);
                zArr[17] = true;
                return 0;
            case 18:
                this.f242092x = aVar3.k(iIntValue);
                zArr[18] = true;
                return 0;
            case 19:
                this.f242093y = aVar3.k(iIntValue);
                zArr[19] = true;
                return 0;
            case 20:
                this.f242094z = aVar3.g(iIntValue);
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
                this.C = aVar3.k(iIntValue);
                zArr[23] = true;
                return 0;
            case 24:
                this.D = aVar3.k(iIntValue);
                zArr[24] = true;
                return 0;
            case 25:
                this.E = aVar3.k(iIntValue);
                zArr[25] = true;
                return 0;
            case 26:
            default:
                return -1;
            case 27:
                this.F = aVar3.i(iIntValue);
                zArr[27] = true;
                return 0;
            case 28:
                this.G = aVar3.g(iIntValue);
                zArr[28] = true;
                return 0;
        }
    }
}
