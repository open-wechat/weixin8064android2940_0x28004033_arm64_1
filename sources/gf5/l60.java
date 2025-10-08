package gf5;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class l60 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public final LinkedList f241882d = new LinkedList();

    /* renamed from: e */
    public final boolean[] f241883e = new boolean[3];

    static {
        new l60();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public l60 parseFrom(byte[] bArr) {
        return (l60) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof l60) && oy0.f.a(this.f241882d, ((l60) fVar).f241882d);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new l60();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f241882d;
        if (i16 == 0) {
            ((ll5.a) objArr[0]).g(2, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(2, 8, linkedList) + 0;
        }
        if (i16 == 2) {
            linkedList.clear();
            hl5.a aVar = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar)) {
                if (!super.populateBuilderWithField(aVar, this, nextFieldNumber)) {
                    aVar.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar2 = (hl5.a) objArr[0];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar2.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            p60 p60Var = new p60();
            if (bArr != null && bArr.length > 0) {
                p60Var.parseFrom(bArr);
            }
            linkedList.add(p60Var);
        }
        this.f241883e[2] = true;
        return 0;
    }
}
