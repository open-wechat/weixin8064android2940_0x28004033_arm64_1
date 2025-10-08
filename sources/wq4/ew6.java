package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ew6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f398561d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public boolean f398562e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ew6)) {
            return false;
        }
        ew6 ew6Var = (ew6) fVar;
        return oy0.f.a(this.f398561d, ew6Var.f398561d) && oy0.f.a(Boolean.valueOf(this.f398562e), Boolean.valueOf(ew6Var.f398562e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f398561d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 2, linkedList);
            aVar.a(2, this.f398562e);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 2, linkedList) + 0 + gl5.a.a(2, this.f398562e);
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
        ew6 ew6Var = (ew6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ew6Var.f398561d.add(Integer.valueOf(aVar3.g(iIntValue)));
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        ew6Var.f398562e = aVar3.c(iIntValue);
        return 0;
    }
}
