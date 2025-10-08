package gf5;

/* loaded from: classes2.dex */
public class hv extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f240796d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f240797e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f240798f = new boolean[3];

    static {
        new hv();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public hv parseFrom(byte[] bArr) {
        return (hv) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hv)) {
            return false;
        }
        hv hvVar = (hv) fVar;
        return oy0.f.a(Boolean.valueOf(this.f240796d), Boolean.valueOf(hvVar.f240796d)) && oy0.f.a(this.f240797e, hvVar.f240797e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new hv();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f240798f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.a(1, this.f240796d);
            }
            com.tencent.mm.protobuf.g gVar = this.f240797e;
            if (gVar != null && zArr[2]) {
                aVar.b(2, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = zArr[1] ? 0 + gl5.a.a(1, this.f240796d) : 0;
            com.tencent.mm.protobuf.g gVar2 = this.f240797e;
            return (gVar2 == null || !zArr[2]) ? iA : iA + gl5.a.b(2, gVar2);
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
            this.f240796d = aVar3.c(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        this.f240797e = aVar3.d(iIntValue);
        zArr[2] = true;
        return 0;
    }
}
