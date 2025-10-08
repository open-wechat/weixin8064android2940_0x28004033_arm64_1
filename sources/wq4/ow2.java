package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ow2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public ot6 f406852d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f406853e = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ow2)) {
            return false;
        }
        ow2 ow2Var = (ow2) fVar;
        return oy0.f.a(this.f406852d, ow2Var.f406852d) && oy0.f.a(this.f406853e, ow2Var.f406853e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f406853e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            ot6 ot6Var = this.f406852d;
            if (ot6Var != null) {
                aVar.i(1, ot6Var.computeSize());
                this.f406852d.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            ot6 ot6Var2 = this.f406852d;
            return (ot6Var2 != null ? 0 + gl5.a.i(1, ot6Var2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList);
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
        ow2 ow2Var = (ow2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                ot6 ot6Var3 = new ot6();
                if (bArr2 != null && bArr2.length > 0) {
                    ot6Var3.parseFrom(bArr2);
                }
                ow2Var.f406852d = ot6Var3;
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
            nw2 nw2Var = new nw2();
            if (bArr3 != null && bArr3.length > 0) {
                nw2Var.parseFrom(bArr3);
            }
            ow2Var.f406853e.add(nw2Var);
        }
        return 0;
    }
}
