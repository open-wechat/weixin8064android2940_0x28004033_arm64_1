package com.tencent.wechat.mm.brand_service;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class l0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f203906d;

    /* renamed from: e, reason: collision with root package name */
    public int f203907e;

    /* renamed from: f, reason: collision with root package name */
    public k0 f203908f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f203909g;

    /* renamed from: h, reason: collision with root package name */
    public String f203910h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f203911i;

    static {
        new l0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public l0 parseFrom(byte[] bArr) {
        return (l0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l0)) {
            return false;
        }
        l0 l0Var = (l0) fVar;
        return oy0.f.a(this.f203906d, l0Var.f203906d) && oy0.f.a(Integer.valueOf(this.f203907e), Integer.valueOf(l0Var.f203907e)) && oy0.f.a(this.f203908f, l0Var.f203908f) && oy0.f.a(this.f203909g, l0Var.f203909g) && oy0.f.a(this.f203910h, l0Var.f203910h) && oy0.f.a(Boolean.valueOf(this.f203911i), Boolean.valueOf(l0Var.f203911i));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new l0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f203906d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f203907e);
            k0 k0Var = this.f203908f;
            if (k0Var != null) {
                aVar.i(3, k0Var.computeSize());
                this.f203908f.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f203909g;
            if (gVar != null) {
                aVar.b(4, gVar);
            }
            String str2 = this.f203910h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            aVar.a(7, this.f203911i);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f203906d;
            int iJ = (str3 != null ? 0 + gl5.a.j(1, str3) : 0) + gl5.a.e(2, this.f203907e);
            k0 k0Var2 = this.f203908f;
            if (k0Var2 != null) {
                iJ += gl5.a.i(3, k0Var2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar2 = this.f203909g;
            if (gVar2 != null) {
                iJ += gl5.a.b(4, gVar2);
            }
            String str4 = this.f203910h;
            if (str4 != null) {
                iJ += gl5.a.j(5, str4);
            }
            return iJ + gl5.a.a(7, this.f203911i);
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
            this.f203906d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f203907e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue == 4) {
                this.f203909g = aVar3.d(iIntValue);
                return 0;
            }
            if (iIntValue == 5) {
                this.f203910h = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 7) {
                return -1;
            }
            this.f203911i = aVar3.c(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            k0 k0Var3 = new k0();
            if (bArr != null && bArr.length > 0) {
                k0Var3.parseFrom(bArr);
            }
            this.f203908f = k0Var3;
        }
        return 0;
    }
}
