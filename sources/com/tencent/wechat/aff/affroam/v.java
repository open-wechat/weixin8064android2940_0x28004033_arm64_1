package com.tencent.wechat.aff.affroam;

/* loaded from: classes7.dex */
public class v extends com.tencent.mm.protobuf.f {

    /* renamed from: i */
    public static final v f202610i = new v();

    /* renamed from: d */
    public long f202611d = 0;

    /* renamed from: e */
    public long f202612e = 0;

    /* renamed from: f */
    public long f202613f = 0;

    /* renamed from: g */
    public long f202614g = 0;

    /* renamed from: h */
    public boolean f202615h = false;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v)) {
            return false;
        }
        v vVar = (v) fVar;
        return oy0.f.a(Long.valueOf(this.f202611d), Long.valueOf(vVar.f202611d)) && oy0.f.a(Long.valueOf(this.f202612e), Long.valueOf(vVar.f202612e)) && oy0.f.a(Long.valueOf(this.f202613f), Long.valueOf(vVar.f202613f)) && oy0.f.a(Long.valueOf(this.f202614g), Long.valueOf(vVar.f202614g)) && oy0.f.a(Boolean.valueOf(this.f202615h), Boolean.valueOf(vVar.f202615h));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new v();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f202611d);
            aVar.h(2, this.f202612e);
            aVar.h(3, this.f202613f);
            aVar.h(4, this.f202614g);
            aVar.a(5, this.f202615h);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.h(1, this.f202611d) + 0 + gl5.a.h(2, this.f202612e) + gl5.a.h(3, this.f202613f) + gl5.a.h(4, this.f202614g) + gl5.a.a(5, this.f202615h);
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
            this.f202611d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f202612e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            this.f202613f = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            this.f202614g = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f202615h = aVar3.c(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (v) super.parseFrom(bArr);
    }
}
