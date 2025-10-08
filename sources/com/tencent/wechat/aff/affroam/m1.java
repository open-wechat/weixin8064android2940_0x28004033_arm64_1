package com.tencent.wechat.aff.affroam;

/* loaded from: classes2.dex */
public class m1 extends com.tencent.mm.protobuf.f {

    /* renamed from: g, reason: collision with root package name */
    public static final m1 f202501g = new m1();

    /* renamed from: d, reason: collision with root package name */
    public String f202502d = "";

    /* renamed from: e, reason: collision with root package name */
    public long f202503e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f202504f = 0;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m1)) {
            return false;
        }
        m1 m1Var = (m1) fVar;
        return oy0.f.a(this.f202502d, m1Var.f202502d) && oy0.f.a(Long.valueOf(this.f202503e), Long.valueOf(m1Var.f202503e)) && oy0.f.a(Long.valueOf(this.f202504f), Long.valueOf(m1Var.f202504f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new m1();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f202502d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f202503e);
            aVar.h(3, this.f202504f);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f202502d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.h(2, this.f202503e) + gl5.a.h(3, this.f202504f);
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
            this.f202502d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f202503e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f202504f = aVar3.i(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (m1) super.parseFrom(bArr);
    }
}
