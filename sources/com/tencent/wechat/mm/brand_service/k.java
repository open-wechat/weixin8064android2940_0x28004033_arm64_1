package com.tencent.wechat.mm.brand_service;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class k extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public final LinkedList f203868d = new LinkedList();

    /* renamed from: e */
    public k1 f203869e = new k1();

    static {
        new k();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public k parseFrom(byte[] bArr) {
        return (k) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k)) {
            return false;
        }
        k kVar = (k) fVar;
        return oy0.f.a(this.f203868d, kVar.f203868d) && oy0.f.a(this.f203869e, kVar.f203869e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new k();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f203868d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            k1 k1Var = this.f203869e;
            if (k1Var != null) {
                aVar.i(2, k1Var.computeSize());
                this.f203869e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList) + 0;
            k1 k1Var2 = this.f203869e;
            return k1Var2 != null ? iG + gl5.a.i(2, k1Var2.computeSize()) : iG;
        }
        if (i16 == 2) {
            linkedList.clear();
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
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                j jVar = new j();
                if (bArr != null && bArr.length > 0) {
                    jVar.parseFrom(bArr);
                }
                linkedList.add(jVar);
            }
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            k1 k1Var3 = new k1();
            if (bArr2 != null && bArr2.length > 0) {
                k1Var3.parseFrom(bArr2);
            }
            this.f203869e = k1Var3;
        }
        return 0;
    }
}
