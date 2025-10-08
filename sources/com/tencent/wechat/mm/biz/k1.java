package com.tencent.wechat.mm.biz;

/* loaded from: classes4.dex */
public class k1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f203274d = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f203275e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f203276f = "";

    static {
        new k1();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public k1 parseFrom(byte[] bArr) {
        return (k1) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k1)) {
            return false;
        }
        k1 k1Var = (k1) fVar;
        return oy0.f.a(Integer.valueOf(this.f203274d), Integer.valueOf(k1Var.f203274d)) && oy0.f.a(this.f203275e, k1Var.f203275e) && oy0.f.a(this.f203276f, k1Var.f203276f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new k1();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f203274d);
            String str = this.f203275e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f203276f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f203274d) + 0;
            String str3 = this.f203275e;
            if (str3 != null) {
                iE += gl5.a.j(2, str3);
            }
            String str4 = this.f203276f;
            return str4 != null ? iE + gl5.a.j(3, str4) : iE;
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
            this.f203274d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f203275e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f203276f = aVar3.k(iIntValue);
        return 0;
    }
}
