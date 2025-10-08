package com.tencent.wechat.aff.affroam;

/* loaded from: classes7.dex */
public class e extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f202420d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f202421e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f202422f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f202423g = 0;

    /* renamed from: h, reason: collision with root package name */
    public int f202424h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f202425i = 0;

    static {
        new e();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e)) {
            return false;
        }
        e eVar = (e) fVar;
        return oy0.f.a(Long.valueOf(this.f202420d), Long.valueOf(eVar.f202420d)) && oy0.f.a(Long.valueOf(this.f202421e), Long.valueOf(eVar.f202421e)) && oy0.f.a(Long.valueOf(this.f202422f), Long.valueOf(eVar.f202422f)) && oy0.f.a(Long.valueOf(this.f202423g), Long.valueOf(eVar.f202423g)) && oy0.f.a(Integer.valueOf(this.f202424h), Integer.valueOf(eVar.f202424h)) && oy0.f.a(Long.valueOf(this.f202425i), Long.valueOf(eVar.f202425i));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new e();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f202420d);
            aVar.h(2, this.f202421e);
            aVar.h(3, this.f202422f);
            aVar.h(4, this.f202423g);
            aVar.e(5, this.f202424h);
            aVar.h(6, this.f202425i);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.h(1, this.f202420d) + 0 + gl5.a.h(2, this.f202421e) + gl5.a.h(3, this.f202422f) + gl5.a.h(4, this.f202423g) + gl5.a.e(5, this.f202424h) + gl5.a.h(6, this.f202425i);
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
        switch (iIntValue) {
            case 1:
                this.f202420d = aVar3.i(iIntValue);
                return 0;
            case 2:
                this.f202421e = aVar3.i(iIntValue);
                return 0;
            case 3:
                this.f202422f = aVar3.i(iIntValue);
                return 0;
            case 4:
                this.f202423g = aVar3.i(iIntValue);
                return 0;
            case 5:
                this.f202424h = aVar3.g(iIntValue);
                return 0;
            case 6:
                this.f202425i = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (e) super.parseFrom(bArr);
    }
}
