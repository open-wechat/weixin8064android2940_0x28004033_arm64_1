package com.tencent.wechat.mm.brand_service;

/* loaded from: classes2.dex */
public class f1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f203775d;

    /* renamed from: e, reason: collision with root package name */
    public int f203776e;

    /* renamed from: f, reason: collision with root package name */
    public int f203777f;

    static {
        new f1();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public f1 parseFrom(byte[] bArr) {
        return (f1) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f1)) {
            return false;
        }
        f1 f1Var = (f1) fVar;
        return oy0.f.a(Integer.valueOf(this.f203775d), Integer.valueOf(f1Var.f203775d)) && oy0.f.a(Integer.valueOf(this.f203776e), Integer.valueOf(f1Var.f203776e)) && oy0.f.a(Integer.valueOf(this.f203777f), Integer.valueOf(f1Var.f203777f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new f1();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f203775d);
            aVar.e(2, this.f203776e);
            aVar.e(3, this.f203777f);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f203775d) + 0 + gl5.a.e(2, this.f203776e) + gl5.a.e(3, this.f203777f);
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
            this.f203775d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f203776e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f203777f = aVar3.g(iIntValue);
        return 0;
    }
}
