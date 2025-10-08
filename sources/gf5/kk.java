package gf5;

/* loaded from: classes2.dex */
public class kk extends com.tencent.mm.protobuf.f {
    public final boolean[] A = new boolean[21];

    /* renamed from: d, reason: collision with root package name */
    public String f241674d;

    /* renamed from: e, reason: collision with root package name */
    public int f241675e;

    /* renamed from: f, reason: collision with root package name */
    public int f241676f;

    /* renamed from: g, reason: collision with root package name */
    public String f241677g;

    /* renamed from: h, reason: collision with root package name */
    public int f241678h;

    /* renamed from: i, reason: collision with root package name */
    public float f241679i;

    /* renamed from: m, reason: collision with root package name */
    public int f241680m;

    /* renamed from: n, reason: collision with root package name */
    public int f241681n;

    /* renamed from: o, reason: collision with root package name */
    public int f241682o;

    /* renamed from: p, reason: collision with root package name */
    public int f241683p;

    /* renamed from: q, reason: collision with root package name */
    public int f241684q;

    /* renamed from: r, reason: collision with root package name */
    public int f241685r;

    /* renamed from: s, reason: collision with root package name */
    public int f241686s;

    /* renamed from: t, reason: collision with root package name */
    public int f241687t;

    /* renamed from: u, reason: collision with root package name */
    public int f241688u;

    /* renamed from: v, reason: collision with root package name */
    public String f241689v;

    /* renamed from: w, reason: collision with root package name */
    public int f241690w;

    /* renamed from: x, reason: collision with root package name */
    public int f241691x;

    /* renamed from: y, reason: collision with root package name */
    public int f241692y;

    /* renamed from: z, reason: collision with root package name */
    public String f241693z;

