package com.tencent.wechat.mm.biz;

/* loaded from: classes4.dex */
public class g2 extends com.tencent.mm.protobuf.f {

    /* renamed from: i, reason: collision with root package name */
    public static final g2 f203191i = new g2();

    /* renamed from: d, reason: collision with root package name */
    public int f203192d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f203193e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f203194f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f203195g = 0;

    /* renamed from: h, reason: collision with root package name */
    public int f203196h = 0;

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public g2 parseFrom(byte[] bArr) {
        return (g2) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g2)) {
            return false;
        }
        g2 g2Var = (g2) fVar;
        return oy0.f.a(Integer.valueOf(this.f203192d), Integer.valueOf(g2Var.f203192d)) && oy0.f.a(Integer.valueOf(this.f203193e), Integer.valueOf(g2Var.f203193e)) && oy0.f.a(Integer.valueOf(this.f203194f), Integer.valueOf(g2Var.f203194f)) && oy0.f.a(Integer.valueOf(this.f203195g), Integer.valueOf(g2Var.f203195g)) && oy0.f.a(Integer.valueOf(this.f203196h), Integer.valueOf(g2Var.f203196h));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new g2();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f203192d);
            aVar.e(2, this.f203193e);
            aVar.e(3, this.f203194f);
            aVar.e(4, this.f203195g);
            aVar.e(5, this.f203196h);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f203192d) + 0 + gl5.a.e(2, this.f203193e) + gl5.a.e(3, this.f203194f) + gl5.a.e(4, this.f203195g) + gl5.a.e(5, this.f203196h);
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
            this.f203192d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f203193e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            this.f203194f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            this.f203195g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f203196h = aVar3.g(iIntValue);
        return 0;
    }
}
