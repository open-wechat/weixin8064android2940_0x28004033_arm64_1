package gf5;

/* loaded from: classes2.dex */
public class hd extends com.tencent.mm.protobuf.f {
    public String A;
    public boolean B;
    public boolean C;
    public int D;
    public final boolean[] E = new boolean[25];

    /* renamed from: d, reason: collision with root package name */
    public String f240672d;

    /* renamed from: e, reason: collision with root package name */
    public String f240673e;

    /* renamed from: f, reason: collision with root package name */
    public String f240674f;

    /* renamed from: g, reason: collision with root package name */
    public String f240675g;

    /* renamed from: h, reason: collision with root package name */
    public String f240676h;

    /* renamed from: i, reason: collision with root package name */
    public int f240677i;

    /* renamed from: m, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f240678m;

    /* renamed from: n, reason: collision with root package name */
    public String f240679n;

    /* renamed from: o, reason: collision with root package name */
    public int f240680o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f240681p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f240682q;

    /* renamed from: r, reason: collision with root package name */
    public int f240683r;

    /* renamed from: s, reason: collision with root package name */
    public String f240684s;

    /* renamed from: t, reason: collision with root package name */
    public int f240685t;

    /* renamed from: u, reason: collision with root package name */
    public String f240686u;

    /* renamed from: v, reason: collision with root package name */
    public int f240687v;

    /* renamed from: w, reason: collision with root package name */
    public long f240688w;

    /* renamed from: x, reason: collision with root package name */
    public String f240689x;

    /* renamed from: y, reason: collision with root package name */
    public String f240690y;

    /* renamed from: z, reason: collision with root package name */
    public String f240691z;

