package com.tencent.wechat.mm.biz;

/* loaded from: classes12.dex */
public class c1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f203088d = 0;

    /* renamed from: e */
    public int f203089e = 0;

    /* renamed from: f */
    public int f203090f = 0;

    /* renamed from: g */
    public int f203091g = 0;

    /* renamed from: h */
    public int f203092h = 0;

    /* renamed from: i */
    public int f203093i = 0;

    static {
        new c1();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public c1 parseFrom(byte[] bArr) {
        return (c1) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c1)) {
            return false;
        }
        c1 c1Var = (c1) fVar;
        return oy0.f.a(Integer.valueOf(this.f203088d), Integer.valueOf(c1Var.f203088d)) && oy0.f.a(Integer.valueOf(this.f203089e), Integer.valueOf(c1Var.f203089e)) && oy0.f.a(Integer.valueOf(this.f203090f), Integer.valueOf(c1Var.f203090f)) && oy0.f.a(Integer.valueOf(this.f203091g), Integer.valueOf(c1Var.f203091g)) && oy0.f.a(Integer.valueOf(this.f203092h), Integer.valueOf(c1Var.f203092h)) && oy0.f.a(Integer.valueOf(this.f203093i), Integer.valueOf(c1Var.f203093i));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new c1();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f203088d);
            aVar.e(2, this.f203089e);
            aVar.e(3, this.f203090f);
            aVar.e(4, this.f203091g);
            aVar.e(5, this.f203092h);
            aVar.e(6, this.f203093i);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f203088d) + 0 + gl5.a.e(2, this.f203089e) + gl5.a.e(3, this.f203090f) + gl5.a.e(4, this.f203091g) + gl5.a.e(5, this.f203092h) + gl5.a.e(6, this.f203093i);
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
                this.f203088d = aVar3.g(iIntValue);
                return 0;
            case 2:
                this.f203089e = aVar3.g(iIntValue);
                return 0;
            case 3:
                this.f203090f = aVar3.g(iIntValue);
                return 0;
            case 4:
                this.f203091g = aVar3.g(iIntValue);
                return 0;
            case 5:
                this.f203092h = aVar3.g(iIntValue);
                return 0;
            case 6:
                this.f203093i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
