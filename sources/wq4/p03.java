package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class p03 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public bw4 f406939d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f406940e = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p03)) {
            return false;
        }
        p03 p03Var = (p03) fVar;
        return oy0.f.a(this.f406939d, p03Var.f406939d) && oy0.f.a(this.f406940e, p03Var.f406940e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f406940e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            bw4 bw4Var = this.f406939d;
            if (bw4Var != null) {
                aVar.i(1, bw4Var.computeSize());
                this.f406939d.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            bw4 bw4Var2 = this.f406939d;
            return (bw4Var2 != null ? 0 + gl5.a.i(1, bw4Var2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList);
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
        p03 p03Var = (p03) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                bw4 bw4Var3 = new bw4();
                if (bArr2 != null && bArr2.length > 0) {
                    bw4Var3.parseFrom(bArr2);
                }
                p03Var.f406939d = bw4Var3;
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
            bw4 bw4Var4 = new bw4();
            if (bArr3 != null && bArr3.length > 0) {
                bw4Var4.parseFrom(bArr3);
            }
            p03Var.f406940e.add(bw4Var4);
        }
        return 0;
    }
}
