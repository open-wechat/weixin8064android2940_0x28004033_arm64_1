package gf5;

/* loaded from: classes2.dex */
public class gk extends com.tencent.mm.protobuf.f {
    public boolean A;
    public final boolean[] B = new boolean[27];

    /* renamed from: d, reason: collision with root package name */
    public String f240366d;

    /* renamed from: e, reason: collision with root package name */
    public String f240367e;

    /* renamed from: f, reason: collision with root package name */
    public int f240368f;

    /* renamed from: g, reason: collision with root package name */
    public String f240369g;

    /* renamed from: h, reason: collision with root package name */
    public int f240370h;

    /* renamed from: i, reason: collision with root package name */
    public long f240371i;

    /* renamed from: m, reason: collision with root package name */
    public int f240372m;

    /* renamed from: n, reason: collision with root package name */
    public String f240373n;

    /* renamed from: o, reason: collision with root package name */
    public String f240374o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f240375p;

    /* renamed from: q, reason: collision with root package name */
    public int f240376q;

    /* renamed from: r, reason: collision with root package name */
    public int f240377r;

    /* renamed from: s, reason: collision with root package name */
    public int f240378s;

    /* renamed from: t, reason: collision with root package name */
    public int f240379t;

    /* renamed from: u, reason: collision with root package name */
    public int f240380u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f240381v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f240382w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f240383x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f240384y;

    /* renamed from: z, reason: collision with root package name */
    public int f240385z;

