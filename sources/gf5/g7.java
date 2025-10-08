package gf5;

/* loaded from: classes7.dex */
public class g7 extends com.tencent.mm.protobuf.f {

    /* renamed from: f, reason: collision with root package name */
    public static final g7 f240260f = new g7();

    /* renamed from: d, reason: collision with root package name */
    public mv f240261d = mv.LiteAppEmoticonStoreStatus_UNKNOWN;

    /* renamed from: e, reason: collision with root package name */
    public float f240262e = 0.0f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g7)) {
            return false;
        }
        g7 g7Var = (g7) fVar;
        return oy0.f.a(this.f240261d, g7Var.f240261d) && oy0.f.a(Float.valueOf(this.f240262e), Float.valueOf(g7Var.f240262e));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new g7();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            mv mvVar = this.f240261d;
            if (mvVar != null) {
                aVar.e(1, mvVar.f242538d);
            }
            aVar.d(2, this.f240262e);
            return 0;
        }
        if (i16 == 1) {
            mv mvVar2 = this.f240261d;
            return (mvVar2 != null ? 0 + gl5.a.e(1, mvVar2.f242538d) : 0) + gl5.a.d(2, this.f240262e);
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
            int iG = aVar3.g(iIntValue);
            this.f240261d = iG != 0 ? iG != 1 ? iG != 2 ? iG != 3 ? null : mv.LiteAppEmoticonStoreStatus_DOWNLOADED : mv.LiteAppEmoticonStoreStatus_DOWNLOADING : mv.LiteAppEmoticonStoreStatus_UNDOWNLOAD : mv.LiteAppEmoticonStoreStatus_UNKNOWN;
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        this.f240262e = aVar3.f(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (g7) super.parseFrom(bArr);
    }
}
