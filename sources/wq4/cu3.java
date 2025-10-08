package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class cu3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f396776d;

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f396777e = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cu3)) {
            return false;
        }
        cu3 cu3Var = (cu3) fVar;
        return oy0.f.a(Integer.valueOf(this.f396776d), Integer.valueOf(cu3Var.f396776d)) && oy0.f.a(this.f396777e, cu3Var.f396777e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f396776d);
            aVar.g(2, 8, this.f396777e);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f396776d) + 0 + gl5.a.g(2, 8, this.f396777e);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f396777e.clear();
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
        cu3 cu3Var = (cu3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            cu3Var.f396776d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            bu3 bu3Var = new bu3();
            if (bArr2 != null && bArr2.length > 0) {
                bu3Var.parseFrom(bArr2);
            }
            cu3Var.f396777e.add(bu3Var);
        }
        return 0;
    }
}
