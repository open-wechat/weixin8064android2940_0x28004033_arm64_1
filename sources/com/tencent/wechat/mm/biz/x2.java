package com.tencent.wechat.mm.biz;

/* loaded from: classes4.dex */
public class x2 extends com.tencent.mm.protobuf.f {

    /* renamed from: e, reason: collision with root package name */
    public static final x2 f203640e = new x2();

    /* renamed from: d, reason: collision with root package name */
    public q2 f203641d = q2.TAB_TYPE_NONE;

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public x2 parseFrom(byte[] bArr) {
        return (x2) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof x2) && oy0.f.a(this.f203641d, ((x2) fVar).f203641d);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new x2();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ((ll5.a) objArr[0]).e(1, this.f203641d.f203444d);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f203641d.f203444d) + 0;
        }
        if (i16 == 2) {
            hl5.a aVar = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar)) {
                if (!super.populateBuilderWithField(aVar, this, nextFieldNumber)) {
                    aVar.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar2 = (hl5.a) objArr[0];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            return -1;
        }
        int iG = aVar2.g(iIntValue);
        this.f203641d = iG != 0 ? iG != 1 ? iG != 2 ? iG != 3 ? null : q2.TAB_TYPE_MACHINE : q2.TAB_TYPE_RECOMMEND : q2.TAB_TYPE_FOLLOW : q2.TAB_TYPE_NONE;
        return 0;
    }
}
