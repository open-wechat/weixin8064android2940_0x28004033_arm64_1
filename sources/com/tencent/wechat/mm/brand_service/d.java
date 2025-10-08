package com.tencent.wechat.mm.brand_service;

/* loaded from: classes12.dex */
public class d extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f203713d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f203714e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f203715f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f203716g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f203717h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f203718i;

    /* renamed from: m, reason: collision with root package name */
    public e f203719m;

    /* renamed from: n, reason: collision with root package name */
    public int f203720n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f203721o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f203722p;

    /* renamed from: q, reason: collision with root package name */
    public int f203723q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f203724r;

    /* renamed from: s, reason: collision with root package name */
    public int f203725s;

    /* renamed from: t, reason: collision with root package name */
    public int f203726t;

    /* renamed from: u, reason: collision with root package name */
    public int f203727u;

    /* renamed from: v, reason: collision with root package name */
    public int f203728v;

    /* renamed from: w, reason: collision with root package name */
    public String f203729w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f203730x;

    /* renamed from: y, reason: collision with root package name */
    public int f203731y;

    /* renamed from: z, reason: collision with root package name */
    public int f203732z;

    static {
        new d();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d)) {
            return false;
        }
        d dVar = (d) fVar;
        return oy0.f.a(Boolean.valueOf(this.f203713d), Boolean.valueOf(dVar.f203713d)) && oy0.f.a(Boolean.valueOf(this.f203714e), Boolean.valueOf(dVar.f203714e)) && oy0.f.a(Boolean.valueOf(this.f203715f), Boolean.valueOf(dVar.f203715f)) && oy0.f.a(Boolean.valueOf(this.f203716g), Boolean.valueOf(dVar.f203716g)) && oy0.f.a(Boolean.valueOf(this.f203717h), Boolean.valueOf(dVar.f203717h)) && oy0.f.a(Boolean.valueOf(this.f203718i), Boolean.valueOf(dVar.f203718i)) && oy0.f.a(this.f203719m, dVar.f203719m) && oy0.f.a(Integer.valueOf(this.f203720n), Integer.valueOf(dVar.f203720n)) && oy0.f.a(Boolean.valueOf(this.f203721o), Boolean.valueOf(dVar.f203721o)) && oy0.f.a(Boolean.valueOf(this.f203722p), Boolean.valueOf(dVar.f203722p)) && oy0.f.a(Integer.valueOf(this.f203723q), Integer.valueOf(dVar.f203723q)) && oy0.f.a(Boolean.valueOf(this.f203724r), Boolean.valueOf(dVar.f203724r)) && oy0.f.a(Integer.valueOf(this.f203725s), Integer.valueOf(dVar.f203725s)) && oy0.f.a(Integer.valueOf(this.f203726t), Integer.valueOf(dVar.f203726t)) && oy0.f.a(Integer.valueOf(this.f203727u), Integer.valueOf(dVar.f203727u)) && oy0.f.a(Integer.valueOf(this.f203728v), Integer.valueOf(dVar.f203728v)) && oy0.f.a(this.f203729w, dVar.f203729w) && oy0.f.a(Boolean.valueOf(this.f203730x), Boolean.valueOf(dVar.f203730x)) && oy0.f.a(Integer.valueOf(this.f203731y), Integer.valueOf(dVar.f203731y)) && oy0.f.a(Integer.valueOf(this.f203732z), Integer.valueOf(dVar.f203732z));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new d();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f203713d);
            aVar.a(2, this.f203714e);
            aVar.a(3, this.f203715f);
            aVar.a(4, this.f203716g);
            aVar.a(5, this.f203717h);
            aVar.a(6, this.f203718i);
            e eVar = this.f203719m;
            if (eVar != null) {
                aVar.e(7, eVar.f203741d);
            }
            aVar.e(8, this.f203720n);
            aVar.a(9, this.f203721o);
            aVar.a(10, this.f203722p);
            aVar.e(11, this.f203723q);
            aVar.a(12, this.f203724r);
            aVar.e(13, this.f203725s);
            aVar.e(14, this.f203726t);
            aVar.e(15, this.f203727u);
            aVar.e(16, this.f203728v);
            String str = this.f203729w;
            if (str != null) {
                aVar.j(17, str);
            }
            aVar.a(18, this.f203730x);
            aVar.e(19, this.f203731y);
            aVar.e(20, this.f203732z);
            return 0;
        }
        if (i16 == 1) {
            int iA = gl5.a.a(1, this.f203713d) + 0 + gl5.a.a(2, this.f203714e) + gl5.a.a(3, this.f203715f) + gl5.a.a(4, this.f203716g) + gl5.a.a(5, this.f203717h) + gl5.a.a(6, this.f203718i);
            e eVar2 = this.f203719m;
            if (eVar2 != null) {
                iA += gl5.a.e(7, eVar2.f203741d);
            }
            int iE = iA + gl5.a.e(8, this.f203720n) + gl5.a.a(9, this.f203721o) + gl5.a.a(10, this.f203722p) + gl5.a.e(11, this.f203723q) + gl5.a.a(12, this.f203724r) + gl5.a.e(13, this.f203725s) + gl5.a.e(14, this.f203726t) + gl5.a.e(15, this.f203727u) + gl5.a.e(16, this.f203728v);
            String str2 = this.f203729w;
            if (str2 != null) {
                iE += gl5.a.j(17, str2);
            }
            return iE + gl5.a.a(18, this.f203730x) + gl5.a.e(19, this.f203731y) + gl5.a.e(20, this.f203732z);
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
                this.f203713d = aVar3.c(iIntValue);
                return 0;
            case 2:
                this.f203714e = aVar3.c(iIntValue);
                return 0;
            case 3:
                this.f203715f = aVar3.c(iIntValue);
                return 0;
            case 4:
                this.f203716g = aVar3.c(iIntValue);
                return 0;
            case 5:
                this.f203717h = aVar3.c(iIntValue);
                return 0;
            case 6:
                this.f203718i = aVar3.c(iIntValue);
                return 0;
            case 7:
                int iG = aVar3.g(iIntValue);
                this.f203719m = iG != 0 ? iG != 1 ? null : e.kBizAffInitConfigAbstractTypeUnreadNotiDigestAlwaysShowInBox : e.kBizAffInitConfigAbstractTypeNone;
                return 0;
            case 8:
                this.f203720n = aVar3.g(iIntValue);
                return 0;
            case 9:
                this.f203721o = aVar3.c(iIntValue);
                return 0;
            case 10:
                this.f203722p = aVar3.c(iIntValue);
                return 0;
            case 11:
                this.f203723q = aVar3.g(iIntValue);
                return 0;
            case 12:
                this.f203724r = aVar3.c(iIntValue);
                return 0;
            case 13:
                this.f203725s = aVar3.g(iIntValue);
                return 0;
            case 14:
                this.f203726t = aVar3.g(iIntValue);
                return 0;
            case 15:
                this.f203727u = aVar3.g(iIntValue);
                return 0;
            case 16:
                this.f203728v = aVar3.g(iIntValue);
                return 0;
            case 17:
                this.f203729w = aVar3.k(iIntValue);
                return 0;
            case 18:
                this.f203730x = aVar3.c(iIntValue);
                return 0;
            case 19:
                this.f203731y = aVar3.g(iIntValue);
                return 0;
            case 20:
                this.f203732z = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (d) super.parseFrom(bArr);
    }
}
