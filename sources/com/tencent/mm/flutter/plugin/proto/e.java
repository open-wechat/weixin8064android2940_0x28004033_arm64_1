package com.tencent.mm.flutter.plugin.proto;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class e extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f63970d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f63971e = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e)) {
            return false;
        }
        e eVar = (e) fVar;
        return oy0.f.a(this.f63970d, eVar.f63970d) && oy0.f.a(this.f63971e, eVar.f63971e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f63970d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 1, linkedList);
            aVar.g(2, 8, this.f63971e);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 1, linkedList) + 0 + gl5.a.g(2, 8, this.f63971e);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            this.f63971e.clear();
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
        e eVar = (e) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            eVar.f63970d.add(aVar3.k(iIntValue));
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            n0 n0Var = new n0();
            if (bArr2 != null && bArr2.length > 0) {
                n0Var.parseFrom(bArr2);
            }
            eVar.f63971e.add(n0Var);
        }
        return 0;
    }
}
