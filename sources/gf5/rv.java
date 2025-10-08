package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class rv extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f244098d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public final boolean[] f244099e = new boolean[4];

    static {
        new rv();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public rv parseFrom(byte[] bArr) {
        return (rv) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof rv) && oy0.f.a(this.f244098d, ((rv) fVar).f244098d);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new rv();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f244098d;
        if (i16 == 0) {
            ((ll5.a) objArr[0]).g(3, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(3, 8, linkedList) + 0;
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
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ = aVar2.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            lb lbVar = new lb();
            if (bArr != null && bArr.length > 0) {
                lbVar.parseFrom(bArr);
            }
            linkedList.add(lbVar);
        }
        this.f244099e[3] = true;
        return 0;
    }
}
