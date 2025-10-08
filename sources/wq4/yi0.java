package wq4;

/* loaded from: classes9.dex */
public class yi0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f415225d;

    /* renamed from: e, reason: collision with root package name */
    public String f415226e;

    /* renamed from: f, reason: collision with root package name */
    public String f415227f;

    /* renamed from: g, reason: collision with root package name */
    public String f415228g;

    /* renamed from: h, reason: collision with root package name */
    public int f415229h;

    /* renamed from: i, reason: collision with root package name */
    public int f415230i;

    /* renamed from: m, reason: collision with root package name */
    public String f415231m;

    /* renamed from: n, reason: collision with root package name */
    public String f415232n;

    /* renamed from: o, reason: collision with root package name */
    public String f415233o;

    /* renamed from: p, reason: collision with root package name */
    public String f415234p;

    /* renamed from: q, reason: collision with root package name */
    public String f415235q;

    /* renamed from: r, reason: collision with root package name */
    public int f415236r;

    /* renamed from: s, reason: collision with root package name */
    public String f415237s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f415238t;

    static {
        new yi0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public yi0 parseFrom(byte[] bArr) {
        return (yi0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yi0)) {
            return false;
        }
        yi0 yi0Var = (yi0) fVar;
        return oy0.f.a(Integer.valueOf(this.f415225d), Integer.valueOf(yi0Var.f415225d)) && oy0.f.a(this.f415226e, yi0Var.f415226e) && oy0.f.a(this.f415227f, yi0Var.f415227f) && oy0.f.a(this.f415228g, yi0Var.f415228g) && oy0.f.a(Integer.valueOf(this.f415229h), Integer.valueOf(yi0Var.f415229h)) && oy0.f.a(Integer.valueOf(this.f415230i), Integer.valueOf(yi0Var.f415230i)) && oy0.f.a(this.f415231m, yi0Var.f415231m) && oy0.f.a(this.f415232n, yi0Var.f415232n) && oy0.f.a(this.f415233o, yi0Var.f415233o) && oy0.f.a(this.f415234p, yi0Var.f415234p) && oy0.f.a(this.f415235q, yi0Var.f415235q) && oy0.f.a(Integer.valueOf(this.f415236r), Integer.valueOf(yi0Var.f415236r)) && oy0.f.a(this.f415237s, yi0Var.f415237s) && oy0.f.a(Boolean.valueOf(this.f415238t), Boolean.valueOf(yi0Var.f415238t));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new yi0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f415225d);
            String str = this.f415226e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f415227f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f415228g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.e(5, this.f415229h);
            aVar.e(6, this.f415230i);
            String str4 = this.f415231m;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            String str5 = this.f415232n;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            String str6 = this.f415233o;
            if (str6 != null) {
                aVar.j(9, str6);
            }
            String str7 = this.f415234p;
            if (str7 != null) {
                aVar.j(10, str7);
            }
            String str8 = this.f415235q;
            if (str8 != null) {
                aVar.j(11, str8);
            }
            aVar.e(12, this.f415236r);
            String str9 = this.f415237s;
            if (str9 != null) {
                aVar.j(13, str9);
            }
            aVar.a(14, this.f415238t);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f415225d) + 0;
            String str10 = this.f415226e;
            if (str10 != null) {
                iE += gl5.a.j(2, str10);
            }
            String str11 = this.f415227f;
            if (str11 != null) {
                iE += gl5.a.j(3, str11);
            }
            String str12 = this.f415228g;
            if (str12 != null) {
                iE += gl5.a.j(4, str12);
            }
            int iE2 = iE + gl5.a.e(5, this.f415229h) + gl5.a.e(6, this.f415230i);
            String str13 = this.f415231m;
            if (str13 != null) {
                iE2 += gl5.a.j(7, str13);
            }
            String str14 = this.f415232n;
            if (str14 != null) {
                iE2 += gl5.a.j(8, str14);
            }
            String str15 = this.f415233o;
            if (str15 != null) {
                iE2 += gl5.a.j(9, str15);
            }
            String str16 = this.f415234p;
            if (str16 != null) {
                iE2 += gl5.a.j(10, str16);
            }
            String str17 = this.f415235q;
            if (str17 != null) {
                iE2 += gl5.a.j(11, str17);
            }
            int iE3 = iE2 + gl5.a.e(12, this.f415236r);
            String str18 = this.f415237s;
            if (str18 != null) {
                iE3 += gl5.a.j(13, str18);
            }
            return iE3 + gl5.a.a(14, this.f415238t);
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
                this.f415225d = aVar3.g(iIntValue);
                return 0;
            case 2:
                this.f415226e = aVar3.k(iIntValue);
                return 0;
            case 3:
                this.f415227f = aVar3.k(iIntValue);
                return 0;
            case 4:
                this.f415228g = aVar3.k(iIntValue);
                return 0;
            case 5:
                this.f415229h = aVar3.g(iIntValue);
                return 0;
            case 6:
                this.f415230i = aVar3.g(iIntValue);
                return 0;
            case 7:
                this.f415231m = aVar3.k(iIntValue);
                return 0;
            case 8:
                this.f415232n = aVar3.k(iIntValue);
                return 0;
            case 9:
                this.f415233o = aVar3.k(iIntValue);
                return 0;
            case 10:
                this.f415234p = aVar3.k(iIntValue);
                return 0;
            case 11:
                this.f415235q = aVar3.k(iIntValue);
                return 0;
            case 12:
                this.f415236r = aVar3.g(iIntValue);
                return 0;
            case 13:
                this.f415237s = aVar3.k(iIntValue);
                return 0;
            case 14:
                this.f415238t = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
