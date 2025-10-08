package gf5;

/* loaded from: classes2.dex */
public class mb extends com.tencent.mm.protobuf.f {
    public final boolean[] A = new boolean[21];

    /* renamed from: d, reason: collision with root package name */
    public String f242273d;

    /* renamed from: e, reason: collision with root package name */
    public int f242274e;

    /* renamed from: f, reason: collision with root package name */
    public int f242275f;

    /* renamed from: g, reason: collision with root package name */
    public String f242276g;

    /* renamed from: h, reason: collision with root package name */
    public int f242277h;

    /* renamed from: i, reason: collision with root package name */
    public float f242278i;

    /* renamed from: m, reason: collision with root package name */
    public int f242279m;

    /* renamed from: n, reason: collision with root package name */
    public int f242280n;

    /* renamed from: o, reason: collision with root package name */
    public int f242281o;

    /* renamed from: p, reason: collision with root package name */
    public int f242282p;

    /* renamed from: q, reason: collision with root package name */
    public int f242283q;

    /* renamed from: r, reason: collision with root package name */
    public int f242284r;

    /* renamed from: s, reason: collision with root package name */
    public int f242285s;

    /* renamed from: t, reason: collision with root package name */
    public int f242286t;

    /* renamed from: u, reason: collision with root package name */
    public int f242287u;

    /* renamed from: v, reason: collision with root package name */
    public String f242288v;

    /* renamed from: w, reason: collision with root package name */
    public int f242289w;

    /* renamed from: x, reason: collision with root package name */
    public int f242290x;

    /* renamed from: y, reason: collision with root package name */
    public int f242291y;

    /* renamed from: z, reason: collision with root package name */
    public String f242292z;

