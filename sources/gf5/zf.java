package gf5;

/* loaded from: classes2.dex */
public class zf extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f246645d;

    /* renamed from: e, reason: collision with root package name */
    public long f246646e;

    /* renamed from: f, reason: collision with root package name */
    public int f246647f;

    /* renamed from: g, reason: collision with root package name */
    public long f246648g;

    /* renamed from: h, reason: collision with root package name */
    public int f246649h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f246650i;

    /* renamed from: m, reason: collision with root package name */
    public float f246651m;

    /* renamed from: n, reason: collision with root package name */
    public int f246652n;

    /* renamed from: o, reason: collision with root package name */
    public int f246653o;

    /* renamed from: p, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f246654p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean[] f246655q = new boolean[11];

    static {
        new zf();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public zf parseFrom(byte[] bArr) {
        return (zf) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zf)) {
            return false;
        }
        zf zfVar = (zf) fVar;
        return oy0.f.a(Boolean.valueOf(this.f246645d), Boolean.valueOf(zfVar.f246645d)) && oy0.f.a(Long.valueOf(this.f246646e), Long.valueOf(zfVar.f246646e)) && oy0.f.a(Integer.valueOf(this.f246647f), Integer.valueOf(zfVar.f246647f)) && oy0.f.a(Long.valueOf(this.f246648g), Long.valueOf(zfVar.f246648g)) && oy0.f.a(Integer.valueOf(this.f246649h), Integer.valueOf(zfVar.f246649h)) && oy0.f.a(this.f246650i, zfVar.f246650i) && oy0.f.a(Float.valueOf(this.f246651m), Float.valueOf(zfVar.f246651m)) && oy0.f.a(Integer.valueOf(this.f246652n), Integer.valueOf(zfVar.f246652n)) && oy0.f.a(Integer.valueOf(this.f246653o), Integer.valueOf(zfVar.f246653o)) && oy0.f.a(this.f246654p, zfVar.f246654p);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new zf();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f246655q;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.a(1, this.f246645d);
            }
            if (zArr[2]) {
                aVar.h(2, this.f246646e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f246647f);
            }
            if (zArr[4]) {
                aVar.h(4, this.f246648g);
            }
            if (zArr[5]) {
                aVar.e(5, this.f246649h);
            }
            com.tencent.mm.protobuf.g gVar = this.f246650i;
            if (gVar != null && zArr[6]) {
                aVar.b(6, gVar);
            }
            if (zArr[7]) {
                aVar.d(7, this.f246651m);
            }
            if (zArr[8]) {
                aVar.e(8, this.f246652n);
            }
            if (zArr[9]) {
                aVar.e(9, this.f246653o);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f246654p;
            if (gVar2 != null && zArr[10]) {
                aVar.b(10, gVar2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = zArr[1] ? 0 + gl5.a.a(1, this.f246645d) : 0;
            if (zArr[2]) {
                iA += gl5.a.h(2, this.f246646e);
            }
            if (zArr[3]) {
                iA += gl5.a.e(3, this.f246647f);
            }
            if (zArr[4]) {
                iA += gl5.a.h(4, this.f246648g);
            }
            if (zArr[5]) {
                iA += gl5.a.e(5, this.f246649h);
            }
            com.tencent.mm.protobuf.g gVar3 = this.f246650i;
            if (gVar3 != null && zArr[6]) {
                iA += gl5.a.b(6, gVar3);
            }
            if (zArr[7]) {
                iA += gl5.a.d(7, this.f246651m);
            }
            if (zArr[8]) {
                iA += gl5.a.e(8, this.f246652n);
            }
            if (zArr[9]) {
                iA += gl5.a.e(9, this.f246653o);
            }
            com.tencent.mm.protobuf.g gVar4 = this.f246654p;
            return (gVar4 == null || !zArr[10]) ? iA : iA + gl5.a.b(10, gVar4);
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
                this.f246645d = aVar3.c(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f246646e = aVar3.i(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f246647f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f246648g = aVar3.i(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f246649h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f246650i = aVar3.d(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f246651m = aVar3.f(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f246652n = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f246653o = aVar3.g(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f246654p = aVar3.d(iIntValue);
                zArr[10] = true;
                return 0;
            default:
                return -1;
        }
    }
}
