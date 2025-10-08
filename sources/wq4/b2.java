package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class b2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public final LinkedList f395254d = new LinkedList();

    /* renamed from: e */
    public z1 f395255e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b2)) {
            return false;
        }
        b2 b2Var = (b2) fVar;
        return oy0.f.a(this.f395254d, b2Var.f395254d) && oy0.f.a(this.f395255e, b2Var.f395255e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f395254d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            z1 z1Var = this.f395255e;
            if (z1Var != null) {
                aVar.i(2, z1Var.computeSize());
                this.f395255e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList) + 0;
            z1 z1Var2 = this.f395255e;
            return z1Var2 != null ? iG + gl5.a.i(2, z1Var2.computeSize()) : iG;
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
        b2 b2Var = (b2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                m76 m76Var = new m76();
                if (bArr2 != null && bArr2.length > 0) {
                    m76Var.parseFrom(bArr2);
                }
                b2Var.f395254d.add(m76Var);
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
            z1 z1Var3 = new z1();
            if (bArr3 != null && bArr3.length > 0) {
                z1Var3.parseFrom(bArr3);
            }
            b2Var.f395255e = z1Var3;
        }
        return 0;
    }
}
