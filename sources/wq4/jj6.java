package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class jj6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f402462d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public kj6 f402463e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof jj6)) {
            return false;
        }
        jj6 jj6Var = (jj6) fVar;
        return oy0.f.a(this.f402462d, jj6Var.f402462d) && oy0.f.a(this.f402463e, jj6Var.f402463e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f402462d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            kj6 kj6Var = this.f402463e;
            if (kj6Var != null) {
                aVar.i(2, kj6Var.computeSize());
                this.f402463e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList) + 0;
            kj6 kj6Var2 = this.f402463e;
            return kj6Var2 != null ? iG + gl5.a.i(2, kj6Var2.computeSize()) : iG;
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
        jj6 jj6Var = (jj6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                kj6 kj6Var3 = new kj6();
                if (bArr2 != null && bArr2.length > 0) {
                    kj6Var3.parseFrom(bArr2);
                }
                jj6Var.f402462d.add(kj6Var3);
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
            kj6 kj6Var4 = new kj6();
            if (bArr3 != null && bArr3.length > 0) {
                kj6Var4.parseFrom(bArr3);
            }
            jj6Var.f402463e = kj6Var4;
        }
        return 0;
    }
}
