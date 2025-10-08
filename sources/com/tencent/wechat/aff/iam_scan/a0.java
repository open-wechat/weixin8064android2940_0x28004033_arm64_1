package com.tencent.wechat.aff.iam_scan;

/* loaded from: classes8.dex */
public class a0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f202777d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f202778e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f202779f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f202780g = 0;

    static {
        new a0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public a0 parseFrom(byte[] bArr) {
        return (a0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) fVar;
        return oy0.f.a(Integer.valueOf(this.f202777d), Integer.valueOf(a0Var.f202777d)) && oy0.f.a(Integer.valueOf(this.f202778e), Integer.valueOf(a0Var.f202778e)) && oy0.f.a(Integer.valueOf(this.f202779f), Integer.valueOf(a0Var.f202779f)) && oy0.f.a(Integer.valueOf(this.f202780g), Integer.valueOf(a0Var.f202780g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new a0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f202777d);
            aVar.e(2, this.f202778e);
            aVar.e(3, this.f202779f);
            aVar.e(4, this.f202780g);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f202777d) + 0 + gl5.a.e(2, this.f202778e) + gl5.a.e(3, this.f202779f) + gl5.a.e(4, this.f202780g);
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
            this.f202777d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f202778e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            this.f202779f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f202780g = aVar3.g(iIntValue);
        return 0;
    }
}
