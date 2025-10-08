package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class eo3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f398344d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f398345e = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof eo3)) {
            return false;
        }
        eo3 eo3Var = (eo3) fVar;
        return oy0.f.a(Integer.valueOf(this.f398344d), Integer.valueOf(eo3Var.f398344d)) && oy0.f.a(this.f398345e, eo3Var.f398345e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f398345e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f398344d);
            aVar.g(2, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f398344d) + 0 + gl5.a.g(2, 8, linkedList);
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
        eo3 eo3Var = (eo3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            eo3Var.f398344d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            fo3 fo3Var = new fo3();
            if (bArr2 != null && bArr2.length > 0) {
                fo3Var.parseFrom(bArr2);
            }
            eo3Var.f398345e.add(fo3Var);
        }
        return 0;
    }
}
