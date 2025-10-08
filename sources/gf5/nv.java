package gf5;

/* loaded from: classes2.dex */
public class nv extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f242836d;

    /* renamed from: e, reason: collision with root package name */
    public String f242837e;

    /* renamed from: f, reason: collision with root package name */
    public long f242838f;

    /* renamed from: g, reason: collision with root package name */
    public long f242839g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f242840h;

    /* renamed from: i, reason: collision with root package name */
    public int f242841i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean[] f242842m = new boolean[7];

    static {
        new nv();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public nv parseFrom(byte[] bArr) {
        return (nv) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nv)) {
            return false;
        }
        nv nvVar = (nv) fVar;
        return oy0.f.a(Boolean.valueOf(this.f242836d), Boolean.valueOf(nvVar.f242836d)) && oy0.f.a(this.f242837e, nvVar.f242837e) && oy0.f.a(Long.valueOf(this.f242838f), Long.valueOf(nvVar.f242838f)) && oy0.f.a(Long.valueOf(this.f242839g), Long.valueOf(nvVar.f242839g)) && oy0.f.a(Boolean.valueOf(this.f242840h), Boolean.valueOf(nvVar.f242840h)) && oy0.f.a(Integer.valueOf(this.f242841i), Integer.valueOf(nvVar.f242841i));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new nv();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f242842m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.a(1, this.f242836d);
            }
            String str = this.f242837e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            if (zArr[3]) {
                aVar.h(3, this.f242838f);
            }
            if (zArr[4]) {
                aVar.h(4, this.f242839g);
            }
            if (zArr[5]) {
                aVar.a(5, this.f242840h);
            }
            if (zArr[6]) {
                aVar.e(6, this.f242841i);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = zArr[1] ? 0 + gl5.a.a(1, this.f242836d) : 0;
            String str2 = this.f242837e;
            if (str2 != null && zArr[2]) {
                iA += gl5.a.j(2, str2);
            }
            if (zArr[3]) {
                iA += gl5.a.h(3, this.f242838f);
            }
            if (zArr[4]) {
                iA += gl5.a.h(4, this.f242839g);
            }
            if (zArr[5]) {
                iA += gl5.a.a(5, this.f242840h);
            }
            return zArr[6] ? iA + gl5.a.e(6, this.f242841i) : iA;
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
                this.f242836d = aVar3.c(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f242837e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f242838f = aVar3.i(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f242839g = aVar3.i(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f242840h = aVar3.c(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f242841i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }
}
