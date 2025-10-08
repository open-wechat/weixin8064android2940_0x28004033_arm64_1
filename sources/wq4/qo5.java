package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class qo5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f408415d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f408416e = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qo5)) {
            return false;
        }
        qo5 qo5Var = (qo5) fVar;
        return oy0.f.a(this.f408415d, qo5Var.f408415d) && oy0.f.a(this.f408416e, qo5Var.f408416e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f408416e;
        LinkedList linkedList2 = this.f408415d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 1, linkedList2);
            aVar.g(2, 1, linkedList);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 1, linkedList2) + 0 + gl5.a.g(2, 1, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList2.clear();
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
        qo5 qo5Var = (qo5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            qo5Var.f408415d.add(aVar3.k(iIntValue));
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        qo5Var.f408416e.add(aVar3.k(iIntValue));
        return 0;
    }
}
