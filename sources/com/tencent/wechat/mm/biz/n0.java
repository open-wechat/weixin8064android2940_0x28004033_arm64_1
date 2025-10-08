package com.tencent.wechat.mm.biz;

/* loaded from: classes4.dex */
public class n0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f203330d = "";

    /* renamed from: e, reason: collision with root package name */
    public int f203331e = 0;

    /* renamed from: f, reason: collision with root package name */
    public String f203332f = "";

    /* renamed from: g, reason: collision with root package name */
    public int f203333g = 0;

    /* renamed from: h, reason: collision with root package name */
    public int f203334h = 0;

    static {
        new n0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public n0 parseFrom(byte[] bArr) {
        return (n0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) fVar;
        return oy0.f.a(this.f203330d, n0Var.f203330d) && oy0.f.a(Integer.valueOf(this.f203331e), Integer.valueOf(n0Var.f203331e)) && oy0.f.a(this.f203332f, n0Var.f203332f) && oy0.f.a(Integer.valueOf(this.f203333g), Integer.valueOf(n0Var.f203333g)) && oy0.f.a(Integer.valueOf(this.f203334h), Integer.valueOf(n0Var.f203334h));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new n0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f203330d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f203331e);
            String str2 = this.f203332f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f203333g);
            aVar.e(5, this.f203334h);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f203330d;
            int iJ = (str3 != null ? 0 + gl5.a.j(1, str3) : 0) + gl5.a.e(2, this.f203331e);
            String str4 = this.f203332f;
            if (str4 != null) {
                iJ += gl5.a.j(3, str4);
            }
            return iJ + gl5.a.e(4, this.f203333g) + gl5.a.e(5, this.f203334h);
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
            this.f203330d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f203331e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            this.f203332f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            this.f203333g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f203334h = aVar3.g(iIntValue);
        return 0;
    }
}
