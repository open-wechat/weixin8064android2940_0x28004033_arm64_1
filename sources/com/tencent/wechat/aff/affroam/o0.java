package com.tencent.wechat.aff.affroam;

/* loaded from: classes7.dex */
public class o0 extends com.tencent.mm.protobuf.f {

    /* renamed from: o, reason: collision with root package name */
    public static final o0 f202519o = new o0();

    /* renamed from: d, reason: collision with root package name */
    public long f202520d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f202521e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f202522f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f202523g = 0;

    /* renamed from: h, reason: collision with root package name */
    public boolean f202524h = false;

    /* renamed from: i, reason: collision with root package name */
    public long f202525i = 0;

    /* renamed from: m, reason: collision with root package name */
    public long f202526m = 0;

    /* renamed from: n, reason: collision with root package name */
    public long f202527n = 0;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof o0)) {
            return false;
        }
        o0 o0Var = (o0) fVar;
        return oy0.f.a(Long.valueOf(this.f202520d), Long.valueOf(o0Var.f202520d)) && oy0.f.a(Long.valueOf(this.f202521e), Long.valueOf(o0Var.f202521e)) && oy0.f.a(Long.valueOf(this.f202522f), Long.valueOf(o0Var.f202522f)) && oy0.f.a(Long.valueOf(this.f202523g), Long.valueOf(o0Var.f202523g)) && oy0.f.a(Boolean.valueOf(this.f202524h), Boolean.valueOf(o0Var.f202524h)) && oy0.f.a(Long.valueOf(this.f202525i), Long.valueOf(o0Var.f202525i)) && oy0.f.a(Long.valueOf(this.f202526m), Long.valueOf(o0Var.f202526m)) && oy0.f.a(Long.valueOf(this.f202527n), Long.valueOf(o0Var.f202527n));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new o0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f202520d);
            aVar.h(2, this.f202521e);
            aVar.h(3, this.f202522f);
            aVar.h(4, this.f202523g);
            aVar.a(5, this.f202524h);
            aVar.h(6, this.f202525i);
            aVar.h(7, this.f202526m);
            aVar.h(8, this.f202527n);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.h(1, this.f202520d) + 0 + gl5.a.h(2, this.f202521e) + gl5.a.h(3, this.f202522f) + gl5.a.h(4, this.f202523g) + gl5.a.a(5, this.f202524h) + gl5.a.h(6, this.f202525i) + gl5.a.h(7, this.f202526m) + gl5.a.h(8, this.f202527n);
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
                this.f202520d = aVar3.i(iIntValue);
                return 0;
            case 2:
                this.f202521e = aVar3.i(iIntValue);
                return 0;
            case 3:
                this.f202522f = aVar3.i(iIntValue);
                return 0;
            case 4:
                this.f202523g = aVar3.i(iIntValue);
                return 0;
            case 5:
                this.f202524h = aVar3.c(iIntValue);
                return 0;
            case 6:
                this.f202525i = aVar3.i(iIntValue);
                return 0;
            case 7:
                this.f202526m = aVar3.i(iIntValue);
                return 0;
            case 8:
                this.f202527n = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (o0) super.parseFrom(bArr);
    }
}
