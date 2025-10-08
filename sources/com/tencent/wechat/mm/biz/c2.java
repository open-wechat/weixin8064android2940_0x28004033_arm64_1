package com.tencent.wechat.mm.biz;

/* loaded from: classes4.dex */
public class c2 extends com.tencent.mm.protobuf.f {

    /* renamed from: f, reason: collision with root package name */
    public static final c2 f203094f = new c2();

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f203095d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f203096e;

    public c2() {
        com.tencent.mm.protobuf.g gVar = com.tencent.mm.protobuf.g.f181695b;
        this.f203095d = gVar;
        this.f203096e = gVar;
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public c2 parseFrom(byte[] bArr) {
        return (c2) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c2)) {
            return false;
        }
        c2 c2Var = (c2) fVar;
        return oy0.f.a(this.f203095d, c2Var.f203095d) && oy0.f.a(this.f203096e, c2Var.f203096e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new c2();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            com.tencent.mm.protobuf.g gVar = this.f203095d;
            if (gVar != null) {
                aVar.b(1, gVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f203096e;
            if (gVar2 != null) {
                aVar.b(2, gVar2);
            }
            return 0;
        }
        if (i16 == 1) {
            com.tencent.mm.protobuf.g gVar3 = this.f203095d;
            int iB = gVar3 != null ? 0 + gl5.a.b(1, gVar3) : 0;
            com.tencent.mm.protobuf.g gVar4 = this.f203096e;
            return gVar4 != null ? iB + gl5.a.b(2, gVar4) : iB;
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
            this.f203095d = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        this.f203096e = aVar3.d(iIntValue);
        return 0;
    }
}
