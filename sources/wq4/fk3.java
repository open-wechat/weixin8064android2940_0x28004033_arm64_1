package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class fk3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f399135d;

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f399136e = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fk3)) {
            return false;
        }
        fk3 fk3Var = (fk3) fVar;
        return oy0.f.a(this.f399135d, fk3Var.f399135d) && oy0.f.a(this.f399136e, fk3Var.f399136e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f399135d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.g(2, 8, this.f399136e);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f399135d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.g(2, 8, this.f399136e);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f399136e.clear();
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
        fk3 fk3Var = (fk3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            fk3Var.f399135d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            q84 q84Var = new q84();
            if (bArr2 != null && bArr2.length > 0) {
                q84Var.parseFrom(bArr2);
            }
            fk3Var.f399136e.add(q84Var);
        }
        return 0;
    }
}
