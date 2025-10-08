package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class fu3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f399382d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f399383e = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fu3)) {
            return false;
        }
        fu3 fu3Var = (fu3) fVar;
        return oy0.f.a(Long.valueOf(this.f399382d), Long.valueOf(fu3Var.f399382d)) && oy0.f.a(this.f399383e, fu3Var.f399383e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f399383e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f399382d);
            aVar.g(2, 1, linkedList);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.h(1, this.f399382d) + 0 + gl5.a.g(2, 1, linkedList);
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
        fu3 fu3Var = (fu3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            fu3Var.f399382d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        fu3Var.f399383e.add(aVar3.k(iIntValue));
        return 0;
    }
}
