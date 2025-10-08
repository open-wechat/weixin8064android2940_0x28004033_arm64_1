package gf5;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class ru extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public final LinkedList f244095d = new LinkedList();

    /* renamed from: e */
    public final LinkedList f244096e = new LinkedList();

    /* renamed from: f */
    public final boolean[] f244097f = new boolean[3];

    static {
        new ru();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public ru parseFrom(byte[] bArr) {
        return (ru) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ru)) {
            return false;
        }
        ru ruVar = (ru) fVar;
        return oy0.f.a(this.f244095d, ruVar.f244095d) && oy0.f.a(this.f244096e, ruVar.f244096e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ru();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f244096e;
        LinkedList linkedList2 = this.f244095d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 1, linkedList2);
            aVar.g(2, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 1, linkedList2) + 0 + gl5.a.g(2, 8, linkedList);
        }
        if (i16 == 2) {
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
        boolean[] zArr = this.f244097f;
        if (iIntValue == 1) {
            linkedList2.add(aVar3.k(iIntValue));
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            su suVar = new su();
            if (bArr != null && bArr.length > 0) {
                suVar.parseFrom(bArr);
            }
            linkedList.add(suVar);
        }
        zArr[2] = true;
        return 0;
    }
}
