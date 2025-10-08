package ug1;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class h extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f372788d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f372789e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f372790f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f372791g = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h)) {
            return false;
        }
        h hVar = (h) fVar;
        return oy0.f.a(this.f372788d, hVar.f372788d) && oy0.f.a(this.f372789e, hVar.f372789e) && oy0.f.a(this.f372790f, hVar.f372790f) && oy0.f.a(this.f372791g, hVar.f372791g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f372791g;
        LinkedList linkedList2 = this.f372790f;
        LinkedList linkedList3 = this.f372789e;
        LinkedList linkedList4 = this.f372788d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 1, linkedList4);
            aVar.g(2, 2, linkedList3);
            aVar.g(3, 2, linkedList2);
            aVar.g(4, 1, linkedList);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 1, linkedList4) + 0 + gl5.a.g(2, 2, linkedList3) + gl5.a.g(3, 2, linkedList2) + gl5.a.g(4, 1, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList4.clear();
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
        h hVar = (h) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            hVar.f372788d.add(aVar3.k(iIntValue));
            return 0;
        }
        if (iIntValue == 2) {
            hVar.f372789e.add(Integer.valueOf(aVar3.g(iIntValue)));
            return 0;
        }
        if (iIntValue == 3) {
            hVar.f372790f.add(Integer.valueOf(aVar3.g(iIntValue)));
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        hVar.f372791g.add(aVar3.k(iIntValue));
        return 0;
    }
}
