package gf5;

/* loaded from: classes2.dex */
public class e30 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f239491d;

    /* renamed from: e, reason: collision with root package name */
    public String f239492e;

    /* renamed from: f, reason: collision with root package name */
    public String f239493f;

    /* renamed from: g, reason: collision with root package name */
    public String f239494g;

    /* renamed from: h, reason: collision with root package name */
    public int f239495h;

    /* renamed from: i, reason: collision with root package name */
    public String f239496i;

    /* renamed from: m, reason: collision with root package name */
    public String f239497m;

    /* renamed from: n, reason: collision with root package name */
    public String f239498n;

    /* renamed from: o, reason: collision with root package name */
    public int f239499o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f239500p;

    /* renamed from: q, reason: collision with root package name */
    public String f239501q;

    /* renamed from: r, reason: collision with root package name */
    public String f239502r;

    /* renamed from: s, reason: collision with root package name */
    public String f239503s;

    /* renamed from: t, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f239504t;

    /* renamed from: u, reason: collision with root package name */
    public final boolean[] f239505u = new boolean[15];

    static {
        new e30();
    }

    public String b() {
        return this.f239505u[4] ? this.f239494g : "";
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public e30 parseFrom(byte[] bArr) {
        return (e30) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e30)) {
            return false;
        }
        e30 e30Var = (e30) fVar;
        return oy0.f.a(Long.valueOf(this.f239491d), Long.valueOf(e30Var.f239491d)) && oy0.f.a(this.f239492e, e30Var.f239492e) && oy0.f.a(this.f239493f, e30Var.f239493f) && oy0.f.a(this.f239494g, e30Var.f239494g) && oy0.f.a(Integer.valueOf(this.f239495h), Integer.valueOf(e30Var.f239495h)) && oy0.f.a(this.f239496i, e30Var.f239496i) && oy0.f.a(this.f239497m, e30Var.f239497m) && oy0.f.a(this.f239498n, e30Var.f239498n) && oy0.f.a(Integer.valueOf(this.f239499o), Integer.valueOf(e30Var.f239499o)) && oy0.f.a(Boolean.valueOf(this.f239500p), Boolean.valueOf(e30Var.f239500p)) && oy0.f.a(this.f239501q, e30Var.f239501q) && oy0.f.a(this.f239502r, e30Var.f239502r) && oy0.f.a(this.f239503s, e30Var.f239503s) && oy0.f.a(this.f239504t, e30Var.f239504t);
    }

    public String getNickname() {
        return this.f239505u[3] ? this.f239493f : "";
    }

    public String getUsername() {
        return this.f239505u[2] ? this.f239492e : "";
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new e30();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f239505u;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f239491d);
            }
            String str = this.f239492e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            String str2 = this.f239493f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            String str3 = this.f239494g;
            if (str3 != null && zArr[4]) {
                aVar.j(4, str3);
            }
            if (zArr[5]) {
                aVar.e(5, this.f239495h);
            }
            String str4 = this.f239496i;
            if (str4 != null && zArr[6]) {
                aVar.j(6, str4);
            }
            String str5 = this.f239497m;
            if (str5 != null && zArr[7]) {
                aVar.j(7, str5);
            }
            String str6 = this.f239498n;
            if (str6 != null && zArr[8]) {
                aVar.j(8, str6);
            }
            if (zArr[9]) {
                aVar.e(9, this.f239499o);
            }
            if (zArr[10]) {
                aVar.a(10, this.f239500p);
            }
            String str7 = this.f239501q;
            if (str7 != null && zArr[11]) {
                aVar.j(11, str7);
            }
            String str8 = this.f239502r;
            if (str8 != null && zArr[12]) {
                aVar.j(12, str8);
            }
            String str9 = this.f239503s;
            if (str9 != null && zArr[13]) {
                aVar.j(13, str9);
            }
            com.tencent.mm.protobuf.g gVar = this.f239504t;
            if (gVar != null && zArr[14]) {
                aVar.b(14, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f239491d) : 0;
            String str10 = this.f239492e;
            if (str10 != null && zArr[2]) {
                iH += gl5.a.j(2, str10);
            }
            String str11 = this.f239493f;
            if (str11 != null && zArr[3]) {
                iH += gl5.a.j(3, str11);
            }
            String str12 = this.f239494g;
            if (str12 != null && zArr[4]) {
                iH += gl5.a.j(4, str12);
            }
            if (zArr[5]) {
                iH += gl5.a.e(5, this.f239495h);
            }
            String str13 = this.f239496i;
            if (str13 != null && zArr[6]) {
                iH += gl5.a.j(6, str13);
            }
            String str14 = this.f239497m;
            if (str14 != null && zArr[7]) {
                iH += gl5.a.j(7, str14);
            }
            String str15 = this.f239498n;
            if (str15 != null && zArr[8]) {
                iH += gl5.a.j(8, str15);
            }
            if (zArr[9]) {
                iH += gl5.a.e(9, this.f239499o);
            }
            if (zArr[10]) {
                iH += gl5.a.a(10, this.f239500p);
            }
            String str16 = this.f239501q;
            if (str16 != null && zArr[11]) {
                iH += gl5.a.j(11, str16);
            }
            String str17 = this.f239502r;
            if (str17 != null && zArr[12]) {
                iH += gl5.a.j(12, str17);
            }
            String str18 = this.f239503s;
            if (str18 != null && zArr[13]) {
                iH += gl5.a.j(13, str18);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f239504t;
            return (gVar2 == null || !zArr[14]) ? iH : iH + gl5.a.b(14, gVar2);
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
                this.f239491d = aVar3.i(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f239492e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f239493f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f239494g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f239495h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f239496i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f239497m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f239498n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f239499o = aVar3.g(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f239500p = aVar3.c(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f239501q = aVar3.k(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f239502r = aVar3.k(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f239503s = aVar3.k(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f239504t = aVar3.d(iIntValue);
                zArr[14] = true;
                return 0;
            default:
                return -1;
        }
    }
}
