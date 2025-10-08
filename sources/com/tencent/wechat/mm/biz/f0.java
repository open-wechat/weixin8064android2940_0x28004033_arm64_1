package com.tencent.wechat.mm.biz;

/* loaded from: classes4.dex */
public class f0 extends com.tencent.mm.protobuf.f {

    /* renamed from: m, reason: collision with root package name */
    public static final f0 f203146m = new f0();

    /* renamed from: d, reason: collision with root package name */
    public int f203147d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f203148e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f203149f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f203150g = 0;

    /* renamed from: h, reason: collision with root package name */
    public int f203151h = 0;

    /* renamed from: i, reason: collision with root package name */
    public boolean f203152i = false;

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public f0 parseFrom(byte[] bArr) {
        return (f0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) fVar;
        return oy0.f.a(Integer.valueOf(this.f203147d), Integer.valueOf(f0Var.f203147d)) && oy0.f.a(Integer.valueOf(this.f203148e), Integer.valueOf(f0Var.f203148e)) && oy0.f.a(Integer.valueOf(this.f203149f), Integer.valueOf(f0Var.f203149f)) && oy0.f.a(Integer.valueOf(this.f203150g), Integer.valueOf(f0Var.f203150g)) && oy0.f.a(Integer.valueOf(this.f203151h), Integer.valueOf(f0Var.f203151h)) && oy0.f.a(Boolean.valueOf(this.f203152i), Boolean.valueOf(f0Var.f203152i));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new f0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f203147d);
            aVar.e(2, this.f203148e);
            aVar.e(3, this.f203149f);
            aVar.e(4, this.f203150g);
            aVar.e(5, this.f203151h);
            aVar.a(900, this.f203152i);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f203147d) + 0 + gl5.a.e(2, this.f203148e) + gl5.a.e(3, this.f203149f) + gl5.a.e(4, this.f203150g) + gl5.a.e(5, this.f203151h) + gl5.a.a(900, this.f203152i);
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
            this.f203147d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f203148e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            this.f203149f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            this.f203150g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 5) {
            this.f203151h = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 900) {
            return -1;
        }
        this.f203152i = aVar3.c(iIntValue);
        return 0;
    }
}
