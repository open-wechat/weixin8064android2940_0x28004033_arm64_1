package com.tencent.wechat.aff.iam_scan;

/* loaded from: classes11.dex */
public class y extends com.tencent.mm.protobuf.f {

    /* renamed from: f, reason: collision with root package name */
    public static final y f202936f = new y();

    /* renamed from: d, reason: collision with root package name */
    public z f202937d = z.FrameCacheReplaced;

    /* renamed from: e, reason: collision with root package name */
    public long f202938e = 0;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof y)) {
            return false;
        }
        y yVar = (y) fVar;
        return oy0.f.a(this.f202937d, yVar.f202937d) && oy0.f.a(Long.valueOf(this.f202938e), Long.valueOf(yVar.f202938e));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new y();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            z zVar = this.f202937d;
            if (zVar != null) {
                aVar.e(1, zVar.f202942d);
            }
            aVar.h(2, this.f202938e);
            return 0;
        }
        if (i16 == 1) {
            z zVar2 = this.f202937d;
            return (zVar2 != null ? 0 + gl5.a.e(1, zVar2.f202942d) : 0) + gl5.a.h(2, this.f202938e);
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
            this.f202937d = iG != 1 ? iG != 2 ? null : z.FrameCacheConsumed : z.FrameCacheReplaced;
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        this.f202938e = aVar3.i(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (y) super.parseFrom(bArr);
    }
}
