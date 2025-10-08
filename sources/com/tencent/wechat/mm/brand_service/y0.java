package com.tencent.wechat.mm.brand_service;

/* loaded from: classes4.dex */
public class y0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public r0 f204082d;

    static {
        new y0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public y0 parseFrom(byte[] bArr) {
        return (y0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof y0) && oy0.f.a(this.f204082d, ((y0) fVar).f204082d);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new y0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            r0 r0Var = this.f204082d;
            if (r0Var != null) {
                aVar.e(1, r0Var.f204013d);
            }
            return 0;
        }
        if (i16 == 1) {
            r0 r0Var2 = this.f204082d;
            if (r0Var2 != null) {
                return 0 + gl5.a.e(1, r0Var2.f204013d);
            }
            return 0;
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
        if (iIntValue != 1) {
            return -1;
        }
        int iG = aVar3.g(iIntValue);
        this.f204082d = iG != 0 ? iG != 1 ? iG != 2 ? iG != 3 ? null : r0.TAB_TYPE_MACHINE : r0.TAB_TYPE_RECOMMEND : r0.TAB_TYPE_FOLLOW : r0.TAB_TYPE_NONE;
        return 0;
    }
}
