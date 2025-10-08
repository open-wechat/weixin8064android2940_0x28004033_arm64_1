package gf5;

/* loaded from: classes2.dex */
public class xs extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f246199d;

    /* renamed from: e, reason: collision with root package name */
    public int f246200e;

    /* renamed from: f, reason: collision with root package name */
    public int f246201f;

    /* renamed from: g, reason: collision with root package name */
    public int f246202g;

    /* renamed from: h, reason: collision with root package name */
    public int f246203h;

    /* renamed from: i, reason: collision with root package name */
    public String f246204i;

    /* renamed from: m, reason: collision with root package name */
    public int f246205m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean[] f246206n = new boolean[9];

    static {
        new xs();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public xs parseFrom(byte[] bArr) {
        return (xs) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xs)) {
            return false;
        }
        xs xsVar = (xs) fVar;
        return oy0.f.a(Integer.valueOf(this.f246199d), Integer.valueOf(xsVar.f246199d)) && oy0.f.a(Integer.valueOf(this.f246200e), Integer.valueOf(xsVar.f246200e)) && oy0.f.a(Integer.valueOf(this.f246201f), Integer.valueOf(xsVar.f246201f)) && oy0.f.a(Integer.valueOf(this.f246202g), Integer.valueOf(xsVar.f246202g)) && oy0.f.a(Integer.valueOf(this.f246203h), Integer.valueOf(xsVar.f246203h)) && oy0.f.a(this.f246204i, xsVar.f246204i) && oy0.f.a(Integer.valueOf(this.f246205m), Integer.valueOf(xsVar.f246205m));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new xs();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f246206n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f246199d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f246200e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f246201f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f246202g);
            }
            if (zArr[5]) {
                aVar.e(5, this.f246203h);
            }
            String str = this.f246204i;
            if (str != null && zArr[6]) {
                aVar.j(6, str);
            }
            if (zArr[8]) {
                aVar.e(8, this.f246205m);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f246199d) : 0;
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f246200e);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f246201f);
            }
            if (zArr[4]) {
                iE += gl5.a.e(4, this.f246202g);
            }
            if (zArr[5]) {
                iE += gl5.a.e(5, this.f246203h);
            }
            String str2 = this.f246204i;
            if (str2 != null && zArr[6]) {
                iE += gl5.a.j(6, str2);
            }
            return zArr[8] ? iE + gl5.a.e(8, this.f246205m) : iE;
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
                this.f246199d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f246200e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f246201f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f246202g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f246203h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f246204i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
            default:
                return -1;
            case 8:
                this.f246205m = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
        }
    }
}
