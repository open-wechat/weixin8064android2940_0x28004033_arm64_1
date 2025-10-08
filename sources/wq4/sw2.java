package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class sw2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public final LinkedList f410243d = new LinkedList();

    /* renamed from: e */
    public tw2 f410244e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sw2)) {
            return false;
        }
        sw2 sw2Var = (sw2) fVar;
        return oy0.f.a(this.f410243d, sw2Var.f410243d) && oy0.f.a(this.f410244e, sw2Var.f410244e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f410243d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            tw2 tw2Var = this.f410244e;
            if (tw2Var != null) {
                aVar.i(2, tw2Var.computeSize());
                this.f410244e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList) + 0;
            tw2 tw2Var2 = this.f410244e;
            return tw2Var2 != null ? iG + gl5.a.i(2, tw2Var2.computeSize()) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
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
        sw2 sw2Var = (sw2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                po5 po5Var = new po5();
                if (bArr2 != null && bArr2.length > 0) {
                    po5Var.parseFrom(bArr2);
                }
                sw2Var.f410243d.add(po5Var);
            }
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            tw2 tw2Var3 = new tw2();
            if (bArr3 != null && bArr3.length > 0) {
                tw2Var3.parseFrom(bArr3);
            }
            sw2Var.f410244e = tw2Var3;
        }
        return 0;
    }
}