    static {
        new hd();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public hd parseFrom(byte[] bArr) {
        return (hd) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hd)) {
            return false;
        }
        hd hdVar = (hd) fVar;
        return oy0.f.a(this.f240672d, hdVar.f240672d) && oy0.f.a(this.f240673e, hdVar.f240673e) && oy0.f.a(this.f240674f, hdVar.f240674f) && oy0.f.a(this.f240675g, hdVar.f240675g) && oy0.f.a(this.f240676h, hdVar.f240676h) && oy0.f.a(Integer.valueOf(this.f240677i), Integer.valueOf(hdVar.f240677i)) && oy0.f.a(this.f240678m, hdVar.f240678m) && oy0.f.a(this.f240679n, hdVar.f240679n) && oy0.f.a(Integer.valueOf(this.f240680o), Integer.valueOf(hdVar.f240680o)) && oy0.f.a(Boolean.valueOf(this.f240681p), Boolean.valueOf(hdVar.f240681p)) && oy0.f.a(Boolean.valueOf(this.f240682q), Boolean.valueOf(hdVar.f240682q)) && oy0.f.a(Integer.valueOf(this.f240683r), Integer.valueOf(hdVar.f240683r)) && oy0.f.a(this.f240684s, hdVar.f240684s) && oy0.f.a(Integer.valueOf(this.f240685t), Integer.valueOf(hdVar.f240685t)) && oy0.f.a(this.f240686u, hdVar.f240686u) && oy0.f.a(Integer.valueOf(this.f240687v), Integer.valueOf(hdVar.f240687v)) && oy0.f.a(Long.valueOf(this.f240688w), Long.valueOf(hdVar.f240688w)) && oy0.f.a(this.f240689x, hdVar.f240689x) && oy0.f.a(this.f240690y, hdVar.f240690y) && oy0.f.a(this.f240691z, hdVar.f240691z) && oy0.f.a(this.A, hdVar.A) && oy0.f.a(Boolean.valueOf(this.B), Boolean.valueOf(hdVar.B)) && oy0.f.a(Boolean.valueOf(this.C), Boolean.valueOf(hdVar.C)) && oy0.f.a(Integer.valueOf(this.D), Integer.valueOf(hdVar.D));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new hd();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iA = 0;
        boolean[] zArr = this.E;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f240672d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f240673e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f240674f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            String str4 = this.f240675g;
            if (str4 != null && zArr[4]) {
                aVar.j(4, str4);
            }
            String str5 = this.f240676h;
            if (str5 != null && zArr[5]) {
                aVar.j(5, str5);
            }
            if (zArr[6]) {
                aVar.e(6, this.f240677i);
            }
            com.tencent.mm.protobuf.g gVar = this.f240678m;
            if (gVar != null && zArr[7]) {
                aVar.b(7, gVar);
            }
            String str6 = this.f240679n;
            if (str6 != null && zArr[8]) {
                aVar.j(8, str6);
            }
            if (zArr[9]) {
                aVar.e(9, this.f240680o);
            }
            if (zArr[10]) {
                aVar.a(10, this.f240681p);
            }
            if (zArr[11]) {
                aVar.a(11, this.f240682q);
            }
            if (zArr[12]) {
                aVar.e(12, this.f240683r);
            }
            String str7 = this.f240684s;
            if (str7 != null && zArr[13]) {
                aVar.j(13, str7);
            }
            if (zArr[14]) {
                aVar.e(14, this.f240685t);
            }
            String str8 = this.f240686u;
            if (str8 != null && zArr[15]) {
                aVar.j(15, str8);
            }
            if (zArr[16]) {
                aVar.e(16, this.f240687v);
            }
            if (zArr[17]) {
                aVar.h(17, this.f240688w);
            }
            String str9 = this.f240689x;
            if (str9 != null && zArr[18]) {
                aVar.j(18, str9);
            }
            String str10 = this.f240690y;
            if (str10 != null && zArr[19]) {
                aVar.j(19, str10);
            }
            String str11 = this.f240691z;
            if (str11 != null && zArr[20]) {
                aVar.j(20, str11);
            }
            String str12 = this.A;
            if (str12 != null && zArr[21]) {
                aVar.j(21, str12);
            }
            if (zArr[22]) {
                aVar.a(22, this.B);
            }
            if (zArr[23]) {
                aVar.a(23, this.C);
            }
            if (zArr[24]) {
                aVar.e(24, this.D);
            }
            return 0;
        }
        if (i16 == 1) {
            String str13 = this.f240672d;
            if (str13 != null && zArr[1]) {
                iA = gl5.a.j(1, str13) + 0;
            }
            String str14 = this.f240673e;
            if (str14 != null && zArr[2]) {
                iA += gl5.a.j(2, str14);
            }
            String str15 = this.f240674f;
            if (str15 != null && zArr[3]) {
                iA += gl5.a.j(3, str15);
            }
            String str16 = this.f240675g;
            if (str16 != null && zArr[4]) {
                iA += gl5.a.j(4, str16);
            }
            String str17 = this.f240676h;
            if (str17 != null && zArr[5]) {
                iA += gl5.a.j(5, str17);
            }
            if (zArr[6]) {
                iA += gl5.a.e(6, this.f240677i);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f240678m;
            if (gVar2 != null && zArr[7]) {
                iA += gl5.a.b(7, gVar2);
            }
            String str18 = this.f240679n;
            if (str18 != null && zArr[8]) {
                iA += gl5.a.j(8, str18);
            }
            if (zArr[9]) {
                iA += gl5.a.e(9, this.f240680o);
            }
            if (zArr[10]) {
                iA += gl5.a.a(10, this.f240681p);
            }
            if (zArr[11]) {
                iA += gl5.a.a(11, this.f240682q);
            }
            if (zArr[12]) {
                iA += gl5.a.e(12, this.f240683r);
            }
            String str19 = this.f240684s;
            if (str19 != null && zArr[13]) {
                iA += gl5.a.j(13, str19);
            }
            if (zArr[14]) {
                iA += gl5.a.e(14, this.f240685t);
            }
            String str20 = this.f240686u;
            if (str20 != null && zArr[15]) {
                iA += gl5.a.j(15, str20);
            }
            if (zArr[16]) {
                iA += gl5.a.e(16, this.f240687v);
            }
            if (zArr[17]) {
                iA += gl5.a.h(17, this.f240688w);
            }
            String str21 = this.f240689x;
            if (str21 != null && zArr[18]) {
                iA += gl5.a.j(18, str21);
            }
            String str22 = this.f240690y;
            if (str22 != null && zArr[19]) {
                iA += gl5.a.j(19, str22);
            }
            String str23 = this.f240691z;
            if (str23 != null && zArr[20]) {
                iA += gl5.a.j(20, str23);
            }
            String str24 = this.A;
            if (str24 != null && zArr[21]) {
                iA += gl5.a.j(21, str24);
            }
            if (zArr[22]) {
                iA += gl5.a.a(22, this.B);
            }
            if (zArr[23]) {
                iA += gl5.a.a(23, this.C);
            }
            return zArr[24] ? iA + gl5.a.e(24, this.D) : iA;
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
                this.f240672d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f240673e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f240674f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f240675g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f240676h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f240677i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f240678m = aVar3.d(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f240679n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f240680o = aVar3.g(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f240681p = aVar3.c(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f240682q = aVar3.c(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f240683r = aVar3.g(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f240684s = aVar3.k(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f240685t = aVar3.g(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f240686u = aVar3.k(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                this.f240687v = aVar3.g(iIntValue);
                zArr[16] = true;
                return 0;
            case 17:
                this.f240688w = aVar3.i(iIntValue);
                zArr[17] = true;
                return 0;
            case 18:
                this.f240689x = aVar3.k(iIntValue);
                zArr[18] = true;
                return 0;
            case 19:
                this.f240690y = aVar3.k(iIntValue);
                zArr[19] = true;
                return 0;
            case 20:
                this.f240691z = aVar3.k(iIntValue);
                zArr[20] = true;
                return 0;
            case 21:
                this.A = aVar3.k(iIntValue);
                zArr[21] = true;
                return 0;
            case 22:
                this.B = aVar3.c(iIntValue);
                zArr[22] = true;
                return 0;
            case 23:
                this.C = aVar3.c(iIntValue);
                zArr[23] = true;
                return 0;
            case 24:
                this.D = aVar3.g(iIntValue);
                zArr[24] = true;
                return 0;
            default:
                return -1;
        }
    }
}
