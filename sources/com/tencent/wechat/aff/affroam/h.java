package com.tencent.wechat.aff.affroam;

/* loaded from: classes7.dex */
public class h extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public long f202451d = 0;

    /* renamed from: e */
    public int f202452e = 0;

    static {
        new h();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public h parseFrom(byte[] bArr) {
        return (h) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h)) {
            return false;
        }
        h hVar = (h) fVar;
        return oy0.f.a(Long.valueOf(this.f202451d), Long.valueOf(hVar.f202451d)) && oy0.f.a(Integer.valueOf(this.f202452e), Integer.valueOf(hVar.f202452e));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new h();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f202451d);
            aVar.e(2, this.f202452e);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.h(1, this.f202451d) + 0 + gl5.a.e(2, this.f202452e);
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
            this.f202451d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        this.f202452e = aVar3.g(iIntValue);
        return 0;
    }
}
