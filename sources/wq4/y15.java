package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class y15 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f414837d;

    /* renamed from: e */
    public final LinkedList f414838e = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof y15)) {
            return false;
        }
        y15 y15Var = (y15) fVar;
        return oy0.f.a(this.f414837d, y15Var.f414837d) && oy0.f.a(this.f414838e, y15Var.f414838e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f414838e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f414837d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.g(2, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f414837d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.g(2, 8, linkedList);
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
        y15 y15Var = (y15) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            y15Var.f414837d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            vt3 vt3Var = new vt3();
            if (bArr2 != null && bArr2.length > 0) {
                vt3Var.parseFrom(bArr2);
            }
            y15Var.f414838e.add(vt3Var);
        }
        return 0;
    }
}
