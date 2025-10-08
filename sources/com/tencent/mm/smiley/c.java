package com.tencent.mm.smiley;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class c extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public final LinkedList f182742d = new LinkedList();

    /* renamed from: e */
    public f1 f182743e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c)) {
            return false;
        }
        c cVar = (c) fVar;
        return oy0.f.a(this.f182742d, cVar.f182742d) && oy0.f.a(this.f182743e, cVar.f182743e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f182742d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 2, linkedList);
            f1 f1Var = this.f182743e;
            if (f1Var != null) {
                aVar.i(2, f1Var.computeSize());
                this.f182743e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 2, linkedList) + 0;
            f1 f1Var2 = this.f182743e;
            return f1Var2 != null ? iG + gl5.a.i(2, f1Var2.computeSize()) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        c cVar = (c) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            cVar.f182742d.add(Integer.valueOf(aVar3.g(iIntValue)));
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            f1 f1Var3 = new f1();
            if (bArr2 != null && bArr2.length > 0) {
                f1Var3.parseFrom(bArr2);
            }
            cVar.f182743e = f1Var3;
        }
        return 0;
    }
}
