package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class v5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f412244d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f412245e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f412246f = new LinkedList();

    static {
        new v5();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public v5 parseFrom(byte[] bArr) {
        return (v5) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v5)) {
            return false;
        }
        v5 v5Var = (v5) fVar;
        return oy0.f.a(this.f412244d, v5Var.f412244d) && oy0.f.a(this.f412245e, v5Var.f412245e) && oy0.f.a(this.f412246f, v5Var.f412246f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new v5();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f412246f;
        LinkedList linkedList2 = this.f412245e;
        LinkedList linkedList3 = this.f412244d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList3);
            aVar.g(2, 1, linkedList2);
            aVar.g(3, 1, linkedList);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 8, linkedList3) + 0 + gl5.a.g(2, 1, linkedList2) + gl5.a.g(3, 1, linkedList);
        }
        if (i16 == 2) {
            linkedList3.clear();
            linkedList2.clear();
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
            if (iIntValue == 2) {
                linkedList2.add(aVar3.k(iIntValue));
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            linkedList.add(aVar3.k(iIntValue));
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            i5 i5Var = new i5();
            if (bArr != null && bArr.length > 0) {
                i5Var.parseFrom(bArr);
            }
            linkedList3.add(i5Var);
        }
        return 0;
    }
}
