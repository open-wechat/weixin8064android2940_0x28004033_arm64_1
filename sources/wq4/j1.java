package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class j1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f402025d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f402026e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f402027f = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j1)) {
            return false;
        }
        j1 j1Var = (j1) fVar;
        return oy0.f.a(this.f402025d, j1Var.f402025d) && oy0.f.a(this.f402026e, j1Var.f402026e) && oy0.f.a(this.f402027f, j1Var.f402027f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f402027f;
        LinkedList linkedList2 = this.f402026e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f402025d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.g(2, 8, linkedList2);
            aVar.g(3, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f402025d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.g(2, 8, linkedList2) + gl5.a.g(3, 8, linkedList);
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
        j1 j1Var = (j1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            j1Var.f402025d = aVar3.k(iIntValue);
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
                j1Var.f402026e.add(qp4Var);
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
            j1Var.f402027f.add(pp4Var);
        }
        return 0;
    }
}
