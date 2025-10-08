package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class cz6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f396908d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f396909e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f396910f = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cz6)) {
            return false;
        }
        cz6 cz6Var = (cz6) fVar;
        return oy0.f.a(Integer.valueOf(this.f396908d), Integer.valueOf(cz6Var.f396908d)) && oy0.f.a(this.f396909e, cz6Var.f396909e) && oy0.f.a(this.f396910f, cz6Var.f396910f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f396910f;
        LinkedList linkedList2 = this.f396909e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f396908d);
            aVar.g(2, 1, linkedList2);
            aVar.g(3, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f396908d) + 0 + gl5.a.g(2, 1, linkedList2) + gl5.a.g(3, 8, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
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
        cz6 cz6Var = (cz6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            cz6Var.f396908d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            cz6Var.f396909e.add(aVar3.k(iIntValue));
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            bz6 bz6Var = new bz6();
            if (bArr2 != null && bArr2.length > 0) {
                bz6Var.parseFrom(bArr2);
            }
            cz6Var.f396910f.add(bz6Var);
        }
        return 0;
    }
}
