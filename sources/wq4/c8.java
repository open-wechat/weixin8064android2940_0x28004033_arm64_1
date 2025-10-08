package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class c8 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f396218d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f396219e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f396220f = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c8)) {
            return false;
        }
        c8 c8Var = (c8) fVar;
        return oy0.f.a(Integer.valueOf(this.f396218d), Integer.valueOf(c8Var.f396218d)) && oy0.f.a(this.f396219e, c8Var.f396219e) && oy0.f.a(this.f396220f, c8Var.f396220f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f396220f;
        LinkedList linkedList2 = this.f396219e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f396218d);
            aVar.g(2, 8, linkedList2);
            aVar.g(3, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f396218d) + 0 + gl5.a.g(2, 8, linkedList2) + gl5.a.g(3, 8, linkedList);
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
        c8 c8Var = (c8) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            c8Var.f396218d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                qp4 qp4Var = new qp4();
                if (bArr2 != null && bArr2.length > 0) {
                    qp4Var.parseFrom(bArr2);
                }
                c8Var.f396219e.add(qp4Var);
            }
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            pp4 pp4Var = new pp4();
            if (bArr3 != null && bArr3.length > 0) {
                pp4Var.parseFrom(bArr3);
            }
            c8Var.f396220f.add(pp4Var);
        }
        return 0;
    }
}
