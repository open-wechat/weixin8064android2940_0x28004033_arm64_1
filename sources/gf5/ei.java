package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ei extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f239667d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f239668e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f239669f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f239670g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f239671h = new boolean[5];

    static {
        new ei();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ei parseFrom(byte[] bArr) {
        return (ei) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ei)) {
            return false;
        }
        ei eiVar = (ei) fVar;
        return oy0.f.a(this.f239667d, eiVar.f239667d) && oy0.f.a(this.f239668e, eiVar.f239668e) && oy0.f.a(this.f239669f, eiVar.f239669f) && oy0.f.a(this.f239670g, eiVar.f239670g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ei();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f239670g;
        LinkedList linkedList2 = this.f239669f;
        LinkedList linkedList3 = this.f239668e;
        LinkedList linkedList4 = this.f239667d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 2, linkedList4);
            aVar.g(2, 8, linkedList3);
            aVar.g(3, 2, linkedList2);
            aVar.g(4, 2, linkedList);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 2, linkedList4) + 0 + gl5.a.g(2, 8, linkedList3) + gl5.a.g(3, 2, linkedList2) + gl5.a.g(4, 2, linkedList);
        }
        if (i16 == 2) {
            linkedList4.clear();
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
        boolean[] zArr = this.f239671h;
        if (iIntValue == 1) {
            linkedList4.add(Integer.valueOf(aVar3.g(iIntValue)));
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                linkedList2.add(Integer.valueOf(aVar3.g(iIntValue)));
                zArr[3] = true;
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            linkedList.add(Integer.valueOf(aVar3.g(iIntValue)));
            zArr[4] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            di diVar = new di();
            if (bArr != null && bArr.length > 0) {
                diVar.parseFrom(bArr);
            }
            linkedList3.add(diVar);
        }
        zArr[2] = true;
        return 0;
    }
}
