package wq4;

import java.util.LinkedList;

/* loaded from: classes3.dex */
public class jm0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public final LinkedList f402529d = new LinkedList();

    /* renamed from: e */
    public final LinkedList f402530e = new LinkedList();

    /* renamed from: f */
    public final LinkedList f402531f = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof jm0)) {
            return false;
        }
        jm0 jm0Var = (jm0) fVar;
        return oy0.f.a(this.f402529d, jm0Var.f402529d) && oy0.f.a(this.f402530e, jm0Var.f402530e) && oy0.f.a(this.f402531f, jm0Var.f402531f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f402531f;
        LinkedList linkedList2 = this.f402530e;
        LinkedList linkedList3 = this.f402529d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 1, linkedList3);
            aVar.g(2, 1, linkedList2);
            aVar.g(3, 2, linkedList);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 1, linkedList3) + 0 + gl5.a.g(2, 1, linkedList2) + gl5.a.g(3, 2, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList3.clear();
            linkedList2.clear();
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
        jm0 jm0Var = (jm0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            jm0Var.f402529d.add(aVar3.k(iIntValue));
            return 0;
        }
        if (iIntValue == 2) {
            jm0Var.f402530e.add(aVar3.k(iIntValue));
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        jm0Var.f402531f.add(Integer.valueOf(aVar3.g(iIntValue)));
        return 0;
    }
}
