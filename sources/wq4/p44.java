package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class p44 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f407068d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public int f407069e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p44)) {
            return false;
        }
        p44 p44Var = (p44) fVar;
        return oy0.f.a(this.f407068d, p44Var.f407068d) && oy0.f.a(Integer.valueOf(this.f407069e), Integer.valueOf(p44Var.f407069e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f407068d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 2, linkedList);
            aVar.e(2, this.f407069e);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 2, linkedList) + 0 + gl5.a.e(2, this.f407069e);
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
        p44 p44Var = (p44) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            p44Var.f407068d.add(Integer.valueOf(aVar3.g(iIntValue)));
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        p44Var.f407069e = aVar3.g(iIntValue);
        return 0;
    }
}
