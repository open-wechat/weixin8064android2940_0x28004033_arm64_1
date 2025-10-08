package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ke extends com.tencent.mm.protobuf.f {

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f241635e;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f241634d = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f241636f = new boolean[3];

    static {
        new ke();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ke parseFrom(byte[] bArr) {
        return (ke) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ke)) {
            return false;
        }
        ke keVar = (ke) fVar;
        return oy0.f.a(this.f241634d, keVar.f241634d) && oy0.f.a(this.f241635e, keVar.f241635e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ke();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f241636f;
        LinkedList linkedList = this.f241634d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            com.tencent.mm.protobuf.g gVar = this.f241635e;
            if (gVar != null && zArr[2]) {
                aVar.b(2, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList) + 0;
            com.tencent.mm.protobuf.g gVar2 = this.f241635e;
            return (gVar2 == null || !zArr[2]) ? iG : iG + gl5.a.b(2, gVar2);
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
            this.f241635e = aVar3.d(iIntValue);
            zArr[2] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            je jeVar = new je();
            if (bArr != null && bArr.length > 0) {
                jeVar.parseFrom(bArr);
            }
            linkedList.add(jeVar);
        }
        zArr[1] = true;
        return 0;
    }
}
