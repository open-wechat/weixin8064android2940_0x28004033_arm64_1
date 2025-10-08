package com.tencent.wechat.aff.iam_scan;

/* loaded from: classes4.dex */
public class g0 extends com.tencent.mm.protobuf.f {

    /* renamed from: f, reason: collision with root package name */
    public static final g0 f202833f = new g0();

    /* renamed from: d, reason: collision with root package name */
    public float f202834d = 0.0f;

    /* renamed from: e, reason: collision with root package name */
    public boolean f202835e = false;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) fVar;
        return oy0.f.a(Float.valueOf(this.f202834d), Float.valueOf(g0Var.f202834d)) && oy0.f.a(Boolean.valueOf(this.f202835e), Boolean.valueOf(g0Var.f202835e));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new g0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.d(1, this.f202834d);
            aVar.a(2, this.f202835e);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.d(1, this.f202834d) + 0 + gl5.a.a(2, this.f202835e);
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
            this.f202834d = aVar3.f(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        this.f202835e = aVar3.c(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (g0) super.parseFrom(bArr);
    }
}
