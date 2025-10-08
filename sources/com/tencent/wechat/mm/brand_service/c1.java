package com.tencent.wechat.mm.brand_service;

/* loaded from: classes4.dex */
public class c1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f203711d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f203712e = "";

    static {
        new c1();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public c1 parseFrom(byte[] bArr) {
        return (c1) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c1)) {
            return false;
        }
        c1 c1Var = (c1) fVar;
        return oy0.f.a(this.f203711d, c1Var.f203711d) && oy0.f.a(this.f203712e, c1Var.f203712e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new c1();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f203711d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f203712e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f203711d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f203712e;
            return str4 != null ? iJ + gl5.a.j(2, str4) : iJ;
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
            this.f203711d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        this.f203712e = aVar3.k(iIntValue);
        return 0;
    }
}
