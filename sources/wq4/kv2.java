package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class kv2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f403479d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f403480e = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kv2)) {
            return false;
        }
        kv2 kv2Var = (kv2) fVar;
        return oy0.f.a(this.f403479d, kv2Var.f403479d) && oy0.f.a(this.f403480e, kv2Var.f403480e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f403480e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f403479d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.g(2, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f403479d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.g(2, 8, linkedList);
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
        kv2 kv2Var = (kv2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            kv2Var.f403479d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            pb0 pb0Var = new pb0();
            if (bArr2 != null && bArr2.length > 0) {
                pb0Var.parseFrom(bArr2);
            }
            kv2Var.f403480e.add(pb0Var);
        }
        return 0;
    }
}
