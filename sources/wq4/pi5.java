package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class pi5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public kh f407390d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f407391e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f407392f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pi5)) {
            return false;
        }
        pi5 pi5Var = (pi5) fVar;
        return oy0.f.a(this.f407390d, pi5Var.f407390d) && oy0.f.a(this.f407391e, pi5Var.f407391e) && oy0.f.a(this.f407392f, pi5Var.f407392f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f407391e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kh khVar = this.f407390d;
            if (khVar != null) {
                aVar.i(1, khVar.computeSize());
                this.f407390d.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            com.tencent.mm.protobuf.g gVar = this.f407392f;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kh khVar2 = this.f407390d;
            int i17 = (khVar2 != null ? 0 + gl5.a.i(1, khVar2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList);
            com.tencent.mm.protobuf.g gVar2 = this.f407392f;
            return gVar2 != null ? i17 + gl5.a.b(3, gVar2) : i17;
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
        pi5 pi5Var = (pi5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                kh khVar3 = new kh();
                if (bArr2 != null && bArr2.length > 0) {
                    khVar3.parseFrom(bArr2);
                }
                pi5Var.f407390d = khVar3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            pi5Var.f407392f = aVar3.d(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
            ih ihVar = new ih();
            if (bArr3 != null && bArr3.length > 0) {
                ihVar.parseFrom(bArr3);
            }
            pi5Var.f407391e.add(ihVar);
        }
        return 0;
    }
}