    static {
        new kk();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public kk parseFrom(byte[] bArr) {
        return (kk) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kk)) {
            return false;
        }
        kk kkVar = (kk) fVar;
        return oy0.f.a(this.f241674d, kkVar.f241674d) && oy0.f.a(Integer.valueOf(this.f241675e), Integer.valueOf(kkVar.f241675e)) && oy0.f.a(Integer.valueOf(this.f241676f), Integer.valueOf(kkVar.f241676f)) && oy0.f.a(this.f241677g, kkVar.f241677g) && oy0.f.a(Integer.valueOf(this.f241678h), Integer.valueOf(kkVar.f241678h)) && oy0.f.a(Float.valueOf(this.f241679i), Float.valueOf(kkVar.f241679i)) && oy0.f.a(Integer.valueOf(this.f241680m), Integer.valueOf(kkVar.f241680m)) && oy0.f.a(Integer.valueOf(this.f241681n), Integer.valueOf(kkVar.f241681n)) && oy0.f.a(Integer.valueOf(this.f241682o), Integer.valueOf(kkVar.f241682o)) && oy0.f.a(Integer.valueOf(this.f241683p), Integer.valueOf(kkVar.f241683p)) && oy0.f.a(Integer.valueOf(this.f241684q), Integer.valueOf(kkVar.f241684q)) && oy0.f.a(Integer.valueOf(this.f241685r), Integer.valueOf(kkVar.f241685r)) && oy0.f.a(Integer.valueOf(this.f241686s), Integer.valueOf(kkVar.f241686s)) && oy0.f.a(Integer.valueOf(this.f241687t), Integer.valueOf(kkVar.f241687t)) && oy0.f.a(Integer.valueOf(this.f241688u), Integer.valueOf(kkVar.f241688u)) && oy0.f.a(this.f241689v, kkVar.f241689v) && oy0.f.a(Integer.valueOf(this.f241690w), Integer.valueOf(kkVar.f241690w)) && oy0.f.a(Integer.valueOf(this.f241691x), Integer.valueOf(kkVar.f241691x)) && oy0.f.a(Integer.valueOf(this.f241692y), Integer.valueOf(kkVar.f241692y)) && oy0.f.a(this.f241693z, kkVar.f241693z);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new kk();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.A;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f241674d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.e(2, this.f241675e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f241676f);
            }
            String str2 = this.f241677g;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            if (zArr[5]) {
                aVar.e(5, this.f241678h);
            }
            if (zArr[6]) {
                aVar.d(6, this.f241679i);
            }
            if (zArr[7]) {
                aVar.e(7, this.f241680m);
            }
            if (zArr[8]) {
                aVar.e(8, this.f241681n);
            }
            if (zArr[9]) {
                aVar.e(9, this.f241682o);
            }
            if (zArr[10]) {
                aVar.e(10, this.f241683p);
            }
            if (zArr[11]) {
                aVar.e(11, this.f241684q);
            }
            if (zArr[12]) {
                aVar.e(12, this.f241685r);
            }
            if (zArr[13]) {
                aVar.e(13, this.f241686s);
            }
            if (zArr[14]) {
                aVar.e(14, this.f241687t);
            }
            if (zArr[15]) {
                aVar.e(15, this.f241688u);
            }
            String str3 = this.f241689v;
            if (str3 != null && zArr[16]) {
                aVar.j(16, str3);
            }
            if (zArr[17]) {
                aVar.e(17, this.f241690w);
            }
            if (zArr[18]) {
                aVar.e(18, this.f241691x);
            }
            if (zArr[19]) {
                aVar.e(19, this.f241692y);
            }
            String str4 = this.f241693z;
            if (str4 != null && zArr[20]) {
                aVar.j(20, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f241674d;
            if (str5 != null && zArr[1]) {
                iE = gl5.a.j(1, str5) + 0;
            }
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f241675e);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f241676f);
            }
            String str6 = this.f241677g;
            if (str6 != null && zArr[4]) {
                iE += gl5.a.j(4, str6);
            }
            if (zArr[5]) {
                iE += gl5.a.e(5, this.f241678h);
            }
            if (zArr[6]) {
                iE += gl5.a.d(6, this.f241679i);
            }
            if (zArr[7]) {
                iE += gl5.a.e(7, this.f241680m);
            }
            if (zArr[8]) {
                iE += gl5.a.e(8, this.f241681n);
            }
            if (zArr[9]) {
                iE += gl5.a.e(9, this.f241682o);
            }
            if (zArr[10]) {
                iE += gl5.a.e(10, this.f241683p);
            }
            if (zArr[11]) {
                iE += gl5.a.e(11, this.f241684q);
            }
            if (zArr[12]) {
                iE += gl5.a.e(12, this.f241685r);
            }
            if (zArr[13]) {
                iE += gl5.a.e(13, this.f241686s);
            }
            if (zArr[14]) {
                iE += gl5.a.e(14, this.f241687t);
            }
            if (zArr[15]) {
                iE += gl5.a.e(15, this.f241688u);
            }
            String str7 = this.f241689v;
            if (str7 != null && zArr[16]) {
                iE += gl5.a.j(16, str7);
            }
            if (zArr[17]) {
                iE += gl5.a.e(17, this.f241690w);
            }
            if (zArr[18]) {
                iE += gl5.a.e(18, this.f241691x);
            }
            if (zArr[19]) {
                iE += gl5.a.e(19, this.f241692y);
            }
            String str8 = this.f241693z;
            return (str8 == null || !zArr[20]) ? iE : iE + gl5.a.j(20, str8);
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
                this.f241674d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f241675e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f241676f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f241677g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f241678h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f241679i = aVar3.f(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f241680m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f241681n = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f241682o = aVar3.g(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f241683p = aVar3.g(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f241684q = aVar3.g(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f241685r = aVar3.g(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f241686s = aVar3.g(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f241687t = aVar3.g(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f241688u = aVar3.g(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                this.f241689v = aVar3.k(iIntValue);
                zArr[16] = true;
                return 0;
            case 17:
                this.f241690w = aVar3.g(iIntValue);
                zArr[17] = true;
                return 0;
            case 18:
                this.f241691x = aVar3.g(iIntValue);
                zArr[18] = true;
                return 0;
            case 19:
                this.f241692y = aVar3.g(iIntValue);
                zArr[19] = true;
                return 0;
            case 20:
                this.f241693z = aVar3.k(iIntValue);
                zArr[20] = true;
                return 0;
            default:
                return -1;
        }
    }
}
