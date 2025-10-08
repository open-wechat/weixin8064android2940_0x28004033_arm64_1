package gf5;

/* loaded from: classes2.dex */
public class th extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f244684d;

    /* renamed from: e, reason: collision with root package name */
    public long f244685e;

    /* renamed from: f, reason: collision with root package name */
    public long f244686f;

    /* renamed from: g, reason: collision with root package name */
    public long f244687g;

    /* renamed from: h, reason: collision with root package name */
    public int f244688h;

    /* renamed from: i, reason: collision with root package name */
    public int f244689i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean[] f244690m = new boolean[7];

    static {
        new th();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public th parseFrom(byte[] bArr) {
        return (th) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof th)) {
            return false;
        }
        th thVar = (th) fVar;
        return oy0.f.a(Long.valueOf(this.f244684d), Long.valueOf(thVar.f244684d)) && oy0.f.a(Long.valueOf(this.f244685e), Long.valueOf(thVar.f244685e)) && oy0.f.a(Long.valueOf(this.f244686f), Long.valueOf(thVar.f244686f)) && oy0.f.a(Long.valueOf(this.f244687g), Long.valueOf(thVar.f244687g)) && oy0.f.a(Integer.valueOf(this.f244688h), Integer.valueOf(thVar.f244688h)) && oy0.f.a(Integer.valueOf(this.f244689i), Integer.valueOf(thVar.f244689i));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new th();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f244690m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f244684d);
            }
            if (zArr[2]) {
                aVar.h(2, this.f244685e);
            }
            if (zArr[3]) {
                aVar.h(3, this.f244686f);
            }
            if (zArr[4]) {
                aVar.h(4, this.f244687g);
            }
            if (zArr[5]) {
                aVar.e(5, this.f244688h);
            }
            if (zArr[6]) {
                aVar.e(6, this.f244689i);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f244684d) : 0;
            if (zArr[2]) {
                iH += gl5.a.h(2, this.f244685e);
            }
            if (zArr[3]) {
                iH += gl5.a.h(3, this.f244686f);
            }
            if (zArr[4]) {
                iH += gl5.a.h(4, this.f244687g);
            }
            if (zArr[5]) {
                iH += gl5.a.e(5, this.f244688h);
            }
            return zArr[6] ? iH + gl5.a.e(6, this.f244689i) : iH;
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
                this.f244684d = aVar3.i(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f244685e = aVar3.i(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f244686f = aVar3.i(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f244687g = aVar3.i(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f244688h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f244689i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }
}
