package com.tencent.wechat.aff.affroam;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class l0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f202491d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public long f202492e = 0;

    static {
        new l0();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l0)) {
            return false;
        }
        l0 l0Var = (l0) fVar;
        return oy0.f.a(this.f202491d, l0Var.f202491d) && oy0.f.a(Long.valueOf(this.f202492e), Long.valueOf(l0Var.f202492e));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new l0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f202491d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            aVar.h(2, this.f202492e);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 8, linkedList) + 0 + gl5.a.h(2, this.f202492e);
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
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                return -1;
            }
            this.f202492e = aVar3.i(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            s sVar = new s();
            if (bArr != null && bArr.length > 0) {
                sVar.parseFrom(bArr);
            }
            linkedList.add(sVar);
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (l0) super.parseFrom(bArr);
    }
}