    static {
        new mb();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public mb parseFrom(byte[] bArr) {
        return (mb) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof mb)) {
            return false;
        }
        mb mbVar = (mb) fVar;
        return oy0.f.a(this.f242273d, mbVar.f242273d) && oy0.f.a(Integer.valueOf(this.f242274e), Integer.valueOf(mbVar.f242274e)) && oy0.f.a(Integer.valueOf(this.f242275f), Integer.valueOf(mbVar.f242275f)) && oy0.f.a(this.f242276g, mbVar.f242276g) && oy0.f.a(Integer.valueOf(this.f242277h), Integer.valueOf(mbVar.f242277h)) && oy0.f.a(Float.valueOf(this.f242278i), Float.valueOf(mbVar.f242278i)) && oy0.f.a(Integer.valueOf(this.f242279m), Integer.valueOf(mbVar.f242279m)) && oy0.f.a(Integer.valueOf(this.f242280n), Integer.valueOf(mbVar.f242280n)) && oy0.f.a(Integer.valueOf(this.f242281o), Integer.valueOf(mbVar.f242281o)) && oy0.f.a(Integer.valueOf(this.f242282p), Integer.valueOf(mbVar.f242282p)) && oy0.f.a(Integer.valueOf(this.f242283q), Integer.valueOf(mbVar.f242283q)) && oy0.f.a(Integer.valueOf(this.f242284r), Integer.valueOf(mbVar.f242284r)) && oy0.f.a(Integer.valueOf(this.f242285s), Integer.valueOf(mbVar.f242285s)) && oy0.f.a(Integer.valueOf(this.f242286t), Integer.valueOf(mbVar.f242286t)) && oy0.f.a(Integer.valueOf(this.f242287u), Integer.valueOf(mbVar.f242287u)) && oy0.f.a(this.f242288v, mbVar.f242288v) && oy0.f.a(Integer.valueOf(this.f242289w), Integer.valueOf(mbVar.f242289w)) && oy0.f.a(Integer.valueOf(this.f242290x), Integer.valueOf(mbVar.f242290x)) && oy0.f.a(Integer.valueOf(this.f242291y), Integer.valueOf(mbVar.f242291y)) && oy0.f.a(this.f242292z, mbVar.f242292z);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new mb();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.A;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f242273d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.e(2, this.f242274e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f242275f);
            }
            String str2 = this.f242276g;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            if (zArr[5]) {
                aVar.e(5, this.f242277h);
            }
            if (zArr[6]) {
                aVar.d(6, this.f242278i);
            }
            if (zArr[7]) {
                aVar.e(7, this.f242279m);
            }
            if (zArr[8]) {
                aVar.e(8, this.f242280n);
            }
            if (zArr[9]) {
                aVar.e(9, this.f242281o);
            }
            if (zArr[10]) {
                aVar.e(10, this.f242282p);
            }
            if (zArr[11]) {
                aVar.e(11, this.f242283q);
            }
            if (zArr[12]) {
                aVar.e(12, this.f242284r);
            }
            if (zArr[13]) {
                aVar.e(13, this.f242285s);
            }
            if (zArr[14]) {
                aVar.e(14, this.f242286t);
            }
            if (zArr[15]) {
                aVar.e(15, this.f242287u);
            }
            String str3 = this.f242288v;
            if (str3 != null && zArr[16]) {
                aVar.j(16, str3);
            }
            if (zArr[17]) {
                aVar.e(17, this.f242289w);
            }
            if (zArr[18]) {
                aVar.e(18, this.f242290x);
            }
            if (zArr[19]) {
                aVar.e(19, this.f242291y);
            }
            String str4 = this.f242292z;
            if (str4 != null && zArr[20]) {
                aVar.j(20, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f242273d;
            if (str5 != null && zArr[1]) {
                iE = gl5.a.j(1, str5) + 0;
            }
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f242274e);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f242275f);
            }
            String str6 = this.f242276g;
            if (str6 != null && zArr[4]) {
                iE += gl5.a.j(4, str6);
            }
            if (zArr[5]) {
                iE += gl5.a.e(5, this.f242277h);
            }
            if (zArr[6]) {
                iE += gl5.a.d(6, this.f242278i);
            }
            if (zArr[7]) {
                iE += gl5.a.e(7, this.f242279m);
            }
            if (zArr[8]) {
                iE += gl5.a.e(8, this.f242280n);
            }
            if (zArr[9]) {
                iE += gl5.a.e(9, this.f242281o);
            }
            if (zArr[10]) {
                iE += gl5.a.e(10, this.f242282p);
            }
            if (zArr[11]) {
                iE += gl5.a.e(11, this.f242283q);
            }
            if (zArr[12]) {
                iE += gl5.a.e(12, this.f242284r);
            }
            if (zArr[13]) {
                iE += gl5.a.e(13, this.f242285s);
            }
            if (zArr[14]) {
                iE += gl5.a.e(14, this.f242286t);
            }
            if (zArr[15]) {
                iE += gl5.a.e(15, this.f242287u);
            }
            String str7 = this.f242288v;
            if (str7 != null && zArr[16]) {
                iE += gl5.a.j(16, str7);
            }
            if (zArr[17]) {
                iE += gl5.a.e(17, this.f242289w);
            }
            if (zArr[18]) {
                iE += gl5.a.e(18, this.f242290x);
            }
            if (zArr[19]) {
                iE += gl5.a.e(19, this.f242291y);
            }
            String str8 = this.f242292z;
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
                this.f242273d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f242274e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f242275f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f242276g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f242277h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f242278i = aVar3.f(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f242279m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f242280n = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f242281o = aVar3.g(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f242282p = aVar3.g(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f242283q = aVar3.g(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f242284r = aVar3.g(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f242285s = aVar3.g(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f242286t = aVar3.g(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f242287u = aVar3.g(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                this.f242288v = aVar3.k(iIntValue);
                zArr[16] = true;
                return 0;
            case 17:
                this.f242289w = aVar3.g(iIntValue);
                zArr[17] = true;
                return 0;
            case 18:
                this.f242290x = aVar3.g(iIntValue);
                zArr[18] = true;
                return 0;
            case 19:
                this.f242291y = aVar3.g(iIntValue);
                zArr[19] = true;
                return 0;
            case 20:
                this.f242292z = aVar3.k(iIntValue);
                zArr[20] = true;
                return 0;
            default:
                return -1;
        }
    }
}
