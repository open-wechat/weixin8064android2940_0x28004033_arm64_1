package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class pk3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f407407d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f407408e = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pk3)) {
            return false;
        }
        pk3 pk3Var = (pk3) fVar;
        return oy0.f.a(Boolean.valueOf(this.f407407d), Boolean.valueOf(pk3Var.f407407d)) && oy0.f.a(this.f407408e, pk3Var.f407408e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f407408e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f407407d);
            aVar.g(2, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.a(1, this.f407407d) + 0 + gl5.a.g(2, 8, linkedList);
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
        pk3 pk3Var = (pk3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            pk3Var.f407407d = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            qk3 qk3Var = new qk3();
            if (bArr2 != null && bArr2.length > 0) {
                qk3Var.parseFrom(bArr2);
            }
            pk3Var.f407408e.add(qk3Var);
        }
        return 0;
    }
}