    static {
        new gk();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public gk parseFrom(byte[] bArr) {
        return (gk) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gk)) {
            return false;
        }
        gk gkVar = (gk) fVar;
        return oy0.f.a(this.f240366d, gkVar.f240366d) && oy0.f.a(this.f240367e, gkVar.f240367e) && oy0.f.a(Integer.valueOf(this.f240368f), Integer.valueOf(gkVar.f240368f)) && oy0.f.a(this.f240369g, gkVar.f240369g) && oy0.f.a(Integer.valueOf(this.f240370h), Integer.valueOf(gkVar.f240370h)) && oy0.f.a(Long.valueOf(this.f240371i), Long.valueOf(gkVar.f240371i)) && oy0.f.a(Integer.valueOf(this.f240372m), Integer.valueOf(gkVar.f240372m)) && oy0.f.a(this.f240373n, gkVar.f240373n) && oy0.f.a(this.f240374o, gkVar.f240374o) && oy0.f.a(Boolean.valueOf(this.f240375p), Boolean.valueOf(gkVar.f240375p)) && oy0.f.a(Integer.valueOf(this.f240376q), Integer.valueOf(gkVar.f240376q)) && oy0.f.a(Integer.valueOf(this.f240377r), Integer.valueOf(gkVar.f240377r)) && oy0.f.a(Integer.valueOf(this.f240378s), Integer.valueOf(gkVar.f240378s)) && oy0.f.a(Integer.valueOf(this.f240379t), Integer.valueOf(gkVar.f240379t)) && oy0.f.a(Integer.valueOf(this.f240380u), Integer.valueOf(gkVar.f240380u)) && oy0.f.a(Boolean.valueOf(this.f240381v), Boolean.valueOf(gkVar.f240381v)) && oy0.f.a(Boolean.valueOf(this.f240382w), Boolean.valueOf(gkVar.f240382w)) && oy0.f.a(Boolean.valueOf(this.f240383x), Boolean.valueOf(gkVar.f240383x)) && oy0.f.a(Boolean.valueOf(this.f240384y), Boolean.valueOf(gkVar.f240384y)) && oy0.f.a(Integer.valueOf(this.f240385z), Integer.valueOf(gkVar.f240385z)) && oy0.f.a(Boolean.valueOf(this.A), Boolean.valueOf(gkVar.A));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new gk();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.B;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f240366d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f240367e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            if (zArr[3]) {
                aVar.e(3, this.f240368f);
            }
            String str3 = this.f240369g;
            if (str3 != null && zArr[4]) {
                aVar.j(4, str3);
            }
            if (zArr[5]) {
                aVar.e(5, this.f240370h);
            }
            if (zArr[6]) {
                aVar.h(6, this.f240371i);
            }
            if (zArr[7]) {
                aVar.e(7, this.f240372m);
            }
            String str4 = this.f240373n;
            if (str4 != null && zArr[8]) {
                aVar.j(8, str4);
            }
            String str5 = this.f240374o;
            if (str5 != null && zArr[9]) {
                aVar.j(9, str5);
            }
            if (zArr[10]) {
                aVar.a(10, this.f240375p);
            }
            if (zArr[11]) {
                aVar.e(11, this.f240376q);
            }
            if (zArr[12]) {
                aVar.e(12, this.f240377r);
            }
            if (zArr[13]) {
                aVar.e(13, this.f240378s);
            }
            if (zArr[14]) {
                aVar.e(14, this.f240379t);
            }
            if (zArr[20]) {
                aVar.e(20, this.f240380u);
            }
            if (zArr[21]) {
                aVar.a(21, this.f240381v);
            }
            if (zArr[22]) {
                aVar.a(22, this.f240382w);
            }
            if (zArr[23]) {
                aVar.a(23, this.f240383x);
            }
            if (zArr[24]) {
                aVar.a(24, this.f240384y);
            }
            if (zArr[25]) {
                aVar.e(25, this.f240385z);
            }
            if (zArr[26]) {
                aVar.a(26, this.A);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f240366d;
            if (str6 != null && zArr[1]) {
                iE = gl5.a.j(1, str6) + 0;
            }
            String str7 = this.f240367e;
            if (str7 != null && zArr[2]) {
                iE += gl5.a.j(2, str7);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f240368f);
            }
            String str8 = this.f240369g;
            if (str8 != null && zArr[4]) {
                iE += gl5.a.j(4, str8);
            }
            if (zArr[5]) {
                iE += gl5.a.e(5, this.f240370h);
            }
            if (zArr[6]) {
                iE += gl5.a.h(6, this.f240371i);
            }
            if (zArr[7]) {
                iE += gl5.a.e(7, this.f240372m);
            }
            String str9 = this.f240373n;
            if (str9 != null && zArr[8]) {
                iE += gl5.a.j(8, str9);
            }
            String str10 = this.f240374o;
            if (str10 != null && zArr[9]) {
                iE += gl5.a.j(9, str10);
            }
            if (zArr[10]) {
                iE += gl5.a.a(10, this.f240375p);
            }
            if (zArr[11]) {
                iE += gl5.a.e(11, this.f240376q);
            }
            if (zArr[12]) {
                iE += gl5.a.e(12, this.f240377r);
            }
            if (zArr[13]) {
                iE += gl5.a.e(13, this.f240378s);
            }
            if (zArr[14]) {
                iE += gl5.a.e(14, this.f240379t);
            }
            if (zArr[20]) {
                iE += gl5.a.e(20, this.f240380u);
            }
            if (zArr[21]) {
                iE += gl5.a.a(21, this.f240381v);
            }
            if (zArr[22]) {
                iE += gl5.a.a(22, this.f240382w);
            }
            if (zArr[23]) {
                iE += gl5.a.a(23, this.f240383x);
            }
            if (zArr[24]) {
                iE += gl5.a.a(24, this.f240384y);
            }
            if (zArr[25]) {
                iE += gl5.a.e(25, this.f240385z);
            }
            return zArr[26] ? iE + gl5.a.a(26, this.A) : iE;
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
                this.f240366d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f240367e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f240368f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f240369g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f240370h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f240371i = aVar3.i(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f240372m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f240373n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f240374o = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f240375p = aVar3.c(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f240376q = aVar3.g(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f240377r = aVar3.g(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f240378s = aVar3.g(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f240379t = aVar3.g(iIntValue);
                zArr[14] = true;
                return 0;
            default:
                switch (iIntValue) {
                    case 20:
                        this.f240380u = aVar3.g(iIntValue);
                        zArr[20] = true;
                        return 0;
                    case 21:
                        this.f240381v = aVar3.c(iIntValue);
                        zArr[21] = true;
                        return 0;
                    case 22:
                        this.f240382w = aVar3.c(iIntValue);
                        zArr[22] = true;
                        return 0;
                    case 23:
                        this.f240383x = aVar3.c(iIntValue);
                        zArr[23] = true;
                        return 0;
                    case 24:
                        this.f240384y = aVar3.c(iIntValue);
                        zArr[24] = true;
                        return 0;
                    case 25:
                        this.f240385z = aVar3.g(iIntValue);
                        zArr[25] = true;
                        return 0;
                    case 26:
                        this.A = aVar3.c(iIntValue);
                        zArr[26] = true;
                        return 0;
                    default:
                        return -1;
                }
        }
    }
}
