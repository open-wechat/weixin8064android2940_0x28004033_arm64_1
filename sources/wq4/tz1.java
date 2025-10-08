package wq4;

import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class tz1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f411167d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public f61 f411168e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof tz1)) {
            return false;
        }
        tz1 tz1Var = (tz1) fVar;
        return oy0.f.a(this.f411167d, tz1Var.f411167d) && oy0.f.a(this.f411168e, tz1Var.f411168e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f411167d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            f61 f61Var = this.f411168e;
            if (f61Var != null) {
                aVar.i(2, f61Var.computeSize());
                this.f411168e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList) + 0;
            f61 f61Var2 = this.f411168e;
            return f61Var2 != null ? iG + gl5.a.i(2, f61Var2.computeSize()) : iG;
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
        tz1 tz1Var = (tz1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                FinderObject finderObject = new FinderObject();
                if (bArr2 != null && bArr2.length > 0) {
                    finderObject.parseFrom(bArr2);
                }
                tz1Var.f411167d.add(finderObject);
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
            f61 f61Var3 = new f61();
            if (bArr3 != null && bArr3.length > 0) {
                f61Var3.parseFrom(bArr3);
            }
            tz1Var.f411168e = f61Var3;
        }
        return 0;
    }
}
