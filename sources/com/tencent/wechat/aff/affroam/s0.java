package com.tencent.wechat.aff.affroam;

/* loaded from: classes7.dex */
public class s0 extends com.tencent.mm.protobuf.f {

    /* renamed from: m, reason: collision with root package name */
    public static final s0 f202581m = new s0();

    /* renamed from: d, reason: collision with root package name */
    public long f202582d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f202583e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f202584f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f202585g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f202586h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f202587i = 0;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s0)) {
            return false;
        }
        s0 s0Var = (s0) fVar;
        return oy0.f.a(Long.valueOf(this.f202582d), Long.valueOf(s0Var.f202582d)) && oy0.f.a(Long.valueOf(this.f202583e), Long.valueOf(s0Var.f202583e)) && oy0.f.a(Long.valueOf(this.f202584f), Long.valueOf(s0Var.f202584f)) && oy0.f.a(Long.valueOf(this.f202585g), Long.valueOf(s0Var.f202585g)) && oy0.f.a(Long.valueOf(this.f202586h), Long.valueOf(s0Var.f202586h)) && oy0.f.a(Long.valueOf(this.f202587i), Long.valueOf(s0Var.f202587i));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new s0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f202582d);
            aVar.h(2, this.f202583e);
            aVar.h(3, this.f202584f);
            aVar.h(4, this.f202585g);
            aVar.h(5, this.f202586h);
            aVar.h(6, this.f202587i);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.h(1, this.f202582d) + 0 + gl5.a.h(2, this.f202583e) + gl5.a.h(3, this.f202584f) + gl5.a.h(4, this.f202585g) + gl5.a.h(5, this.f202586h) + gl5.a.h(6, this.f202587i);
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
                this.f202582d = aVar3.i(iIntValue);
                return 0;
            case 2:
                this.f202583e = aVar3.i(iIntValue);
                return 0;
            case 3:
                this.f202584f = aVar3.i(iIntValue);
                return 0;
            case 4:
                this.f202585g = aVar3.i(iIntValue);
                return 0;
            case 5:
                this.f202586h = aVar3.i(iIntValue);
                return 0;
            case 6:
                this.f202587i = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (s0) super.parseFrom(bArr);
    }
}
