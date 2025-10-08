package com.tencent.wechat.aff.iam_scan;

/* loaded from: classes9.dex */
public class k extends com.tencent.mm.protobuf.f {

    /* renamed from: g, reason: collision with root package name */
    public static final k f202873g = new k();

    /* renamed from: d, reason: collision with root package name */
    public int f202874d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f202875e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f202876f = 0;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k)) {
            return false;
        }
        k kVar = (k) fVar;
        return oy0.f.a(Integer.valueOf(this.f202874d), Integer.valueOf(kVar.f202874d)) && oy0.f.a(Integer.valueOf(this.f202875e), Integer.valueOf(kVar.f202875e)) && oy0.f.a(Integer.valueOf(this.f202876f), Integer.valueOf(kVar.f202876f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new k();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f202874d);
            aVar.e(2, this.f202875e);
            aVar.e(3, this.f202876f);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f202874d) + 0 + gl5.a.e(2, this.f202875e) + gl5.a.e(3, this.f202876f);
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
            this.f202874d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f202875e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f202876f = aVar3.g(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (k) super.parseFrom(bArr);
    }
}
