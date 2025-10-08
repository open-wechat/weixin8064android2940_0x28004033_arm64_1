package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class kq5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public LinkedList f403366d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f403367e;

    /* renamed from: f, reason: collision with root package name */
    public int f403368f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kq5)) {
            return false;
        }
        kq5 kq5Var = (kq5) fVar;
        return oy0.f.a(this.f403366d, kq5Var.f403366d) && oy0.f.a(this.f403367e, kq5Var.f403367e) && oy0.f.a(Integer.valueOf(this.f403368f), Integer.valueOf(kq5Var.f403368f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, this.f403366d);
            com.tencent.mm.protobuf.g gVar = this.f403367e;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            aVar.e(3, this.f403368f);
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, this.f403366d) + 0;
            com.tencent.mm.protobuf.g gVar2 = this.f403367e;
            if (gVar2 != null) {
                iG += gl5.a.b(2, gVar2);
            }
            return iG + gl5.a.e(3, this.f403368f);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f403366d.clear();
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
        kq5 kq5Var = (kq5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                kq5Var.f403367e = aVar3.d(iIntValue);
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            kq5Var.f403368f = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            xi6 xi6Var = new xi6();
            if (bArr2 != null && bArr2.length > 0) {
                xi6Var.parseFrom(bArr2);
            }
            kq5Var.f403366d.add(xi6Var);
        }
        return 0;
    }
}
