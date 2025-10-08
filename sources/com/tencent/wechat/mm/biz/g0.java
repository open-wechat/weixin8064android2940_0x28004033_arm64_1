package com.tencent.wechat.mm.biz;

/* loaded from: classes4.dex */
public class g0 extends com.tencent.mm.protobuf.f {

    /* renamed from: e, reason: collision with root package name */
    public static final g0 f203172e = new g0();

    /* renamed from: d, reason: collision with root package name */
    public int f203173d = 0;

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public g0 parseFrom(byte[] bArr) {
        return (g0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof g0) && oy0.f.a(Integer.valueOf(this.f203173d), Integer.valueOf(((g0) fVar).f203173d));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new g0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ((ll5.a) objArr[0]).e(1, this.f203173d);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f203173d) + 0;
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
        this.f203173d = aVar2.g(iIntValue);
        return 0;
    }
}
