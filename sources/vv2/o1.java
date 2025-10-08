package vv2;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class o1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public k3 f386649d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f386650e = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof o1)) {
            return false;
        }
        o1 o1Var = (o1) fVar;
        return oy0.f.a(this.f386649d, o1Var.f386649d) && oy0.f.a(this.f386650e, o1Var.f386650e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f386650e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            k3 k3Var = this.f386649d;
            if (k3Var != null) {
                aVar.i(1, k3Var.computeSize());
                this.f386649d.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            k3 k3Var2 = this.f386649d;
            return (k3Var2 != null ? 0 + gl5.a.i(1, k3Var2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList);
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
        o1 o1Var = (o1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                k3 k3Var3 = new k3();
                if (bArr2 != null && bArr2.length > 0) {
                    k3Var3.parseFrom(bArr2);
                }
                o1Var.f386649d = k3Var3;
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
            n0 n0Var = new n0();
            if (bArr3 != null && bArr3.length > 0) {
                n0Var.parseFrom(bArr3);
            }
            o1Var.f386650e.add(n0Var);
        }
        return 0;
    }
}
