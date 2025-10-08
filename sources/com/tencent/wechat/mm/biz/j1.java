package com.tencent.wechat.mm.biz;

/* loaded from: classes4.dex */
public class j1 extends com.tencent.mm.protobuf.f {

    /* renamed from: g, reason: collision with root package name */
    public static final j1 f203255g = new j1();

    /* renamed from: d, reason: collision with root package name */
    public int f203256d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f203257e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f203258f = 0;

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public j1 parseFrom(byte[] bArr) {
        return (j1) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j1)) {
            return false;
        }
        j1 j1Var = (j1) fVar;
        return oy0.f.a(Integer.valueOf(this.f203256d), Integer.valueOf(j1Var.f203256d)) && oy0.f.a(Integer.valueOf(this.f203257e), Integer.valueOf(j1Var.f203257e)) && oy0.f.a(Integer.valueOf(this.f203258f), Integer.valueOf(j1Var.f203258f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new j1();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f203256d);
            aVar.e(2, this.f203257e);
            aVar.e(3, this.f203258f);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f203256d) + 0 + gl5.a.e(2, this.f203257e) + gl5.a.e(3, this.f203258f);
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
            this.f203256d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f203257e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f203258f = aVar3.g(iIntValue);
        return 0;
    }
}
