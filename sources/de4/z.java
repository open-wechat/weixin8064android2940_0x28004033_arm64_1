package de4;

/* loaded from: classes13.dex */
public class z extends com.tencent.mm.protobuf.f {

    /* renamed from: m, reason: collision with root package name */
    public static final z f210791m = new z();

    /* renamed from: d, reason: collision with root package name */
    public long f210792d;

    /* renamed from: e, reason: collision with root package name */
    public long f210793e;

    /* renamed from: f, reason: collision with root package name */
    public double f210794f;

    /* renamed from: g, reason: collision with root package name */
    public double f210795g;

    /* renamed from: h, reason: collision with root package name */
    public double f210796h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f210797i = new boolean[6];

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof z)) {
            return false;
        }
        z zVar = (z) fVar;
        return oy0.f.a(Long.valueOf(this.f210792d), Long.valueOf(zVar.f210792d)) && oy0.f.a(Long.valueOf(this.f210793e), Long.valueOf(zVar.f210793e)) && oy0.f.a(Double.valueOf(this.f210794f), Double.valueOf(zVar.f210794f)) && oy0.f.a(Double.valueOf(this.f210795g), Double.valueOf(zVar.f210795g)) && oy0.f.a(Double.valueOf(this.f210796h), Double.valueOf(zVar.f210796h));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new z();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f210797i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f210792d);
            }
            if (zArr[2]) {
                aVar.h(2, this.f210793e);
            }
            if (zArr[3]) {
                aVar.c(3, this.f210794f);
            }
            if (zArr[4]) {
                aVar.c(4, this.f210795g);
            }
            if (zArr[5]) {
                aVar.c(5, this.f210796h);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f210792d) : 0;
            if (zArr[2]) {
                iH += gl5.a.h(2, this.f210793e);
            }
            if (zArr[3]) {
                iH += gl5.a.c(3, this.f210794f);
            }
            if (zArr[4]) {
                iH += gl5.a.c(4, this.f210795g);
            }
            return zArr[5] ? iH + gl5.a.c(5, this.f210796h) : iH;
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
        if (iIntValue == 1) {
            this.f210792d = aVar3.i(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f210793e = aVar3.i(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f210794f = aVar3.e(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f210795g = aVar3.e(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f210796h = aVar3.e(iIntValue);
        zArr[5] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (z) super.parseFrom(bArr);
    }
}
