package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ws extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f245878d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public final boolean[] f245879e = new boolean[2];

    static {
        new ws();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ws parseFrom(byte[] bArr) {
        return (ws) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof ws) && oy0.f.a(this.f245878d, ((ws) fVar).f245878d);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ws();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f245878d;
        if (i16 == 0) {
            ((ll5.a) objArr[0]).g(1, 1, linkedList);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 1, linkedList) + 0;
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
        if (iIntValue != 1) {
            return -1;
        }
        linkedList.add(aVar2.k(iIntValue));
        this.f245879e[1] = true;
        return 0;
    }
}
