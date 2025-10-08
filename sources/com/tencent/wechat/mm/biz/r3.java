package com.tencent.wechat.mm.biz;

/* loaded from: classes4.dex */
public class r3 extends com.tencent.mm.protobuf.f {

    /* renamed from: g, reason: collision with root package name */
    public static final r3 f203468g = new r3();

    /* renamed from: d, reason: collision with root package name */
    public int f203469d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f203470e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f203471f = 0;

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public r3 parseFrom(byte[] bArr) {
        return (r3) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r3)) {
            return false;
        }
        r3 r3Var = (r3) fVar;
        return oy0.f.a(Integer.valueOf(this.f203469d), Integer.valueOf(r3Var.f203469d)) && oy0.f.a(Integer.valueOf(this.f203470e), Integer.valueOf(r3Var.f203470e)) && oy0.f.a(Integer.valueOf(this.f203471f), Integer.valueOf(r3Var.f203471f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new r3();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f203469d);
            aVar.e(2, this.f203470e);
            aVar.e(3, this.f203471f);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f203469d) + 0 + gl5.a.e(2, this.f203470e) + gl5.a.e(3, this.f203471f);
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
            this.f203469d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f203470e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f203471f = aVar3.g(iIntValue);
        return 0;
    }
}
