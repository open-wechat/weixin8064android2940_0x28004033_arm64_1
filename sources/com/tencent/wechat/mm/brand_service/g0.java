package com.tencent.wechat.mm.brand_service;

/* loaded from: classes2.dex */
public class g0 extends com.tencent.mm.protobuf.f {

    /* renamed from: h, reason: collision with root package name */
    public static final g0 f203790h = new g0();

    /* renamed from: d, reason: collision with root package name */
    public int f203791d;

    /* renamed from: e, reason: collision with root package name */
    public String f203792e;

    /* renamed from: f, reason: collision with root package name */
    public int f203793f;

    /* renamed from: g, reason: collision with root package name */
    public int f203794g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) fVar;
        return oy0.f.a(Integer.valueOf(this.f203791d), Integer.valueOf(g0Var.f203791d)) && oy0.f.a(this.f203792e, g0Var.f203792e) && oy0.f.a(Integer.valueOf(this.f203793f), Integer.valueOf(g0Var.f203793f)) && oy0.f.a(Integer.valueOf(this.f203794g), Integer.valueOf(g0Var.f203794g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new g0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f203791d);
            String str = this.f203792e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f203793f);
            aVar.e(4, this.f203794g);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f203791d) + 0;
            String str2 = this.f203792e;
            if (str2 != null) {
                iE += gl5.a.j(2, str2);
            }
            return iE + gl5.a.e(3, this.f203793f) + gl5.a.e(4, this.f203794g);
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
            this.f203791d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f203792e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            this.f203793f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f203794g = aVar3.g(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (g0) super.parseFrom(bArr);
    }
}
