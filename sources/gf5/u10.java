package gf5;

/* loaded from: classes2.dex */
public class u10 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f244833d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f244834e;

    /* renamed from: f, reason: collision with root package name */
    public int f244835f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f244836g = new boolean[4];

    static {
        new u10();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public u10 parseFrom(byte[] bArr) {
        return (u10) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u10)) {
            return false;
        }
        u10 u10Var = (u10) fVar;
        return oy0.f.a(Boolean.valueOf(this.f244833d), Boolean.valueOf(u10Var.f244833d)) && oy0.f.a(Boolean.valueOf(this.f244834e), Boolean.valueOf(u10Var.f244834e)) && oy0.f.a(Integer.valueOf(this.f244835f), Integer.valueOf(u10Var.f244835f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new u10();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f244836g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.a(1, this.f244833d);
            }
            if (zArr[2]) {
                aVar.a(2, this.f244834e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f244835f);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = zArr[1] ? 0 + gl5.a.a(1, this.f244833d) : 0;
            if (zArr[2]) {
                iA += gl5.a.a(2, this.f244834e);
            }
            return zArr[3] ? iA + gl5.a.e(3, this.f244835f) : iA;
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
            this.f244833d = aVar3.c(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f244834e = aVar3.c(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f244835f = aVar3.g(iIntValue);
        zArr[3] = true;
        return 0;
    }
}
