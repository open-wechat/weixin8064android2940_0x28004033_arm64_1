package com.tencent.wechat.mm.biz;

/* loaded from: classes2.dex */
public class b2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f203074d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f203075e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f203076f = 0;

    static {
        new b2();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public b2 parseFrom(byte[] bArr) {
        return (b2) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b2)) {
            return false;
        }
        b2 b2Var = (b2) fVar;
        return oy0.f.a(Long.valueOf(this.f203074d), Long.valueOf(b2Var.f203074d)) && oy0.f.a(Long.valueOf(this.f203075e), Long.valueOf(b2Var.f203075e)) && oy0.f.a(Integer.valueOf(this.f203076f), Integer.valueOf(b2Var.f203076f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new b2();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f203074d);
            aVar.h(2, this.f203075e);
            aVar.e(3, this.f203076f);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.h(1, this.f203074d) + 0 + gl5.a.h(2, this.f203075e) + gl5.a.e(3, this.f203076f);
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
            this.f203074d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f203075e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f203076f = aVar3.g(iIntValue);
        return 0;
    }
}
