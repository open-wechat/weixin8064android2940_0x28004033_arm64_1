package com.tencent.wechat.mm.biz;

/* loaded from: classes4.dex */
public class h1 extends com.tencent.mm.protobuf.f {

    /* renamed from: f, reason: collision with root package name */
    public static final h1 f203205f = new h1();

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f203206d = com.tencent.mm.protobuf.g.f181695b;

    /* renamed from: e, reason: collision with root package name */
    public int f203207e = 0;

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public h1 parseFrom(byte[] bArr) {
        return (h1) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h1)) {
            return false;
        }
        h1 h1Var = (h1) fVar;
        return oy0.f.a(this.f203206d, h1Var.f203206d) && oy0.f.a(Integer.valueOf(this.f203207e), Integer.valueOf(h1Var.f203207e));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new h1();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            com.tencent.mm.protobuf.g gVar = this.f203206d;
            if (gVar != null) {
                aVar.b(1, gVar);
            }
            aVar.e(2, this.f203207e);
            return 0;
        }
        if (i16 == 1) {
            com.tencent.mm.protobuf.g gVar2 = this.f203206d;
            return (gVar2 != null ? 0 + gl5.a.b(1, gVar2) : 0) + gl5.a.e(2, this.f203207e);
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
            this.f203206d = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        this.f203207e = aVar3.g(iIntValue);
        return 0;
    }
}
