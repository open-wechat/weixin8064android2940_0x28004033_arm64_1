package e64;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class k2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f219209d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f219210e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f219211f = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k2)) {
            return false;
        }
        k2 k2Var = (k2) fVar;
        return oy0.f.a(Integer.valueOf(this.f219209d), Integer.valueOf(k2Var.f219209d)) && oy0.f.a(this.f219210e, k2Var.f219210e) && oy0.f.a(this.f219211f, k2Var.f219211f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f219211f;
        LinkedList linkedList2 = this.f219210e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f219209d);
            aVar.g(2, 1, linkedList2);
            aVar.g(3, 1, linkedList);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f219209d) + 0 + gl5.a.g(2, 1, linkedList2) + gl5.a.g(3, 1, linkedList);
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
        k2 k2Var = (k2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            k2Var.f219209d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            k2Var.f219210e.add(aVar3.k(iIntValue));
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        k2Var.f219211f.add(aVar3.k(iIntValue));
        return 0;
    }
}
