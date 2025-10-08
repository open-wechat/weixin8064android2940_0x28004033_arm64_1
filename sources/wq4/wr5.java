package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class wr5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f413659d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f413660e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f413661f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f413662g = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wr5)) {
            return false;
        }
        wr5 wr5Var = (wr5) fVar;
        return oy0.f.a(this.f413659d, wr5Var.f413659d) && oy0.f.a(this.f413660e, wr5Var.f413660e) && oy0.f.a(this.f413661f, wr5Var.f413661f) && oy0.f.a(this.f413662g, wr5Var.f413662g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f413662g;
        LinkedList linkedList2 = this.f413661f;
        LinkedList linkedList3 = this.f413660e;
        LinkedList linkedList4 = this.f413659d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 1, linkedList4);
            aVar.g(2, 1, linkedList3);
            aVar.g(3, 2, linkedList2);
            aVar.g(4, 2, linkedList);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 1, linkedList4) + 0 + gl5.a.g(2, 1, linkedList3) + gl5.a.g(3, 2, linkedList2) + gl5.a.g(4, 2, linkedList);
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
        wr5 wr5Var = (wr5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            wr5Var.f413659d.add(aVar3.k(iIntValue));
            return 0;
        }
        if (iIntValue == 2) {
            wr5Var.f413660e.add(aVar3.k(iIntValue));
            return 0;
        }
        if (iIntValue == 3) {
            wr5Var.f413661f.add(Integer.valueOf(aVar3.g(iIntValue)));
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        wr5Var.f413662g.add(Integer.valueOf(aVar3.g(iIntValue)));
        return 0;
    }
}
