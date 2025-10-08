package com.tencent.wechat.mm.biz;

/* loaded from: classes4.dex */
public class e1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f203134d = "";

    /* renamed from: e, reason: collision with root package name */
    public int f203135e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f203136f = 0;

    static {
        new e1();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public e1 parseFrom(byte[] bArr) {
        return (e1) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e1)) {
            return false;
        }
        e1 e1Var = (e1) fVar;
        return oy0.f.a(this.f203134d, e1Var.f203134d) && oy0.f.a(Integer.valueOf(this.f203135e), Integer.valueOf(e1Var.f203135e)) && oy0.f.a(Integer.valueOf(this.f203136f), Integer.valueOf(e1Var.f203136f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new e1();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f203134d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f203135e);
            aVar.e(3, this.f203136f);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f203134d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f203135e) + gl5.a.e(3, this.f203136f);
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
            this.f203134d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f203135e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f203136f = aVar3.g(iIntValue);
        return 0;
    }
}
