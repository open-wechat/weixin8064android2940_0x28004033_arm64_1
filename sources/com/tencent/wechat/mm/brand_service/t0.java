package com.tencent.wechat.mm.brand_service;

/* loaded from: classes4.dex */
public class t0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f204025d;

    /* renamed from: e, reason: collision with root package name */
    public String f204026e;

    /* renamed from: f, reason: collision with root package name */
    public String f204027f;

    static {
        new t0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public t0 parseFrom(byte[] bArr) {
        return (t0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof t0)) {
            return false;
        }
        t0 t0Var = (t0) fVar;
        return oy0.f.a(Integer.valueOf(this.f204025d), Integer.valueOf(t0Var.f204025d)) && oy0.f.a(this.f204026e, t0Var.f204026e) && oy0.f.a(this.f204027f, t0Var.f204027f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new t0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f204025d);
            String str = this.f204026e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f204027f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f204025d) + 0;
            String str3 = this.f204026e;
            if (str3 != null) {
                iE += gl5.a.j(2, str3);
            }
            String str4 = this.f204027f;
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
            this.f204025d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f204026e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f204027f = aVar3.k(iIntValue);
        return 0;
    }
}
