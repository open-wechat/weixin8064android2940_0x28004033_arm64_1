package com.tencent.wechat.mm.biz;

/* loaded from: classes9.dex */
public class j2 extends com.tencent.mm.protobuf.f {

    /* renamed from: g */
    public static final j2 f203259g = new j2();

    /* renamed from: d */
    public long f203260d = 0;

    /* renamed from: e */
    public long f203261e = 0;

    /* renamed from: f */
    public int f203262f = 0;

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public j2 parseFrom(byte[] bArr) {
        return (j2) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j2)) {
            return false;
        }
        j2 j2Var = (j2) fVar;
        return oy0.f.a(Long.valueOf(this.f203260d), Long.valueOf(j2Var.f203260d)) && oy0.f.a(Long.valueOf(this.f203261e), Long.valueOf(j2Var.f203261e)) && oy0.f.a(Integer.valueOf(this.f203262f), Integer.valueOf(j2Var.f203262f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new j2();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f203260d);
            aVar.h(2, this.f203261e);
            aVar.e(3, this.f203262f);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.h(1, this.f203260d) + 0 + gl5.a.h(2, this.f203261e) + gl5.a.e(3, this.f203262f);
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
            this.f203260d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f203261e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f203262f = aVar3.g(iIntValue);
        return 0;
    }
}
