package com.tencent.wechat.aff.affroam;

/* loaded from: classes2.dex */
public class a0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public long f202384d = 0;

    /* renamed from: e */
    public com.tencent.mm.protobuf.g f202385e = com.tencent.mm.protobuf.g.f181695b;

    /* renamed from: f */
    public long f202386f = 0;

    static {
        new a0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public a0 parseFrom(byte[] bArr) {
        return (a0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) fVar;
        return oy0.f.a(Long.valueOf(this.f202384d), Long.valueOf(a0Var.f202384d)) && oy0.f.a(this.f202385e, a0Var.f202385e) && oy0.f.a(Long.valueOf(this.f202386f), Long.valueOf(a0Var.f202386f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new a0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f202384d);
            com.tencent.mm.protobuf.g gVar = this.f202385e;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            aVar.h(3, this.f202386f);
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f202384d) + 0;
            com.tencent.mm.protobuf.g gVar2 = this.f202385e;
            if (gVar2 != null) {
                iH += gl5.a.b(2, gVar2);
            }
            return iH + gl5.a.h(3, this.f202386f);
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
            this.f202384d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f202385e = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f202386f = aVar3.i(iIntValue);
        return 0;
    }
}
