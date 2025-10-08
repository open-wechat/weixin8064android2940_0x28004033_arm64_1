package com.tencent.wechat.mm.biz;

/* loaded from: classes4.dex */
public class f1 extends com.tencent.mm.protobuf.f {

    /* renamed from: g, reason: collision with root package name */
    public static final f1 f203153g = new f1();

    /* renamed from: d, reason: collision with root package name */
    public String f203154d = "";

    /* renamed from: e, reason: collision with root package name */
    public int f203155e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f203156f = 0;

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public f1 parseFrom(byte[] bArr) {
        return (f1) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f1)) {
            return false;
        }
        f1 f1Var = (f1) fVar;
        return oy0.f.a(this.f203154d, f1Var.f203154d) && oy0.f.a(Integer.valueOf(this.f203155e), Integer.valueOf(f1Var.f203155e)) && oy0.f.a(Integer.valueOf(this.f203156f), Integer.valueOf(f1Var.f203156f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new f1();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f203154d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f203155e);
            aVar.e(3, this.f203156f);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f203154d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f203155e) + gl5.a.e(3, this.f203156f);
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
            this.f203154d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f203155e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f203156f = aVar3.g(iIntValue);
        return 0;
    }
}
