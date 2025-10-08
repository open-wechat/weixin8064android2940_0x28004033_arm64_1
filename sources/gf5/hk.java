package gf5;

/* loaded from: classes2.dex */
public class hk extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public float f240742d;

    /* renamed from: e, reason: collision with root package name */
    public float f240743e;

    /* renamed from: f, reason: collision with root package name */
    public float f240744f;

    /* renamed from: g, reason: collision with root package name */
    public float f240745g;

    /* renamed from: h, reason: collision with root package name */
    public float f240746h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f240747i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f240748m;

    /* renamed from: n, reason: collision with root package name */
    public float f240749n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean[] f240750o = new boolean[9];

    static {
        new hk();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public hk parseFrom(byte[] bArr) {
        return (hk) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hk)) {
            return false;
        }
        hk hkVar = (hk) fVar;
        return oy0.f.a(Float.valueOf(this.f240742d), Float.valueOf(hkVar.f240742d)) && oy0.f.a(Float.valueOf(this.f240743e), Float.valueOf(hkVar.f240743e)) && oy0.f.a(Float.valueOf(this.f240744f), Float.valueOf(hkVar.f240744f)) && oy0.f.a(Float.valueOf(this.f240745g), Float.valueOf(hkVar.f240745g)) && oy0.f.a(Float.valueOf(this.f240746h), Float.valueOf(hkVar.f240746h)) && oy0.f.a(Boolean.valueOf(this.f240747i), Boolean.valueOf(hkVar.f240747i)) && oy0.f.a(Boolean.valueOf(this.f240748m), Boolean.valueOf(hkVar.f240748m)) && oy0.f.a(Float.valueOf(this.f240749n), Float.valueOf(hkVar.f240749n));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new hk();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f240750o;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.d(1, this.f240742d);
            }
            if (zArr[2]) {
                aVar.d(2, this.f240743e);
            }
            if (zArr[3]) {
                aVar.d(3, this.f240744f);
            }
            if (zArr[4]) {
                aVar.d(4, this.f240745g);
            }
            if (zArr[5]) {
                aVar.d(5, this.f240746h);
            }
            if (zArr[6]) {
                aVar.a(6, this.f240747i);
            }
            if (zArr[7]) {
                aVar.a(7, this.f240748m);
            }
            if (zArr[8]) {
                aVar.d(8, this.f240749n);
            }
            return 0;
        }
        if (i16 == 1) {
            int iD = zArr[1] ? 0 + gl5.a.d(1, this.f240742d) : 0;
            if (zArr[2]) {
                iD += gl5.a.d(2, this.f240743e);
            }
            if (zArr[3]) {
                iD += gl5.a.d(3, this.f240744f);
            }
            if (zArr[4]) {
                iD += gl5.a.d(4, this.f240745g);
            }
            if (zArr[5]) {
                iD += gl5.a.d(5, this.f240746h);
            }
            if (zArr[6]) {
                iD += gl5.a.a(6, this.f240747i);
            }
            if (zArr[7]) {
                iD += gl5.a.a(7, this.f240748m);
            }
            return zArr[8] ? iD + gl5.a.d(8, this.f240749n) : iD;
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
                this.f240742d = aVar3.f(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f240743e = aVar3.f(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f240744f = aVar3.f(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f240745g = aVar3.f(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f240746h = aVar3.f(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f240747i = aVar3.c(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f240748m = aVar3.c(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f240749n = aVar3.f(iIntValue);
                zArr[8] = true;
                return 0;
            default:
                return -1;
        }
    }
}
