package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class kz6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f403627d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f403628e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kz6)) {
            return false;
        }
        kz6 kz6Var = (kz6) fVar;
        return oy0.f.a(this.f403627d, kz6Var.f403627d) && oy0.f.a(this.f403628e, kz6Var.f403628e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f403627d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            com.tencent.mm.protobuf.g gVar = this.f403628e;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList) + 0;
            com.tencent.mm.protobuf.g gVar2 = this.f403628e;
            return gVar2 != null ? iG + gl5.a.b(2, gVar2) : iG;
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
        kz6 kz6Var = (kz6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                return -1;
            }
            kz6Var.f403628e = aVar3.d(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            c16 c16Var = new c16();
            if (bArr2 != null && bArr2.length > 0) {
                c16Var.parseFrom(bArr2);
            }
            kz6Var.f403627d.add(c16Var);
        }
        return 0;
    }
}
