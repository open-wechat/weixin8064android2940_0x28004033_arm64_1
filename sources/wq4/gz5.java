package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class gz5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public pt5 f400423d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f400424e = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gz5)) {
            return false;
        }
        gz5 gz5Var = (gz5) fVar;
        return oy0.f.a(this.f400423d, gz5Var.f400423d) && oy0.f.a(this.f400424e, gz5Var.f400424e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f400424e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            pt5 pt5Var = this.f400423d;
            if (pt5Var != null) {
                aVar.i(1, pt5Var.computeSize());
                this.f400423d.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            pt5 pt5Var2 = this.f400423d;
            return (pt5Var2 != null ? 0 + gl5.a.i(1, pt5Var2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList);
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
        gz5 gz5Var = (gz5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                pt5 pt5Var3 = new pt5();
                if (bArr2 != null && bArr2.length > 0) {
                    pt5Var3.parseFrom(bArr2);
                }
                gz5Var.f400423d = pt5Var3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            e54 e54Var = new e54();
            if (bArr3 != null && bArr3.length > 0) {
                e54Var.parseFrom(bArr3);
            }
            gz5Var.f400424e.add(e54Var);
        }
        return 0;
    }
}
