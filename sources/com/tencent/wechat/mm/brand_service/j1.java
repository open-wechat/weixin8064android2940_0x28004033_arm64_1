package com.tencent.wechat.mm.brand_service;

/* loaded from: classes2.dex */
public class j1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f203864d;

    /* renamed from: e, reason: collision with root package name */
    public String f203865e;

    /* renamed from: f, reason: collision with root package name */
    public int f203866f;

    /* renamed from: g, reason: collision with root package name */
    public int f203867g;

    static {
        new j1();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j1)) {
            return false;
        }
        j1 j1Var = (j1) fVar;
        return oy0.f.a(this.f203864d, j1Var.f203864d) && oy0.f.a(this.f203865e, j1Var.f203865e) && oy0.f.a(Integer.valueOf(this.f203866f), Integer.valueOf(j1Var.f203866f)) && oy0.f.a(Integer.valueOf(this.f203867g), Integer.valueOf(j1Var.f203867g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new j1();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f203864d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f203865e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f203866f);
            aVar.e(4, this.f203867g);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f203864d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f203865e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.e(3, this.f203866f) + gl5.a.e(4, this.f203867g);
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
            this.f203864d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f203865e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            this.f203866f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f203867g = aVar3.g(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (j1) super.parseFrom(bArr);
    }
}
