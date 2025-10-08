package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class jx2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public cx2 f402738d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f402739e = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof jx2)) {
            return false;
        }
        jx2 jx2Var = (jx2) fVar;
        return oy0.f.a(this.f402738d, jx2Var.f402738d) && oy0.f.a(this.f402739e, jx2Var.f402739e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f402739e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            cx2 cx2Var = this.f402738d;
            if (cx2Var != null) {
                aVar.i(1, cx2Var.computeSize());
                this.f402738d.writeFields(aVar);
            }
            aVar.g(2, 1, linkedList);
            return 0;
        }
        if (i16 == 1) {
            cx2 cx2Var2 = this.f402738d;
            return (cx2Var2 != null ? 0 + gl5.a.i(1, cx2Var2.computeSize()) : 0) + gl5.a.g(2, 1, linkedList);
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
        jx2 jx2Var = (jx2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                return -1;
            }
            jx2Var.f402739e.add(aVar3.k(iIntValue));
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            cx2 cx2Var3 = new cx2();
            if (bArr2 != null && bArr2.length > 0) {
                cx2Var3.parseFrom(bArr2);
            }
            jx2Var.f402738d = cx2Var3;
        }
        return 0;
    }
}
